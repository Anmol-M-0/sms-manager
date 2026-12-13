package securesms.abhi.day.feature.backup

import securesms.abhi.day.repository.BackupRepository

data class BackupState(
    val backupProgress: BackupRepository.Progress = BackupRepository.Progress.Idle(),
    val restoreProgress: BackupRepository.Progress = BackupRepository.Progress.Idle(),

    val showLocationRationale: Boolean = false,
    val showSelectedBackupError: Boolean = false,
    val selectedBackupDetails: String? = null,
    val showStopRestoreDialog: Boolean = false,
)
