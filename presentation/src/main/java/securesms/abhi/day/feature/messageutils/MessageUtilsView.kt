package securesms.abhi.day.feature.messageutils

import securesms.abhi.day.common.base.SsViewContract
import io.reactivex.Observable
import io.reactivex.Single

interface MessageUtilsView: SsViewContract<MessageUtilsState> {
    val autoDeduplicateClickIntent: Observable<*>
    val deduplicateClickIntent: Observable<Unit>
    val autoDeleteClickIntent: Observable<Unit>

    fun showDeduplicationConfirmationDialog(): Single<Boolean>
    fun handleDeduplicationResult(resIdString: Int)

    fun autoDeleteChanged(): Observable<Int>
    fun showAutoDeleteDialog(days: Int)
    suspend fun showAutoDeleteWarningDialog(messages: Int): Boolean
}
