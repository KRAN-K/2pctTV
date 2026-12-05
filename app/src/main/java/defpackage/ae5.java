package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ae5 extends b85 {
    public final me5 G0(w50 w50Var, zq1 zq1Var, gh5 gh5Var) {
        me5 ge5Var;
        Parcel parcelA0 = A0();
        bj5.c(parcelA0, w50Var);
        bj5.d(parcelA0, zq1Var);
        bj5.d(parcelA0, gh5Var);
        Parcel parcelB0 = B0(3, parcelA0);
        IBinder strongBinder = parcelB0.readStrongBinder();
        int i = je5.f;
        if (strongBinder == null) {
            ge5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastSession");
            ge5Var = iInterfaceQueryLocalInterface instanceof me5 ? (me5) iInterfaceQueryLocalInterface : new ge5(strongBinder, "com.google.android.gms.cast.framework.ICastSession", 2);
        }
        parcelB0.recycle();
        return ge5Var;
    }

    public final ef5 H0(ft2 ft2Var, zq1 zq1Var, zq1 zq1Var2) {
        ef5 af5Var;
        Parcel parcelA0 = A0();
        bj5.d(parcelA0, ft2Var);
        bj5.d(parcelA0, zq1Var);
        bj5.d(parcelA0, zq1Var2);
        Parcel parcelB0 = B0(5, parcelA0);
        IBinder strongBinder = parcelB0.readStrongBinder();
        int i = bf5.f;
        if (strongBinder == null) {
            af5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.IReconnectionService");
            af5Var = iInterfaceQueryLocalInterface instanceof ef5 ? (ef5) iInterfaceQueryLocalInterface : new af5(strongBinder, "com.google.android.gms.cast.framework.IReconnectionService", 2);
        }
        parcelB0.recycle();
        return af5Var;
    }

    public final rf5 I0(String str, String str2, gh5 gh5Var) {
        rf5 if5Var;
        Parcel parcelA0 = A0();
        parcelA0.writeString(str);
        parcelA0.writeString(str2);
        bj5.d(parcelA0, gh5Var);
        Parcel parcelB0 = B0(2, parcelA0);
        IBinder strongBinder = parcelB0.readStrongBinder();
        int i = nf5.f;
        if (strongBinder == null) {
            if5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ISession");
            if5Var = iInterfaceQueryLocalInterface instanceof rf5 ? (rf5) iInterfaceQueryLocalInterface : new if5(strongBinder, "com.google.android.gms.cast.framework.ISession", 2);
        }
        parcelB0.recycle();
        return if5Var;
    }

    public final pv5 J0(ft2 ft2Var, gh5 gh5Var, int i, int i2) {
        pv5 ds5Var;
        Parcel parcelA0 = A0();
        bj5.d(parcelA0, ft2Var);
        bj5.d(parcelA0, gh5Var);
        parcelA0.writeInt(i);
        parcelA0.writeInt(i2);
        parcelA0.writeInt(0);
        parcelA0.writeLong(2097152L);
        parcelA0.writeInt(5);
        parcelA0.writeInt(333);
        parcelA0.writeInt(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
        Parcel parcelB0 = B0(6, parcelA0);
        IBinder strongBinder = parcelB0.readStrongBinder();
        int i3 = au5.f;
        if (strongBinder == null) {
            ds5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ds5Var = iInterfaceQueryLocalInterface instanceof pv5 ? (pv5) iInterfaceQueryLocalInterface : new ds5(strongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", 2);
        }
        parcelB0.recycle();
        return ds5Var;
    }

    public final pv5 K0(ft2 ft2Var, ft2 ft2Var2, gh5 gh5Var, int i, int i2) {
        pv5 ds5Var;
        Parcel parcelA0 = A0();
        bj5.d(parcelA0, ft2Var);
        bj5.d(parcelA0, ft2Var2);
        bj5.d(parcelA0, gh5Var);
        parcelA0.writeInt(i);
        parcelA0.writeInt(i2);
        parcelA0.writeInt(0);
        parcelA0.writeLong(2097152L);
        parcelA0.writeInt(5);
        parcelA0.writeInt(333);
        parcelA0.writeInt(ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS);
        Parcel parcelB0 = B0(7, parcelA0);
        IBinder strongBinder = parcelB0.readStrongBinder();
        int i3 = au5.f;
        if (strongBinder == null) {
            ds5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask");
            ds5Var = iInterfaceQueryLocalInterface instanceof pv5 ? (pv5) iInterfaceQueryLocalInterface : new ds5(strongBinder, "com.google.android.gms.cast.framework.media.internal.IFetchBitmapTask", 2);
        }
        parcelB0.recycle();
        return ds5Var;
    }
}
