package securesms.abhi.day.interactor

import securesms.abhi.day.manager.ShortcutManager
import securesms.abhi.day.extensions.mapNotNull
import securesms.abhi.day.model.Attachment
import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import io.reactivex.android.schedulers.AndroidSchedulers
import timber.log.Timber
import javax.inject.Inject

class SendNewMessage @Inject constructor(
    private val conversationRepo: ConversationRepository,
    private val messageRepo: MessageRepository,
    private val updateBadge: UpdateBadge,
    private val shortcutManager: ShortcutManager
) : Interactor<SendNewMessage.Params>() {

    data class Params(
        val subId: Int,
        val threadId: Long,
        val addresses: Collection<String>,
        val body: String,
        val sendAsGroup: Boolean,
        val attachments: Collection<Attachment> = listOf(),
        val delay: Int = 0
    )

    override fun buildObservable(params: Params): Flowable<*> = Flowable.just(Unit)
        .mapNotNull {
            // if addresses are provided, prefer them over the thread id because from a user
            // perspective it is more important that the intended recipients are messaged rather
            // than that messages go to a thread id
            when {
                params.addresses.isNotEmpty() ->
                    conversationRepo.getOrCreateConversation(params.addresses)

                (params.threadId > 0) ->
                    conversationRepo.getOrCreateConversation(params.threadId)

                else -> null
            }
            ?:let { Timber.e("unable to get or create a conversation record"); null }
        }
        .map { conversation ->
            // send the message
            messageRepo.sendNewMessages(params.subId, conversation.recipients.map { it.address },
                params.body, params.attachments, params.sendAsGroup, params.delay)
        }
        .map { messages -> messages.map { it.threadId } }
        .doOnNext { threadIds ->
            conversationRepo.updateConversations(threadIds)
            conversationRepo.markUnarchived(threadIds)

            AndroidSchedulers.mainThread().scheduleDirect {
                threadIds.forEach { shortcutManager.getOrCreateShortcut(it) }
            }

            // delete attachment local files, if any, because they're saved to mms db by now
            params.attachments.forEach { it.removeCacheFile() }
        }
        .observeOn(AndroidSchedulers.mainThread())
        .flatMap { updateBadge.buildObservable(Unit) } // Update the widget

}