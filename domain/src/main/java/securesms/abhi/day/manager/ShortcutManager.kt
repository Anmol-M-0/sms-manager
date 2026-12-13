package securesms.abhi.day.manager

import androidx.core.content.pm.ShortcutInfoCompat

interface ShortcutManager {

    fun updateBadge()

    fun updateShortcuts()

    fun getOrCreateShortcut(threadId: Long): ShortcutInfoCompat?

}