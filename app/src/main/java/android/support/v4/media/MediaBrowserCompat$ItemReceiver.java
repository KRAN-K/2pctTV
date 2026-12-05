package android.support.v4.media;

import android.os.Bundle;
import android.os.Parcelable;
import defpackage.ah2;
import defpackage.lm3;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
class MediaBrowserCompat$ItemReceiver extends lm3 {
    @Override // defpackage.lm3
    public final void d(int i, Bundle bundle) {
        if (bundle != null) {
            bundle = ah2.X(bundle);
        }
        if (i != 0 || bundle == null || !bundle.containsKey("media_item")) {
            throw null;
        }
        Parcelable parcelable = bundle.getParcelable("media_item");
        if (parcelable != null && !(parcelable instanceof MediaBrowserCompat$MediaItem)) {
            throw null;
        }
        throw null;
    }
}
