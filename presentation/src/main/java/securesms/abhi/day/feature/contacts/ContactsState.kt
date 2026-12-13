package securesms.abhi.day.feature.contacts

import securesms.abhi.day.feature.compose.editing.ComposeItem
import securesms.abhi.day.model.Contact

data class ContactsState(
    val query: String = "",
    val composeItems: List<ComposeItem> = ArrayList(),
    val selectedContact: Contact? = null // For phone number picker
)
