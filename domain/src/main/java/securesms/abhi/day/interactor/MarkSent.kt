package securesms.abhi.day.interactor

import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import javax.inject.Inject

class MarkSent @Inject constructor(private val messageRepo: MessageRepository)
    : Interactor<Long>() {
    override fun buildObservable(params: Long): Flowable<Unit> =
        Flowable.just(Unit).doOnNext { messageRepo.markSent(params) }

}