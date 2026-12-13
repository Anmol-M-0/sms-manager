package securesms.abhi.day.manager

interface WidgetManager {

    companion object {
        const val ACTION_NOTIFY_DATASET_CHANGED = "action.ACTION_NOTIFY_DATASET_CHANGED"
    }

    fun sendDatasetChanged()

    fun updateTheme()

}