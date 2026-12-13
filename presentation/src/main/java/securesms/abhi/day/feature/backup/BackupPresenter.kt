package securesms.abhi.day.feature.backup

import android.content.Context
import com.uber.autodispose.android.lifecycle.scope
import com.uber.autodispose.autoDisposable
import securesms.abhi.day.R
import securesms.abhi.day.common.Navigator
import securesms.abhi.day.common.base.SsPresenter
import securesms.abhi.day.common.util.DateFormatter
import securesms.abhi.day.common.util.extensions.makeToast
import securesms.abhi.day.interactor.PerformBackup
import securesms.abhi.day.repository.BackupRepository
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.rxkotlin.plusAssign
import io.reactivex.schedulers.Schedulers
import java.util.concurrent.TimeUnit
import javax.inject.Inject

class BackupPresenter @Inject constructor(
    private val backupRepo: BackupRepository,
    private val context: Context,
    private val dateFormatter: DateFormatter,
    private val navigator: Navigator,
    private val performBackup: PerformBackup
) : SsPresenter<BackupView, BackupState>(BackupState()) {

    init {
        disposables += backupRepo.getBackupProgress()
            .sample(16, TimeUnit.MILLISECONDS)
            .distinctUntilChanged()
            .subscribe { progress -> newState { copy(backupProgress = progress) } }

        disposables += backupRepo.getRestoreProgress()
            .sample(16, TimeUnit.MILLISECONDS)
            .distinctUntilChanged()
            .subscribe { progress -> newState { copy(restoreProgress = progress) } }
    }

    override fun bindIntents(view: BackupView) {
        super.bindIntents(view)

        view.setBackupLocationClicks()
            .observeOn(AndroidSchedulers.mainThread())
            .autoDisposable(view.scope())
            .subscribe { view.selectFolder(backupRepo.getBackupPathUriForPicker()) }

        view.restoreClicks()
            .withLatestFrom(
                backupRepo.getBackupProgress(),
                backupRepo.getRestoreProgress(),
            )
            { _, backupProgress, restoreProgress ->
                when {
                    backupProgress.running -> context.makeToast(R.string.backup_restore_error_backup)
                    restoreProgress.running -> context.makeToast(R.string.backup_restore_error_restore)
                    else -> view.selectFile(backupRepo.getBackupPathUriForPicker())
                }
            }
            .autoDisposable(view.scope())
            .subscribe()

        view.backupClicks()
            .autoDisposable(view.scope())
            .subscribe {
                when {
                    backupRepo.getBackupDocumentTree() == null -> newState {
                        copy(showLocationRationale = true)
                    }
                }
                performBackup.execute(Unit)
            }

        view.locationRationaleConfirmClicks()
            .doOnNext { newState { copy(showLocationRationale = false) } }
            .autoDisposable(view.scope())
            .subscribe { view.selectFolder(backupRepo.getBackupPathUriForPicker()) }

        view.locationRationaleCancelClicks()
            .doOnNext { newState { copy(showLocationRationale = false) } }
            .autoDisposable(view.scope())
            .subscribe()

        view.selectedBackupErrorClicks()
            .autoDisposable(view.scope())
            .subscribe { newState { copy(showSelectedBackupError = false) } }

        view.confirmRestoreBackupConfirmClicks()
            .doOnNext { newState { copy(selectedBackupDetails = null) } }
            .withLatestFrom(view.documentSelected()) { _, backup -> backup }
            .autoDisposable(view.scope())
            .subscribe { backup -> RestoreBackupService.start(context, backup) }

        view.confirmRestoreBackupCancelClicks()
            .doOnNext { newState { copy(selectedBackupDetails = null) } }
            .autoDisposable(view.scope())
            .subscribe()

        view.stopRestoreClicks()
            .autoDisposable(view.scope())
            .subscribe { newState { copy(showStopRestoreDialog = true) } }

        view.stopRestoreConfirmed()
            .doOnNext { newState { copy(showStopRestoreDialog = false) } }
            .autoDisposable(view.scope())
            .subscribe { backupRepo.stopRestore() }

        view.stopRestoreCancel()
            .autoDisposable(view.scope())
            .subscribe { newState { copy(showStopRestoreDialog = false) } }

        view.documentTreeSelected()
            .autoDisposable(view.scope())
            .subscribe { uri -> backupRepo.persistBackupDirectory(uri) }

        view.documentSelected()
            .observeOn(Schedulers.io())
            .autoDisposable(view.scope())
            .subscribe { uri ->
                try {
                    val backupFile = backupRepo.parseBackup(uri)
                    val date = dateFormatter.getDetailedTimestamp(backupFile.date)
                    val details =
                        context.getString(R.string.backup_details, date, backupFile.messages)
                    newState { copy(selectedBackupDetails = details) }
                } catch (e: Exception) {
                    newState { copy(showSelectedBackupError = true) }
                }
            }
    }

}