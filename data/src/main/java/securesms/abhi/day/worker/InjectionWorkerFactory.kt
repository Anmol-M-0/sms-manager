package securesms.abhi.day.worker

import android.content.Context
import androidx.work.ListenableWorker
import androidx.work.Worker
import androidx.work.WorkerFactory
import androidx.work.WorkerParameters
import securesms.abhi.day.blocking.BlockingClient
import securesms.abhi.day.interactor.UpdateBadge
import securesms.abhi.day.manager.ActiveConversationManager
import securesms.abhi.day.manager.NotificationManager
import securesms.abhi.day.manager.ShortcutManager
import securesms.abhi.day.repository.ContactRepository
import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.MessageContentFilterRepository
import securesms.abhi.day.repository.MessageRepository
import securesms.abhi.day.repository.ScheduledMessageRepository
import securesms.abhi.day.repository.SyncRepository
import securesms.abhi.day.util.Preferences
import javax.inject.Inject

class InjectionWorkerFactory @Inject constructor(
    private val conversationRepo: ConversationRepository,
    private val blockingClient: BlockingClient,
    private val prefs: Preferences,
    private val messageRepo: MessageRepository,
    private val updateBadge: UpdateBadge,
    private val shortcutManager: ShortcutManager,
    private val scheduledMessageRepository: ScheduledMessageRepository,
    private val notificationManager: NotificationManager,
    private val activeConversationManager: ActiveConversationManager,
    private val syncRepo: SyncRepository,
    private val filterRepo: MessageContentFilterRepository,
    private val contactRepo: ContactRepository,

) : WorkerFactory() {
    override fun createWorker(
        appContext: Context,
        workerClassName: String,
        workerParameters: WorkerParameters
    ): ListenableWorker? {
        val instance = Class
            .forName(workerClassName)
            .asSubclass(Worker::class.java)
            .getDeclaredConstructor(Context::class.java, WorkerParameters::class.java)
            .newInstance(appContext, workerParameters)

        when (instance) {
            is HousekeepingWorker ->
                instance.scheduledMessageRepository = scheduledMessageRepository
            is ReceiveSmsWorker -> {
                instance.conversationRepo  = conversationRepo
                instance.blockingClient = blockingClient
                instance.prefs = prefs
                instance.messageRepo = messageRepo
                instance.shortcutManager = shortcutManager
                instance.notificationManager = notificationManager
                instance.updateBadge =  updateBadge
                instance.filterRepo = filterRepo
                instance.contactsRepo = contactRepo
            }
            is ReceiveMmsWorker -> {
                instance.syncRepo = syncRepo
                instance.activeConversationManager = activeConversationManager
                instance.conversationRepo = conversationRepo
                instance.blockingClient = blockingClient
                instance.prefs = prefs
                instance.messageRepo = messageRepo
                instance.shortcutManager = shortcutManager
                instance.notificationManager = notificationManager
                instance.updateBadge = updateBadge
                instance.filterRepo = filterRepo
                instance.contactsRepo = contactRepo
            }
        }

        return instance
    }
}