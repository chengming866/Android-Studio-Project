# Android-First-Project

## 实验目标

本项目是 Android 课程的入门实验，主要完成以下内容：

- 使用 Android Studio 创建第一个 Android 应用。
- 了解 Gradle、Manifest、Java 源码和 XML 布局之间的关系。
- 在模拟器或真机上运行应用。
- 将本地 Android 工程绑定到 GitHub 仓库。

## 界面说明

应用启动后显示默认的 `ConstraintLayout` 页面，页面中央是一段 `Hello World!` 文本。界面代码不多，重点是熟悉 Android Studio 工程从创建到运行的完整流程。

## 代码说明

### MainActivity

`MainActivity` 是应用的启动入口，继承自 `AppCompatActivity`。在 `onCreate()` 中完成三件事：

- 调用 `EdgeToEdge.enable(this)` 启用沉浸式边缘显示。
- 调用 `setContentView(R.layout.activity_main)` 加载主界面布局。
- 通过 `ViewCompat.setOnApplyWindowInsetsListener()` 为页面增加系统状态栏和导航栏间距，避免内容被系统栏遮挡。

```java
public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
    }
}
```

### activity_main.xml

布局使用 `ConstraintLayout` 作为根容器，内部放置一个居中的 `TextView`。文本通过上下左右四个约束固定在屏幕中央。

### 工程配置

- `app/build.gradle`：声明应用命名空间、编译版本和 AndroidX 依赖。
- `AndroidManifest.xml`：注册 `MainActivity` 并声明 Launcher 入口。
- `gradle/wrapper`：固定 Gradle 版本，便于在不同电脑上复现构建环境。

## 运行方式

```powershell
cd D:\AndroidProjects\Android-Studio-Project\Android-First-Project
.\gradlew.bat :app:assembleDebug
```

构建成功后，APK 位于：

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 运行截图

![Android Studio 项目创建与运行](<Screenshots/创建Android-Studio图.png>)
