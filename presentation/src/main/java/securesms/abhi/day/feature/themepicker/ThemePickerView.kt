package securesms.abhi.day.feature.themepicker

import securesms.abhi.day.common.base.SsViewContract
import io.reactivex.Observable

interface ThemePickerView : SsViewContract<ThemePickerState> {

    fun themeSelected(): Observable<Int>
    fun hsvThemeSelected(): Observable<Int>
    fun clearHsvThemeClicks(): Observable<*>
    fun applyHsvThemeClicks(): Observable<*>

    fun setCurrentTheme(color: Int)

}