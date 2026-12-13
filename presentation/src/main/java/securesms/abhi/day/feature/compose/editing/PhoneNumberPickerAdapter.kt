package securesms.abhi.day.feature.compose.editing

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import securesms.abhi.day.R
import securesms.abhi.day.common.base.SsAdapter
import securesms.abhi.day.common.base.SsBindingViewHolder
import securesms.abhi.day.common.util.extensions.forwardTouches
import securesms.abhi.day.databinding.PhoneNumberListItemBinding
import securesms.abhi.day.extensions.Optional
import securesms.abhi.day.model.PhoneNumber
import io.reactivex.subjects.BehaviorSubject
import io.reactivex.subjects.Subject
import javax.inject.Inject

class PhoneNumberPickerAdapter @Inject constructor(
    private val context: Context
) : SsAdapter<PhoneNumber, SsBindingViewHolder<PhoneNumberListItemBinding>>() {

    val selectedItemChanges: Subject<Optional<Long>> = BehaviorSubject.create()

    private var selectedItem: Long? = null
        set(value) {
            data.indexOfFirst { number -> number.id == field }.takeIf { it != -1 }?.run(::notifyItemChanged)
            field = value
            data.indexOfFirst { number -> number.id == field }.takeIf { it != -1 }?.run(::notifyItemChanged)
            selectedItemChanges.onNext(Optional(value))
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SsBindingViewHolder<PhoneNumberListItemBinding> {
        val inflater = LayoutInflater.from(parent.context)
        val binding = PhoneNumberListItemBinding.inflate(inflater, parent, false)
        return SsBindingViewHolder(binding).apply {
            binding.number.radioButton.forwardTouches(itemView)

            binding.root.setOnClickListener {
                val phoneNumber = getItem(adapterPosition)
                selectedItem = phoneNumber.id
            }
        }
    }

    override fun onBindViewHolder(holder: SsBindingViewHolder<PhoneNumberListItemBinding>, position: Int) {
        val binding = holder.binding
        val phoneNumber = getItem(position)

        binding.number.radioButton.isChecked = phoneNumber.id == selectedItem
        binding.number.titleView.text = phoneNumber.address
        binding.number.summaryView.text = when (phoneNumber.isDefault) {
            true -> context.getString(R.string.compose_number_picker_default, phoneNumber.type)
            false -> phoneNumber.type
        }
    }

    override fun onDatasetChanged() {
        super.onDatasetChanged()
        selectedItem = data.find { number -> number.isDefault }?.id ?: data.firstOrNull()?.id
    }

}
