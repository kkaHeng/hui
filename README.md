# HUI

[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)
[![API](https://img.shields.io/badge/API-21%2B-brightgreen.svg)](https://android-arsenal.com/api?level=21)
[![Version](https://img.shields.io/badge/version-26.5.1-orange.svg)](https://jitpack.io/#com.ahheng.ui/hui)

## 介绍

HUI 是一个轻量级的 Android UI 构建框架，采用流畅的链式 API 设计，让你能够以更优雅、更直观的方式构建 Android 界面。告别繁琐的 XML 布局文件，享受纯 Java 代码构建 UI 的乐趣！

### 核心特性

- 🚀 **零 XML 依赖** - 完全使用代码构建 UI，无需编写 XML 布局文件
- 🔗 **链式 API** - 流畅的链式调用，代码简洁易读
- 📦 **类型安全** - 编译期类型检查，减少运行时错误
- 🎨 **丰富的属性支持** - 支持常见的 View 和 ViewGroup 属性设置
- 📐 **便捷的尺寸单位** - 内置 dp/px 转换，简化尺寸设置
- 🎯 **灵活的扩展性** - 支持自定义 View 和 LayoutFactory

## 快速开始

### 添加依赖

在项目的根 `build.gradle` 中添加 JitPack 仓库：

```gradle
allprojects {
    repositories {
        ...
        maven { url 'https://jitpack.io' }
    }
}
```

在模块的 `build.gradle` 中添加依赖：

```gradle
dependencies {
    implementation 'com.github.kkaHeng:hui:26.5.1'
}
```

### 基础使用

让你的 Activity 或 Fragment 实现 `HUI` 接口：

```java
public class MainActivity extends AppCompatActivity implements HUI {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 创建一个垂直的 LinearLayout 作为根布局
        LinearLayout root = layout(LINEAR, container -> {
            container.vertical()
                    .paddingDp(16)
                    .backgroundColor(Color.WHITE);

            // 添加一个 TextView
            container.view(TEXT, title -> {
                title.text("Hello HUI!")
                        .textSizeDp(20)
                        .textColor(Color.BLACK)
                        .gravity(Gravity.CENTER);
            });
        });

        setContentView(root);
    }
}
```

## 使用示例

### 创建复杂布局

```java
ScrollView rootScroll = new ScrollView(this);

setContentView(layout(rootScroll, scrollRef -> {
    scrollRef.ref.setFillViewport(true);

    scrollRef.layout(LINEAR, container -> {
        container.vertical()
                .paddingDp(16)
                .backgroundColor(Color.rgb(240, 240, 240));

        // 添加卡片
        container.layout(LINEAR, card -> {
            card.vertical()
                    .paddingDp(20)
                    .backgroundColor(Color.WHITE)
                    .elevationDp(2)
                    .touchBackground();

            // 卡片内容
            card.view(TEXT, title -> {
                title.text("Card Title")
                        .textSizeDp(18)
                        .textColor(Color.BLACK)
                        .marginBottomDp(8);
            });

            card.view(TEXT, content -> {
                content.text("Card content goes here...")
                        .textSizeDp(14)
                        .textColor(Color.GRAY);
            });
        });
    });
}));
```

### 设置 View 属性

```java
view(TEXT, textView -> {
    textView.text("Hello World")
            .textSizeDp(16)
            .textColor(Color.BLACK)
            .paddingDp(16)
            .marginDp(8)
            .backgroundColor(Color.WHITE)
            .onClick(v -> {
                // 处理点击事件
                Toast.makeText(this, "Clicked!", Toast.LENGTH_SHORT).show();
            });
});
```

### 使用自定义 View

```java
// 方式1: 使用 Class 创建
container.view(CustomView.class, custom -> {
    custom.widthDp(100)
           .heightDp(100)
           .marginDp(8);
});

// 方式2: 使用实例创建
CustomView myView = new CustomView(this);
container.view(myView, ref -> {
    ref.widthDp(100)
       .heightDp(100);
});
```

## API 文档

### View 常用方法

| 方法 | 说明 |
|------|------|
| `id(int)` | 设置 View ID |
| `tag(Object)` | 设置 Tag |
| `width(int)` / `widthDp(int)` | 设置宽度 |
| `height(int)` / `heightDp(int)` | 设置高度 |
| `size(int, int)` / `sizeDp(int, int)` | 设置宽高 |
| `padding(...)` / `paddingDp(...)` | 设置内边距 |
| `margin(...)` / `marginDp(...)` | 设置外边距 |
| `background(Drawable)` / `backgroundColor(int)` | 设置背景 |
| `alpha(float)` | 设置透明度 |
| `visibility(int)` / `visible()` / `gone()` | 设置可见性 |
| `onClick(OnClickListener)` | 设置点击事件 |

### TextView 常用方法

| 方法 | 说明 |
|------|------|
| `text(CharSequence)` | 设置文本 |
| `hint(CharSequence)` | 设置提示文本 |
| `textSize(float)` / `textSizeDp(float)` | 设置文本大小 |
| `textColor(int)` | 设置文本颜色 |
| `gravity(int)` | 设置对齐方式 |
| `maxLines(int)` / `minLines(int)` | 设置最大/最小行数 |
| `ellipsize(TruncateAt)` | 设置省略方式 |
| `typeface(Typeface)` | 设置字体样式 |

### LinearLayout 常用方法

| 方法 | 说明 |
|------|------|
| `vertical()` / `horizontal()` | 设置方向 |
| `gravity(int)` | 设置子视图对齐方式 |

## 系统要求

- Android SDK 21+ (Android 5.0 Lollipop)
- Java 8+

## 开源协议

本项目采用 [MIT 协议](LICENSE) 开源。

## 作者

阿恒

## 许可证

Copyright © 2026 HUI Framework

Licensed under the MIT License
