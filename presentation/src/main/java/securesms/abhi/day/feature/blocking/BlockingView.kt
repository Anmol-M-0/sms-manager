package securesms.abhi.day.feature.blocking

import securesms.abhi.day.common.base.SsViewContract
import io.reactivex.Observable

interface BlockingView : SsViewContract<BlockingState> {

    val blockingManagerIntent: Observable<*>
    val blockedNumbersIntent: Observable<*>
    val messageContentFiltersIntent: Observable<*>
    val blockedMessagesIntent: Observable<*>
    val dropClickedIntent: Observable<*>

    fun openBlockingManager()
    fun openBlockedNumbers()
    fun openMessageContentFilters()
    fun openBlockedMessages()
}
