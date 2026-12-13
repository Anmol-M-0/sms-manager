package securesms.abhi.day.feature.themepicker

import android.animation.ObjectAnimator
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.android.material.snackbar.Snackbar
import com.jakewharton.rxbinding2.view.clicks
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsController
import securesms.abhi.day.common.util.Colors
import securesms.abhi.day.common.util.extensions.dpToPx
import securesms.abhi.day.common.util.extensions.setBackgroundTint
import securesms.abhi.day.common.util.extensions.setVisible
import securesms.abhi.day.databinding.ThemePickerControllerBinding
import securesms.abhi.day.feature.themepicker.injection.ThemePickerModule
import securesms.abhi.day.injection.appComponent
import io.reactivex.Observable
import io.reactivex.subjects.PublishSubject
import io.reactivex.subjects.Subject
import javax.inject.Inject

class ThemePickerController(
    val recipientId: Long = 0L
) : SsController<ThemePickerControllerBinding, ThemePickerView, ThemePickerState, ThemePickerPresenter>(), ThemePickerView {

    override fun inflateBinding(inflater: LayoutInflater, container: ViewGroup): ThemePickerControllerBinding =
        ThemePickerControllerBinding.inflate(inflater, container, false)

    @Inject override lateinit var presenter: ThemePickerPresenter

    @Inject
    lateinit var colors: Colors

    @Inject
    lateinit var themeAdapter: ThemeAdapter
    @Inject
    lateinit var themePagerAdapter: ThemePagerAdapter

    init {
        appComponent
                .themePickerBuilder()
                .themePickerModule(ThemePickerModule(this))
                .build()
                .inject(this)
    }

    override fun onViewCreated() {
        binding.pager.offscreenPageLimit = 1
        binding.pager.adapter = themePagerAdapter
        binding.tabs.pager = binding.pager

        themeAdapter.data = colors.materialColors

        binding.materialColors.layoutManager = LinearLayoutManager(activity)
        binding.materialColors.adapter = themeAdapter
    }

    override fun onAttach(view: View) {
        super.onAttach(view)
        presenter.bindIntents(this)
        setTitle(R.string.title_theme)
        showBackButton(true)

        themedActivity?.supportActionBar?.let { toolbar ->
            ObjectAnimator.ofFloat(toolbar, "elevation", toolbar.elevation, 0f).start()
        }
    }

    override fun onDetach(view: View) {
        super.onDetach(view)

        themedActivity?.supportActionBar?.let { toolbar ->
            ObjectAnimator.ofFloat(toolbar, "elevation", toolbar.elevation, 8.dpToPx(toolbar.themedContext).toFloat()).start()
        }
    }

    override fun themeSelected(): Observable<Int> = themeAdapter.colorSelected

    override fun hsvThemeSelected(): Observable<Int> = binding.hsvPicker.picker.selectedColor

    override fun clearHsvThemeClicks(): Observable<*> = binding.hsvPicker.clear.clicks()

    override fun applyHsvThemeClicks(): Observable<*> = binding.hsvPicker.apply.clicks()

    override fun render(state: ThemePickerState) {
        binding.tabs.setRecipientId(state.recipientId)

        binding.hsvPicker.hex.setText(Integer.toHexString(state.newColor).takeLast(6))

        binding.hsvPicker.applyGroup.setVisible(state.applyThemeVisible)
        binding.hsvPicker.apply.setBackgroundTint(state.newColor)
        binding.hsvPicker.apply.setTextColor(state.newTextColor)
    }

    override fun setCurrentTheme(color: Int) {
        binding.hsvPicker.picker.setColor(color)
        themeAdapter.selectedColor = color
    }

}
