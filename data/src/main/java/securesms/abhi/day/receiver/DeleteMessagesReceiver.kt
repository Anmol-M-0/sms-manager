package securesms.abhi.day.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dagger.android.AndroidInjection
import securesms.abhi.day.interactor.DeleteMessages
import timber.log.Timber
import javax.inject.Inject

class DeleteMessagesReceiver : BroadcastReceiver() {
    @Inject lateinit var deleteMessages: DeleteMessages

    override fun onReceive(context: Context, intent: Intent) {
        AndroidInjection.inject(this, context)

        Timber.v("received")

        intent.getLongExtra("threadId", 0).takeIf { it > 0 }?.let { threadId ->
            intent.getLongArrayExtra("messageIds")?.let { messageIds ->
                val pendingResult = goAsync()
                deleteMessages.execute(DeleteMessages.Params(messageIds.toList(), threadId)) {
                    pendingResult.finish()
                }
            }
        }
    }

}