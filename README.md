<div align="center">

<img src="app/src/main/res/mipmap-xxxhdpi/ic_launcher.webp" width="96" alt="哔哩哔哩" />

# 哔哩哔哩

**new BV 下游分支 · Android TV / 手机**

[![Release](https://img.shields.io/github/v/release/milesmou/newBV?label=release&logo=github)](../../releases)
[![Upstream](https://img.shields.io/badge/upstream-Frost819%2FnewBV-blue?logo=github)](https://github.com/Frost819/newBV)
[![License](https://img.shields.io/badge/license-MIT-green)](LICENSE)

</div>

本仓库是 [Frost819/newBV](https://github.com/Frost819/newBV) 的下游分支，仅做少量定制，
功能、架构、更新日志与开发文档均以上游为准：

- 上游仓库：<https://github.com/Frost819/newBV>
- 开发规范：[AGENTS.md](AGENTS.md)

## 相对上游的改动

| 方面 | 本分支 |
|---|---|
| 应用名称 | `哔哩哔哩`（上游为 `new BV`） |
| 应用图标 | 替换为 B 站官方图标，含自适应图标、圆形图标、TV banner 与启动页 |
| 默认主题 | 深色（首次启动即为深色，设置中仍可切换） |
| 左侧导航栏 | 图标下方显示菜单名称 |
| 更新检查 | 指向 `milesmou/newBV`，关于页链接与 Release 徽章同步 |
| 版本号 | 版本名与上游发版对齐；正式包 `versionCode` 每次发版在上次基础上 `+1` |
| 签名 | release 使用仓库内置的 AOSP `platform` 测试签名，CI 未配置 secrets 时同样使用 |

版本号由 `NEWBV_VERSION_BASE` 或最近的 `v*` tag 推导，无 tag 时回退到
`AppConfiguration.UPSTREAM_VERSION_BASE`，随上游升级同步。

## 下载与安装

从 [Releases](../../releases) 下载最新 APK，支持 Android 5.0（API 21）及以上、手机与 Android TV。

> 本分支使用 AOSP `platform` 测试签名，与上游或旧版本的签名不一致，
> 覆盖安装失败时请先卸载旧版本再安装。

## 构建

要求 JDK 17 与 Android SDK（`compileSdk 36`），SDK 路径可写入 `local.properties`：

```properties
sdk.dir=/path/to/Android/Sdk
```

```bash
./gradlew assembleDebug     # 调试包，包名后缀 .debug
./gradlew assembleRelease   # 发布包，使用仓库内测试签名
```

发布包输出：`app/build/outputs/apk/release/newBV_<versionCode>_<versionName>_release.apk`。
发版 CI 会基于上一 Release 自动递增 `versionCode`；本地出正式包时需显式设置 `NEWBV_VERSION_CODE`，不能复用旧值。

签名配置位于 `signing.properties` + `platform-test.jks`（别名 `platform`，口令 `android`）。
该密钥来自 AOSP 公开测试密钥，**仅用于测试，不可用于正式发布**。

## 上游与许可

- 上游仓库：[Frost819/newBV](https://github.com/Frost819/newBV)，其使用条款与免责声明同样适用于本分支
- License: [MIT](LICENSE) © aaa1115910, Frost819
