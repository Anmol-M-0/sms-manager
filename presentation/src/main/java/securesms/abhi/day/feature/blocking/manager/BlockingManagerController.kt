package securesms.abhi.day.feature.blocking.manager

import android.app.Activity
import android.app.AlertDialog
import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isInvisible
import com.jakewharton.rxbinding2.view.clicks
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsController
import securesms.abhi.day.common.util.Colors
import securesms.abhi.day.common.util.extensions.resolveThemeColor
import securesms.abhi.day.databinding.BlockingManagerControllerBinding
import securesms.abhi.day.injection.appComponent
import securesms.abhi.day.util.Preferences
import io.reactivex.Observable
import io.reactivex.Single
import io.reactivex.subjects.PublishSubject
import javax.inject.Inject

class BlockingManagerController : SsController<BlockingManagerControllerBinding, BlockingManagerView, BlockingManagerState, BlockingManagerPresenter>(),
    BlockingManagerView {

    override fun inflateBinding(inflater: LayoutInflater, container: ViewGroup): BlockingManagerControllerBinding =
        BlockingManagerControllerBinding.inflate(inflater, container, false)

    @Inject lateinit var colors: Colors
    @Inject override lateinit var presenter: BlockingManagerPresenter

    private val activityResumedSubject: PublishSubject<Unit> = PublishSubject.create()

    init {
        appComponent.inject(this)
        retainViewMode = RetainViewMode.RETAIN_DETACH
    }

    override fun onAttach(view: View) {
        super.onAttach(view)
        presenter.bindIntents(this)
        setTitle(R.string.blocking_manager_title)
        showBackButton(true)

        val states = arrayOf(
                intArrayOf(android.R.attr.state_activated),
                intArrayOf(-android.R.attr.state_activated))

        val textTertiary = view.context.resolveThemeColor(android.R.attr.textColorTertiary)
        val imageTintList = ColorStateList(states, intArrayOf(colors.theme().theme, textTertiary))

        binding.securesms.actionView.imageTintList = imageTintList
        binding.callBlocker.actionView.imageTintList = imageTintList
        binding.callControl.actionView.imageTintList = imageTintList
        binding.shouldIAnswer.actionView.imageTintList = imageTintList
    }

    override fun onActivityResumed(activity: Activity) {
        activityResumedSubject.onNext(Unit)
    }

    override fun render(state: BlockingManagerState) {
        binding.securesms.actionView.setImageResource(getActionIcon(true))
        binding.securesms.actionView.isActivated = true
        binding.securesms.actionView.isInvisible = state.blockingManager != Preferences.BLOCKING_MANAGER_SecureSMS

        binding.callBlocker.actionView.setImageResource(getActionIcon(state.callBlockerInstalled))
        binding.callBlocker.actionView.isActivated = state.callBlockerInstalled
        binding.callBlocker.actionView.isInvisible = state.blockingManager != Preferences.BLOCKING_MANAGER_CB
                && state.callBlockerInstalled

        binding.callControl.actionView.setImageResource(getActionIcon(state.callControlInstalled))
        binding.callControl.actionView.isActivated = state.callControlInstalled
        binding.callControl.actionView.isInvisible = state.blockingManager != Preferences.BLOCKING_MANAGER_CC
                && state.callControlInstalled

        binding.shouldIAnswer.actionView.setImageResource(getActionIcon(state.siaInstalled))
        binding.shouldIAnswer.actionView.isActivated = state.siaInstalled
        binding.shouldIAnswer.actionView.isInvisible = state.blockingManager != Preferences.BLOCKING_MANAGER_SIA
                && state.siaInstalled
    }

    private fun getActionIcon(installed: Boolean): Int = when {
        !installed -> R.drawable.ic_chevron_right_black_24dp
        else -> R.drawable.ic_check_white_24dp
    }

    override fun activityResumed(): Observable<*> = activityResumedSubject
    override fun securesmsClicked(): Observable<*> = binding.securesms.clicks()
    override fun callBlockerClicked(): Observable<*> = binding.callBlocker.clicks()
    override fun callControlClicked(): Observable<*> = binding.callControl.clicks()
    override fun siaClicked(): Observable<*> = binding.shouldIAnswer.clicks()

    override fun showCopyDialog(manager: String): Single<Boolean> = Single.create { emitter ->
        AlertDialog.Builder(activity)
                .setTitle(R.string.blocking_manager_copy_title)
                .setMessage(resources?.getString(R.string.blocking_manager_copy_summary, manager))
                .setPositiveButton(R.string.button_continue) { _, _ -> emitter.onSuccess(true) }
                .setNegativeButton(R.string.button_cancel) { _, _ -> emitter.onSuccess(false) }
                .setCancelable(false)
                .show()
    }

}
