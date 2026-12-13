package securesms.abhi.day.feature.blocking.filters

import securesms.abhi.day.common.base.SsViewContract
import securesms.abhi.day.model.MessageContentFilterData
import io.reactivex.Observable

interface MessageContentFiltersView : SsViewContract<MessageContentFiltersState> {

    fun removeFilter(): Observable<Long>
    fun addFilter(): Observable<*>
    fun saveFilter(): Observable<MessageContentFilterData>

    fun showAddDialog()

}
