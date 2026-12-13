package securesms.abhi.day.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import dagger.android.AndroidInjection
import securesms.abhi.day.interactor.MarkArchived
import securesms.abhi.day.interactor.MarkSeen
import securesms.abhi.day.interactor.MarkRead
import timber.log.Timber
import javax.inject.Inject

class MessageMarkReceiver : BroadcastReceiver() {
    enum class MarkType {
        Seen,
        Read,
        Archived
    }

    @Inject lateinit var markSeen: MarkSeen
    @Inject lateinit var markRead: MarkRead
    @Inject lateinit var markArchived: MarkArchived

    override fun onReceive(context: Context, intent: Intent) {
        AndroidInjection.inject(this, context)

        Timber.v("received")

        intent.getLongExtra("threadId", 0).takeIf { it > 0 }?.let { threadId ->
            intent.getIntExtra("type", -1).takeIf { it >= 0 }?.let { type ->
                val pendingResult = goAsync()
                when (type) {
                    MarkType.Seen.ordinal -> markSeen.execute(threadId) {
                        pendingResult.finish()
                    }

                    MarkType.Read.ordinal -> markRead.execute(listOf(threadId)) {
                        pendingResult.finish()
                    }

                    MarkType.Archived.ordinal -> markArchived.execute(listOf(threadId)) {
                        pendingResult.finish()
                    }
                }
            } ?:let { Timber.e("didn't get a valid type") }
        } ?:let { Timber.e("didn't get a valid thread id") }
    }

}