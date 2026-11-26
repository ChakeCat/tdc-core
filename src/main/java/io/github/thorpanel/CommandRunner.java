// Copyright 2026 雷神的锤 contributors
// SPDX-License-Identifier: MIT
package io.github.thorpanel;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/** Drain output concurrently so a stuck system command cannot hold the service forever. */
final class CommandRunner {
    private static final int MAX_OUTPUT = 1024 * 1024;
    static String run(long timeoutMs, String... args) throws Exception {
        Process process = new ProcessBuilder(args).redirectErrorStream(true).start();
        ByteArrayOutputStream output = new ByteArrayOutputStream();
        AtomicReference<IOException> readFailure = new AtomicReference<>();
        AtomicBoolean truncated = new AtomicBoolean();
        CountDownLatch finished = new CountDownLatch(1);
        Thread reader = new Thread(() -> {
            try (InputStream input = process.getInputStream()) {
                byte[] buffer = new byte[4096];
                int count;
                while ((count = input.read(buffer)) != -1) {
                    int keep = Math.min(count, MAX_OUTPUT - output.size());
                    if (keep > 0)
                        output.write(buffer, 0, keep);
                    if (keep < count)
                        truncated.set(true);
                }
                // Android's timed Process.waitFor polls in 100 ms steps. Let
                // the caller wake on the real exit, including commands that close stdout early.
                process.waitFor();
            } catch (IOException e) {
                readFailure.set(e);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                readFailure.set(new IOException(e));
            } finally {
                finished.countDown();
            }
        }, "Thor-command-output");
        reader.setDaemon(true);
        reader.start();
        try {
            if (!finished.await(timeoutMs, TimeUnit.MILLISECONDS))
                throw new IOException("系统输入服务响应超时，请重试");
            if (readFailure.get() != null)
                throw readFailure.get();
            if (truncated.get())
                throw new IOException("System command output exceeds the size limit");
            String result = output.toString("UTF-8");
            if (process.exitValue() != 0)
                throw new IOException(result.trim());
            return result;
        } finally {
            // Also terminate on interruption. Never join an unresponsive reader
            // without a deadline (a child may have inherited the output pipe).
            if (process.isAlive())
                process.destroyForcibly();
        }
    }
}
