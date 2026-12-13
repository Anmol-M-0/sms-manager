package securesms.abhi.day.feature.settings.swipe

import securesms.abhi.day.common.base.SsViewContract
import io.reactivex.Observable

interface SwipeActionsView : SsViewContract<SwipeActionsState> {

    enum class Action { LEFT, RIGHT }

    fun actionClicks(): Observable<Action>
    fun actionSelected(): Observable<Int>

    fun showSwipeActions(selected: Int)

}