package securesms.abhi.day.feature.blocking.messages

import android.content.Context
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.view.isVisible
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsBindingViewHolder
import securesms.abhi.day.common.base.SsRealmAdapter
import securesms.abhi.day.common.util.DateFormatter
import securesms.abhi.day.common.util.extensions.resolveThemeColor
import securesms.abhi.day.databinding.BlockedListItemBinding
import securesms.abhi.day.model.Conversation
import securesms.abhi.day.util.Preferences
import io.reactivex.subjects.PublishSubject
import javax.inject.Inject

class BlockedMessagesAdapter @Inject constructor(
    private val context: Context,
    private val dateFormatter: DateFormatter
) : SsRealmAdapter<Conversation, SsBindingViewHolder<BlockedListItemBinding>>() {

    val clicks: PublishSubject<Long> = PublishSubject.create()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SsBindingViewHolder<BlockedListItemBinding> {
        val binding = BlockedListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)

        if (viewType == 0) {
            binding.title.setTypeface(binding.title.typeface, Typeface.BOLD)
            binding.date.setTypeface(binding.date.typeface, Typeface.BOLD)
            binding.date.setTextColor(binding.root.context.resolveThemeColor(android.R.attr.textColorPrimary))
        }

        return SsBindingViewHolder(binding).apply {
            binding.root.setOnClickListener {
                val conversation = getItem(adapterPosition) ?: return@setOnClickListener
                when (toggleSelection(conversation.id, false)) {
                    true -> binding.root.isActivated = isSelected(conversation.id)
                    false -> clicks.onNext(conversation.id)
                }
            }
            binding.root.setOnLongClickListener {
                val conversation = getItem(adapterPosition) ?: return@setOnLongClickListener true
                toggleSelection(conversation.id)
                binding.root.isActivated = isSelected(conversation.id)
                true
            }
        }
    }

    override fun onBindViewHolder(holder: SsBindingViewHolder<BlockedListItemBinding>, position: Int) {
        val conversation = getItem(position) ?: return
        val binding = holder.binding

        holder.itemView.isActivated = isSelected(conversation.id)

        binding.avatars.recipients = conversation.recipients
        binding.title.collapseEnabled = conversation.recipients.size > 1
        binding.title.text = conversation.getTitle()
        binding.date.text = dateFormatter.getConversationTimestamp(conversation.date)

        binding.blocker.text = when (conversation.blockingClient) {
            Preferences.BLOCKING_MANAGER_CC -> context.getString(R.string.blocking_manager_call_control_title)
            Preferences.BLOCKING_MANAGER_SIA -> context.getString(R.string.blocking_manager_sia_title)
            else -> null
        }

        binding.reason.text = conversation.blockReason
        binding.blocker.isVisible = binding.blocker.text.isNotEmpty()
        binding.reason.isVisible = binding.blocker.text.isNotEmpty()
    }

    override fun getItemViewType(position: Int): Int {
        val conversation = getItem(position)
        return if (conversation?.unread == false) 1 else 0
    }

}
