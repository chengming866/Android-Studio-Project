# Android-Fourth-Project

## 实验目标

本项目完成 Android 课程实验四，重点学习跨应用 Activity 调用、Activity Result API、URI 媒体访问以及隐式 Intent 的匹配机制。

## 功能说明

- 实验一：使用系统 Photo Picker 选择图片，返回后在应用内预览，并支持重新选择。
- 实验二：提供一个 Intent 工具箱，可打开网页、拨号、短信、地图、邮件、系统分享和设置。
- 拨号、短信和邮件只打开预填界面，不会直接拨打电话或发送内容。
- 如果设备没有可处理某个隐式 Intent 的应用，会显示友好提示而不是崩溃。

## 代码说明

### 主页入口

`MainActivity` 加载 `activity_main.xml`，页面只保留两个带文字的入口按钮：

- `实验一：界面效果参考`
- `实验二：使用隐式 Intent 调用系统应用`

两个按钮分别通过显式 `Intent` 打开 `PhotoPickerActivity` 和 `IntentToolboxActivity`。

### 公共系统栏适配

`BaseActivity` 是所有页面的基类，在 `onCreate()` 中统一启用 Edge-to-Edge，并通过 `applySystemBarInsets()` 为页面根布局增加状态栏和导航栏间距。

### Photo Picker 图片选择

`PhotoPickerActivity` 使用 `ActivityResultContracts.PickVisualMedia`：

```java
private final ActivityResultLauncher<PickVisualMediaRequest> pickImage =
        registerForActivityResult(
                new ActivityResultContracts.PickVisualMedia(),
                uri -> {
                    if (uri != null) {
                        showSelectedImage(uri);
                    }
                }
        );
```

点击按钮后构造 `PickVisualMediaRequest`，媒体类型限定为图片。返回的 `Uri` 通过 `ImageView.setImageURI()` 显示，空状态文本同时隐藏，按钮文字改为“重新选择”。

Activity 在 `onSaveInstanceState()` 中保存 URI 字符串，避免旋转屏幕后丢失当前预览状态。读取图片时捕获 `SecurityException` 和 `IllegalArgumentException`，防止 URI 失效导致应用退出。

### 隐式 Intent 工具箱

`IntentToolboxActivity` 为七个按钮分别创建隐式 Intent：

| 功能 | Action | 数据或附加内容 |
| --- | --- | --- |
| 打开网页 | `ACTION_VIEW` | `https://www.example.com` |
| 打开拨号界面 | `ACTION_DIAL` | `tel:10086` |
| 编辑短信 | `ACTION_SENDTO` | `smsto:10086`、`sms_body` |
| 打开地图 | `ACTION_VIEW` | `geo:0,0?q=...` |
| 编辑邮件 | `ACTION_SENDTO` | `mailto:`、主题和正文 |
| 分享文本 | `ACTION_SEND` | `text/plain` 和分享文本 |
| 打开系统设置 | `Settings.ACTION_SETTINGS` | 无 |

所有跳转统一交给 `launchIntent()`，由它捕获 `ActivityNotFoundException` 和 `SecurityException`，再通过 Toast 提示当前设备没有可处理该操作的应用。

## 工程结构

```text
Android-Fourth-Project/
├── app/src/main/java/com/example/androidfourth/
│   ├── BaseActivity.java
│   ├── MainActivity.java
│   ├── PhotoPickerActivity.java
│   └── IntentToolboxActivity.java
├── app/src/main/res/layout/
├── app/src/main/res/values/
└── screenshots/
```

## 运行方式

```powershell
cd D:\AndroidProjects\Android-Studio-Project\Android-Fourth-Project
.\gradlew.bat :app:assembleDebug
```

## 运行截图

### 实验四主页

![实验四主页](<screenshots/实验四初始界面.png>)

### 实验一初始状态

![实验一初始状态](<screenshots/实验一初始界面.png>)

### 系统 Photo Picker

![系统 Photo Picker](<screenshots/系统照片选择器.png>)

### 选择图片后的预览

![选择图片后的预览](<screenshots/实验一已选图片.png>)

### 重新选择图片

![重新选择图片](<screenshots/实验一重新选择图片.png>)

### Intent 工具箱

![Intent 工具箱](<screenshots/实验二Intent工具箱.png>)

### 无可用应用时的提示

![无可用应用提示](<screenshots/实验二无可用应用提示.png>)
