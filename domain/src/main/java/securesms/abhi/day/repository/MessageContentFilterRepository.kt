package securesms.abhi.day.repository

import securesms.abhi.day.model.MessageContentFilter
import securesms.abhi.day.model.MessageContentFilterData
import io.realm.RealmResults

interface MessageContentFilterRepository {

    fun createFilter(data: MessageContentFilterData)

    fun getMessageContentFilters(): RealmResults<MessageContentFilter>

    fun getMessageContentFilter(id: Long): MessageContentFilter?

    fun isBlocked(messageBody: String, address: String, contactsRepo: ContactRepository): Boolean

    fun removeFilter(id: Long)

}
