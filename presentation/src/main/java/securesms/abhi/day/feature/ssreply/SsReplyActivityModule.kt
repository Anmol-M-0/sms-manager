package securesms.abhi.day.feature.ssreply

import androidx.lifecycle.ViewModel
import dagger.Module
import dagger.Provides
import dagger.multibindings.IntoMap
import securesms.abhi.day.injection.ViewModelKey
import javax.inject.Named

@Module
class SsReplyActivityModule {

    @Provides
    @Named("threadId")
    fun provideThreadId(activity: SsReplyActivity): Long = activity.intent.extras?.getLong("threadId") ?: 0L

    @Provides
    @IntoMap
    @ViewModelKey(SsReplyViewModel::class)
    fun provideQkReplyViewModel(viewModel: SsReplyViewModel): ViewModel = viewModel

}