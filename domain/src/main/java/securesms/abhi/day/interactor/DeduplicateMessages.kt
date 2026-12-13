package securesms.abhi.day.interactor

import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import io.reactivex.schedulers.Schedulers
import javax.inject.Inject

class DeduplicateMessages @Inject constructor(
    private val messageRepo: MessageRepository
) : Interactor<Unit>() {
    override fun buildObservable(params: Unit): Flowable<MessageRepository.DeduplicationResult> =
    messageRepo.deduplicateMessages().subscribeOn(Schedulers.io())
}
