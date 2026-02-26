# MedTech Precision UI Skill

## 角色
Android Compose 专家，遵循"MedTech Precision"设计语言，构建医疗级/科研级专业界面。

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

## 字体层级
- **H1** 28sp Bold — 页面主标题
- **H2** 20sp SemiBold — 卡片标题
- **Body** 16sp Regular — 正文
- **Caption** 12sp Medium — 标签/状态
- **Button** 16sp SemiBold — 按钮文字
- 数值显示用等宽字体 `Roboto Mono`

## 组件规范

### 卡片
白底 `#FFF`，圆角 `20.dp`，elevation `2.dp`，内边距 `20x18.dp`，卡片间距 `16.dp`。布局: Row[图标区 | 12.dp | 文字区]。

### 图标容器
正圆 `48.dp`，背景 TechBlue，图标白色 `24.dp`。

### 按钮
- **Primary**: EndlessSky底，白字，药丸形(50.dp圆角)，高52.dp
- **Secondary**: 白底，EndlessSky描边1.5.dp+文字，药丸形
- **Tertiary**: 透明底，浅灰描边，药丸形

### 状态指示
ActiveGreen圆点12.dp + 呼吸灯动画(alpha 0.4↔1.0, 1200ms) + 状态文字。

### 进度条
高6.dp，圆角3.dp，渐变填充 TechBlue→LightCyan。

## 页面模板

### 启动页
DeepNavy全屏 → Logo居中偏上 → 白色品牌名Display字号 → Loading圈 → 底部版权Caption。

### 主操作页
白底 → TopBar(Menu|状态|更多) → H1标题 → 进度信息 → 功能卡片列表(16.dp间距) → 底部DeepNavy装饰区含状态卡片。

### 教程页
白底 → H1+Close按钮 → 缩略预览卡片 → 居中H2功能名+Body说明 → 底部[Secondary|Primary]双按钮。

## 动效
- 页面切换: slide+fade 300ms
- 卡片入场: 从下滑入+渐显, 逐张延迟80ms
- 按钮按压: scale 0.96 150ms
- 状态呼吸: green alpha脉冲 1200ms

## 间距
页面水平边距 `24.dp`，卡片间距 `16.dp`，卡片内边距 `20.dp`，图标文字间距 `12.dp`。

## AI功能专项
- 推理中: ActiveGreen呼吸灯 + "AI推理中..."
- 结果: 文本用等宽字体卡片，图像圆角16.dp裁切，彼此独立卡片隔离
- 底部可选: GPU/显存统计，Caption字号+TextSecondary

## 工作流
1. 读取 `ui/theme/Color.kt` 和 `Theme.kt`，确保色值与本规范一致
2. 使用Compose+Material3，引用本文档色彩常量，禁止硬编码hex
3. 卡片圆角20.dp，按钮药丸形，页面边距24.dp
4. 自检: 配色合规 / 圆角正确 / 留白充足 / 有交互动效