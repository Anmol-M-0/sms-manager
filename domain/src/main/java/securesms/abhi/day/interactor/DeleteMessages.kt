package securesms.abhi.day.interactor

import securesms.abhi.day.manager.NotificationManager
import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import javax.inject.Inject

class DeleteMessages @Inject constructor(
    private val conversationRepo: ConversationRepository,
    private val messageRepo: MessageRepository,
    private val notificationManager: NotificationManager,
    private val updateBadge: UpdateBadge
) : Interactor<DeleteMessages.Params>() {

    data class Params(val messageIds: List<Long>, val threadId: Long)

    override fun buildObservable(params: Params): Flowable<*> {
        return Flowable.just(params.messageIds)
            .doOnNext { messageIds ->
                messageRepo.deleteMessages(messageIds)

                conversationRepo.updateConversations(listOf(params.threadId))

                notificationManager.update(params.threadId)
            }
            .flatMap { updateBadge.buildObservable(Unit) } // Update the badge
    }

}