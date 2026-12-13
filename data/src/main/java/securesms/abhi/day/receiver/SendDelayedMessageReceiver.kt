package securesms.abhi.day.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dagger.android.AndroidInjection
import securesms.abhi.day.interactor.ActionDelayedMessage
import timber.log.Timber
import javax.inject.Inject

class SendDelayedMessageReceiver : BroadcastReceiver() {
    companion object {
        const val MESSAGE_ID_EXTRA = "messageId"
    }

    @Inject lateinit var actionDelayedMessage: ActionDelayedMessage

    override fun onReceive(context: Context, intent: Intent) {
        AndroidInjection.inject(this, context)

        Timber.v("received")

        intent.extras?.getLong(MESSAGE_ID_EXTRA)?.takeIf { it > 0 }
            ?.let { messageId ->
                val result = goAsync()
                actionDelayedMessage.execute(
                    ActionDelayedMessage.Params(messageId, ActionDelayedMessage.Action.Send)
                ) { result.finish() }

            }
    }

}
