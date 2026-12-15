package app.fuckclip.provider

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.net.Uri
import android.os.Binder
import android.os.Bundle
import android.os.Process
import app.fuckclip.FuckClipApp
import app.fuckclip.core.ModuleConstants
import app.fuckclip.core.model.WhitelistRule
import app.fuckclip.data.SettingsRepository
import org.koin.core.context.GlobalContext

/**
 * ContentProvider allowing system_server to persist remembered clipboard rules directly and thaw frozen app processes.
 *
 * 允许 system_server 直接持久化“记住此选择”规则并在进程被冻结时自动唤醒管理端的 ContentProvider。
 */
class RuleSyncProvider : ContentProvider() {

    override fun onCreate(): Boolean = true

    override fun call(method: String, arg: String?, extras: Bundle?): Bundle? {
        val callingUid = Binder.getCallingUid()
        if (callingUid != Process.SYSTEM_UID && callingUid != Process.myUid()) {
            throw SecurityException("Unauthorized rule sync caller uid=$callingUid")
        }

        if (method != ModuleConstants.METHOD_UPDATE_RULE || extras == null) {
            return null
        }

        val pkg = extras.getString("pkg") ?: return Bundle().apply {
            putBoolean(ModuleConstants.EXTRA_PERSISTED, false)
        }
        val readRule = extras.getInt("readRule", WhitelistRule.RULE_REQUEST)
        val writeRule = extras.getInt("writeRule", WhitelistRule.RULE_REQUEST)

        val appContext = context?.applicationContext ?: context ?: return Bundle().apply {
            putBoolean(ModuleConstants.EXTRA_PERSISTED, false)
        }
        FuckClipApp.ensureKoinStarted(appContext)
        val repository = GlobalContext.get().get<SettingsRepository>()

        val persisted = repository.persistRuleFromHook(pkg, readRule, writeRule)
        return Bundle().apply {
            putBoolean(ModuleConstants.EXTRA_PERSISTED, persisted)
        }
    }

    override fun query(
        uri: Uri,
        projection: Array<out String>?,
        selection: String?,
        selectionArgs: Array<out String>?,
        sortOrder: String?
    ): Cursor? = null

    override fun getType(uri: Uri): String? = null

    override fun insert(uri: Uri, values: ContentValues?): Uri? = null

    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int = 0

    override fun update(
        uri: Uri,
        values: ContentValues?,
        selection: String?,
        selectionArgs: Array<out String>?
    ): Int = 0
}
