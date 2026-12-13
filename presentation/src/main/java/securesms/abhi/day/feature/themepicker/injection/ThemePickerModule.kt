package securesms.abhi.day.feature.themepicker.injection

import dagger.Module
import dagger.Provides
import securesms.abhi.day.feature.themepicker.ThemePickerController
import securesms.abhi.day.injection.scope.ControllerScope
import javax.inject.Named

@Module
class ThemePickerModule(private val controller: ThemePickerController) {

    @Provides
    @ControllerScope
    @Named("recipientId")
    fun provideThreadId(): Long = controller.recipientId

}