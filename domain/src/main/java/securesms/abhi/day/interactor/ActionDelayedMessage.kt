package securesms.abhi.day.interactor

import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import timber.log.Timber
import javax.inject.Inject

class ActionDelayedMessage @Inject constructor(
    private val conversationRepo: ConversationRepository,
    private val messageRepo: MessageRepository
) : Interactor<ActionDelayedMessage.Params>() {

    enum class Action {
        Send,
        Cancel
    }

    data class Params(val messageId: Long, val action: Action)

    override fun buildObservable(params: Params): Flowable<*> =
        Flowable.just(params).doOnNext {
            val updateConversations = mutableListOf<Long>()

            // cancel the timer before doing anything else
            messageRepo.cancelDelayedSmsAlarm(params.messageId)

            messageRepo.getUnmanagedMessage(params.messageId)?.let { message ->
                when (params.action) {
                    Action.Cancel -> {
                        messageRepo.deleteMessages(listOf(message.id))
                        updateConversations.add(message.threadId)
                    }

                    Action.Send -> {
                        messageRepo.markAsSendingNow(message.id)
                        updateConversations.addAll(
                            messageRepo.sendMessage(message).map { it.threadId }
                        )
                    }
                }

                conversationRepo.updateConversations(updateConversations)
            } ?:let { Timber.e("couldn't find message id ${params.messageId}") }
        }

}
