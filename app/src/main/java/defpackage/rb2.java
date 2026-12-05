package defpackage;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat$QueueItem;
import android.support.v4.media.session.ParcelableVolumeInfo;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rb2 extends Binder implements oq1 {
    public final WeakReference e;

    public rb2(ke2 ke2Var) {
        attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        this.e = new WeakReference(ke2Var);
    }

    @Override // defpackage.oq1
    public final void R(Bundle bundle) {
        throw new AssertionError();
    }

    @Override // defpackage.oq1
    public final void S(ArrayList arrayList) {
        throw new AssertionError();
    }

    @Override // defpackage.oq1
    public final void d0(CharSequence charSequence) {
        throw new AssertionError();
    }

    @Override // defpackage.oq1
    public final void g0() {
        throw new AssertionError();
    }

    @Override // defpackage.oq1
    public final void i0(MediaMetadataCompat mediaMetadataCompat) {
        throw new AssertionError();
    }

    @Override // android.os.Binder
    public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
        if (i >= 1 && i <= 16777215) {
            parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
        }
        if (i == 1598968902) {
            parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
            return true;
        }
        WeakReference weakReference = this.e;
        switch (i) {
            case 1:
                String string = parcel.readString();
                Bundle bundle = (Bundle) s55.a(parcel, Bundle.CREATOR);
                ke2 ke2Var = (ke2) weakReference.get();
                if (ke2Var != null) {
                    ke2Var.e(1, string, bundle);
                }
                return true;
            case 2:
                g0();
                return true;
            case 3:
                w0((PlaybackStateCompat) s55.a(parcel, PlaybackStateCompat.CREATOR));
                return true;
            case 4:
                i0((MediaMetadataCompat) s55.a(parcel, MediaMetadataCompat.CREATOR));
                return true;
            case 5:
                S(parcel.createTypedArrayList(MediaSessionCompat$QueueItem.CREATOR));
                return true;
            case 6:
                d0((CharSequence) s55.a(parcel, TextUtils.CHAR_SEQUENCE_CREATOR));
                return true;
            case 7:
                R((Bundle) s55.a(parcel, Bundle.CREATOR));
                return true;
            case 8:
                y0((ParcelableVolumeInfo) s55.a(parcel, ParcelableVolumeInfo.CREATOR));
                return true;
            case 9:
                int i3 = parcel.readInt();
                ke2 ke2Var2 = (ke2) weakReference.get();
                if (ke2Var2 != null) {
                    ke2Var2.e(9, Integer.valueOf(i3), null);
                    return true;
                }
                return true;
            case 10:
                parcel.readInt();
                return true;
            case 11:
                boolean z = parcel.readInt() != 0;
                ke2 ke2Var3 = (ke2) weakReference.get();
                if (ke2Var3 != null) {
                    ke2Var3.e(11, Boolean.valueOf(z), null);
                    return true;
                }
                return true;
            case 12:
                int i4 = parcel.readInt();
                ke2 ke2Var4 = (ke2) weakReference.get();
                if (ke2Var4 != null) {
                    ke2Var4.e(12, Integer.valueOf(i4), null);
                    return true;
                }
                return true;
            case 13:
                ke2 ke2Var5 = (ke2) weakReference.get();
                if (ke2Var5 != null) {
                    ke2Var5.e(13, null, null);
                    return true;
                }
                return true;
            default:
                return super.onTransact(i, parcel, parcel2, i2);
        }
    }

    @Override // defpackage.oq1
    public final void w0(PlaybackStateCompat playbackStateCompat) {
        ke2 ke2Var = (ke2) this.e.get();
        if (ke2Var != null) {
            ke2Var.e(2, playbackStateCompat, null);
        }
    }

    @Override // defpackage.oq1
    public final void y0(ParcelableVolumeInfo parcelableVolumeInfo) {
        throw new AssertionError();
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return this;
    }
}
