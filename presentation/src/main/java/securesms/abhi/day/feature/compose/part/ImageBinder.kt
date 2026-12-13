package securesms.abhi.day.feature.compose.part

import android.content.Context
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsViewHolder
import securesms.abhi.day.common.util.Colors
import securesms.abhi.day.common.util.extensions.setVisible
import securesms.abhi.day.common.widget.BubbleImageView
import securesms.abhi.day.databinding.MmsImagePreviewListItemBinding
import securesms.abhi.day.extensions.isImage
import securesms.abhi.day.extensions.isVideo
import securesms.abhi.day.model.Message
import securesms.abhi.day.model.MmsPart
import securesms.abhi.day.util.GlideApp
import securesms.abhi.day.util.tryOrNull
import javax.inject.Inject

class ImageBinder @Inject constructor(colors: Colors, private val context: Context) : PartBinder() {

    override val partLayout = R.layout.mms_image_preview_list_item
    override var theme = colors.theme()

    override fun canBindPart(part: MmsPart) = part.isImage() || part.isVideo()

    override fun bindPart(
        holder: SsViewHolder,
        part: MmsPart,
        message: Message,
        canGroupWithPrevious: Boolean,
        canGroupWithNext: Boolean
    ) {
        val binding = MmsImagePreviewListItemBinding.bind(holder.itemView)
        binding.video.setVisible(part.isVideo())
        holder.itemView.setOnClickListener { clicks.onNext(part.id) }

        binding.thumbnail.bubbleStyle = when {
            !canGroupWithPrevious && canGroupWithNext -> if (message.isMe()) BubbleImageView.Style.OUT_FIRST else BubbleImageView.Style.IN_FIRST
            canGroupWithPrevious && canGroupWithNext -> if (message.isMe()) BubbleImageView.Style.OUT_MIDDLE else BubbleImageView.Style.IN_MIDDLE
            canGroupWithPrevious && !canGroupWithNext -> if (message.isMe()) BubbleImageView.Style.OUT_LAST else BubbleImageView.Style.IN_LAST
            else -> BubbleImageView.Style.ONLY
        }

        tryOrNull(true) {
            GlideApp.with(context).load(part.getUri()).fitCenter().into(binding.thumbnail)
        }
    }

}