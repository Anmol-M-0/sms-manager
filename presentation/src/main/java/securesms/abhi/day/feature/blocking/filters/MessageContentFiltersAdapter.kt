package securesms.abhi.day.feature.blocking.filters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsRealmAdapter
import securesms.abhi.day.common.base.SsBindingViewHolder
import securesms.abhi.day.model.MessageContentFilter
import io.reactivex.subjects.PublishSubject
import io.reactivex.subjects.Subject
import securesms.abhi.day.databinding.MessageContentFilterListItemBinding

class MessageContentFiltersAdapter : SsRealmAdapter<MessageContentFilter, SsBindingViewHolder<MessageContentFilterListItemBinding>>() {

    val removeMessageContentFilter: Subject<Long> = PublishSubject.create()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SsBindingViewHolder<MessageContentFilterListItemBinding> {
        val binding = MessageContentFilterListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SsBindingViewHolder(binding).apply {
            binding.removeFilter.setOnClickListener {
                val filter = getItem(adapterPosition) ?: return@setOnClickListener
                removeMessageContentFilter.onNext(filter.id)
            }
        }
    }

    override fun onBindViewHolder(holder: SsBindingViewHolder<MessageContentFilterListItemBinding>, position: Int) {
        val item = getItem(position)!!
        holder.binding.caseIcon.visibility = if (item.caseSensitive) View.VISIBLE else View.GONE
        holder.binding.regexIcon.visibility = if (item.isRegex) View.VISIBLE else View.GONE
        holder.binding.contactsIcon.visibility = if (item.includeContacts) View.VISIBLE else View.GONE
        holder.binding.filter.text = item.value
    }

}
