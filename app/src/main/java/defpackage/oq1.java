package defpackage;

import android.os.Bundle;
import android.os.IInterface;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface oq1 extends IInterface {
    void R(Bundle bundle);

    void S(ArrayList arrayList);

    void d0(CharSequence charSequence);

    void g0();

    void i0(MediaMetadataCompat mediaMetadataCompat);

    void w0(PlaybackStateCompat playbackStateCompat);

    void y0(ParcelableVolumeInfo parcelableVolumeInfo);
}
