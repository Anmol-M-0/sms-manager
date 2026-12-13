package securesms.abhi.day.feature.compose.part

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import securesms.abhi.day.common.base.SsViewHolder
import securesms.abhi.day.common.util.Colors
import securesms.abhi.day.common.widget.SsContextMenuRecyclerView
import securesms.abhi.day.databinding.MessageListItemInBinding
import securesms.abhi.day.databinding.MessageListItemOutBinding
import securesms.abhi.day.extensions.isSmil
import securesms.abhi.day.extensions.isText
import securesms.abhi.day.feature.compose.BubbleUtils.canGroup
import securesms.abhi.day.feature.compose.MessagesAdapter
import securesms.abhi.day.model.Message
import securesms.abhi.day.model.MmsPart
import io.reactivex.Observable
import javax.inject.Inject


class PartsAdapter @Inject constructor(
    colors: Colors,
    fileBinder: FileBinder,
    imageBinder: ImageBinder,
    audioBinder: AudioBinder,
    vCardBinder: VCardBinder,
) : SsContextMenuRecyclerView.Adapter<Long, MmsPart, SsContextMenuRecyclerView.ViewHolder<MmsPart>>() {

    private val partBinders = listOf(audioBinder, imageBinder, vCardBinder, fileBinder)

    var theme: Colors.Theme = colors.theme()
        set(value) {
            field = value
            partBinders.forEach { binder -> binder.theme = value }
        }

    val clicks: Observable<Long> = Observable.merge(partBinders.map { it.clicks })

    private lateinit var message: Message
    private var previous: Message? = null
    private var next: Message? = null
    private var bodyVisible: Boolean = true
    private var audioState: MessagesAdapter.AudioState? = null

    fun setData(
        message: Message,
        previous: Message?,
        next: Message?,
        holder: SsViewHolder,
        audioState: MessagesAdapter.AudioState?
    ) {
        this.message = message
        this.previous = previous
        this.next = next
        // Get body visibility from appropriate binding based on message type
        this.bodyVisible = if (message.isMe()) {
            MessageListItemOutBinding.bind(holder.itemView).body.visibility == View.VISIBLE
        } else {
            MessageListItemInBinding.bind(holder.itemView).body.visibility == View.VISIBLE
        }
        this.data = message.parts.filter { !it.isSmil() && !it.isText() }
        this.audioState = audioState
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int)
        : SsContextMenuRecyclerView.ViewHolder<MmsPart> {
        val layout = partBinders.getOrNull(viewType)?.partLayout ?: 0
        val view = LayoutInflater.from(parent.context).inflate(layout, parent, false)
        return SsContextMenuRecyclerView.ViewHolder(view)
    }

    override fun onBindViewHolder(holder: SsContextMenuRecyclerView.ViewHolder<MmsPart>, position: Int) {
        val part = data[position]

        holder.contextMenuValue = part

        val canGroupWithPrevious = canGroup(message, previous) || position > 0
        val canGroupWithNext = canGroup(message, next) || position < itemCount - 1 || bodyVisible

        val binder = partBinders.firstOrNull { it.canBindPart(part) }
        if (binder == null)
            return

        // if audioState is set and binder is audio type, set it's audioState ref
        if ((audioState != null) && (binder is AudioBinder))
            binder.audioState = audioState!!

        binder.bindPart(holder, part, message, canGroupWithPrevious, canGroupWithNext)
    }

    override fun getItemViewType(position: Int): Int {
        return partBinders.indexOfFirst { it.canBindPart(data[position]) }
    }

}