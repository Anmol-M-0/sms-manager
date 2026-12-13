package securesms.abhi.day.feature.ssreply

import securesms.abhi.day.compat.SubscriptionInfoCompat
import securesms.abhi.day.model.Conversation
import securesms.abhi.day.model.Message
import io.realm.RealmResults

data class SsReplyState(
    val hasError: Boolean = false,
    val threadId: Long = 0,
    val title: String = "",
    val expanded: Boolean = false,
    val data: Pair<Conversation, RealmResults<Message>>? = null,
    val remaining: String = "",
    val subscription: SubscriptionInfoCompat? = null,
    val canSend: Boolean = false
)