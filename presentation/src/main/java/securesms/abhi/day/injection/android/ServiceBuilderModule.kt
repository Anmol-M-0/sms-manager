package securesms.abhi.day.injection.android

import dagger.Module
import dagger.android.ContributesAndroidInjector
import securesms.abhi.day.feature.backup.RestoreBackupService
import securesms.abhi.day.injection.scope.ActivityScope
import securesms.abhi.day.service.HeadlessSmsSendService
import securesms.abhi.day.service.AutoDeleteService

@Module
abstract class ServiceBuilderModule {

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindAutoDeleteService(): AutoDeleteService

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindHeadlessSmsSendService(): HeadlessSmsSendService

    @ActivityScope
    @ContributesAndroidInjector
    abstract fun bindRestoreBackupService(): RestoreBackupService

}
