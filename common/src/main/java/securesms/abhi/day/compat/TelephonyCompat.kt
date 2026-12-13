package securesms.abhi.day.compat

import android.content.Context
import android.provider.Telephony
import android.text.TextUtils
import android.util.Patterns
import java.util.regex.Pattern

class TelephonyCompat {
    companion object {
        val THREADS_CONTENT_URI = Telephony.Threads.CONTENT_URI!!

        private val NAME_ADDRESS_EMAIL_PATTERN = Pattern.compile("\\s*(\"[^\"]*\"|[^<>\"]+)\\s*<([^<>]+)>\\s*")

        fun getOrCreateThreadId(context: Context, recipient: String): Long {
            return getOrCreateThreadId(context, listOf(recipient))
        }

        fun getOrCreateThreadId(context: Context, recipients: Collection<String>): Long {
            return Telephony.Threads.getOrCreateThreadId(context, recipients.toSet())
        }

        private fun extractAddrSpec(address: String): String {
            val match = NAME_ADDRESS_EMAIL_PATTERN.matcher(address)
            return if (match.matches()) {
                match.group(2)
            } else address
        }

        fun isEmailAddress(address: String): Boolean {
            if (TextUtils.isEmpty(address)) {
                return false
            }
            val s = extractAddrSpec(address)
            val match = Patterns.EMAIL_ADDRESS.matcher(s)
            return match.matches()
        }
    }

}