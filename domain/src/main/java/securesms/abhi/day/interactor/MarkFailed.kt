package securesms.abhi.day.interactor

import securesms.abhi.day.manager.NotificationManager
import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import javax.inject.Inject

class MarkFailed @Inject constructor(
    private val messageRepo: MessageRepository,
    private val notificationManager: NotificationManager
) : Interactor<MarkFailed.Params>() {
    data class Params(val messageId: Long, val resultCode: Int)

    override fun buildObservable(params: Params): Flowable<Unit> =
        Flowable.just(Unit)
            .doOnNext {
                if (messageRepo.markFailed(params.messageId, params.resultCode))
                    notificationManager.notifyFailed(params.messageId)
            }

}