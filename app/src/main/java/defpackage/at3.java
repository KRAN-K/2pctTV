package defpackage;

import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class at3 {
    public static final a72 b = new a72("Session", null);
    public final rf5 a;

    public at3(Context context, String str, String str2) {
        rf5 rf5VarI0;
        try {
            rf5VarI0 = jd5.b(context).I0(str, str2, new gh5(this));
        } catch (RemoteException | nm2 unused) {
            jd5.a.b("Unable to call %s on %s.", "newSessionImpl", ae5.class.getSimpleName());
            rf5VarI0 = null;
        }
        this.a = rf5VarI0;
    }

    public final boolean a() {
        k26.c();
        rf5 rf5Var = this.a;
        if (rf5Var != null) {
            try {
                if5 if5Var = (if5) rf5Var;
                Parcel parcelB0 = if5Var.B0(5, if5Var.A0());
                int i = bj5.a;
                boolean z = parcelB0.readInt() != 0;
                parcelB0.recycle();
                return z;
            } catch (RemoteException unused) {
                b.b("Unable to call %s on %s.", "isConnected", rf5.class.getSimpleName());
            }
        }
        return false;
    }

    public final void b(int i) {
        rf5 rf5Var = this.a;
        if (rf5Var == null) {
            return;
        }
        try {
            if5 if5Var = (if5) rf5Var;
            Parcel parcelA0 = if5Var.A0();
            parcelA0.writeInt(i);
            if5Var.C0(13, parcelA0);
        } catch (RemoteException unused) {
            b.b("Unable to call %s on %s.", "notifySessionEnded", rf5.class.getSimpleName());
        }
    }

    public final int c() {
        k26.c();
        rf5 rf5Var = this.a;
        if (rf5Var != null) {
            try {
                if5 if5Var = (if5) rf5Var;
                Parcel parcelB0 = if5Var.B0(17, if5Var.A0());
                int i = parcelB0.readInt();
                parcelB0.recycle();
                if (i >= 211100000) {
                    if5 if5Var2 = (if5) rf5Var;
                    Parcel parcelB1 = if5Var2.B0(18, if5Var2.A0());
                    int i2 = parcelB1.readInt();
                    parcelB1.recycle();
                    return i2;
                }
            } catch (RemoteException unused) {
                b.b("Unable to call %s on %s.", "getSessionStartType", rf5.class.getSimpleName());
            }
        }
        return 0;
    }

    public final zq1 d() {
        rf5 rf5Var = this.a;
        if (rf5Var != null) {
            try {
                if5 if5Var = (if5) rf5Var;
                Parcel parcelB0 = if5Var.B0(1, if5Var.A0());
                zq1 zq1VarB0 = ft2.B0(parcelB0.readStrongBinder());
                parcelB0.recycle();
                return zq1VarB0;
            } catch (RemoteException unused) {
                b.b("Unable to call %s on %s.", "getWrappedObject", rf5.class.getSimpleName());
            }
        }
        return null;
    }
}
