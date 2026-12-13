package securesms.abhi.day.manager

import android.app.Notification
import androidx.core.app.NotificationCompat

interface NotificationManager {

    fun getForegroundNotificationForWorkersOnOlderAndroids(): Notification

    fun update(threadId: Long)

    fun notifyFailed(threadId: Long)

    fun createNotificationChannel(threadId: Long = 0L)

    fun buildNotificationChannelId(threadId: Long): String

    fun getNotificationForBackup(): NotificationCompat.Builder

    fun cancel(i: Int)

}
