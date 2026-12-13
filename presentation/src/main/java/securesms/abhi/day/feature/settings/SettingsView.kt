package securesms.abhi.day.feature.settings

import securesms.abhi.day.common.base.SsViewContract
import securesms.abhi.day.common.widget.PreferenceView
import io.reactivex.Observable

interface SettingsView : SsViewContract<SettingsState> {
    fun preferenceClicks(): Observable<PreferenceView>
    fun aboutLongClicks(): Observable<*>
    fun nightModeSelected(): Observable<Int>
    fun nightStartSelected(): Observable<Pair<Int, Int>>
    fun nightEndSelected(): Observable<Pair<Int, Int>>
    fun textSizeSelected(): Observable<Int>
    fun sendDelaySelected(): Observable<Int>
    fun signatureChanged(): Observable<String>
    fun mmsSizeSelected(): Observable<Int>
    fun messageLinkHandlingSelected(): Observable<Int>

    fun showNightModeDialog()
    fun showStartTimePicker(hour: Int, minute: Int)
    fun showEndTimePicker(hour: Int, minute: Int)
    fun showTextSizePicker()
    fun showDelayDurationDialog()
    fun showSignatureDialog(signature: String)
    fun showMmsSizePicker()
    fun showMessageLinkHandlingDialogPicker()
    fun showSwipeActions()
    fun showThemePicker()
    fun showAbout()
}
