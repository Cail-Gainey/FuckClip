package app.fuckclip

import android.app.Application
import android.content.Context
import app.fuckclip.di.appModule
import app.fuckclip.i18n.AppLanguage
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.GlobalContext
import org.koin.core.context.startKoin

/**
 * Main application class initializing dependency injection and localization configuration.
 *
 * 初始化依赖注入与本地化配置的主 Application 类。
 */
class FuckClipApp : Application() {

    override fun attachBaseContext(base: Context) {
        super.attachBaseContext(AppLanguage.localizedContext(base))
    }

    override fun onCreate() {
        super.onCreate()
        ensureKoinStarted(this)
    }

    companion object {
        private val koinInitLock = Any()

        /**
         * Ensures Koin is initialized even when a ContentProvider call arrives before Application.onCreate completes.
         *
         * 确保即便在 Application.onCreate 完成前收到 ContentProvider 调用时，Koin 也已完成初始化。
         */
        fun ensureKoinStarted(context: Context) {
            if (GlobalContext.getOrNull() != null) return
            synchronized(koinInitLock) {
                if (GlobalContext.getOrNull() != null) return
                startKoin {
                    androidLogger()
                    androidContext(context.applicationContext ?: context)
                    modules(appModule)
                }
            }
        }
    }
}
