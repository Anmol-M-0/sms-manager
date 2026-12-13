package securesms.abhi.day.interactor

import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.MessageRepository
import securesms.abhi.day.util.Preferences
import io.reactivex.Flowable
import timber.log.Timber
import javax.inject.Inject

class DeleteOldMessages @Inject constructor(
    private val conversationRepo: ConversationRepository,
    private val messageRepo: MessageRepository,
    private val prefs: Preferences
) : Interactor<Unit>() {

    override fun buildObservable(params: Unit): Flowable<*> = Flowable.fromCallable {
        val maxAge = prefs.autoDelete.get().takeIf { it > 0 } ?: return@fromCallable
        val counts = messageRepo.getOldMessageCounts(maxAge)

        Timber.d("Deleting ${counts.values.sum()} old messages from ${counts.keys.size} conversations")
        messageRepo.deleteOldMessages(maxAge)
        conversationRepo.updateConversations(counts.keys)
    }

}
