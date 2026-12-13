package securesms.abhi.day.feature.blocking.filters

import com.uber.autodispose.android.lifecycle.scope
import com.uber.autodispose.autoDisposable
import securesms.abhi.day.common.base.SsPresenter
import securesms.abhi.day.repository.MessageContentFilterRepository
import io.reactivex.schedulers.Schedulers
import javax.inject.Inject

class MessageContentFiltersPresenter @Inject constructor(
    private val filterRepo: MessageContentFilterRepository,
) : SsPresenter<MessageContentFiltersView, MessageContentFiltersState>(
        MessageContentFiltersState(filters = filterRepo.getMessageContentFilters())
) {

    override fun bindIntents(view: MessageContentFiltersView) {
        super.bindIntents(view)

        view.removeFilter()
            .observeOn(Schedulers.io())
            .doOnNext(filterRepo::removeFilter)
            .subscribeOn(Schedulers.io())
            .autoDisposable(view.scope())
            .subscribe()

        view.addFilter()
            .autoDisposable(view.scope())
            .subscribe { view.showAddDialog() }

        view.saveFilter()
            .observeOn(Schedulers.io())
            .subscribeOn(Schedulers.io())
            .autoDisposable(view.scope())
            .subscribe { filterData -> filterRepo.createFilter(filterData) }
    }

}
