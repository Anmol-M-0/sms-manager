package securesms.abhi.day.feature.scheduled

import securesms.abhi.day.common.base.SsView
import io.reactivex.Observable

interface ScheduledView : SsView<ScheduledState> {

    val composeIntent: Observable<*>
    val messagesSelectedIntent: Observable<List<Long>>
    val optionsItemIntent: Observable<Int>
    val deleteScheduledMessages: Observable<List<Long>>
    val sendScheduledMessages: Observable<List<Long>>
    val editScheduledMessage: Observable<Long>
    val backPressedIntent: Observable<Unit>

    fun clearSelection()
    fun toggleSelectAll()
    fun showDeleteDialog(messages: List<Long>)
    fun showSendNowDialog(messages: List<Long>)
    fun showEditMessageDialog(message: Long)
    fun finishActivity()

}
