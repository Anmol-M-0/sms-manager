package securesms.abhi.day.filter

import securesms.abhi.day.model.Conversation
import javax.inject.Inject

class ConversationFilter @Inject constructor(private val recipientFilter: RecipientFilter) : Filter<Conversation>() {

    override fun filter(item: Conversation, query: CharSequence): Boolean {
        if (item.name.contains(query, ignoreCase = true)) {
            return true
        }
        return item.recipients.any { recipient -> recipientFilter.filter(recipient, query) }
    }
}