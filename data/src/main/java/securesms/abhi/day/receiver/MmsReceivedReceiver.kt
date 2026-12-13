package securesms.abhi.day.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Parcelable
import android.telephony.SmsManager
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.OutOfQuotaPolicy
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.klinker.android.send_message.MmsReceivedReceiver.EXTRA_FILE_PATH
import com.klinker.android.send_message.MmsReceivedReceiver.EXTRA_LOCATION_URL
import com.klinker.android.send_message.MmsReceivedReceiver.EXTRA_URI
import com.klinker.android.send_message.MmsReceivedReceiver.SUBSCRIPTION_ID
import com.klinker.android.send_message.Utils
import securesms.abhi.day.worker.ReceiveMmsWorker
import securesms.abhi.day.worker.ReceiveMmsWorker.Companion.INPUT_DATA_EXTRA_FILE_PATH
import securesms.abhi.day.worker.ReceiveMmsWorker.Companion.INPUT_DATA_EXTRA_LOCATION_URL
import securesms.abhi.day.worker.ReceiveMmsWorker.Companion.INPUT_DATA_EXTRA_MMS_HTTP_STATUS
import securesms.abhi.day.worker.ReceiveMmsWorker.Companion.INPUT_DATA_EXTRA_URI
import securesms.abhi.day.worker.ReceiveMmsWorker.Companion.INPUT_DATA_SUBSCRIPTION_ID
import timber.log.Timber

class MmsReceivedReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        Timber.v("mms downloaded. create worker to process")

        // start worker with message id as param
        WorkManager.getInstance(context).enqueue(
            OneTimeWorkRequestBuilder<ReceiveMmsWorker>()
                .setInputData(
                    workDataOf(
                        INPUT_DATA_SUBSCRIPTION_ID to intent.getIntExtra(
                            SUBSCRIPTION_ID,
                            Utils.getDefaultSubscriptionId()
                        ),
                        INPUT_DATA_EXTRA_FILE_PATH to intent.getStringExtra(EXTRA_FILE_PATH),
                        INPUT_DATA_EXTRA_LOCATION_URL to intent.getStringExtra(EXTRA_LOCATION_URL),
                        INPUT_DATA_EXTRA_MMS_HTTP_STATUS to intent.getIntExtra(
                            SmsManager.EXTRA_MMS_HTTP_STATUS,
                            0
                        ),
                        INPUT_DATA_EXTRA_URI to
                                (intent.getParcelableExtra<Parcelable>(EXTRA_URI) as Uri?)?.toString()
                    )
                )
                .setExpedited(OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST)
                .build()
        )
    }

}
