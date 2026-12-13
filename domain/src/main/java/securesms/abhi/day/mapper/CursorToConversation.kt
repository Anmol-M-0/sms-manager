package securesms.abhi.day.mapper

import android.database.Cursor
import securesms.abhi.day.model.Conversation

interface CursorToConversation : Mapper<Cursor, Conversation> {

    fun getConversationsCursor(): Cursor?

}