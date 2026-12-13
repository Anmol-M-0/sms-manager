package securesms.abhi.day.feature.blocking.numbers

import android.view.LayoutInflater
import android.view.ViewGroup
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsRealmAdapter
import securesms.abhi.day.common.base.SsBindingViewHolder
import securesms.abhi.day.model.BlockedNumber
import io.reactivex.subjects.PublishSubject
import io.reactivex.subjects.Subject
import securesms.abhi.day.databinding.BlockedNumberListItemBinding

class BlockedNumbersAdapter : SsRealmAdapter<BlockedNumber, SsBindingViewHolder<BlockedNumberListItemBinding>>() {

    val unblockAddress: Subject<Long> = PublishSubject.create()

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SsBindingViewHolder<BlockedNumberListItemBinding> {
        val binding = BlockedNumberListItemBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return SsBindingViewHolder(binding).apply {
            binding.unblock.setOnClickListener {
                val number = getItem(adapterPosition) ?: return@setOnClickListener
                unblockAddress.onNext(number.id)
            }
        }
    }

    override fun onBindViewHolder(holder: SsBindingViewHolder<BlockedNumberListItemBinding>, position: Int) {
        val item = getItem(position)!!

        holder.binding.number.text = item.address
    }

}
