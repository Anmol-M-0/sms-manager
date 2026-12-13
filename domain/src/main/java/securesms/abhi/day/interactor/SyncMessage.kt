package securesms.abhi.day.interactor

import android.net.Uri
import securesms.abhi.day.extensions.mapNotNull
import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.SyncRepository
import io.reactivex.Flowable
import javax.inject.Inject

class SyncMessage @Inject constructor(
    private val conversationRepo: ConversationRepository,
    private val syncManager: SyncRepository,
    private val updateBadge: UpdateBadge
) : Interactor<SyncMessage.Params>() {

    data class Params(val uri: Uri, val messageId: Long = 0)

    override fun buildObservable(params: Params): Flowable<*> {
        return Flowable.just(params)
            .mapNotNull { syncManager.syncMessage(it.uri, it.messageId) }
            .doOnNext {
                message -> conversationRepo.updateConversations(listOf(message.threadId))
            }
            .flatMap { updateBadge.buildObservable(Unit) } // Update the badge
    }

}