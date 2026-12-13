package securesms.abhi.day.common.base

import androidx.lifecycle.LifecycleOwner

interface SsView<in State> : LifecycleOwner {

    fun render(state: State)

}