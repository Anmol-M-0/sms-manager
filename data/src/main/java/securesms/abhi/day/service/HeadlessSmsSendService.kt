package securesms.abhi.day.service

import android.app.IntentService
import android.content.Intent
import android.net.Uri
import android.telephony.TelephonyManager
import dagger.android.AndroidInjection
import securesms.abhi.day.interactor.SendNewMessage
import securesms.abhi.day.repository.ConversationRepository
import javax.inject.Inject

class HeadlessSmsSendService : IntentService("HeadlessSmsSendService") {
    @Inject lateinit var conversationRepo: ConversationRepository
    @Inject lateinit var sendNewMessage: SendNewMessage

    override fun onHandleIntent(intent: Intent?) {
        if (intent?.action != TelephonyManager.ACTION_RESPOND_VIA_MESSAGE) return

        AndroidInjection.inject(this)
        intent.extras?.getString(Intent.EXTRA_TEXT)?.takeIf { it.isNotBlank() }?.let { body ->
            val recipients = intent.data?.let(::getRecipients)?.split(";") ?: return@let

            val conversation = conversationRepo.getOrCreateConversation(recipients)

            sendNewMessage.execute(SendNewMessage.Params(
                -1, 0, recipients, body, conversation?.sendAsGroup ?: false
            ))
        }
    }

    private fun getRecipients(uri: Uri): String {
        val base = uri.schemeSpecificPart
        val position = base.indexOf('?')
        return if (position == -1) base else base.substring(0, position)
    }

}