package securesms.abhi.day.interactor

import securesms.abhi.day.manager.NotificationManager
import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import javax.inject.Inject

class SendExistingMessage @Inject constructor(
    private val messageRepo: MessageRepository,
    private val notificationManager: NotificationManager
) : Interactor<Long>() {
    override fun buildObservable(params: Long): Flowable<Long> =
        Flowable.just(params)
            .doOnNext { messageId ->
                val message = messageRepo.getMessage(messageId)
                messageRepo.sendMessage(messageId)

                val threadId = message!!.threadId
                notificationManager.cancel(threadId.toInt() + 100000)
            }
}
