package securesms.abhi.day.injection

import android.app.Application
import android.content.ContentResolver
import android.content.Context
import android.content.SharedPreferences
import android.preference.PreferenceManager
import androidx.lifecycle.ViewModelProvider
import androidx.work.WorkerFactory
import com.f2prateek.rx.preferences2.RxSharedPreferences
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory
import dagger.Module
import dagger.Provides
import securesms.abhi.day.blocking.BlockingClient
import securesms.abhi.day.blocking.BlockingManager
import securesms.abhi.day.common.ViewModelFactory
import securesms.abhi.day.common.util.NotificationManagerImpl
import securesms.abhi.day.common.util.ShortcutManagerImpl
import securesms.abhi.day.feature.conversationinfo.injection.ConversationInfoComponent
import securesms.abhi.day.feature.themepicker.injection.ThemePickerComponent
import securesms.abhi.day.listener.ContactAddedListener
import securesms.abhi.day.listener.ContactAddedListenerImpl
import securesms.abhi.day.manager.ActiveConversationManager
import securesms.abhi.day.manager.ActiveConversationManagerImpl
import securesms.abhi.day.manager.AlarmManager
import securesms.abhi.day.manager.AlarmManagerImpl
import securesms.abhi.day.manager.ChangelogManager
import securesms.abhi.day.manager.ChangelogManagerImpl
import securesms.abhi.day.manager.KeyManager
import securesms.abhi.day.manager.KeyManagerImpl
import securesms.abhi.day.manager.NotificationManager
import securesms.abhi.day.manager.PermissionManager
import securesms.abhi.day.manager.PermissionManagerImpl
import securesms.abhi.day.manager.RatingManager
import securesms.abhi.day.manager.ReferralManager
import securesms.abhi.day.manager.ReferralManagerImpl
import securesms.abhi.day.manager.ShortcutManager
import securesms.abhi.day.manager.WidgetManager
import securesms.abhi.day.manager.WidgetManagerImpl
import securesms.abhi.day.mapper.CursorToContact
import securesms.abhi.day.mapper.CursorToContactGroup
import securesms.abhi.day.mapper.CursorToContactGroupImpl
import securesms.abhi.day.mapper.CursorToContactGroupMember
import securesms.abhi.day.mapper.CursorToContactGroupMemberImpl
import securesms.abhi.day.mapper.CursorToContactImpl
import securesms.abhi.day.mapper.CursorToConversation
import securesms.abhi.day.mapper.CursorToConversationImpl
import securesms.abhi.day.mapper.CursorToMessage
import securesms.abhi.day.mapper.CursorToMessageImpl
import securesms.abhi.day.mapper.CursorToPart
import securesms.abhi.day.mapper.CursorToPartImpl
import securesms.abhi.day.mapper.CursorToRecipient
import securesms.abhi.day.mapper.CursorToRecipientImpl
import securesms.abhi.day.mapper.RatingManagerImpl
import securesms.abhi.day.repository.BackupRepository
import securesms.abhi.day.repository.BackupRepositoryImpl
import securesms.abhi.day.repository.BlockingRepository
import securesms.abhi.day.repository.BlockingRepositoryImpl
import securesms.abhi.day.repository.ContactRepository
import securesms.abhi.day.repository.ContactRepositoryImpl
import securesms.abhi.day.repository.ConversationRepository
import securesms.abhi.day.repository.ConversationRepositoryImpl
import securesms.abhi.day.repository.EmojiReactionRepository
import securesms.abhi.day.repository.EmojiReactionRepositoryImpl
import securesms.abhi.day.repository.MessageContentFilterRepository
import securesms.abhi.day.repository.MessageContentFilterRepositoryImpl
import securesms.abhi.day.repository.MessageRepository
import securesms.abhi.day.repository.MessageRepositoryImpl
import securesms.abhi.day.repository.ScheduledMessageRepository
import securesms.abhi.day.repository.ScheduledMessageRepositoryImpl
import securesms.abhi.day.repository.SyncRepository
import securesms.abhi.day.repository.SyncRepositoryImpl
import securesms.abhi.day.worker.InjectionWorkerFactory
import javax.inject.Singleton

@Module(subcomponents = [
    ConversationInfoComponent::class,
    ThemePickerComponent::class])
class AppModule(private var application: Application) {

    @Provides
    @Singleton
    fun provideContext(): Context = application

    @Provides
    fun provideContentResolver(context: Context): ContentResolver = context.contentResolver

    @Provides
    @Singleton
    fun provideSharedPreferences(context: Context): SharedPreferences {
        return PreferenceManager.getDefaultSharedPreferences(context)
    }

    @Provides
    @Singleton
    fun provideRxPreferences(preferences: SharedPreferences): RxSharedPreferences {
        return RxSharedPreferences.create(preferences)
    }

    @Provides
    @Singleton
    fun provideMoshi(): Moshi {
        return Moshi.Builder()
                .add(KotlinJsonAdapterFactory())
                .build()
    }

    @Provides
    fun provideViewModelFactory(factory: ViewModelFactory): ViewModelProvider.Factory = factory

    // Listener

    @Provides
    fun provideContactAddedListener(listener: ContactAddedListenerImpl): ContactAddedListener = listener

    // Manager

    @Provides
    fun provideActiveConversationManager(manager: ActiveConversationManagerImpl): ActiveConversationManager =
        manager

    @Provides
    fun provideAlarmManager(manager: AlarmManagerImpl): AlarmManager = manager

    @Provides
    fun blockingClient(manager: BlockingManager): BlockingClient = manager

    @Provides
    fun changelogManager(manager: ChangelogManagerImpl): ChangelogManager = manager

    @Provides
    fun provideKeyManager(manager: KeyManagerImpl): KeyManager = manager

    @Provides
    fun provideNotificationsManager(manager: NotificationManagerImpl): NotificationManager = manager

    @Provides
    fun providePermissionsManager(manager: PermissionManagerImpl): PermissionManager = manager

    @Provides
    fun provideRatingManager(manager: RatingManagerImpl): RatingManager = manager

    @Provides
    fun provideShortcutManager(manager: ShortcutManagerImpl): ShortcutManager = manager

    @Provides
    fun provideReferralManager(manager: ReferralManagerImpl): ReferralManager = manager

    @Provides
    fun provideWidgetManager(manager: WidgetManagerImpl): WidgetManager = manager

    // Mapper

    @Provides
    fun provideCursorToContact(mapper: CursorToContactImpl): CursorToContact = mapper

    @Provides
    fun provideCursorToContactGroup(mapper: CursorToContactGroupImpl): CursorToContactGroup = mapper

    @Provides
    fun provideCursorToContactGroupMember(mapper: CursorToContactGroupMemberImpl): CursorToContactGroupMember = mapper

    @Provides
    fun provideCursorToConversation(mapper: CursorToConversationImpl): CursorToConversation = mapper

    @Provides
    fun provideCursorToMessage(mapper: CursorToMessageImpl): CursorToMessage = mapper

    @Provides
    fun provideCursorToPart(mapper: CursorToPartImpl): CursorToPart = mapper

    @Provides
    fun provideCursorToRecipient(mapper: CursorToRecipientImpl): CursorToRecipient = mapper

    // Repository

    @Provides
    fun provideBackupRepository(repository: BackupRepositoryImpl): BackupRepository = repository

    @Provides
    fun provideBlockingRepository(repository: BlockingRepositoryImpl): BlockingRepository = repository

    @Provides
    fun provideMessageContentFilterRepository(repository: MessageContentFilterRepositoryImpl): MessageContentFilterRepository = repository

    @Provides
    fun provideContactRepository(repository: ContactRepositoryImpl): ContactRepository = repository

    @Provides
    fun provideConversationRepository(repository: ConversationRepositoryImpl): ConversationRepository = repository

    @Provides
    fun provideMessageRepository(repository: MessageRepositoryImpl): MessageRepository = repository

    @Provides
    fun provideScheduledMessagesRepository(repository: ScheduledMessageRepositoryImpl): ScheduledMessageRepository = repository

    @Provides
    fun provideSyncRepository(repository: SyncRepositoryImpl): SyncRepository = repository

    @Provides
    fun provideEmojiReactionRepository(repository: EmojiReactionRepositoryImpl): EmojiReactionRepository = repository

    // worker factory
    @Provides
    fun provideWorkerFactory(workerFactory: InjectionWorkerFactory): WorkerFactory = workerFactory
}