package securesms.abhi.day.interactor

import securesms.abhi.day.manager.SpeakManager
import securesms.abhi.day.extensions.mapNotNull
import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.MessageRepository
import io.reactivex.Flowable
import io.reactivex.Single
import javax.inject.Inject

class SpeakThreads @Inject constructor(
    private val conversationRepo: ConversationRepository,
    private val messageRepo: MessageRepository,
    private val speakManager: SpeakManager
) : Interactor<List<Long>>() {

    companion object {
        private var noMessagesStr = "No messages"       // default value

        fun setNoMessagesString(newNoMessagesString: String) {
            noMessagesStr = newNoMessagesString
        }
    }

    override fun buildObservable(threadIds: List<Long>): Flowable<*> {
        if (threadIds.isEmpty())
              return Single.just(0)
                  .doOnSubscribe { speakManager.startSpeakSession(noMessagesStr) }
                  .map { speakManager.speak(noMessagesStr) }
                  .doOnTerminate { speakManager.endSpeakSession() }
                  .toFlowable()

        return Flowable.fromIterable(threadIds)
            .doOnSubscribe { speakManager.startSpeakSession("threads:" + threadIds.sorted().joinToString()) }
            .mapNotNull { threadId -> conversationRepo.getConversationAndLastSenderContactName(threadId) }
            .map { (conversation, sender) ->
                if (speakManager.speakConversationLastSms(Pair(conversation, sender)) &&
                    conversation != null)
                    messageRepo.markSeen(listOf(conversation.id))
            }
            .doOnTerminate { speakManager.endSpeakSession() }
    }

}