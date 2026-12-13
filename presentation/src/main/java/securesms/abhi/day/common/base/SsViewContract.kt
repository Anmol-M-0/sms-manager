package securesms.abhi.day.common.base

import androidx.lifecycle.LifecycleOwner

interface SsViewContract<in State>: LifecycleOwner {

    fun render(state: State)

}