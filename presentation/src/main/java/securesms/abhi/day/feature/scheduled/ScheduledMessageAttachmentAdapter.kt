package securesms.abhi.day.feature.scheduled

import android.content.Context
import android.net.Uri
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsAdapter
import securesms.abhi.day.common.base.SsBindingViewHolder
import securesms.abhi.day.extensions.getName
import securesms.abhi.day.feature.extensions.LoadBestIconIntoImageView
import securesms.abhi.day.feature.extensions.loadBestIconIntoImageView
import securesms.abhi.day.databinding.ScheduledMessageImageListItemBinding
import javax.inject.Inject


class ScheduledMessageAttachmentAdapter @Inject constructor(
    private val context: Context
) : SsAdapter<Uri, SsBindingViewHolder<ScheduledMessageImageListItemBinding>>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SsBindingViewHolder<ScheduledMessageImageListItemBinding> =
        SsBindingViewHolder(
            ScheduledMessageImageListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        )

    override fun onBindViewHolder(holder: SsBindingViewHolder<ScheduledMessageImageListItemBinding>, position: Int) {
        val uri = getItem(position)

        // set best image and text to use for icon
        when (getItem(position).loadBestIconIntoImageView(context, holder.binding.thumbnail)) {
            LoadBestIconIntoImageView.Missing -> {
                holder.binding.fileName.text = context.getString(R.string.attachment_missing)
                holder.binding.fileName.visibility = View.VISIBLE
            }
            LoadBestIconIntoImageView.ActivityIcon,
            LoadBestIconIntoImageView.DefaultAudioIcon,
            LoadBestIconIntoImageView.GenericIcon -> {
                // generic style icon used, also show name
                holder.binding.fileName.text = uri.getName(context)
                holder.binding.fileName.visibility = View.VISIBLE
            }
            else -> holder.binding.fileName.visibility = View.GONE
        }
    }
}
