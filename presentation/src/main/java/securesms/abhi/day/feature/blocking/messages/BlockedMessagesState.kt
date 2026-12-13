package securesms.abhi.day.feature.blocking.messages

import securesms.abhi.day.model.Conversation
import io.realm.RealmResults

data class BlockedMessagesState(
    val data: RealmResults<Conversation>? = null,
    val selected: Int = 0
)
