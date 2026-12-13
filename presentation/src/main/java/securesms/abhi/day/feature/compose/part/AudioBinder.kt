package securesms.abhi.day.feature.compose.part

import android.content.Context
import android.content.res.ColorStateList
import android.media.AudioAttributes
import android.media.MediaMetadataRetriever
import android.media.MediaMetadataRetriever.METADATA_KEY_TITLE
import android.view.View
import android.widget.SeekBar
import securesms.abhi.day.common.SsMediaPlayer
import securesms.abhi.day.R
import securesms.abhi.day.common.Navigator
import securesms.abhi.day.common.base.SsViewHolder
import securesms.abhi.day.common.util.Colors
import securesms.abhi.day.common.util.extensions.resolveThemeColor
import securesms.abhi.day.common.util.extensions.setBackgroundTint
import securesms.abhi.day.common.util.extensions.setTint
import securesms.abhi.day.common.util.extensions.withAlpha
import securesms.abhi.day.common.widget.BubbleImageView
import securesms.abhi.day.databinding.MmsAudioPreviewListItemBinding
import securesms.abhi.day.extensions.isAudio
import securesms.abhi.day.extensions.resourceExists
import securesms.abhi.day.feature.compose.MessagesAdapter
import securesms.abhi.day.model.Message
import securesms.abhi.day.model.MmsPart
import securesms.abhi.day.util.GlideApp
import io.reactivex.Observable
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import java.util.concurrent.TimeUnit
import javax.inject.Inject


class AudioBinder @Inject constructor(colors: Colors, private val context: Context) :
    PartBinder() {

    @Inject lateinit var navigator: Navigator

    override val partLayout = R.layout.mms_audio_preview_list_item
    override var theme = colors.theme()

    override fun canBindPart(part: MmsPart) = part.isAudio()

    var audioState = MessagesAdapter.AudioState(-1, SsMediaPlayer.PlayingState.Stopped)

    private fun startSeekBarUpdateTimer() {
        audioState.apply {
            seekBarUpdater?.dispose()
            seekBarUpdater = Observable.interval(500, TimeUnit.MILLISECONDS)
                .subscribeOn(Schedulers.single())
                .observeOn(AndroidSchedulers.mainThread())
                .doOnNext {
                    viewHolder?.let { holder ->
                        val binding = MmsAudioPreviewListItemBinding.bind(holder.itemView)
                        binding.seekBar.progress = SsMediaPlayer.currentPosition
                    }
                }
                .subscribe()
        }
    }

    private fun uiToPlaying(binding: MmsAudioPreviewListItemBinding) {
        binding.seekBar.max = SsMediaPlayer.duration
        binding.seekBar.isEnabled = true
        binding.seekBar.progress = SsMediaPlayer.currentPosition
        binding.playPause.setImageResource(R.drawable.exo_icon_pause)
        binding.playPause.tag = SsMediaPlayer.PlayingState.Playing
        binding.metadataTitle.isSelected = true     // start marquee
    }

    private fun uiToPaused(binding: MmsAudioPreviewListItemBinding) {
        binding.playPause.setImageResource(R.drawable.exo_icon_play)
        binding.playPause.tag = SsMediaPlayer.PlayingState.Paused
    }

    private fun uiToStopped(binding: MmsAudioPreviewListItemBinding) {
        binding.seekBar.progress = 0
        binding.seekBar.max = 0
        binding.seekBar.isEnabled = false
        binding.playPause.setImageResource(R.drawable.exo_icon_play)
        binding.playPause.tag = SsMediaPlayer.PlayingState.Stopped
        binding.metadataTitle.isSelected = false   // stop marquee
    }

    override fun bindPart(
        holder: SsViewHolder,
        part: MmsPart,
        message: Message,
        canGroupWithPrevious: Boolean,
        canGroupWithNext: Boolean,
    ) {
        val binding = MmsAudioPreviewListItemBinding.bind(holder.itemView)

        // click on background - passes back to compose view model
        holder.itemView.setOnClickListener { clicks.onNext(part.id) }

        // play/pause button click handling
        binding.playPause.setOnClickListener {
            when (binding.playPause.tag) {
                SsMediaPlayer.PlayingState.Playing -> {
                    if (audioState.partId == part.id) {
                        SsMediaPlayer.pause()
                        uiToPaused(binding)
                        audioState.state = SsMediaPlayer.PlayingState.Paused

                        // stop progress bar update timer
                        audioState.seekBarUpdater?.dispose()
                    }
                }
                SsMediaPlayer.PlayingState.Paused -> {
                    if (audioState.partId == part.id) {
                        SsMediaPlayer.start()
                        uiToPlaying(binding)
                        audioState.state = SsMediaPlayer.PlayingState.Playing

                        // start progress bar update timer
                        startSeekBarUpdateTimer()
                    }
                }
                else -> {
                    if (part.getUri().resourceExists(context)) {
                        SsMediaPlayer.reset() // make sure reset before trying to (re-)use

                        SsMediaPlayer.setOnPreparedListener {
                            // start media playing
                            SsMediaPlayer.start()

                            uiToPlaying(binding)

                            // set current view holder and part as active
                            audioState.apply {
                                audioState.state = SsMediaPlayer.PlayingState.Playing
                                partId = part.id
                                viewHolder = holder
                            }

                            // start progress bar update timer
                            startSeekBarUpdateTimer()
                        }

                        SsMediaPlayer.setOnCompletionListener {   // also called on error because we don't have an onerrorlistener
                            audioState.apply {
                                // if this part is currently active, set it to stopped and inactive
                                if ((partId == part.id) && (viewHolder != null)) {
                                    val stoppedBinding = MmsAudioPreviewListItemBinding.bind(viewHolder!!.itemView)
                                    uiToStopped(stoppedBinding)
                                }

                                state = SsMediaPlayer.PlayingState.Stopped
                                partId = -1
                                viewHolder = null
                            }
                        }

                        // start the media player play sequence
                        SsMediaPlayer.setAudioAttributes(
                            AudioAttributes.Builder()
                                .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)     // music, maybe?? could be voice. don't want to use CONTENT_TYPE_UNKNOWN though
                                .setUsage(AudioAttributes.USAGE_MEDIA)
                                .build()
                        )

                        SsMediaPlayer.setDataSource(context, part.getUri())

                        SsMediaPlayer.prepareAsync()
                    }
                }
            }
        }

        // if this item is the active active audio item update the active view holder
        if (audioState.partId == part.id)
            audioState.viewHolder = holder
        // else, this is not the active item so ensure the stored view holder is not this one
        else if (audioState.viewHolder == holder)
            audioState.viewHolder = null

        // tint colours
        val secondaryColor =
            if (!message.isMe())
                theme.theme
            else
                holder.itemView.context.resolveThemeColor(R.attr.bubbleColor)
        val primaryColor =
            if (!message.isMe())
                theme.textPrimary
            else
                holder.itemView.context.resolveThemeColor(android.R.attr.textColorPrimary)

        // sound wave
        binding.soundWave.setTint(primaryColor)

        // seek bar
        binding.seekBar.apply {
            setTint(secondaryColor)
            thumbTintList = ColorStateList.valueOf(secondaryColor)

            setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
                override fun onProgressChanged(p0: SeekBar?, progress: Int, fromUser: Boolean) {
                    // if seek was initiated by the user and this part is currently playing
                    if (fromUser)
                        SsMediaPlayer.seekTo(progress)
                }
                override fun onStartTrackingTouch(p0: SeekBar?) { /* nothing */ }
                override fun onStopTrackingTouch(p0: SeekBar?) { /* nothing */ }
            })
        }

        // playPause button
        binding.playPause.apply {
            if ((audioState.partId == part.id) &&
                (audioState.state == SsMediaPlayer.PlayingState.Playing))
                uiToPlaying(binding)
            else if ((audioState.partId == part.id) &&
                (audioState.state == SsMediaPlayer.PlayingState.Paused))
                uiToPaused(binding)
            else
                uiToStopped(binding)

            setTint(secondaryColor)
            setBackgroundTint(primaryColor)
        }

        MediaMetadataRetriever().apply {
            try {
                if (part.getUri().resourceExists(context))
                    setDataSource(context, part.getUri())

                // metadata title
                binding.metadataTitle.apply {
                    text = extractMetadata(METADATA_KEY_TITLE)

                    if (text.isEmpty())
                        visibility = View.GONE
                    else {
                        visibility = View.VISIBLE
                        setTextColor(primaryColor)
                        setBackgroundTint(secondaryColor.withAlpha(0xcc))    // hex value is alpha
                    }
                }

                // bubble / embedded image
                binding.thumbnail.apply {
                    bubbleStyle = when {
                        !canGroupWithPrevious && canGroupWithNext ->
                            if (message.isMe()) BubbleImageView.Style.OUT_FIRST else BubbleImageView.Style.IN_FIRST

                        canGroupWithPrevious && canGroupWithNext ->
                            if (message.isMe()) BubbleImageView.Style.OUT_MIDDLE else BubbleImageView.Style.IN_MIDDLE

                        canGroupWithPrevious && !canGroupWithNext ->
                            if (message.isMe()) BubbleImageView.Style.OUT_LAST else BubbleImageView.Style.IN_LAST

                        else -> BubbleImageView.Style.ONLY
                    }

                    val embeddedPicture = embeddedPicture
                    if (embeddedPicture == null) {
                        binding.frame.layoutParams.height = (binding.frame.layoutParams.width / 2)
                        setTint(secondaryColor)
                        setImageResource(R.drawable.rectangle)
                    } else {
                        binding.frame.layoutParams.height = binding.frame.layoutParams.width
                        setTint(null)
                        GlideApp.with(context)
                            .asBitmap()
                            .load(embeddedPicture)
                            .override(
                                binding.frame.layoutParams.width,
                                binding.frame.layoutParams.height
                            )
                            .into(this)
                    }
                }
            } catch (e: Exception) { /* nothing */ }
            finally {
                release()
            }
        }
    }
}