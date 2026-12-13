package securesms.abhi.day.feature.scheduled

import securesms.abhi.day.model.ScheduledMessage
import io.realm.RealmResults

data class ScheduledState(
    val scheduledMessages: RealmResults<ScheduledMessage>? = null,
    val selectedMessages: Int = 0,
    val conversationId: Long? = null,
)
