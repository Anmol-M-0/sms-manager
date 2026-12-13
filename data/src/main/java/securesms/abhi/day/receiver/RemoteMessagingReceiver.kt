package securesms.abhi.day.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import androidx.core.app.RemoteInput
import dagger.android.AndroidInjection
import securesms.abhi.day.compat.SubscriptionManagerCompat
import securesms.abhi.day.interactor.MarkRead
import securesms.abhi.day.interactor.SendNewMessage
import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.MessageRepository
import javax.inject.Inject

class RemoteMessagingReceiver : BroadcastReceiver() {
    @Inject lateinit var conversationRepo: ConversationRepository
    @Inject lateinit var markRead: MarkRead
    @Inject lateinit var messageRepo: MessageRepository
    @Inject lateinit var sendNewMessage: SendNewMessage
    @Inject lateinit var subscriptionManager: SubscriptionManagerCompat

    override fun onReceive(context: Context, intent: Intent) {
        AndroidInjection.inject(this, context)

        val remoteInput = RemoteInput.getResultsFromIntent(intent) ?: return
        val bundle = intent.extras ?: return

        val threadId = bundle.getLong("threadId")

        markRead.execute(listOf(threadId))

        val lastMessage = messageRepo.getMessages(threadId).lastOrNull()
        val conversation = conversationRepo.getConversation(threadId)

        val pendingRepository = goAsync()
        sendNewMessage.execute(
            SendNewMessage.Params(
                subscriptionManager.activeSubscriptionInfoList
                    .firstOrNull { it.subscriptionId == lastMessage?.subId }
                    ?.subscriptionId ?: -1,
                0,
                conversation?.recipients?.map { it.address } ?: return,
                remoteInput.getCharSequence("body").toString(),
                conversation.sendAsGroup
            )
        ) { pendingRepository.finish() }
    }
}
