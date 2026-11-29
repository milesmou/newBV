/**
 * 应用全局配置。
 *
 * 集中管理包名、SDK 版本、版本号等构建配置，
 * 供各模块 build.gradle.kts 引用。
 */
object AppConfiguration {
    const val appId = "dev.frost819.newbv"
    const val applicationId = "dev.frost819.newbv"
    const val compileSdk = 36
    const val minSdk = 21
    const val targetSdk = 36

    /**
     * 上游最新发版版本号。
     *
     * 本仓库是 newBV 的下游分叉，版本号需要与上游保持一致。
     * 下游仓库通常没有上游 tag，此时以该常量作为基线；
     * 同步上游新版本后需同步更新此值。
     */
    private const val UPSTREAM_VERSION_BASE = "1.2.2"

    /**
     * 版本基数（`major.minor.patch`，可带 hotfix 段）。
     *
     * 优先取 CI 注入的 `NEWBV_VERSION_BASE`（由 tag 去掉 `v` 前缀得到），
     * 本地构建回退到最近一个 `v*` tag，因此发版只需打 tag，无需手改常量。
     * 仓库没有 tag 或不在 git 工作区时回退到与上游对齐的 [UPSTREAM_VERSION_BASE]。
     */
    private val versionBase: String
        get() {
            System.getenv("NEWBV_VERSION_BASE")
                ?.takeIf { it.isNotBlank() }
                ?.let { return it.removePrefix("v") }

            return "git describe --tags --abbrev=0 --match=v[0-9]*".exec()
                .removePrefix("v")
                .takeIf { it.matches(Regex("""\d+\.\d+\.\d+(\.\d+)?""")) }
                ?: UPSTREAM_VERSION_BASE
        }

    val versionName: String
        get() = "$versionBase.r$versionCode.${"git rev-list HEAD --abbrev-commit --max-count=1".exec()}"

    /**
     * 版本代码。
     *
     * 正式包由 CI 通过 `NEWBV_VERSION_CODE` 注入“上一正式包 +1”的值，
     * 保证每次发版严格递增；未注入时回退到 git 提交数，供本地调试构建使用。
     */
    val versionCode: Int
        get() =
            System.getenv("NEWBV_VERSION_CODE")
                ?.toIntOrNull()
                ?.takeIf { it > 0 }
                ?: "git rev-list --count HEAD".exec().toIntOrNull()
                ?: 1
}

fun String.exec() = String(Runtime.getRuntime().exec(this).inputStream.readBytes()).trim()
