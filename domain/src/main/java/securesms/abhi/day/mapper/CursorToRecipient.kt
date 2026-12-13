package securesms.abhi.day.mapper

import android.database.Cursor
import securesms.abhi.day.model.Recipient

interface CursorToRecipient : Mapper<Cursor, Recipient> {

    fun getRecipientCursor(): Cursor?

    fun getRecipientCursor(id: Long): Cursor?

}