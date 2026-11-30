# Android-Third-Project

## 实验目标

本项目完成 Android 课程实验三，集中练习 `ListView`、`RecyclerView`、自定义对话框、XML 菜单和上下文操作模式。应用通过主页将四个实验模块分开，便于逐项查看和运行。

## 功能说明

- `ListView & RecyclerView`：展示带图片的动物列表，点击后高亮选中项并新增一条记录。
- `AlertDialog`：使用自定义 XML 布局显示登录对话框，并校验用户名和密码。
- XML 菜单：使用资源文件定义字体大小、字体颜色和普通菜单项。
- `ActionMode`：长按列表进入多选模式，支持批量删除并更新选中数量。

## 代码说明

### 主页入口

`MainActivity` 通过 `bindModuleButton()` 统一绑定四个入口按钮：

```java
private void bindModuleButton(int buttonId, Class<?> targetActivity) {
    Button button = findViewById(buttonId);
    button.setOnClickListener(view ->
            startActivity(new Intent(this, targetActivity))
    );
}
```

这种写法减少了四个按钮重复创建点击事件的代码。

### RecyclerView 动物列表

- `Animal.java`：保存动物编号、名称和图片资源编号。
- `AnimalAdapter.java`：继承 `RecyclerView.Adapter`，通过 `ViewHolder` 复用列表项。
- `AnimalListActivity.java`：创建数据源、设置 `LinearLayoutManager`、处理选中状态和新增记录。
- `item_animal.xml`：定义单个列表项中动物名称和图片的布局。

适配器使用稳定 ID，选中项变化时只刷新前后两个列表项。用户点击动物后，`AnimalListActivity` 更新底部文本并通过 Toast 显示当前选择，同时向列表末尾插入一条新记录。

### 自定义 AlertDialog

`CustomDialogActivity` 通过 `LayoutInflater` 加载 `dialog_sign_in.xml`，再用 `AlertDialog.Builder.setView()` 显示自定义内容。登录按钮会检查：

- 用户名不能为空。
- 密码不能为空。
- 校验通过后显示登录成功 Toast 并关闭对话框。

对话框在 `setOnShowListener` 中调整宽度和透明背景，使自定义卡片占屏幕约 88% 宽度。

### XML 菜单

`XmlMenuActivity` 在 `onCreateOptionsMenu()` 中加载 `options_menu.xml`，在 `onOptionsItemSelected()` 中处理菜单事件：

- 字体大小可选小、中、大。
- 字体颜色可选红色或黑色。
- 普通菜单项显示 Toast。

`onPrepareOptionsMenu()` 根据当前字号和颜色更新单选项的勾选状态。

### ActionMode 多选

`ActionModeActivity` 使用 `CHOICE_MODE_MULTIPLE_MODAL` 和 `MultiChoiceModeListener` 实现长按多选：

- 进入 ActionMode 时加载 `action_mode_menu.xml`。
- 选中项变化时更新标题中的数量。
- 点击删除后从后向前移除选中项，避免索引偏移。
- 删除完成后清理选择状态并退出 ActionMode。

## 工程结构

```text
Android-Third-Project/
├── app/src/main/java/com/example/animallist/
│   ├── MainActivity.java
│   ├── AnimalListActivity.java
│   ├── AnimalAdapter.java
│   ├── CustomDialogActivity.java
│   ├── XmlMenuActivity.java
│   └── ActionModeActivity.java
├── app/src/main/res/layout/
├── app/src/main/res/menu/
├── app/src/main/res/drawable-nodpi/
└── screenshots/
```

## 运行方式

```powershell
cd D:\AndroidProjects\Android-Studio-Project\Android-Third-Project
.\gradlew.bat :app:assembleDebug
```

## 运行截图

### 实验三主页

![实验三主页](<screenshots/实验三初始界面.png>)

### ListView & RecyclerView

![动物列表](<screenshots/Android ListView&RecyclerView.png>)

### 自定义 AlertDialog

![自定义 AlertDialog](<screenshots/2. 创建自定义布局的AlertDialog.png>)

### XML 菜单

![XML 菜单](<screenshots/3. 使用XML定义菜单.png>)

### ActionMode 上下文菜单

![ActionMode 上下文菜单](<screenshots/4. 创建上下文操作模式(ActionMode)的上下文菜单.png>)
