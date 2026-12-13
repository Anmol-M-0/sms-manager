package securesms.abhi.day.feature.gallery

import securesms.abhi.day.common.base.SsView
import securesms.abhi.day.model.MmsPart
import io.reactivex.Observable

interface GalleryView : SsView<GalleryState> {

    fun optionsItemSelected(): Observable<Int>
    fun screenTouched(): Observable<*>
    fun pageChanged(): Observable<MmsPart>

    fun requestStoragePermission()

}