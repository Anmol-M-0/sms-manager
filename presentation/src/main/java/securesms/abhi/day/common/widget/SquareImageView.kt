package securesms.abhi.day.common.widget

import android.content.Context
import android.util.AttributeSet

class SquareImageView @JvmOverloads constructor(context: Context, attrs: AttributeSet? = null)
    : androidx.appcompat.widget.AppCompatImageView(context, attrs) {
    override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
        super.onMeasure(widthMeasureSpec, widthMeasureSpec)
    }

}