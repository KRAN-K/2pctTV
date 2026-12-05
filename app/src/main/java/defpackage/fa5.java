package defpackage;

import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fa5 {
    public final /* synthetic */ y50 a;

    public fa5(y50 y50Var) {
        this.a = y50Var;
    }

    public final void a() {
        y50 y50Var = this.a;
        me5 me5Var = y50Var.e;
        if (me5Var == null) {
            return;
        }
        try {
            sj3 sj3Var = y50Var.j;
            if (sj3Var != null) {
                sj3Var.w();
            }
            ge5 ge5Var = (ge5) me5Var;
            Parcel parcelA0 = ge5Var.A0();
            int i = bj5.a;
            parcelA0.writeInt(0);
            ge5Var.C0(1, parcelA0);
        } catch (RemoteException unused) {
            y50.m.b("Unable to call %s on %s.", "onConnected", me5.class.getSimpleName());
        }
        f34 f34Var = y50Var.l;
        if (f34Var != null) {
            qc0.z((qc0) f34Var.S, new nk6(new ne1(3, 19)));
        }
    }
}
