package securesms.abhi.day.mapper

import android.database.Cursor
import securesms.abhi.day.model.ContactGroup

interface CursorToContactGroup : Mapper<Cursor, ContactGroup> {

    fun getContactGroupsCursor(): Cursor?

}
