package com.kkaheng.ui.app;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.kkaheng.ui.HUI;

public class MainActivity extends AppCompatActivity implements HUI {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 创建ScrollView作为根布局，完全不依赖XML
        ScrollView rootScroll = new ScrollView(this);

        setContentView(layout(rootScroll, scrollRef -> {
            // 通过ref获取原始ScrollView进行特殊设置
            scrollRef.ref.setFillViewport(true);
            scrollRef.ref.setVerticalScrollBarEnabled(true);

            // 内容容器 - 垂直线性布局
            scrollRef.layout(LINEAR, container -> {
                container.vertical()
                        .paddingDp(16)
                        .backgroundColor(Color.rgb(240, 240, 240))
                        .marginDp(0);

                // ==================== 头部区域 ====================
                container.view(TEXT, header -> {
                    header.text("HUI 复杂布局演示")
                            .textSizeDp(28)
                            .textColor(Color.rgb(33, 33, 33))
                            .gravity(Gravity.CENTER)
                            .paddingDp(0, 24, 0, 24)
                            .typeface(Typeface.DEFAULT_BOLD)
                            .backgroundColor(Color.WHITE)
                            .elevationDp(4)
                            .marginBottomDp(16);
                });

                // ==================== 用户信息卡片 ====================
                container.layout(LINEAR, card -> {
                    card.vertical()
                            .paddingDp(20)
                            .marginBottomDp(16)
                            .backgroundColor(Color.WHITE)
                            .elevationDp(2)
                            .touchBackground(); // 水波纹效果

                    // 标题行
                    card.layout(LINEAR, titleRow -> {
                        titleRow.horizontal()
                                .gravity(Gravity.CENTER_VERTICAL)
                                .marginBottomDp(12);

                        titleRow.view(TEXT, avatar -> {
                            avatar.text("A")
                                    .textSizeDp(20)
                                    .textColor(Color.WHITE)
                                    .gravity(Gravity.CENTER)
                                    .backgroundColor(Color.rgb(63, 81, 181))
                                    .sizeDp(48)
                                    .marginEndDp(12);
                        });

                        titleRow.view(TEXT, username -> {
                            username.text("Administrator")
                                    .textSizeDp(18)
                                    .textColor(Color.BLACK)
                                    .typeface(Typeface.BOLD);
                        });

                        titleRow.view(TEXT, badge -> {
                            badge.text("PRO")
                                    .textSizeDp(10)
                                    .textColor(Color.WHITE)
                                    .backgroundColor(Color.rgb(255, 152, 0))
                                    .paddingDp(4, 2, 4, 2)
                                    .marginStartDp(8);
                        });
                    });

                    // 详情信息
                    card.view(TEXT, email -> {
                        email.text("user@example.com")
                                .textSizeDp(14)
                                .textColor(Color.GRAY)
                                .marginBottomDp(4);
                    });

                    card.view(TEXT, id -> {
                        id.text("ID: 88483291")
                                .textSizeDp(12)
                                .textColor(Color.LTGRAY)
                                .tag("user_id_tag"); // 设置tag供后续查找
                    });
                });

                // ==================== 操作按钮组 ====================
                container.layout(LINEAR, buttonGroup -> {
                    buttonGroup.horizontal()
                            .gravity(Gravity.CENTER)
                            .marginVerticalDp(16)
                            .paddingDp(8);

                    // 方式1: 使用TEXT工厂创建TextView作为按钮
                    buttonGroup.view(TEXT, btnCancel -> {
                        btnCancel.text("取消操作")
                                .textSizeDp(14)
                                .textColor(Color.WHITE)
                                .backgroundColor(Color.rgb(158, 158, 158))
                                .paddingDp(16, 12, 16, 12)
                                .marginEndDp(8)
                                .gravity(Gravity.CENTER)
                                .minWidthDp(88)
                                .onClick(v -> {
                                    Toast.makeText(this, "取消点击", Toast.LENGTH_SHORT).show();
                                });
                    });

                    // 方式2: 使用Class创建MaterialButton（带LayoutParams参数）
                    buttonGroup.view(TEXT, MaterialButton.class, -2, -2, btnSubmit -> {
                        btnSubmit.marginStartDp(8)
                                .text("确认提交")
                                .textSizeDp(14)
                                .textColor(Color.WHITE)
                                .onLongClick(v -> {
                                    Toast.makeText(this, "长按提交", Toast.LENGTH_SHORT).show();
                                    return true;
                                });
                    });

                    // 方式3: 直接传入View实例（创建禁用状态的按钮）
                    android.widget.Button disabledBtn = new android.widget.Button(this);
                    disabledBtn.setText("禁用按钮");
                    disabledBtn.setEnabled(false);
                    buttonGroup.view(disabledBtn, -2, -2, btnRef -> {
                        btnRef.marginStartDp(8)
                                .alpha(0.5f);
                    });
                });

                // ==================== 设置列表（带分隔线）====================
                container.layout(LINEAR, settingsPanel -> {
                    settingsPanel.vertical()
                            .backgroundColor(Color.WHITE)
                            .elevationDp(1)
                            .marginBottomDp(16);

                    String[][] items = {
                            {"账号与安全", "修改密码、绑定手机"},
                            {"消息通知", "声音、震动、免打扰"},
                            {"隐私设置", "权限管理、黑名单"},
                            {"关于应用", "版本 1.0.0"}
                    };

                    for (int i = 0; i < items.length; i++) {
                        int index = i;
                        boolean isLast = (i == items.length - 1);

                        settingsPanel.layout(LINEAR, -1, -2, item -> {
                            item.horizontal()
                                    .gravity(Gravity.CENTER_VERTICAL)
                                    .paddingDp(16, 12, 16, 12)
                                    .touchBackground() // 点击效果
                                    .onClick(v -> {
                                        Toast.makeText(this, "点击: " + items[index][0], Toast.LENGTH_SHORT).show();
                                    });

                            // 使用weight的文本（手动设置LayoutParams）
                            item.view(TEXT, new LinearLayout.LayoutParams(0, -2, 1), title -> {
                                title.text(items[index][0])
                                        .textSizeDp(16)
                                        .textColor(Color.rgb(50, 50, 50));
                            });

                            item.view(TEXT, new LinearLayout.LayoutParams(0, -2, 1), subtitle -> {
                                subtitle.text(items[index][1])
                                        .textSizeDp(12)
                                        .textColor(Color.GRAY);
                            });

                            item.view(TEXT, -2, -2, arrow -> {
                                arrow.text("›")
                                        .textSizeDp(20)
                                        .textColor(Color.LTGRAY);
                            });

                        });

                        // 添加分隔线（非最后一个）
                        if (!isLast) {
                            settingsPanel.view(View.class, -1, 1, divider -> {
                                divider.backgroundColor(Color.rgb(224, 224, 224));
                            });
                        }
                    }
                });

                // ==================== 文本展示区域（使用大量TextView API）====================
                container.layout(LINEAR, textPanel -> {
                    textPanel.vertical()
                            .paddingDp(16)
                            .backgroundColor(Color.WHITE)
                            .marginBottomDp(16);

                    textPanel.view(TEXT, desc -> {
                        desc.text("文本样式演示")
                                .textSizeDp(18)
                                .textColor(Color.BLACK)
                                .typeface(Typeface.BOLD)
                                .marginBottomDp(12);
                    });

                    textPanel.view(TEXT, content -> {
                        content.text("这是一段支持选择的文本内容，包含多行文本测试。当内容超出三行时会显示省略号。")
                                .textSizeDp(14)
                                .textColor(Color.rgb(80, 80, 80))
                                .maxLines(3)
                                .ellipsize(TextUtils.TruncateAt.END)
                                .textIsSelectable(true)
                                .marginBottomDp(8);

                        // 手动设置行间距
                        content.ref.setLineSpacing(0, 1.2f);
                    });

                    textPanel.view(TEXT, hintText -> {
                        hintText.hint("这是提示文本（hint）")
                                .hintColor(Color.rgb(187, 187, 187))
                                .textSizeDp(12)
                                .singleLine(true)
                                .ellipsize(TextUtils.TruncateAt.MIDDLE);
                    });

                    // 带背景色的标签文本
                    textPanel.layout(LINEAR, tagContainer -> {
                        tagContainer.horizontal()
                                .marginTopDp(12)
                                .gravity(Gravity.CENTER_VERTICAL);

                        String[] tags = {"Java", "Android", "UI", "Fluent"};
                        int[] colors = {
                                Color.rgb(227, 242, 253),
                                Color.rgb(232, 245, 233),
                                Color.rgb(255, 243, 224),
                                Color.rgb(243, 229, 245)
                        };
                        int[] textColors = {
                                Color.rgb(21, 101, 192),
                                Color.rgb(46, 125, 50),
                                Color.rgb(230, 81, 0),
                                Color.rgb(123, 31, 162)
                        };

                        for (int i = 0; i < tags.length; i++) {
                            final int idx = i;
                            tagContainer.view(TEXT, tag -> {
                                tag.text(tags[idx])
                                        .textSizeDp(12)
                                        .textColor(textColors[idx])
                                        .backgroundColor(colors[idx])
                                        .paddingDp(8, 4, 8, 4)
                                        .marginEndDp(8)
                                        .minWidthDp(40)
                                        .gravity(Gravity.CENTER);
                            });
                        }
                    });
                });

                // ==================== 几何图形与视觉元素 ====================
                container.layout(LINEAR, visualPanel -> {
                    visualPanel.horizontal()
                            .gravity(Gravity.CENTER)
                            .paddingDp(16)
                            .marginBottomDp(16)
                            .backgroundColor(Color.WHITE);

                    // 红色方块
                    visualPanel.view(View.class, 60, 60, redBlock -> {
                        redBlock.backgroundColor(Color.rgb(244, 67, 54))
                                .elevationDp(4)
                                .marginEndDp(16);

                        redBlock.ref.setRotation(45f);
                    });

                    // 绿色圆形（通过圆角背景实现，这里简化用View）
                    visualPanel.view(View.class, 60, 60, greenBlock -> {
                        greenBlock.backgroundColor(Color.rgb(76, 175, 80))
                                .elevationDp(8)
                                .marginEndDp(16)
                                .z(10); // Z轴高度
                    });

                    // 蓝色方块，带透明度
                    visualPanel.view(View.class, 60, 60, blueBlock -> {
                        blueBlock.backgroundColor(Color.rgb(33, 150, 243))
                                .alpha(0.6f)
                                .x(10) // 偏移
                                .y(-5);
                    });
                });

                // ==================== 底部信息 ====================
                container.view(TEXT, footer -> {
                    footer.text("© 2026 HUI Framework Demo\nAll Rights Reserved")
                            .textSizeDp(11)
                            .textColor(Color.LTGRAY)
                            .gravity(Gravity.CENTER)
                            .paddingDp(24, 32, 24, 32)
                            .minHeightDp(80);

                    footer.ref.setLineSpacing(0, 1.5f);
                });

            });
        }));
    }
}
