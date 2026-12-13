package securesms.abhi.day.feature.conversationinfo.injection

import dagger.Module
import dagger.Provides
import securesms.abhi.day.feature.conversationinfo.ConversationInfoController
import securesms.abhi.day.injection.scope.ControllerScope
import javax.inject.Named

@Module
class ConversationInfoModule(private val controller: ConversationInfoController) {

    @Provides
    @ControllerScope
    @Named("threadId")
    fun provideThreadId(): Long = controller.threadId

}