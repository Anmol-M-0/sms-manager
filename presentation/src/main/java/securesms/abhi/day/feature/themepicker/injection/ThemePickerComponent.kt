package securesms.abhi.day.feature.themepicker.injection

import dagger.Subcomponent
import securesms.abhi.day.feature.themepicker.ThemePickerController
import securesms.abhi.day.injection.scope.ControllerScope

@ControllerScope
@Subcomponent(modules = [ThemePickerModule::class])
interface ThemePickerComponent {

    fun inject(controller: ThemePickerController)

    @Subcomponent.Builder
    interface Builder {
        fun themePickerModule(module: ThemePickerModule): Builder
        fun build(): ThemePickerComponent
    }

}