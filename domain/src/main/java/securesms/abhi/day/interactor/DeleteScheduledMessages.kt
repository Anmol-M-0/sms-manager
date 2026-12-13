package securesms.abhi.day.interactor

import android.content.Context
import securesms.abhi.day.repository.ScheduledMessageRepository
import io.reactivex.Flowable
import timber.log.Timber
import java.io.File
import javax.inject.Inject

class DeleteScheduledMessages @Inject constructor(
    private val scheduledMessageRepo: ScheduledMessageRepository,
    private val context: Context,
) : Interactor<List<Long>>() {

    override fun buildObservable(params: List<Long>): Flowable<*> {
        return Flowable.just(Unit)
            .doOnNext {
                try {
                    // for each message id to delete
                    params.forEach { scheduledMessageId ->
                        // recursively delete scheduled message top level dir
                        val topDir = File(context.filesDir, "scheduled-${scheduledMessageId}")
                        topDir.exists() && topDir.deleteRecursively()
                    }
                } catch (e: Exception) {
                    Timber.e("Unable to delete scheduled messages.")
                }

                // delete the db entries
                scheduledMessageRepo.deleteScheduledMessages(params)
            }
    }
}
