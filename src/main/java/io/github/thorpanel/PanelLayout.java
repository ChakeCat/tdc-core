// Copyright 2026 雷神的锤 contributors
// SPDX-License-Identifier: MIT

package io.github.thorpanel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable panel geometry in dp. Font sizes are in sp, before font scaling. */
final class PanelLayout {
    static final int LETTERS = 0;
    static final int SYMBOLS = 1;
    static final int FUNCTIONS = 2;
    static final float MIN_TARGET = 48f;
    static final float HEADER_TARGET = 36f;
    static final float FULL_KEY_WIDTH = 28f;
    static final float FULL_KEY_HEIGHT = 32f;
    private static final float MARGIN = 12f;
    private static final float GAP = 6f;
    private static final float FULL_KEY_GAP = 4f;
    private static final Rect EMPTY = new Rect(0, 0, 0, 0);

    enum Variant { STANDARD, WIDE_SHORT, LARGE, NARROW }

    static final class Rect {
        final float left, top, right, bottom;

        Rect(float left, float top, float right, float bottom) {
            this.left = left;
            this.top = top;
            this.right = Math.max(left, right);
            this.bottom = Math.max(top, bottom);
        }

        float width() {
            return right - left;
        }
        float height() {
            return bottom - top;
        }
        float centerX() {
            return (left + right) / 2f;
        }
        float centerY() {
            return (top + bottom) / 2f;
        }
        boolean contains(float x, float y) {
            return x >= left && x < right && y >= top && y < bottom;
        }

        boolean isEmpty() {
            return width() <= 0 || height() <= 0;
        }
    }

    static final class Key {
        final int code;
        final String label;
        final Rect bounds;

        Key(int code, String label, Rect bounds) {
            this.code = code;
            this.label = label;
            this.bounds = bounds;
        }
    }

    private static final class KeySpec {
        final int code;
        final String label;
        final float weight;

        KeySpec(int code, String label, float weight) {
            this.code = code;
            this.label = label;
            this.weight = weight;
        }
    }

    final Variant variant;
    final boolean usable, fullKeyboard;
    final float width, height, fontScale;
    final float textSp = 14f;
    final float keyTextSp;
    final float modeTextSp = 12f;
    final Rect clock, battery, title, status, settings, option, exit, gamepad, content, pad;
    final Rect leftButton, rightButton, speedButton, imeButton;
    final Rect[] modes, layerTabs, sheets;
    final Rect pageBack, pageNext, pageIndicator;
    final List<Key> keys;
    final int layer, page, pageCount;

    private PanelLayout(Builder b) {
        variant = b.variant;
        usable = b.usable;
        fullKeyboard = b.fullKeyboard;
        width = b.width;
        height = b.height;
        fontScale = b.fontScale;
        keyTextSp = b.keyTextSp;
        clock = b.clock;
        battery = b.battery;
        title = b.title;
        status = b.status;
        settings = b.settings;
        option = b.option;
        exit = b.exit;
        gamepad = b.gamepad;
        sheets = b.sheets.clone();
        content = b.content;
        pad = b.pad;
        leftButton = b.leftButton;
        rightButton = b.rightButton;
        speedButton = b.speedButton;
        imeButton = b.imeButton;
        modes = b.modes.clone();
        layerTabs = b.layerTabs.clone();
        pageBack = b.pageBack;
        pageNext = b.pageNext;
        pageIndicator = b.pageIndicator;
        keys = Collections.unmodifiableList(new ArrayList<>(b.keys));
        layer = b.layer;
        page = b.page;
        pageCount = b.pageCount;
    }

    static PanelLayout create(float widthDp, float heightDp, float fontScale, int mode,
            boolean localKeyboard, boolean imeVisible, int layer, int page) {
        // The host supplies the viewport above the actual IME inset.
        return create(widthDp, heightDp, fontScale, mode, imeVisible, layer, page, false, false, true);
    }

    static PanelLayout create(float widthDp, float heightDp, float fontScale, int mode,
            boolean imeVisible, int layer, int page, boolean commonKeys, boolean singleScreen, boolean hasGamepad) {
        return create(widthDp, heightDp, fontScale, mode, imeVisible, layer, page, commonKeys,
                singleScreen, hasGamepad, false, false);
    }

    static PanelLayout create(float widthDp, float heightDp, float fontScale, int mode,
            boolean imeVisible, int layer, int page, boolean commonKeys, boolean singleScreen,
            boolean hasGamepad, boolean showClock, boolean showBattery) {
        return new Builder(widthDp, heightDp, fontScale, layer, commonKeys)
                .build(mode, page, imeVisible, singleScreen, hasGamepad, showClock, showBattery);
    }

    /** A stable geometry record for comparing a device's layout across changes. */
    String snapshot() {
        StringBuilder out = new StringBuilder();
        out.append(variant)
                .append(' ')
                .append(width)
                .append('x')
                .append(height)
                .append(" font=")
                .append(fontScale)
                .append(" usable=")
                .append(usable)
                .append(" full=")
                .append(fullKeyboard)
                .append(" layer=")
                .append(layer)
                .append(" page=")
                .append(page)
                .append('/')
                .append(pageCount)
                .append('\n');
        record
        (out, "title", title);
        record
        (out, "status", status);
        record
        (out, "settings", settings);
        record
        (out, "option", option);
        record
        (out, "exit", exit);
        record(out, "gamepad", gamepad);
        for (int i = 0; i < sheets.length; i++)
            record(out, "sheet" + i, sheets[i]);
        for (int i = 0; i < modes.length; i++)
            record
        (out, "mode" + i, modes[i]);
        record
        (out, "content", content);
        record
        (out, "pad", pad);
        record
        (out, "leftButton", leftButton);
        record
        (out, "rightButton", rightButton);
        record
        (out, "speedButton", speedButton);
        record
        (out, "imeButton", imeButton);
        for (int i = 0; i < layerTabs.length; i++)
            record
        (out, "layer" + i, layerTabs[i]);
        record
        (out, "pageBack", pageBack);
        record
        (out, "pageNext", pageNext);
        record
        (out, "pageIndicator", pageIndicator);
        for (Key key : keys)
            record
        (out, Integer.toString(key.code), key.bounds);
        return out.toString();
    }

    private static void record(StringBuilder out, String name, Rect r) {
        out.append(name)
                .append(':')
                .append(r.left)
                .append(',')
                .append(r.top)
                .append(',')
                .append(r.right)
                .append(',')
                .append(r.bottom)
                .append('\n');
    }

    private static float dimension(float value) {
        return Float.isFinite(value) && value > 0 ? value : 0;
    }

    private static KeySpec k(int code, String label) {
        return k(code, label, 1);
    }
    private static KeySpec k(int code, String label, float weight) {
        return new KeySpec(code, label, weight);
    }

    private static final KeySpec[][] FULL = {
            {k(111, "Esc"), k(131, "F1"), k(132, "F2"), k(133, "F3"), k(134, "F4"), k(135, "F5"),
                    k(136, "F6"), k(137, "F7"), k(138, "F8"), k(139, "F9"), k(140, "F10"),
                    k(141, "F11"), k(142, "F12")},
            {k(68, "`"), k(8, "1"), k(9, "2"), k(10, "3"), k(11, "4"), k(12, "5"), k(13, "6"),
                    k(14, "7"), k(15, "8"), k(16, "9"), k(7, "0"), k(69, "-"), k(70, "="),
                    k(67, "⌫", 1.6f)},
            {k(61, "Tab", 1.5f), k(45, "Q"), k(51, "W"), k(33, "E"), k(46, "R"), k(48, "T"),
                    k(53, "Y"), k(49, "U"), k(37, "I"), k(43, "O"), k(44, "P"), k(71, "["),
                    k(72, "]"), k(73, "\\", 1.1f)},
            {k(115, "Caps", 1.6f), k(29, "A"), k(47, "S"), k(32, "D"), k(34, "F"), k(35, "G"),
                    k(36, "H"), k(38, "J"), k(39, "K"), k(40, "L"), k(74, ";"), k(75, "'"),
                    k(66, "Enter", 2)},
            {k(59, "Shift", 1.8f), k(54, "Z"), k(52, "X"), k(31, "C"), k(50, "V"), k(30, "B"),
                    k(42, "N"), k(41, "M"), k(55, ","), k(56, "."), k(76, "/"), k(19, "↑"),
                    k(112, "Del", 1.3f)},
            {k(113, "Ctrl", 1.25f), k(117, "Win/⌘", 1.6f), k(57, "Alt", 1.2f), k(62, "Space", 4.5f),
                    k(122, "Home", 1.2f), k(123, "End", 1.2f), k(21, "←"), k(20, "↓"), k(22, "→")}};

    private static final KeySpec[][] COMMON = {
            {k(111, "Esc"), k(61, "Tab"), k(113, "Ctrl"), k(57, "Alt"), k(117, "Win/⌘", 1.4f), k(112, "Del")},
            {k(8, "1"), k(9, "2"), k(10, "3"), k(11, "4"), k(12, "5"), k(13, "6"), k(14, "7"), k(15, "8"), k(16, "9"), k(7, "0"), k(67, "⌫", 1.4f)},
            {k(45, "Q"), k(51, "W"), k(33, "E"), k(46, "R"), k(48, "T"), k(53, "Y"), k(49, "U"), k(37, "I"), k(43, "O"), k(44, "P")},
            {k(29, "A"), k(47, "S"), k(32, "D"), k(34, "F"), k(35, "G"), k(36, "H"), k(38, "J"), k(39, "K"), k(40, "L"), k(66, "Enter", 1.6f)},
            {k(59, "Shift", 1.6f), k(54, "Z"), k(52, "X"), k(31, "C"), k(50, "V"), k(30, "B"), k(42, "N"), k(41, "M"), k(55, ","), k(56, "."), k(76, "/")},
            {k(62, "Space")}
    };

    private static final KeySpec[] MODIFIERS = {
            k(113, "Ctrl"), k(117, "Win/⌘"), k(57, "Alt"), k(59, "Shift")};

    private static KeySpec[] layerKeys(int layer, KeySpec[][] rows) {
        List<KeySpec> result = new ArrayList<>();
        for (KeySpec[] row : rows) {
            for (KeySpec key : row) {
                if (ModifierKeys.isModifier(key.code))
                    continue;
                boolean letter = key.code >= 29 && key.code <= 54;
                boolean shared = key.code == 62 || key.code == 67 || key.code == 66;
                boolean symbol = (key.code >= 7 && key.code <= 16)
                        || (key.code >= 68 && key.code <= 76) || key.code == 55 || key.code == 56;
                if (shared || (layer == LETTERS && (letter || key.code == 115 || key.code == 61))
                        || (layer == SYMBOLS && symbol)
                        || (layer == FUNCTIONS && !letter && !symbol && key.code != 115
                                && key.code != 61)) {
                    result.add(k(key.code, key.label));
                }
            }
        }
        return result.toArray(new KeySpec[0]);
    }

    private static final class Builder {
        final float width, height, fontScale, target, headerTarget, gap = GAP;
        final int layer;
        final KeySpec[][] rows;
        Variant variant;
        boolean usable, fullKeyboard;
        float keyTextSp = 14f;
        int page, pageCount = 1;
        Rect clock = EMPTY, battery = EMPTY;
        Rect title = EMPTY, status = EMPTY, settings = EMPTY, option = EMPTY, exit = EMPTY, gamepad = EMPTY;
        Rect content = EMPTY, pad = EMPTY, leftButton = EMPTY, rightButton = EMPTY;
        Rect speedButton = EMPTY, imeButton = EMPTY, pageBack = EMPTY, pageNext = EMPTY;
        Rect pageIndicator = EMPTY;
        Rect[] modes = new Rect[0], layerTabs = new Rect[0], sheets = new Rect[0];
        List<Key> keys = new ArrayList<>();

        Builder(float widthDp, float heightDp, float scale, int layer, boolean commonKeys) {
            rows = commonKeys ? COMMON : FULL;
            width = dimension(widthDp);
            height = dimension(heightDp);
            fontScale = Float.isFinite(scale) && scale > 0 ? Math.max(1f, scale) : 1f;
            target = Math.max(MIN_TARGET, (float) Math.ceil(14f * fontScale * 1.4f + 16f));
            headerTarget = Math.max(HEADER_TARGET,
                    (float) Math.ceil(Math.max(14f * fontScale * 1.4f + 12f, 26f * fontScale * 1.2f)));
            this.layer = Math.max(LETTERS, Math.min(FUNCTIONS, layer));
            variant = width < 600                   ? Variant.NARROW
                    : width >= 840 && height < 480  ? Variant.WIDE_SHORT
                    : width >= 840 || height >= 900 ? Variant.LARGE
                                                    : Variant.STANDARD;
        }

        PanelLayout build(int mode, int requestedPage, boolean imeVisible, boolean singleScreen,
                boolean hasGamepad, boolean showClock, boolean showBattery) {
            float available = width - MARGIN * 2;
            float icon = Math.max(headerTarget, 2 * 14f * fontScale + 12f);
            float pickerWidth = mode == 1 ? 0 : headerTarget + gap;
            float controls = singleScreen ? 0 : headerTarget + pickerWidth;
            if (available <= 0 || height < MARGIN * 2 + headerTarget)
                return new PanelLayout(this);
            float rowWidth = available - (hasGamepad ? 3 : 2) * (icon + gap);
            boolean inlineOption = rowWidth >= 104 + gap + controls;
            boolean inlineTabs = variant == Variant.WIDE_SHORT &&
                    rowWidth >= 104 + 2 * (icon + gap) + controls + gap * 2;
            float headerEnd = MARGIN + rowWidth - (inlineOption && controls > 0 ? controls + gap : 0);
            boolean hideTitle = false, separateButtons = false;
            if (showClock || showBattery) {
                float timeWidth = showClock ? Math.min(62 * fontScale, available * .52f) : 0;
                float spacing = showClock && showBattery ? gap : 0;
                float batteryWidth = showBattery ? Math.min(55 * fontScale,
                        showClock ? Math.max(0, (available - timeWidth) / 2 - spacing) : available) : 0;
                float timeLeft = (width - timeWidth) / 2;
                float batteryLeft = showClock ? timeLeft + timeWidth + spacing : (width - batteryWidth) / 2;
                if (showClock && showBattery && batteryLeft + batteryWidth > headerEnd
                        && timeLeft + timeWidth <= headerEnd && timeLeft - spacing - batteryWidth >= MARGIN + 54 + gap)
                    batteryLeft = timeLeft - spacing - batteryWidth;
                float groupLeft = showClock ? Math.min(timeLeft, batteryLeft) : batteryLeft;
                float groupRight = Math.max(showClock ? timeLeft + timeWidth : 0,
                        showBattery ? batteryLeft + batteryWidth : 0);
                if (groupRight <= headerEnd && groupLeft >= MARGIN + 54 + gap) {
                    headerEnd = groupLeft - gap;
                    inlineTabs &= headerEnd >= MARGIN + 104 + 2 * (icon + gap);
                } else if (timeWidth + spacing + batteryWidth <= headerEnd - MARGIN) {
                    hideTitle = true;
                    inlineTabs = false;
                    timeLeft = MARGIN;
                    batteryLeft = MARGIN + timeWidth + spacing;
                } else {
                    separateButtons = true;
                    inlineTabs = false;
                    inlineOption = rowWidth >= controls;
                    headerEnd = groupLeft - gap;
                }
                float rowHeight = hideTitle ? headerTarget / 2 : headerTarget;
                float band = Math.min(rowHeight, 22 * fontScale);
                float y = MARGIN + (rowHeight - band) / 2;
                if (showClock)
                    clock = new Rect(timeLeft, y, timeLeft + timeWidth, y + band);
                if (showBattery)
                    battery = new Rect(batteryLeft, y, batteryLeft + batteryWidth, y + band);
            }
            float halfRow = MARGIN + headerTarget / 2;
            if (!hideTitle)
                title = new Rect(MARGIN, MARGIN, inlineTabs ? MARGIN + 104 : headerEnd, halfRow);
            status = new Rect(MARGIN, halfRow, inlineTabs ? MARGIN + 104 : headerEnd, MARGIN + headerTarget);
            float buttonTop = separateButtons ? MARGIN + headerTarget + gap : MARGIN;
            if (rowWidth < (separateButtons ? 0 : 50) || buttonTop + headerTarget > height - MARGIN)
                return new PanelLayout(this);
            float right = width - MARGIN;
            exit = new Rect(right - icon, buttonTop, right, buttonTop + headerTarget);
            right = exit.left - gap;
            settings = new Rect(right - icon, buttonTop, right, buttonTop + headerTarget);
            right = settings.left - gap;
            boolean gamepadFirst = hasGamepad && inlineOption && !singleScreen;
            if (gamepadFirst) {
                imeButton = new Rect(right - headerTarget, buttonTop, right, buttonTop + headerTarget);
                right = imeButton.left - gap;
                controls = icon + pickerWidth;
            } else if (hasGamepad) {
                gamepad = new Rect(right - icon, buttonTop, right, buttonTop + headerTarget);
                right = gamepad.left - gap;
            }
            float top = buttonTop + headerTarget + gap;
            if (!inlineOption && controls > 0 && top + headerTarget > height - MARGIN)
                return new PanelLayout(this);
            float controlY = inlineOption ? buttonTop : top;
            if (controls > 0) {
                float end = inlineOption ? right : width - MARGIN;
                float left = inlineOption ? end - controls : (width - controls) / 2;
                if (gamepadFirst) {
                    gamepad = new Rect(left, controlY, left + icon, controlY + headerTarget);
                    if (mode != 1)
                        option = new Rect(gamepad.right + gap, controlY, end, controlY + headerTarget);
                } else {
                    // Keep the gamepad with settings when the input controls wrap.
                    boolean pickerFirst = hasGamepad && mode != 1;
                    float imeLeft = pickerFirst ? left + pickerWidth : left;
                    imeButton = new Rect(imeLeft, controlY, imeLeft + headerTarget, controlY + headerTarget);
                    if (mode != 1) {
                        float pickerLeft = pickerFirst ? left : imeButton.right + gap;
                        option = new Rect(pickerLeft, controlY, pickerLeft + headerTarget, controlY + headerTarget);
                    }
                }
                if (inlineOption)
                    right = end - controls - gap;
                else
                    top += headerTarget + gap;
            }
            if (inlineTabs) {
                float left = title.right + gap;
                modes = row(left, MARGIN, headerEnd - left, headerTarget, 2);
            } else {
                modes = row(MARGIN, top, available, headerTarget, 2);
                top += headerTarget + gap;
            }
            float bottom = height - MARGIN;
            if (top > bottom) {
                modes = new Rect[0];
                return new PanelLayout(this);
            }
            if (mode == 1 && bottom - top >= headerTarget) {
                float sheetWidth = 48;
                float sheetHeight = Math.min(40, headerTarget);
                float center = width / 2;
                sheets = new Rect[] {new Rect(center - sheetWidth, top, center, top + sheetHeight),
                        new Rect(center, top, center + sheetWidth, top + sheetHeight)};
                top += sheetHeight;
            }
            content = new Rect(MARGIN, top, width - MARGIN, bottom);
            if (mode == 1)
                keyboard(requestedPage);
            else if (mode == 2 && imeVisible)
                usable = !imeButton.isEmpty();
            else {
                touchpad();
                if (mode == 2 && !imeButton.isEmpty())
                    usable = true;
            }
            return new PanelLayout(this);
        }

        void touchpad() {
            float buttonWidth = (content.width() - gap * 2) / 3;
            if (buttonWidth < target || content.height() < target + gap + 96)
                return;
            Rect[] buttons = row(content.left, content.bottom - target, content.width(), target, 3);
            leftButton = buttons[0];
            rightButton = buttons[1];
            speedButton = buttons[2];
            pad = new Rect(content.left, content.top, content.right, leftButton.top - gap);
            usable = true;
        }

        float labelWidth(String label) {
            return Math.max(target, label.length() * 14 * fontScale * 0.64f + 16);
        }

        float fullWidth() {
            float required = 0;
            for (KeySpec[] row : rows) {
                float unit = FULL_KEY_WIDTH;
                float weights = 0;
                for (KeySpec key : row) {
                    float label = key.label.length() * keyTextSp * fontScale * .64f + 8;
                    unit = Math.max(unit, label / key.weight);
                    weights += key.weight;
                }
                required = Math.max(required, weights * unit + (row.length - 1) * FULL_KEY_GAP);
            }
            return required;
        }

        void keyboard(int requestedPage) {
            if (width < 700)
                keyTextSp = 12f;
            float keyboardWidth = Math.min(content.width(), Math.max(1000f, fullWidth()));
            float minimumHeight = Math.max(FULL_KEY_HEIGHT, keyTextSp * fontScale * 1.4f + 12);
            if ((rows == COMMON || width >= 500) && keyboardWidth >= fullWidth()
                    && content.height() >= minimumHeight * rows.length + FULL_KEY_GAP * (rows.length - 1)) {
                fullKeyboard = true;
                float fittedHeight = Math.min(Math.max(minimumHeight, 64f),
                        (content.height() - FULL_KEY_GAP * (rows.length - 1)) / rows.length);
                // Slightly shorten the fitted rectangle without reducing its minimum target.
                float keyHeight = Math.max(minimumHeight, fittedHeight * .92f);
                float left = content.centerX() - keyboardWidth / 2;
                float y = content.top;
                for (int r = 0; r < rows.length; r++) {
                    KeySpec[] row = rows[r];
                    float weights = 0;
                    for (KeySpec key : row)
                        weights += key.weight;
                    float unit = (keyboardWidth - FULL_KEY_GAP * (row.length - 1)) / weights;
                    float x = left;
                    for (KeySpec key : row) {
                        keys.add(new Key(key.code, key.label,
                                new Rect(x, y, x + unit * key.weight, y + keyHeight)));
                        x += unit * key.weight + FULL_KEY_GAP;
                    }
                    y += keyHeight + FULL_KEY_GAP;
                }
                usable = true;
                return;
            }
            keyTextSp = 14f;
            KeySpec[] values = layerKeys(layer, rows);
            float minimum = target;
            for (KeySpec key : values)
                minimum = Math.max(minimum, labelWidth(key.label));
            int columns = (int) ((content.width() + gap) / (minimum + gap));
            float modifierWidth = 0;
            for (KeySpec modifier : MODIFIERS)
                modifierWidth += labelWidth(modifier.label);
            modifierWidth += gap * (MODIFIERS.length - 1);
            int modifierRows = content.width() >= modifierWidth ? 1 : 2;
            float widestModifier = 0;
            for (KeySpec modifier : MODIFIERS)
                widestModifier = Math.max(widestModifier, labelWidth(modifier.label));
            if (columns < 1 || (modifierRows == 2 && content.width() < widestModifier * 2 + gap))
                return;
            // Use the rendered 14sp labels when deciding whether navigation fits beside the layers.
            float[] navigationWidths = {Math.max(target, 2 * 14 * fontScale + 16),
                    Math.max(target, 4 * 14 * fontScale + 16),
                    Math.max(target, 3 * 14 * fontScale + 16),
                    Math.max(target, 3 * 14 * fontScale + 16),
                    Math.max(target, 7 * 14 * fontScale * .64f + 16),
                    Math.max(target, 3 * 14 * fontScale + 16)};
            float navigationWidth = gap * (navigationWidths.length - 1);
            for (float cell : navigationWidths)
                navigationWidth += cell;
            boolean joinedNavigation = width >= 500 && content.width() >= navigationWidth;
            int neededRows = (values.length + columns - 1) / columns;
            int rows = (int) ((content.height() + gap) / (target + gap)) - 1 - modifierRows;
            if (neededRows > rows && !joinedNavigation)
                rows--;
            if (rows < 1)
                return;
            rows = Math.min(rows, neededRows);
            int pageSize = rows * columns;
            pageCount = (values.length + pageSize - 1) / pageSize;
            page = Math.max(0, Math.min(pageCount - 1, requestedPage));
            joinedNavigation &= pageCount > 1;
            if (joinedNavigation) {
                float extra = (content.width() - navigationWidth) / navigationWidths.length;
                Rect[] navigation = new Rect[navigationWidths.length];
                float x = content.left;
                for (int i = 0; i < navigation.length; i++) {
                    float cell = navigationWidths[i] + extra;
                    navigation[i] = new Rect(x, content.top, x + cell, content.top + target);
                    x += cell + gap;
                }
                layerTabs = new Rect[] {navigation[0], navigation[1], navigation[2]};
                pageBack = navigation[3];
                pageIndicator = navigation[4];
                pageNext = navigation[5];
            } else {
                layerTabs = row(content.left, content.top, content.width(), target, 3);
            }
            float y = content.top + target + gap;
            for (int i = page * pageSize; i < Math.min(values.length, (page + 1) * pageSize); i++) {
                int index = i - page * pageSize;
                float keyWidth = (content.width() - gap * (columns - 1)) / columns;
                float x = content.left + (index % columns) * (keyWidth + gap);
                float keyY = y + (index / columns) * (target + gap);
                keys.add(new Key(values[i].code, values[i].label,
                        new Rect(x, keyY, x + keyWidth, keyY + target)));
            }
            y += rows * (target + gap);
            if (pageCount > 1 && !joinedNavigation) {
                Rect[] pageRow = row(content.left, y, content.width(), target, 3);
                pageBack = pageRow[0];
                pageIndicator = pageRow[1];
                pageNext = pageRow[2];
                y += target + gap;
            }
            float extra = (content.width() - modifierWidth) / MODIFIERS.length;
            float x = content.left;
            for (int i = 0; i < MODIFIERS.length; i++) {
                KeySpec modifier = MODIFIERS[i];
                float keyWidth = modifierRows == 1 ? labelWidth(modifier.label) + extra
                                                   : (content.width() - gap) / 2;
                float keyY = modifierRows == 1 ? y : y + (i / 2) * (target + gap);
                if (modifierRows == 2)
                    x = content.left + (i % 2) * (keyWidth + gap);
                keys.add(new Key(modifier.code, modifier.label,
                        new Rect(x, keyY, x + keyWidth, keyY + target)));
                x += keyWidth + gap;
            }
            usable = true;
        }

        Rect[] row(float left, float top, float width, float height, int count) {
            Rect[] result = new Rect[count];
            float cell = (width - gap * (count - 1)) / count;
            for (int i = 0; i < count; i++) {
                float x = left + i * (cell + gap);
                result[i] = new Rect(x, top, x + cell, top + height);
            }
            return result;
        }
    }
}
