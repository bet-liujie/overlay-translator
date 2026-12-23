# AGENTS.md — 施工铁律

本仓库的每次改动必须遵守以下铁律。

## 1. 上游与构建配置冻结

- 严禁修改 `third_party/llama.cpp` 内的任何上游 C/C++ 文件。
- 未经明确指示，不得修改任何 `CMakeLists.txt` 与 JNI 底层签名。
- 不得通过修改业务源码、Gradle 依赖配置或降级插件来绕过构建问题。

## 2. 单一任务原则

- 每次只完成指定单一任务。
- 严禁顺手重构无关文件。

## 3. 必须完整保留的功能

- 系统划词（`ACTION_PROCESS_TEXT`）。
- 悬浮球与 Shizuku 截屏。
- 本地 GGUF（llama.cpp）推理链路。

## 4. 交付纪律

- 每次改动后必须列出修改/删除的文件清单。
- 每次改动后必须运行 Gradle 编译验证（`./gradlew assembleDebug`）。
