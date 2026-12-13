package securesms.abhi.day.feature.compose.editing

import android.view.LayoutInflater
import android.view.ViewGroup
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsAdapter
import securesms.abhi.day.common.base.SsBindingViewHolder
import securesms.abhi.day.databinding.ContactNumberListItemBinding
import securesms.abhi.day.model.PhoneNumber

class PhoneNumberAdapter : SsAdapter<PhoneNumber, SsBindingViewHolder<ContactNumberListItemBinding>>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SsBindingViewHolder<ContactNumberListItemBinding> {
        val binding = ContactNumberListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SsBindingViewHolder(binding)
    }

    override fun onBindViewHolder(holder: SsBindingViewHolder<ContactNumberListItemBinding>, position: Int) {
        val number = getItem(position)

        holder.binding.address.text = number.address
        holder.binding.type.text = number.type
    }

    override fun areItemsTheSame(old: PhoneNumber, new: PhoneNumber): Boolean {
        return old.type == new.type && old.address == new.address
    }

    override fun areContentsTheSame(old: PhoneNumber, new: PhoneNumber): Boolean {
        return old.type == new.type && old.address == new.address
    }

}