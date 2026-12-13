package securesms.abhi.day.interactor

import securesms.abhi.day.repository.ConversationRepository
import io.reactivex.Flowable
import javax.inject.Inject

class MarkUnarchived @Inject constructor(private val conversationRepo: ConversationRepository)
    : Interactor<List<Long>>() {
    override fun buildObservable(params: List<Long>): Flowable<*> {
        return Flowable.just(params)
            .doOnNext { threadIds -> conversationRepo.markUnarchived(threadIds) }
    }

}