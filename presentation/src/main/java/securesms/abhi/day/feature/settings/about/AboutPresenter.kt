package securesms.abhi.day.feature.settings.about

import com.uber.autodispose.android.lifecycle.scope
import com.uber.autodispose.autoDisposable
import securesms.abhi.day.R
import securesms.abhi.day.common.ExternalNavigator
import securesms.abhi.day.common.base.SsPresenter
import javax.inject.Inject

class AboutPresenter @Inject constructor(
    private val externalNavigator: ExternalNavigator
) : SsPresenter<AboutView, Unit>(Unit) {

    override fun bindIntents(view: AboutView) {
        super.bindIntents(view)

        view.preferenceClicks()
                .autoDisposable(view.scope())
                .subscribe { preference ->
                    when (preference.id) {
                        R.id.developer -> externalNavigator.showDeveloper()

                        R.id.source -> externalNavigator.showSourceCode()

                        R.id.changelog -> externalNavigator.showChangelog()

                        R.id.contact -> externalNavigator.showSupport()

                        R.id.license -> externalNavigator.showLicense()
                    }
                }
    }

}