package securesms.abhi.day.injection

import dagger.Component
import dagger.android.support.AndroidSupportInjectionModule
import securesms.abhi.day.common.SsApplication
import securesms.abhi.day.common.SsDialog
import securesms.abhi.day.common.util.SsChooserTargetService
import securesms.abhi.day.common.widget.AvatarView
import securesms.abhi.day.common.widget.PagerTitleView
import securesms.abhi.day.common.widget.PreferenceView
import securesms.abhi.day.common.widget.SsEditText
import securesms.abhi.day.common.widget.SsSwitch
import securesms.abhi.day.common.widget.SsTextView
import securesms.abhi.day.common.widget.RadioPreferenceView
import securesms.abhi.day.feature.backup.BackupController
import securesms.abhi.day.feature.blocking.BlockingController
import securesms.abhi.day.feature.blocking.filters.MessageContentFiltersController
import securesms.abhi.day.feature.blocking.manager.BlockingManagerController
import securesms.abhi.day.feature.blocking.messages.BlockedMessagesController
import securesms.abhi.day.feature.blocking.numbers.BlockedNumbersController
import securesms.abhi.day.feature.compose.editing.DetailedChipView
import securesms.abhi.day.feature.conversationinfo.injection.ConversationInfoComponent
import securesms.abhi.day.feature.messageutils.MessageUtilsController
import securesms.abhi.day.feature.settings.SettingsController
import securesms.abhi.day.feature.settings.about.AboutController
import securesms.abhi.day.feature.settings.swipe.SwipeActionsController
import securesms.abhi.day.feature.themepicker.injection.ThemePickerComponent
import securesms.abhi.day.feature.widget.WidgetAdapter
import securesms.abhi.day.injection.android.ActivityBuilderModule
import securesms.abhi.day.injection.android.BroadcastReceiverBuilderModule
import securesms.abhi.day.injection.android.ServiceBuilderModule
import javax.inject.Singleton

@Singleton
@Component(modules = [
    AndroidSupportInjectionModule::class,
    AppModule::class,
    ActivityBuilderModule::class,
    BroadcastReceiverBuilderModule::class,
    ServiceBuilderModule::class])
interface AppComponent {

    fun conversationInfoBuilder(): ConversationInfoComponent.Builder
    fun themePickerBuilder(): ThemePickerComponent.Builder

    fun inject(application: SsApplication)

    fun inject(controller: AboutController)
    fun inject(controller: BackupController)
    fun inject(controller: BlockedMessagesController)
    fun inject(controller: BlockedNumbersController)
    fun inject(controller: MessageContentFiltersController)
    fun inject(controller: BlockingController)
    fun inject(controller: BlockingManagerController)
    fun inject(controller: MessageUtilsController)
    fun inject(controller: SettingsController)
    fun inject(controller: SwipeActionsController)

    fun inject(dialog: SsDialog)

    fun inject(service: WidgetAdapter)

    /**
     * This can't use AndroidInjection, or else it will crash on pre-marshmallow devices
     */
    fun inject(service: SsChooserTargetService)

    fun inject(view: AvatarView)
    fun inject(view: DetailedChipView)
    fun inject(view: PagerTitleView)
    fun inject(view: PreferenceView)
    fun inject(view: RadioPreferenceView)
    fun inject(view: SsEditText)
    fun inject(view: SsSwitch)
    fun inject(view: SsTextView)

}
