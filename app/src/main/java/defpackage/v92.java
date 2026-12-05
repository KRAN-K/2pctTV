package defpackage;

import android.graphics.Bitmap;
import android.media.MediaDescription;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaBrowserCompat$MediaItem;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.MediaSessionCompat$Token;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Log;
import androidx.media3.ui.DefaultTimeBar;
import androidx.versionedparcelable.ParcelImpl;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class v92 implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ v92(int i) {
        this.a = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        Bundle bundle;
        switch (this.a) {
            case 0:
                w92 w92Var = new w92(parcel);
                w92Var.R = ((Integer) parcel.readValue(w92.class.getClassLoader())).intValue();
                return w92Var;
            case 1:
                return new la2(parcel);
            case 2:
                return new MediaBrowserCompat$MediaItem(parcel);
            case 3:
                Object objCreateFromParcel = MediaDescription.CREATOR.createFromParcel(parcel);
                Object objA = null;
                if (objCreateFromParcel != null) {
                    MediaDescription mediaDescription = (MediaDescription) objCreateFromParcel;
                    String strG = zb2.g(mediaDescription);
                    CharSequence charSequenceI = zb2.i(mediaDescription);
                    CharSequence charSequenceH = zb2.h(mediaDescription);
                    CharSequence charSequenceC = zb2.c(mediaDescription);
                    Bitmap bitmapE = zb2.e(mediaDescription);
                    Uri uriF = zb2.f(mediaDescription);
                    Bundle bundleD = zb2.d(mediaDescription);
                    if (bundleD == null) {
                        bundleD = null;
                    } else {
                        zg2.a(bundleD);
                        try {
                            bundleD.isEmpty();
                        } catch (BadParcelableException unused) {
                            Log.e("MediaSessionCompat", "Could not unparcel the data.");
                            bundleD = null;
                        }
                    }
                    if (bundleD != null) {
                        bundleD = new Bundle(bundleD);
                    }
                    if (bundleD != null) {
                        Uri uri = (Uri) bundleD.getParcelable("android.support.v4.media.description.MEDIA_URI");
                        if (uri == null) {
                            bundle = bundleD;
                        } else if (bundleD.containsKey("android.support.v4.media.description.NULL_BUNDLE_FLAG") && bundleD.size() == 2) {
                            bundle = null;
                        } else {
                            bundleD.remove("android.support.v4.media.description.MEDIA_URI");
                            bundleD.remove("android.support.v4.media.description.NULL_BUNDLE_FLAG");
                            bundle = bundleD;
                        }
                        objA = uri;
                    } else {
                        bundle = bundleD;
                    }
                    if (objA == null) {
                        objA = bc2.a(mediaDescription);
                    }
                    dc2 dc2Var = new dc2(strG, charSequenceI, charSequenceH, charSequenceC, bitmapE, uriF, bundle, objA);
                    dc2Var.Z = mediaDescription;
                    objA = dc2Var;
                    break;
                }
                objA.getClass();
                return objA;
            case 4:
                return MediaDescriptionCompat.d(MediaDescription.CREATOR.createFromParcel(parcel));
            case 5:
                return new ed2(parcel);
            case 6:
                return new MediaMetadataCompat(parcel);
            case 7:
                return new wg2(parcel);
            case 8:
                return new MediaSessionCompat$QueueItem(parcel);
            case 9:
                xg2 xg2Var = new xg2();
                xg2Var.R = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
                return xg2Var;
            case 10:
                Parcelable parcelable = parcel.readParcelable(null);
                parcelable.getClass();
                return new yg2(parcelable, null);
            case 11:
                return new MediaSessionCompat$Token(parcel.readParcelable(null), null);
            case 12:
                return new zk2(parcel);
            case 13:
                return new bm2(parcel);
            case 14:
                return om2.d(parcel.readInt(), parcel.readInt());
            case 15:
                return new wm2(parcel);
            case 16:
                return new hn2(parcel);
            case 17:
                return new in2(parcel);
            case 18:
                xp2 xp2Var = new xp2(parcel);
                xp2Var.R = parcel.readInt();
                return xp2Var;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new ParcelImpl(parcel);
            case 20:
                gx2 gx2Var = new gx2();
                gx2Var.R = parcel.readInt();
                gx2Var.T = parcel.readInt();
                gx2Var.U = parcel.readInt();
                gx2Var.V = parcel.readInt();
                gx2Var.S = parcel.readInt();
                return gx2Var;
            case 21:
                ParcelableVolumeInfo parcelableVolumeInfo = new ParcelableVolumeInfo();
                parcelableVolumeInfo.R = parcel.readInt();
                parcelableVolumeInfo.T = parcel.readInt();
                parcelableVolumeInfo.U = parcel.readInt();
                parcelableVolumeInfo.V = parcel.readInt();
                parcelableVolumeInfo.S = parcel.readInt();
                return parcelableVolumeInfo;
            case 22:
                return new ny2(parcel);
            case 23:
                return new nz2(parcel);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new PlaybackStateCompat(parcel);
            case 25:
                return new mz2(parcel);
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new va3(parcel);
            case 27:
                return new wa3(parcel);
            case 28:
                return new vf3(parcel.readFloat(), parcel.readInt());
            default:
                return new RatingCompat(parcel.readFloat(), parcel.readInt());
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        switch (this.a) {
            case 0:
                return new w92[i];
            case 1:
                return new la2[i];
            case 2:
                return new MediaBrowserCompat$MediaItem[i];
            case 3:
                return new dc2[i];
            case 4:
                return new MediaDescriptionCompat[i];
            case 5:
                return new ed2[i];
            case 6:
                return new MediaMetadataCompat[i];
            case 7:
                return new wg2[i];
            case 8:
                return new MediaSessionCompat$QueueItem[i];
            case 9:
                return new xg2[i];
            case 10:
                return new yg2[i];
            case 11:
                return new MediaSessionCompat$Token[i];
            case 12:
                return new zk2[i];
            case 13:
                return new bm2[i];
            case 14:
                return new om2[i];
            case 15:
                return new wm2[i];
            case 16:
                return new hn2[i];
            case 17:
                return new in2[i];
            case 18:
                return new xp2[i];
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return new ParcelImpl[i];
            case 20:
                return new gx2[i];
            case 21:
                return new ParcelableVolumeInfo[i];
            case 22:
                return new ny2[i];
            case 23:
                return new nz2[i];
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new PlaybackStateCompat[i];
            case 25:
                return new mz2[i];
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return new va3[i];
            case 27:
                return new wa3[i];
            case 28:
                return new vf3[i];
            default:
                return new RatingCompat[i];
        }
    }
}
