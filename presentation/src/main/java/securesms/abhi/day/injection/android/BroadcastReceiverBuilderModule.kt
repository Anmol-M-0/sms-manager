package securesms.abhi.day.injection.android

import dagger.Module
import dagger.android.ContributesAndroidInjector
import securesms.abhi.day.feature.widget.WidgetProvider
import securesms.abhi.day.injection.scope.ActivityScope
import securesms.abhi.day.receiver.BlockThreadReceiver
import securesms.abhi.day.receiver.BootReceiver
import securesms.abhi.day.receiver.DefaultSmsChangedReceiver
import securesms.abhi.day.receiver.DeleteMessagesReceiver
import securesms.abhi.day.receiver.MmsReceivedReceiver
import securesms.abhi.day.receiver.MmsWapPushReceiver
import securesms.abhi.day.receiver.NightModeReceiver
import securesms.abhi.day.receiver.RemoteMessagingReceiver
import securesms.abhi.day.receiver.SendScheduledMessageReceiver
import securesms.abhi.day.receiver.MessageDeliveredReceiver
import securesms.abhi.day.receiver.SmsProviderChangedReceiver
import securesms.abhi.day.receiver.SmsReceivedReceiver
import securesms.abhi.day.receiver.MessageMarkReceiver
import securesms.abhi.day.receiver.MessageSentReceiver
import securesms.abhi.day.receiver.ResendMessageReceiver
import securesms.abhi.day.receiver.SendDelayedMessageReceiver
import securesms.abhi.day.receiver.SpeakThreadsReceiver
import securesms.abhi.day.receiver.StartActivityFromWidgetReceiver

@Module
abstract class BroadcastReceiverBuilderModule {

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindBlockThreadReceiver(): BlockThreadReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindBootReceiver(): BootReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindDefaultSmsChangedReceiver(): DefaultSmsChangedReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindDeleteMessagesReceiver(): DeleteMessagesReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindSpeakThreadsReceiver(): SpeakThreadsReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindStartActivityFromWidgetReceiver(): StartActivityFromWidgetReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindMmsReceivedReceiver(): MmsReceivedReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindMmsWapPushReceiver(): MmsWapPushReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindNightModeReceiver(): NightModeReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindRemoteMessagingReceiver(): RemoteMessagingReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindResendMessageReceiver(): ResendMessageReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindSendScheduledMessageReceiver(): SendScheduledMessageReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindSendDelayedMessageReceiver(): SendDelayedMessageReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindMessageDeliveredReceiver(): MessageDeliveredReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindSmsProviderChangedReceiver(): SmsProviderChangedReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindSmsReceivedReceiver(): SmsReceivedReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindMessageSentReceiver(): MessageSentReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindMessageMarkReceiver(): MessageMarkReceiver

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindWidgetProvider(): WidgetProvider

}