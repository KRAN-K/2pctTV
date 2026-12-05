package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ot3 {
    public static final a72 c = new a72("SessionManager", null);
    public final tf5 a;
    public final Context b;

    public ot3(tf5 tf5Var, Context context) {
        this.a = tf5Var;
        this.b = context;
    }

    public final void a(pt3 pt3Var) {
        k26.c();
        try {
            tf5 tf5Var = this.a;
            hh5 hh5Var = new hh5(pt3Var);
            Parcel parcelA0 = tf5Var.A0();
            bj5.d(parcelA0, hh5Var);
            tf5Var.C0(2, parcelA0);
        } catch (RemoteException unused) {
            c.b("Unable to call %s on %s.", "addSessionManagerListener", tf5.class.getSimpleName());
        }
    }

    public final void b(boolean z) {
        a72 a72Var = c;
        k26.c();
        try {
            a72Var.d("End session for %s", this.b.getPackageName());
            tf5 tf5Var = this.a;
            Parcel parcelA0 = tf5Var.A0();
            int i = bj5.a;
            parcelA0.writeInt(1);
            parcelA0.writeInt(z ? 1 : 0);
            tf5Var.C0(6, parcelA0);
        } catch (RemoteException unused) {
            a72Var.b("Unable to call %s on %s.", "endCurrentSession", tf5.class.getSimpleName());
        }
    }

    public final y50 c() {
        k26.c();
        at3 at3VarD = d();
        if (at3VarD == null || !(at3VarD instanceof y50)) {
            return null;
        }
        return (y50) at3VarD;
    }

    public final at3 d() {
        k26.c();
        try {
            tf5 tf5Var = this.a;
            Parcel parcelB0 = tf5Var.B0(1, tf5Var.A0());
            zq1 zq1VarB0 = ft2.B0(parcelB0.readStrongBinder());
            parcelB0.recycle();
            return (at3) ft2.C0(zq1VarB0);
        } catch (RemoteException unused) {
            c.b("Unable to call %s on %s.", "getWrappedCurrentSession", tf5.class.getSimpleName());
            return null;
        }
    }

    public final void e(pt3 pt3Var) {
        k26.c();
        if (pt3Var == null) {
            return;
        }
        try {
            tf5 tf5Var = this.a;
            hh5 hh5Var = new hh5(pt3Var);
            Parcel parcelA0 = tf5Var.A0();
            bj5.d(parcelA0, hh5Var);
            tf5Var.C0(3, parcelA0);
        } catch (RemoteException unused) {
            c.b("Unable to call %s on %s.", "removeSessionManagerListener", tf5.class.getSimpleName());
        }
    }
}
