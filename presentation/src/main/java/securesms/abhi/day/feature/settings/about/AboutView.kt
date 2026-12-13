package securesms.abhi.day.feature.settings.about

import securesms.abhi.day.common.base.SsViewContract
import securesms.abhi.day.common.widget.PreferenceView
import io.reactivex.Observable

interface AboutView : SsViewContract<Unit> {

    fun preferenceClicks(): Observable<PreferenceView>

}