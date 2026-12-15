package app.fuckclip.core

/**
 * Global module identity constants.
 *
 * 模块全局标识常量定义。
 */
object ModuleConstants {
    /**
     * Application ID of the manager application and module package on device.
     *
     * 模块管理器在 Android 系统中注册的 Application ID（包名）。
     */
    const val APPLICATION_ID: String = "io.github.cail_gainey.fuckclip"

    /**
     * Broadcast action sent from system_server to manager app when a hook event is logged.
     *
     * 拦截日志广播动作。
     */
    const val ACTION_HOOK_LOG: String = "$APPLICATION_ID.ACTION_HOOK_LOG"

    /**
     * Broadcast action sent from system_server to manager app when a rule is updated.
     *
     * 规则更新广播动作。
     */
    const val ACTION_UPDATE_RULE: String = "$APPLICATION_ID.ACTION_UPDATE_RULE"

    /**
     * Authority of the ContentProvider used to persist rule updates synchronously from system_server.
     *
     * 供 system_server 同步持久化规则更新的 ContentProvider Authority。
     */
    const val RULE_SYNC_AUTHORITY: String = "$APPLICATION_ID.rule_sync"

    /**
     * ContentProvider call method name for persisting a package rule update.
     *
     * 用于持久化应用规则更新的 ContentProvider call 方法名。
     */
    const val METHOD_UPDATE_RULE: String = "update_rule"

    /**
     * Bundle result key indicating whether the rule update was persisted to remote preferences.
     *
     * 标识规则更新是否已持久化至远程配置的 Bundle 结果键。
     */
    const val EXTRA_PERSISTED: String = "persisted"
}
