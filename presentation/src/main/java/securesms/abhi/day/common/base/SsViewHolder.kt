package securesms.abhi.day.common.base

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import androidx.viewbinding.ViewBinding

open class SsViewHolder(view: View) : RecyclerView.ViewHolder(view)

open class SsBindingViewHolder<T : ViewBinding>(val binding: T) : SsViewHolder(binding.root)
