package securesms.abhi.day.receiver

import android.app.Activity
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dagger.android.AndroidInjection
import securesms.abhi.day.interactor.MarkDelivered
import securesms.abhi.day.interactor.MarkDeliveryFailed
import timber.log.Timber
import javax.inject.Inject

class MessageDeliveredReceiver : BroadcastReceiver() {
    companion object {
        const val EXTRA_SECURESMS_MESSAGE_ID = "messageId"
    }

    @Inject lateinit var markDelivered: MarkDelivered
    @Inject lateinit var markDeliveryFailed: MarkDeliveryFailed

    override fun onReceive(context: Context, intent: Intent) {
        AndroidInjection.inject(this, context)

        Timber.v("received")

        intent.extras?.getLong(EXTRA_SECURESMS_MESSAGE_ID)?.takeIf { it > 0 }
            ?.let { messageId ->
                val pendingResult = goAsync()

                Timber.v("resultcode: ${pendingResult.resultCode}")

                when (pendingResult.resultCode) {
                    // TODO notify about delivery
                    Activity.RESULT_OK -> markDelivered.execute(messageId) { pendingResult.finish() }

                    // TODO notify about delivery failure
                    else ->
                        markDeliveryFailed.execute(MarkDeliveryFailed.Params(messageId, resultCode)) {
                            pendingResult.finish()
                        }
                }
            } ?: let { Timber.e("couldn't get message id") }
    }

}
