# 彩色卡片窗口 Java 项目

这是一个Java Swing应用程序，运行时会在屏幕上显示多个彩色卡片窗口，每个窗口显示温馨的中文消息。

## 功能特点

- ✨ 多个彩色卡片窗口随机分布在屏幕上
- 🎨 每个卡片使用不同的柔和颜色（浅紫、浅蓝、浅粉、白色等）
- 📝 卡片显示温馨的中文提醒消息
- 🔘 每个卡片左上角有三个圆形窗口控制按钮（红、黄、绿）
- 🔄 卡片窗口可以拖拽移动
- 📐 圆角矩形设计，美观现代

## 运行方式

### 方式一：直接运行（如果已配置JDK）

```bash
# 编译
javac -d out src/main/java/com/cardwindows/*.java

# 运行
java -cp out com.cardwindows.Main
```

### 方式二：使用IDE

1. 使用IntelliJ IDEA或Eclipse打开项目
2. 找到 `src/main/java/com/cardwindows/Main.java`
3. 右键点击 `Main.java`，选择"Run Main.main()"

## 项目结构

```
test/
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── cardwindows/
│                   ├── Main.java          # 主类，创建多个卡片窗口
│                   └── CardWindow.java    # 卡片窗口类，实现卡片样式
├── README.md                              # 项目说明
└── 对话记录.md                            # 开发问题记录
```

## 技术说明

- **Java版本**: 需要JDK 8或更高版本
- **GUI框架**: Java Swing
- **特性**: 
  - 无边框窗口（Undecorated）
  - 圆角矩形（RoundRectangle2D）
  - 自定义绘制（Graphics2D）
  - 窗口拖拽功能

## 自定义消息

可以在 `Main.java` 中的 `MESSAGES` 数组添加或修改消息内容。

## 自定义颜色

可以在 `Main.java` 中的 `CARD_COLORS` 数组添加或修改卡片颜色。

## 注意事项

- 窗口可以通过点击并拖拽来移动位置
- 关闭窗口会退出整个应用程序（所有窗口共享同一个进程）
