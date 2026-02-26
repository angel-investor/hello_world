---
name: medtech-ui
description: MedTech Precision UI设计规范。当创建/修改任何UI界面、美化界面、新建页面或涉及Compose组件时自动应用。
---

# MedTech Precision 设计规范

构建医疗级/科研级Android界面时，严格遵循以下规范。使用Jetpack Compose + Material3。

## 配色

| 名称 | Hex | 用途 |
|---|---|---|
| DeepNavy | `#002B5C` | 启动页背景/深色装饰区 |
| EndlessSky | `#07457E` | AppBar/主按钮/一级标题 |
| TechBlue | `#0077B6` | 图标背景/链接/强调 |
| LightCyan | `#0097D7` | 二级强调/进度条 |
| SkyTint | `#B3E0F2` | 图标浅色底(TechBlue 15%) |
| ActiveGreen | `#8CC63F` | 活跃状态(运行中/推理中) |
| SurfaceGray | `#F2F4F7` | 页面底层背景 |
| TextPrimary | `#1A1A2E` | 主文字 |
| TextSecondary | `#6B7280` | 辅助文字 |

所有颜色必须定义在 `ui/theme/Color.kt` 中，代码中禁止硬编码hex值。

## 字体层级

- **H1** 28sp Bold — 页面主标题
- **H2** 20sp SemiBold — 卡片标题
- **Body** 16sp Regular — 正文
- **Caption** 12sp Medium — 标签/状态
- **Button** 16sp SemiBold — 按钮文字
- 数值用等宽字体 `Roboto Mono`

## 组件规范

**卡片**: 白底，圆角`20.dp`，elevation`2.dp`，内边距`20x18.dp`，间距`16.dp`，布局Row[图标|12.dp|文字]

**图标容器**: 正圆`48.dp`，TechBlue背景，白色图标`24.dp`

**按钮**:
- Primary: EndlessSky底+白字，药丸形(50.dp圆角)，高52.dp
- Secondary: 白底+EndlessSky描边1.5.dp+文字，药丸形
- Tertiary: 透明底+浅灰描边，药丸形

**状态指示**: ActiveGreen圆点12.dp + 呼吸灯(alpha 0.4↔1.0, 1200ms) + 文字

**进度条**: 高6.dp，圆角3.dp，渐变TechBlue→LightCyan

## 页面模板

**启动页**: DeepNavy全屏 → Logo居中 → 白色品牌名 → Loading圈 → 底部版权

**主操作页**: 白底 → TopBar → H1标题 → 进度信息 → 功能卡片列表 → 底部DeepNavy装饰区+状态卡片

**教程页**: 白底 → H1+Close → 缩略预览卡片 → 居中H2+Body说明 → 底部[Secondary|Primary]双按钮

## 动效

- 页面切换: slide+fade 300ms
- 卡片入场: 从下滑入+渐显，逐张延迟80ms
- 按钮按压: scale 0.96 150ms
- 状态呼吸: green alpha脉冲 1200ms

## 间距

页面水平`24.dp`，卡片间距`16.dp`，卡片内边距`20.dp`，图标文字`12.dp`

## AI功能专项

- 推理中: ActiveGreen呼吸灯 + "AI推理中..."
- 结果: 文本等宽字体卡片，图像圆角16.dp，独立卡片隔离
- 底部可选: GPU/显存统计，Caption+TextSecondary

## 工作流

执行UI任务时：
1. 先读取 `ui/theme/Color.kt` 和 `Theme.kt`，确保色值一致
2. 使用Compose+Material3，引用Color.kt常量
3. 卡片圆角20.dp，按钮药丸形，页面边距24.dp
4. 自检: 配色合规/圆角正确/留白充足/有动效
