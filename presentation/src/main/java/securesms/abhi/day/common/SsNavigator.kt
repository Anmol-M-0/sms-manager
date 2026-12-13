package securesms.abhi.day.common

import android.content.Context
import android.content.Intent
import javax.inject.Inject

open class SsNavigator @Inject constructor(val context: Context) {
    protected fun startActivity(intent: Intent) {
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }

    protected fun startActivityExternal(intent: Intent) {
        if (intent.resolveActivity(context.packageManager) != null) {
            startActivity(intent)
        } else {
            startActivity(Intent.createChooser(intent, null))
        }
    }
}
