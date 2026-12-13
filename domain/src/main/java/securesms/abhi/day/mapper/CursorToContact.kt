package securesms.abhi.day.mapper

import android.database.Cursor
import securesms.abhi.day.model.Contact

interface CursorToContact : Mapper<Cursor, Contact> {

    fun getContactsCursor(): Cursor?

}