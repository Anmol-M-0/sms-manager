package securesms.abhi.day.common

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.core.net.toUri
import securesms.abhi.day.compat.TelephonyCompat
import securesms.abhi.day.extensions.resourceExists
import securesms.abhi.day.feature.settings.about.AboutActivity
import securesms.abhi.day.feature.backup.BackupActivity
import securesms.abhi.day.feature.blocking.BlockingActivity
import securesms.abhi.day.feature.compose.ComposeActivity
import securesms.abhi.day.feature.conversationinfo.ConversationInfoActivity
import securesms.abhi.day.feature.gallery.GalleryActivity
import securesms.abhi.day.feature.main.MainActivity
import securesms.abhi.day.feature.messageutils.MessageUtilsActivity
import securesms.abhi.day.feature.scheduled.ScheduledActivity
import securesms.abhi.day.feature.settings.SettingsActivity
import securesms.abhi.day.model.ScheduledMessage
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class Navigator @Inject constructor(
    context: Context
) : SsNavigator(context) {
    fun showMainActivity() {
        startActivity(Intent(context, MainActivity::class.java))
    }

    fun showCompose(body: String? = null, attachments: List<Uri>? = null, mode: String? = null) {
        val intent = Intent(context, ComposeActivity::class.java)
        intent.putExtra(Intent.EXTRA_TEXT, body)
        intent.putExtra("mode", mode)
        val forwardAttachments = attachments
            ?.filter { it.resourceExists(context) }
            ?.takeIf { it.isNotEmpty() }
        forwardAttachments?.size?.let { attachmentNumber ->
            if (attachmentNumber == 1) {
                intent.action = Intent.ACTION_SEND
                intent.putExtra(Intent.EXTRA_STREAM, forwardAttachments.first())
            } else {
                intent.action = Intent.ACTION_SEND_MULTIPLE
                intent.putParcelableArrayListExtra(
                    Intent.EXTRA_STREAM, ArrayList(forwardAttachments)
                )
            }
        }
        startActivity(intent)
    }

    fun showCompose(scheduledMessage: ScheduledMessage) {
        val scheduledThreadId = TelephonyCompat.getOrCreateThreadId(
            context,
            scheduledMessage.recipients
        )

        val intent = Intent(context, ComposeActivity::class.java)
        intent.putExtra(Intent.EXTRA_TEXT, scheduledMessage.body)
        intent.putExtra("threadId", scheduledThreadId)
        intent.putExtra("subscriptionId", scheduledMessage.subId)
        intent.putExtra("sendAsGroup", scheduledMessage.sendAsGroup)
        intent.putExtra("scheduleDateTime", scheduledMessage.date)

        scheduledMessage.recipients
            .takeIf { it.isNotEmpty() }
            ?.let { intent.putStringArrayListExtra("addresses", ArrayList(it)) }

        scheduledMessage.attachments
            .takeIf { it.isNotEmpty() }
            ?.mapNotNull {
                val uri = it.toUri()
                if (uri.resourceExists(context)) uri
                else null
            }
            ?.let { intent.putParcelableArrayListExtra(Intent.EXTRA_STREAM, ArrayList(it)) }

        startActivity(intent)
    }

    fun showConversation(threadId: Long, query: String? = null) {
        val intent = Intent(context, ComposeActivity::class.java)
                .putExtra("threadId", threadId)
                .putExtra("query", query)
        startActivity(intent)
    }

    fun showConversationInfo(threadId: Long) {
        val intent = Intent(context, ConversationInfoActivity::class.java)
        intent.putExtra("threadId", threadId)
        startActivity(intent)
    }

    fun showMedia(partId: Long) {
        val intent = Intent(context, GalleryActivity::class.java)
        intent.putExtra("partId", partId)
        startActivity(intent)
    }

    fun showBackup() {
        startActivity(Intent(context, BackupActivity::class.java))
    }

    fun showScheduled(conversationId: Long?) {
        val intent = Intent(context, ScheduledActivity::class.java)
        conversationId?.let { intent.putExtra("conversationId", it) }
        startActivity(intent)
    }

    fun showMessageUtils() {
        startActivity(Intent(context, MessageUtilsActivity::class.java))
    }

    fun showSettings() {
        startActivity(Intent(context, SettingsActivity::class.java))
    }

    fun showAbout() {
        startActivity(Intent(context, AboutActivity::class.java))
    }

    fun showBlockedConversations() {
        startActivity(Intent(context, BlockingActivity::class.java))
    }

    fun viewFile(uri: Uri, mimeType: String) {
        val intent = Intent(Intent.ACTION_VIEW)
                .setDataAndType(uri, mimeType.lowercase())
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                .let { Intent.createChooser(it, null) }

        startActivityExternal(intent)
    }

    fun shareFile(uri: Uri, mimeType: String) {
        val intent = Intent(Intent.ACTION_SEND)
                .setType(mimeType.lowercase())
                .putExtra(Intent.EXTRA_STREAM, uri)
                .addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
                .let { Intent.createChooser(it, null) }

        startActivityExternal(intent)
    }
}
