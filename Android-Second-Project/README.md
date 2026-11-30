# Android-Second-Project

## 实验目标

本项目完成 Android 课程实验二，重点练习 XML 布局和 Jetpack Compose 界面编写。应用采用一个统一主页入口，将五个实验模块拆分到独立页面中。

## 功能说明

- 线性布局：使用多层 `LinearLayout` 和 `layout_weight` 完成表格化界面。
- 表格布局：使用 `TableLayout` 与 `TableRow` 展示多行多列内容。
- 约束布局 1：使用 `ConstraintLayout` 实现计算器按钮界面。
- 约束布局 2：使用约束链、图片和底部按钮实现太空主题界面。
- 课程学习任务布局：使用 Jetpack Compose 实现任务添加、完成状态切换、删除和数量统计。

## 代码说明

### 主页与模块跳转

`MainActivity` 使用 Compose 的 `setContent` 加载 `LabMenuScreen`。主页中的五个按钮分别通过 `Intent` 打开对应的 Activity。

```kotlin
onLinearLayoutClick = {
    startActivity(Intent(this, LinearLayoutActivity::class.java))
}
```

`LabMenuScreen.kt` 负责主页的 Compose 布局，并通过函数参数把每个按钮的点击事件交回 `MainActivity`。这样界面组件不需要直接依赖具体 Activity。

### XML 布局模块

- `LinearLayoutActivity.kt` 加载 `activity_linear_layout.xml`，通过嵌套线性布局和权重分配实现规则的单元格。
- `TableLayoutActivity.kt` 加载 `activity_table_layout.xml`，通过 `TableRow` 实现菜单表格。
- `ConstraintLayout1Activity.kt` 加载 `activity_constraint_layout_1.xml`，按钮之间使用约束链保持水平分布。
- `ConstraintLayout2Activity.kt` 加载 `activity_constraint_layout_2.xml`，通过父子约束和中心约束实现图片、卡片和底部按钮定位。

### 课程学习任务

`StudyTask` 定义任务数据模型，包含编号、标题和完成状态。`StudyTaskState` 提供不可变列表操作：

- `initialTasks()`：创建初始任务。
- `addTask()`：过滤空标题并生成新编号。
- `toggleTask()`：切换任务完成状态。
- `deleteTask()`：按编号删除任务。
- `completedCount()`：统计已完成任务数量。

`StudyTaskScreen.kt` 使用 `rememberSaveable` 保存任务列表，并用 `LazyColumn` 展示任务。输入框支持键盘“完成”按钮添加任务，每一行支持勾选完成和删除。

## 工程结构

```text
Android-Second-Project/
├── app/src/main/java/com/example/androidcompose/
│   ├── MainActivity.kt
│   ├── LinearLayoutActivity.kt
│   ├── TableLayoutActivity.kt
│   ├── ConstraintLayout1Activity.kt
│   ├── ConstraintLayout2Activity.kt
│   ├── StudyTaskActivity.kt
│   ├── model/
│   └── ui/
├── app/src/main/res/layout/
└── Screenshots/
```

## 运行方式

```powershell
cd D:\AndroidProjects\Android-Studio-Project\Android-Second-Project
.\gradlew.bat :app:assembleDebug
```

## 运行截图

### 实验二主页

![实验二主页](<Screenshots/实验二初始界面.png>)

### 线性布局

![线性布局](<Screenshots/Android布局实验——线性布局.png>)

### 表格布局

![表格布局](<Screenshots/Android布局实验——表格布局.png>)

### 约束布局 1

![约束布局 1](<Screenshots/Android布局实验——约束布局1.png>)

### 约束布局 2

![约束布局 2](<Screenshots/Android布局实验——约束布局2.png>)

### 课程学习任务

![课程学习任务](<Screenshots/Android Compose实验课程学习任务.png>)
