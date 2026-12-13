package securesms.abhi.day.feature.compose.part

import android.content.Context
import androidx.core.view.isVisible
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsViewHolder
import securesms.abhi.day.common.util.Colors
import securesms.abhi.day.common.util.extensions.getDisplayName
import securesms.abhi.day.common.util.extensions.resolveThemeColor
import securesms.abhi.day.common.util.extensions.setBackgroundTint
import securesms.abhi.day.common.util.extensions.setTint
import securesms.abhi.day.databinding.MmsVcardListItemBinding
import securesms.abhi.day.extensions.isVCard
import securesms.abhi.day.extensions.mapNotNull
import securesms.abhi.day.feature.compose.BubbleUtils
import securesms.abhi.day.model.Message
import securesms.abhi.day.model.MmsPart
import securesms.abhi.day.util.tryOrNull
import ezvcard.Ezvcard
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import javax.inject.Inject

class VCardBinder @Inject constructor(colors: Colors, private val context: Context) : PartBinder() {

    override val partLayout = R.layout.mms_vcard_list_item
    override var theme = colors.theme()

    override fun canBindPart(part: MmsPart) = part.isVCard()

    override fun bindPart(
        holder: SsViewHolder,
        part: MmsPart,
        message: Message,
        canGroupWithPrevious: Boolean,
        canGroupWithNext: Boolean
    ) {
        val binding = MmsVcardListItemBinding.bind(holder.itemView)
        BubbleUtils.getBubble(false, canGroupWithPrevious, canGroupWithNext, message.isMe())
                .let(binding.vCardBackground::setBackgroundResource)

        holder.itemView.setOnClickListener { clicks.onNext(part.id) }

        tryOrNull(true) {
            Observable.just(part.getUri())
                .map(context.contentResolver::openInputStream)
                .mapNotNull { inputStream -> inputStream.use { Ezvcard.parse(it).first() } }
                .map { vcard -> vcard.getDisplayName() ?: "" }
                .subscribeOn(Schedulers.computation())
                .observeOn(AndroidSchedulers.mainThread())
                .subscribe { displayName ->
                    binding.name.text = displayName
                    binding.name.isVisible = displayName.isNotEmpty()
                }
        }

        if (!message.isMe()) {
            binding.vCardBackground.setBackgroundTint(theme.theme)
            binding.vCardAvatar.setTint(theme.textPrimary)
            binding.name.setTextColor(theme.textPrimary)
            binding.label.setTextColor(theme.textTertiary)
        } else {
            binding.vCardBackground.setBackgroundTint(holder.itemView.context.resolveThemeColor(R.attr.bubbleColor))
            binding.vCardAvatar.setTint(holder.itemView.context.resolveThemeColor(android.R.attr.textColorSecondary))
            binding.name.setTextColor(holder.itemView.context.resolveThemeColor(android.R.attr.textColorPrimary))
            binding.label.setTextColor(holder.itemView.context.resolveThemeColor(android.R.attr.textColorTertiary))
        }
    }

}
