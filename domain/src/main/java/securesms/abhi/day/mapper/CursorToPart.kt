package securesms.abhi.day.mapper

import android.database.Cursor
import securesms.abhi.day.model.MmsPart

interface CursorToPart : Mapper<Cursor, MmsPart> {

    fun getPartsCursor(messageId: Long? = null): Cursor?

}
