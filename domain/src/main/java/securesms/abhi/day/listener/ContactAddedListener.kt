package securesms.abhi.day.listener

import io.reactivex.Observable

interface ContactAddedListener {

    fun listen(): Observable<*>

}
