# 雷神的锤

用 AYN Thor 的下屏当触控板或电脑键盘，操作上屏的 Android 应用或远程桌面。开启下屏输入后，点上屏的搜索框或聊天框，就能在下屏打字。

**[下载 Android 客户端](https://www.johntohe.com/cz/#download)**　[首次设置](#首次设置)　[下屏输入](#下屏输入)　[常用操作](#常用操作)　[常见问题](#常见问题)　[编译与测试](#编译与测试)

本仓库提供 Java 核心模块 [Thor Core](#模块范围) 的源码，采用 [MIT 许可](LICENSE)。

| 触控板 | 精简键盘 | 全键盘 |
| :---: | :---: | :---: |
| [![触控板右下角的绿色点阵可用作右键][pad]][pad] | [![精简键盘，顶部有 Ctrl、Alt 等常用键][compact]][compact] | [![全键盘，带 F1 到 F12 和方向键][full]][full] |

[pad]: docs/screenshots/0.5.1/touchpad.png
[compact]: docs/screenshots/0.5.1/keyboard.png
[full]: docs/screenshots/0.5.1/full-keyboard.png

*本文使用雷神的锤 0.5.1 正式版，所有截图均来自 AYN Thor 下屏。*

## 首次设置

在 AYN Thor（Android 13）上安装官网提供的 APK，无需 root。连接 Wi-Fi 后，打开雷神的锤。

1. 如果尚未开启开发者选项，按引导打开“关于设备”，连续点按“版本号”7次。
2. 在上屏开启**无线调试**，选择**使用配对码配对设备**。保持配对窗口打开。
3. 在下屏输入六位配对码，点**配对并启动**。
4. 选择**常用输入法**。如果列表里没有要用的输入法，点**启用其他输入法**。
5. 在“下屏输入”页点**开启**，将雷神的锤设为默认输入法。如果只用控制面板，点**跳过**。

在完成页点**打开触控板**。在上屏打开一篇长文章，用双指在下屏滑动，试试能否滚动页面。

> 使用 Shizuku 13 或更高版本时，先启动 Shizuku。如果引导显示“用 Shizuku 授权”，点按后选择“允许”。

## 下屏输入

### 在普通应用里打字

回复消息时，键盘显示在下屏，不会挡住上屏的聊天记录。控制服务运行时，无需打开控制面板或连接远程电脑。

如果首次设置时跳过了下屏输入，点面板顶栏的齿轮，进入**设置 → 输入**。选择**常用输入法**，例如微信输入法或 Gboard，再点**设为默认输入法**。

1. 退出控制面板，点上屏应用的输入框。常用输入法会在下屏自动展开。
2. 在下屏打字、选词，文字会出现在上屏的输入框里。
3. 点下屏右上角的 **×** 收起本次键盘。下次点输入框时，键盘仍会在下屏展开。

| 普通应用中的下屏输入 | 控制面板中的下屏输入 |
| :---: | :---: |
| [![控制面板关闭时，下屏显示微信输入法和打开键盘按钮][everyday]][everyday] | [![触控板下方展开微信输入法，顶栏保留切换面板的按钮][panel]][panel] |

[everyday]: docs/screenshots/0.5.1/everyday-input.png
[panel]: docs/screenshots/0.5.1/panel-input.png

### 在控制面板里打字

使用触控板或电脑键盘时，先点上屏的输入框。如果键盘没有自动展开，点顶栏的向上箭头。打完字后，点向下箭头回到原来的面板。

### 恢复同屏输入

在系统输入法菜单里选回原来的输入法。退出控制面板或点 **×** 只会关闭当前界面，下屏输入仍然开启。

## 常用操作

### 触控板

| 操作 | 下屏手势 |
| --- | --- |
| 移动指针 | 单指滑动。 |
| 单击左键 | 在触控板中央轻点一下。 |
| 单击右键 | 双指轻点。默认也可以轻点右下角的绿色点阵。 |
| 拖动 | 单指长按后移动，松手结束拖动。也可以按住底部的左键，用另一根手指滑动。 |
| 滚动页面 | 双指同向滑动。 |
| 缩放 | 双指捏合或张开。 |
| 切换窗口 | 三指向左或向右滑动。 |

在**设置 → 触控板**中可以调整指针速度、滚动速度和长按拖动等待时间。

### 电脑键盘

点电脑键盘图标。向左滑动切换到全键盘，使用 <kbd>F1</kbd> 到 <kbd>F12</kbd>。向右滑动回到精简键盘。也可以点键盘上方对应的圆点切换布局。

例如，在远程 Windows 桌面选中文字，按住 <kbd>Ctrl</kbd> 再点 <kbd>C</kbd> 即可复制。单手操作时，双击 <kbd>Ctrl</kbd> 锁定它，点 <kbd>C</kbd> 后再点一次 <kbd>Ctrl</kbd> 解除锁定。

### 远程桌面与手柄

先在上屏用 UU 远程等软件连接电脑，再打开下屏面板。如果希望面板随远控软件自动打开和收起，进入**设置 → 远控联动**，点**绑定远控软件（可多选）**。

在快捷键模式下，默认用左摇杆移动指针，右摇杆滚动页面。L1 和 R1 分别对应鼠标左键和右键。可以在**设置 → 输入 → 手柄快捷键**中修改按键。

点顶栏的手柄图标，等面板显示“手柄模式”，就能按住手柄按键或摇杆，同时使用另一屏的触控板。

## 常见问题

**找不到配对端口怎么办？**

保持系统配对窗口打开，点**重新搜索**。如果需要手动填写，在配对码窗口查看**配对端口**，在“无线调试”首页查看**连接端口**。

**重启后需要重新配对吗？**

通常不用。在 Android 13 或更新版本上，首次配对并授权成功后，默认开启“开机后自动连接”。如果联网后仍未连接，开启无线调试，再回到雷神的锤点“启动服务”。授权失效或清除应用数据后需要重新配对。使用 Shizuku 时，重启设备后需要重新启动 Shizuku。

**为什么下屏没有显示键盘？**

- **普通应用。** 检查控制服务是否正在运行，再确认雷神的锤是默认输入法。如果下屏显示“打开键盘”，点它重试。
- **远程桌面。** 部分远控软件没有提供 Android 输入框，可以改用电脑键盘。
- **系统设置。** 输入 Wi-Fi 密码时，键盘会显示在输入框所在的屏幕上。

**可以用上屏控制下屏吗？**

在**设置 → 屏幕**中开启**允许在上屏使用**。在上屏打开面板，就能用触控板或电脑键盘操作下屏应用。

**其他设备能用吗？**

其他双屏设备的下屏输入和手柄支持取决于固件。单屏设备可在引导中开启实验支持。遇到问题，可在**设置 → 关于**中点**反馈问题**。

## 模块范围

Thor Core 负责手势识别、按键状态和输入路由等逻辑。官方客户端负责 Android 界面、系统服务接入、Shizuku 授权和设备适配。本仓库不含可安装的应用、品牌素材、更新服务或签名凭据。

| [核心源码](src/main/java/io/github/thorpanel) | 作用 |
| --- | --- |
| [`TouchpadGesture`](src/main/java/io/github/thorpanel/TouchpadGesture.java) | 识别轻点、移动、长按拖动、双指滚动与缩放、三指滑动。通过回调输出事件。 |
| [`KeyboardInput`](src/main/java/io/github/thorpanel/KeyboardInput.java)、[`ModifierKeys`](src/main/java/io/github/thorpanel/ModifierKeys.java) | 管理字母大小写、修饰键、组合键和按键释放。按键编号沿用 Android 键码。 |
| [`InputRoutePolicy`](src/main/java/io/github/thorpanel/InputRoutePolicy.java)、[`DockVisibility`](src/main/java/io/github/thorpanel/DockVisibility.java) | 根据调用方提供的状态，判断输入法选择和下屏背景显示条件。 |
| [`SetupState`](src/main/java/io/github/thorpanel/SetupState.java)、[`SetupFlow`](src/main/java/io/github/thorpanel/SetupFlow.java) | 根据设备类型、授权和连接状态选择引导步骤。 |
| [`ImeWindowState`](src/main/java/io/github/thorpanel/ImeWindowState.java)、[`ImeSurfaceState`](src/main/java/io/github/thorpanel/ImeSurfaceState.java)、[`ImeConnectionState`](src/main/java/io/github/thorpanel/ImeConnectionState.java) | 解析 Android 系统状态文本，判断输入法窗口是否可见、编辑器是否连接。 |
| [`RemoteLaunchPolicy`](src/main/java/io/github/thorpanel/RemoteLaunchPolicy.java) | 根据前台应用变化和绑定列表判断是否触发远控联动。调用方负责读取系统任务和启动应用。 |
| [`SessionEpoch`](src/main/java/io/github/thorpanel/SessionEpoch.java) | 区分不同输入会话，确认当前会话释放输入后才恢复操作。 |
| [`DisplayTopology`](src/main/java/io/github/thorpanel/DisplayTopology.java)、[`DeviceProfile`](src/main/java/io/github/thorpanel/DeviceProfile.java)、[`PanelRegionPolicy`](src/main/java/io/github/thorpanel/PanelRegionPolicy.java) | 根据显示信息判断设备形态，选择外接屏和铰链下方的面板区域。 |
| [`PanelLayout`](src/main/java/io/github/thorpanel/PanelLayout.java) | 根据 dp 尺寸和字体比例生成面板布局与键层。 |
| [`ModePolicy`](src/main/java/io/github/thorpanel/ModePolicy.java)、[`ModeTransition`](src/main/java/io/github/thorpanel/ModeTransition.java) | 选择窗口形态，管理等待、超时、状态回读与输入交接。 |
| [`WindowTaskState`](src/main/java/io/github/thorpanel/WindowTaskState.java) | 解析任务和窗口快照，检查任务位置。遇到未知格式时不确认成功。 |
| [`UhidMouse`](src/main/java/io/github/thorpanel/UhidMouse.java)、[`UhidKeyboard`](src/main/java/io/github/thorpanel/UhidKeyboard.java) | 向 Linux `/dev/uhid` 写入虚拟鼠标和键盘报告。 |
| [`CommandRunner`](src/main/java/io/github/thorpanel/CommandRunner.java) | 运行指定程序，限制等待时间和保留的输出大小。 |

## 编译与测试

安装 JDK 11 或更高版本。确保 `java` 和 `javac` 来自同一套 JDK。编译核心不需要 Android SDK 或第三方库。

在 macOS 或 Linux 的 POSIX shell 中进入本仓库根目录。如果在官方客户端工作区中操作，先执行 `cd core`。

### 编译核心

```sh
mkdir -p build/classes
javac --release 11 -encoding UTF-8 -d build/classes \
  src/main/java/io/github/thorpanel/*.java
```

<details>
<summary>运行示例，观察 Ctrl+C 的按键顺序</summary>

将代码保存为仓库根目录下的 `ShortcutDemo.java`。示例只打印事件，不会向系统发送按键。

```java
package io.github.thorpanel;

public class ShortcutDemo {
    public static void main(String[] args) {
        KeyboardInput keyboard = new KeyboardInput((code, down, meta) ->
            System.out.println(code + (down ? " down" : " up")));
        int ctrl = 113, c = 31;
        keyboard.down(ctrl, 0);
        keyboard.down(c, 50);
        keyboard.up(c, 100, false);
        keyboard.up(ctrl, 150, false);
    }
}
```

编译核心后，执行这两条命令。

```sh
javac --release 11 -cp build/classes -d build/classes ShortcutDemo.java
java -cp build/classes io.github.thorpanel.ShortcutDemo
```

控制台会依次打印 `113 down`、`31 down`、`31 up`、`113 up`。更多示例见 [KeyboardInputTest.java](tests/KeyboardInputTest.java)。

</details>

### 运行测试

用 JDK 独立运行[10组测试](tests)，无需安装 Gradle。

```sh
(
  set -eu
  classes="$(mktemp -d)"
  trap 'rm -rf "$classes"' EXIT
  javac --release 11 -encoding UTF-8 -d "$classes" \
    src/main/java/io/github/thorpanel/*.java tests/*.java
  for source in tests/*Test.java; do
    name="${source##*/}"
    java -Dpanel.snapshot=tests/fixtures/panel-thor-default.txt \
      -cp "$classes" "io.github.thorpanel.${name%.java}"
  done
)
```

每组测试会打印检查数量。脚本在首次失败时返回非零退出码，结束时删除临时编译目录。测试覆盖手势、键盘、输入法状态解析、远控联动和子进程管理。测试不打开 `/dev/uhid`，也不连接 Android 设备。实际输入、固件兼容性和系统权限需要在设备上验证。

<details>
<summary>用 Gradle 8.9 运行 JUnit 测试</summary>

本仓库没有独立的 Gradle Wrapper。安装 Gradle 8.9 后，在仓库根目录执行 `gradle test`。[JUnit 适配器](src/test/java/io/github/thorpanel/CoreBehaviorTest.java) 会运行上述10组测试，另行检查设备初始化期间的服务启动操作。

[构建脚本](build.gradle) 使用 Java 11 源码和字节码级别。测试使用 Gradle 8.9 自带的 JUnit 4.13.2 和 Hamcrest 1.3。构建脚本按[依赖清单](gradle/test-libraries.properties)检查版本和 SHA-256，无需联网下载测试依赖。

在官方客户端工作区根目录，可以执行 `./gradlew :core:test`。也可以用 JDK 17 执行 `python3 tools/test_core_junit.py`，直接用缓存的 JUnit 运行测试。后者不启动 Gradle。

</details>

## 集成与权限边界

- **包名。** 多数核心类和方法只在 `io.github.thorpanel` 包内可见。集成代码放在同一包内。跨包调用需要自行封装公开接口。公共 API 尚未固定，升级时请检查调用方和测试。
- **输入状态。** 手势和键盘类只维护状态并调用输出接口。调用方负责事件顺序、计时和取消操作。安排长按回调时，保存当次触摸的 `token()`，并使用同一时间基准。切换页面或中断输入时，取消手势或重置按键，避免按键持续按下。
- **设备适配。** 调用方负责读取 Android 系统状态。部分判断默认使用显示屏编号 `4` 和官方客户端包名。移植时请检查这些默认值和系统状态文本格式。
- **虚拟设备。** 构造 `UhidMouse` 或 `UhidKeyboard` 时会立即打开 `/dev/uhid`。系统必须提供该节点并允许当前进程写入。Android 还受 SELinux 策略限制。引入模块不会授予写入权限。调用方负责获取权限、处理错误并关闭设备。
- **外部命令。** `CommandRunner` 以当前进程的身份运行程序，不提升权限。调用方负责选择程序、检查参数并限制命令用途。核心不包含授权界面或权限绕过功能。

## 许可与贡献

使用、修改和分发核心代码时，请保留 [LICENSE](LICENSE) 中的版权声明和许可声明。贡献者须有权按 MIT 许可提交代码。

MIT 许可不涵盖官方客户端、界面截图、品牌、商标或更新签名。提交贡献不授予官方发布权限。详见 [NOTICE](NOTICE) 和[客户端使用协议](https://www.johntohe.com/cz/agreement.html)。
