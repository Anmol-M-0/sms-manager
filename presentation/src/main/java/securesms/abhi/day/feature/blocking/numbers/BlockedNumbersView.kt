package securesms.abhi.day.feature.blocking.numbers

import securesms.abhi.day.common.base.SsViewContract
import io.reactivex.Observable

interface BlockedNumbersView : SsViewContract<BlockedNumbersState> {

    fun unblockAddress(): Observable<Long>
    fun addAddress(): Observable<*>
    fun saveAddress(): Observable<String>

    fun showAddDialog()

}
