package securesms.abhi.day.injection.android

import dagger.Module
import dagger.android.ContributesAndroidInjector
import securesms.abhi.day.feature.backup.BackupActivity
import securesms.abhi.day.feature.blocking.BlockingActivity
import securesms.abhi.day.feature.compose.ComposeActivity
import securesms.abhi.day.feature.compose.ComposeActivityModule
import securesms.abhi.day.feature.contacts.ContactsActivity
import securesms.abhi.day.feature.contacts.ContactsActivityModule
import securesms.abhi.day.feature.conversationinfo.ConversationInfoActivity
import securesms.abhi.day.feature.gallery.GalleryActivity
import securesms.abhi.day.feature.gallery.GalleryActivityModule
import securesms.abhi.day.feature.main.MainActivity
import securesms.abhi.day.feature.main.MainActivityModule
import securesms.abhi.day.feature.messageutils.MessageUtilsActivity
import securesms.abhi.day.feature.notificationprefs.NotificationPrefsActivity
import securesms.abhi.day.feature.notificationprefs.NotificationPrefsActivityModule
import securesms.abhi.day.feature.ssreply.SsReplyActivity
import securesms.abhi.day.feature.ssreply.SsReplyActivityModule
import securesms.abhi.day.feature.scheduled.ScheduledActivity
import securesms.abhi.day.feature.scheduled.ScheduledActivityModule
import securesms.abhi.day.feature.settings.SettingsActivity
import securesms.abhi.day.feature.settings.about.AboutActivity
import securesms.abhi.day.injection.scope.ActivityScope

@Module
abstract class ActivityBuilderModule {

    @ActivityScope
    @ContributesAndroidInjector(modules = [MainActivityModule::class])
    abstract fun bindMainActivity(): MainActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [])
    abstract fun bindBackupActivity(): BackupActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [ComposeActivityModule::class])
    abstract fun bindComposeActivity(): ComposeActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [ContactsActivityModule::class])
    abstract fun bindContactsActivity(): ContactsActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [])
    abstract fun bindConversationInfoActivity(): ConversationInfoActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [GalleryActivityModule::class])
    abstract fun bindGalleryActivity(): GalleryActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [NotificationPrefsActivityModule::class])
    abstract fun bindNotificationPrefsActivity(): NotificationPrefsActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [SsReplyActivityModule::class])
    abstract fun bindQkReplyActivity(): SsReplyActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [ScheduledActivityModule::class])
    abstract fun bindScheduledActivity(): ScheduledActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [])
    abstract fun bindMessageUtilsActivity(): MessageUtilsActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [])
    abstract fun bindSettingsActivity(): SettingsActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [])
    abstract fun bindAboutActivity(): AboutActivity

    @ActivityScope
    @ContributesAndroidInjector(modules = [])
    abstract fun bindBlockingActivity(): BlockingActivity

}
