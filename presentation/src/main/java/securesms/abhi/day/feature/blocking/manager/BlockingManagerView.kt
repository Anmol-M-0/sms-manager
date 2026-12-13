package securesms.abhi.day.feature.blocking.manager

import securesms.abhi.day.common.base.SsViewContract
import io.reactivex.Observable
import io.reactivex.Single

interface BlockingManagerView : SsViewContract<BlockingManagerState> {

    fun activityResumed(): Observable<*>
    fun securesmsClicked(): Observable<*>
    fun callBlockerClicked(): Observable<*>
    fun callControlClicked(): Observable<*>
    fun siaClicked(): Observable<*>

    fun showCopyDialog(manager: String): Single<Boolean>

}
