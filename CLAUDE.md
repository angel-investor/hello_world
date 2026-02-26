# CLAUDE.md — hello_world 项目指南

> 本文件是 Claude Code（Ollama 本地模型 `gpt-oss:20b`）的项目上下文。所有回复必须使用**中文**。

---

## 一、项目概览

| 项 | 值 |
|---|---|
| 项目名 | `hello_world` |
| 包名 | `com.example.hello_world` |
| 语言 | Kotlin |
| UI 框架 | Jetpack Compose + Material 3 |
| 最低 SDK | 24 (Android 7.0) |
| 目标/编译 SDK | 36 |
| AGP | 9.0.0 |
| Kotlin | 2.2.10 |
| Compose BOM | 2024.09.00 |
| Java 兼容 | 11 |
| 模块结构 | 单模块 (`:app`) |

---

## 二、目录结构与代码功能

```
hello_world/
├── CLAUDE.md                 ← 本文件，AI 编程助手上下文
├── SKILL_UI.md               ← "科技蓝精密风"UI 设计规范
├── .claude/
│   └── settings.local.json   ← Claude Code 本地配置（模型、API、权限）
├── .claudeignore              ← Claude Code 忽略规则
│
├── build.gradle.kts           ← 根级 Gradle：声明插件版本
├── settings.gradle.kts        ← 多模块配置，include(":app")
├── gradle.properties          ← Gradle 属性（JVM 参数、AndroidX 等）
├── gradle/
│   └── libs.versions.toml     ← Version Catalog（统一依赖版本管理）
├── gradlew / gradlew.bat      ← Gradle Wrapper
├── local.properties           ← 本地 Android SDK 路径（不入版本控制）
│
└── app/                       ← 核心业务模块
    ├── build.gradle.kts       ← App 级 Gradle（依赖、签名、Compose 开关）
    ├── proguard-rules.pro     ← ProGuard/R8 混淆规则
    └── src/
        ├── main/
        │   ├── AndroidManifest.xml   ← 组件声明
        │   ├── java/com/example/hello_world/
        │   │   ├── MainActivity.kt         ← 主入口 Activity
        │   │   ├── CalculatorActivity.kt   ← 计算器 Activity
        │   │   └── ui/theme/
        │   │       ├── Color.kt   ← 调色板定义
        │   │       ├── Theme.kt   ← Material 3 主题配置
        │   │       └── Type.kt    ← 排版样式
        │   └── res/
        │       ├── drawable/      ← 矢量图标
        │       ├── layout/        ← （预留，Compose 为主）
        │       ├── mipmap-*/      ← 启动图标（多密度）
        │       ├── values/
        │       │   ├── colors.xml
        │       │   ├── strings.xml
        │       │   └── themes.xml
        │       └── xml/
        │           ├── backup_rules.xml
        │           └── data_extraction_rules.xml
        │
        ├── test/                  ← JVM 单元测试
        │   └── java/com/example/hello_world/
        │       ├── ExampleUnitTest.kt
        │       └── ThemeTest.kt
        │
        └── androidTest/           ← Instrumentation UI 测试
            └── java/com/example/hello_world/
                ├── ExampleInstrumentedTest.kt
                └── ThemeInstrumentedTest.kt
```

---

## 三、核心代码功能说明

### 3.1 Activity 层

| 文件 | 功能 | 要点 |
|---|---|---|
| `MainActivity.kt` | 应用主入口，显示 "Hello Android!" | 继承 `ComponentActivity`，使用 `enableEdgeToEdge()` 全面屏适配，`setContent` 直接使用 Compose |
| `CalculatorActivity.kt` | 计算器界面（科技蓝精密风原型） | `CalculatorScreen()` Composable：顶部状态灯 `#8CC63F`、居右数字显示、药丸型 AC 按钮 `#004B87` |

### 3.2 主题系统 (`ui/theme/`)

| 文件 | 功能 |
|---|---|
| `Color.kt` | 定义 `PrimaryNavy (#1E3A8A)`、`TechBlue (#2563EB)`、`Pink80 (#E11D48)` 及其 Dark 变体 |
| `Theme.kt` | `Hello_worldTheme()` Composable，根据系统深色模式切换 `LightColors / DarkColors`，引用 `Typography` 和 `Shapes` |
| `Type.kt` | Material 3 `Typography` 配置，`bodyLarge` 默认 16sp |

### 3.3 AndroidManifest.xml

- 声明 `MainActivity`（LAUNCHER）和 `CalculatorActivity`（exported=true）
- 使用 `Theme.Hello_world` 主题
- 启用备份规则（`backup_rules.xml`、`data_extraction_rules.xml`）

---

## 四、UI 设计规范（科技蓝精密风）

> 详见 `SKILL_UI.md`，以下为核心摘要：

| 色彩 | 色值 | 用途 |
|---|---|---|
| Primary Navy | `#004B87` | 顶部栏、标题、主要按钮 |
| Tech Blue | `#0097D7` | 可交互图标、链接、强调 |
| Success Green | `#8CC63F` | 运行/推理中状态指示灯 |
| 背景 | `#FFFFFF` / `#F2F4F7` | 纯白 + 极浅灰表面 |

**组件规范**：卡片 `20.dp` 大圆角、药丸形按钮、图标置于浅蓝圆形背景中心。

---

## 五、常用命令

```bash
# ————— 构建 —————
./gradlew clean build                # 全量清理构建
./gradlew app:assembleDebug          # 构建 Debug APK
./gradlew app:assembleRelease        # 构建 Release APK
./gradlew app:installDebug           # 安装 Debug 到设备

# ————— 测试 —————
./gradlew test                       # 运行所有 JVM 单元测试
./gradlew test --tests com.example.hello_world.ThemeTest   # 指定测试类
./gradlew connectedAndroidTest       # 运行 Instrumentation 测试

# ————— 检查 —————
./gradlew lint                       # Lint 代码检查
adb logcat                           # 实时设备日志

# ————— Windows 注意 —————
# Windows 下请使用 gradlew.bat 或 .\gradlew 替代 ./gradlew
```

---

## 六、开发规范

1. **始终使用 Gradle Wrapper**（`./gradlew` / `gradlew.bat`），不要使用全局 Gradle。
2. **Compose 优先**：所有新 UI 必须使用 Jetpack Compose，不使用 XML 布局。
3. **遵循主题系统**：颜色通过 `Color.kt` 定义、主题通过 `Theme.kt` 引用，禁止硬编码颜色。
4. **遵循科技蓝精密风**：新建 UI 组件需参照 `SKILL_UI.md` 设计规范。
5. **单元测试**：新增业务逻辑需在 `src/test/` 添加对应 JVM 测试。
6. **Version Catalog**：依赖统一在 `gradle/libs.versions.toml` 管理，不要在 `build.gradle.kts` 中硬编码版本号。

---

## 七、依赖清单

| 依赖 | 用途 |
|---|---|
| `androidx.core:core-ktx` | Android KTX 扩展 |
| `androidx.lifecycle:lifecycle-runtime-ktx` | 生命周期感知组件 |
| `androidx.activity:activity-compose` | Activity 的 Compose 集成 |
| `androidx.appcompat:appcompat:1.6.1` | 向后兼容支持 |
| `androidx.compose.ui:*` | Compose UI 核心 |
| `androidx.compose.material3:material3` | Material 3 组件库 |
| `junit:junit` | JVM 单元测试框架 |
| `androidx.test.ext:junit` | AndroidX 测试扩展 |
| `androidx.test.espresso:espresso-core` | UI 自动化测试 |

---

## 八、本地 AI 编程环境说明

本项目已部署 **Claude Code CLI + Ollama 本地推理服务**，使用 `gpt-oss:20b` 模型进行 vibe coding 辅助开发。

### 8.1 环境架构

```
Claude Code CLI ──(OpenAI 兼容 API)──▶ Ollama (localhost:11434) ──▶ gpt-oss:20b 模型
       │
       ├── 读取 CLAUDE.md         → 获取项目上下文
       ├── 读取 .claude/settings.local.json → 模型和 API 配置
       └── 读取 .claudeignore     → 文件忽略规则
```

### 8.2 当前配置（`.claude/settings.local.json`）

```json
{
  "env": {
    "ANTHROPIC_AUTH_TOKEN": "ollama",
    "ANTHROPIC_BASE_URL": "http://localhost:11434",
    "API_TIMEOUT_MS": "3000000",
    "CLAUDE_CODE_DISABLE_NONESSENTIAL_TRAFFIC": "1"
  },
  "model": "gpt-oss:20b"
}
```

| 配置项 | 值 | 说明 |
|---|---|---|
| `ANTHROPIC_AUTH_TOKEN` | `"ollama"` | 本地服务占位符，无需真实 Token |
| `ANTHROPIC_BASE_URL` | `http://localhost:11434` | Ollama OpenAI 兼容 API 地址 |
| `API_TIMEOUT_MS` | `3000000` | 超时 50 分钟，适配本地推理速度 |
| `CLAUDE_CODE_DISABLE_NONESSENTIAL_TRAFFIC` | `1` | 禁用遥测等非必要网络请求 |
| `model` | `gpt-oss:20b` | 本地 Ollama 部署的 20B 参数模型 |

已授权的自动执行命令（`permissions.allow`）：
- `dir app`、`dir app/src`、`dir app/src/main` — 目录浏览
- `gradlew.bat assembleDebug` — 构建 Debug APK

### 8.3 日常使用

```powershell
# 在项目根目录启动 Claude Code
cd D:\project\AndroidStudioProjects\hello_world
claude
```

启动后直接用中文描述需求即可，例如：
- *"给 CalculatorActivity 添加数字按钮网格"*
- *"在 Theme.kt 中新增一个 HighContrast 主题"*
- *"帮我写一个 ThemeTest 的单元测试"*

### 8.4 使用注意事项

1. **本地推理较慢**：20B 模型单次响应可能需要数分钟，一次只提一个明确需求
2. **确保 Ollama 在线**：使用前确认 Ollama 服务已启动（`ollama serve`），默认开机自启
3. **权限控制**：新增需要自动执行的命令需手动添加到 `permissions.allow`
4. **上下文窗口有限**：本文件（CLAUDE.md）会作为系统上下文注入，保持精简以留出更多空间给代码生成