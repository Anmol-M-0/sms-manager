package securesms.abhi.day.compat

import android.telephony.SubscriptionInfo

data class SubscriptionInfoCompat(private val subscriptionInfo: SubscriptionInfo) {

    val subscriptionId get() = subscriptionInfo.subscriptionId

    val simSlotIndex get() = subscriptionInfo.simSlotIndex

    val displayName: CharSequence get() = subscriptionInfo.displayName

}