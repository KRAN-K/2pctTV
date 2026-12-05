package defpackage;

import android.os.IBinder;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hr5 extends b85 {
    public final IBinder G0(ft2 ft2Var) {
        Parcel parcelA0 = A0();
        parcelA0.writeString("h.3.2.2/n.android.3.2.2");
        nq5.b(parcelA0, ft2Var);
        Parcel parcelE0 = E0(2, parcelA0);
        IBinder strongBinder = parcelE0.readStrongBinder();
        parcelE0.recycle();
        return strongBinder;
    }
}
