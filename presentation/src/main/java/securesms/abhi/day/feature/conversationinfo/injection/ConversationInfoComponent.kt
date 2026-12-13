package securesms.abhi.day.feature.conversationinfo.injection

import dagger.Subcomponent
import securesms.abhi.day.feature.conversationinfo.ConversationInfoController
import securesms.abhi.day.injection.scope.ControllerScope

@ControllerScope
@Subcomponent(modules = [ConversationInfoModule::class])
interface ConversationInfoComponent {

    fun inject(controller: ConversationInfoController)

    @Subcomponent.Builder
    interface Builder {
        fun conversationInfoModule(module: ConversationInfoModule): Builder
        fun build(): ConversationInfoComponent
    }

}