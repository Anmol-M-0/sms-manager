package securesms.abhi.day.feature.backup

import android.net.Uri
import securesms.abhi.day.common.base.SsViewContract
import io.reactivex.Observable

interface BackupView : SsViewContract<BackupState> {
    fun setBackupLocationClicks(): Observable<*>
    fun restoreClicks(): Observable<*>

    fun backupClicks(): Observable<*>

    fun locationRationaleConfirmClicks(): Observable<*>
    fun locationRationaleCancelClicks(): Observable<*>

    fun selectedBackupErrorClicks(): Observable<*>

    fun confirmRestoreBackupConfirmClicks(): Observable<*>
    fun confirmRestoreBackupCancelClicks(): Observable<*>

    fun stopRestoreClicks(): Observable<*>
    fun stopRestoreConfirmed(): Observable<*>
    fun stopRestoreCancel(): Observable<*>

    fun documentTreeSelected(): Observable<Uri>
    fun documentSelected(): Observable<Uri>

    fun selectFolder(initialUri: Uri)
    fun selectFile(initialUri: Uri)
}
