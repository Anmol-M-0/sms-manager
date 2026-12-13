package securesms.abhi.day.feature.ssreply

import securesms.abhi.day.common.base.SsView
import io.reactivex.Observable

interface SsReplyView : SsView<SsReplyState> {

    val menuItemIntent: Observable<Int>
    val textChangedIntent: Observable<CharSequence>
    val changeSimIntent: Observable<*>
    val sendIntent: Observable<Unit>

    fun setDraft(draft: String)
    fun finish()

}