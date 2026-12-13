package securesms.abhi.day.feature.blocking.filters

import securesms.abhi.day.model.MessageContentFilter
import io.realm.RealmResults

data class MessageContentFiltersState(
    val filters: RealmResults<MessageContentFilter>? = null
)
