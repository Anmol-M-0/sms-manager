package securesms.abhi.day.feature.blocking.numbers

import securesms.abhi.day.model.BlockedNumber
import io.realm.RealmResults

data class BlockedNumbersState(
    val numbers: RealmResults<BlockedNumber>? = null
)
