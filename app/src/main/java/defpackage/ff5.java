package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.gms.cast.CastDevice;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ff5 extends kf2 {
    public static final a72 b = new a72("MediaRouterCallback", null);
    public final ne5 a;

    public ff5(ne5 ne5Var) {
        k26.h(ne5Var);
        this.a = ne5Var;
    }

    @Override // defpackage.kf2
    public final void d(tf2 tf2Var) {
        try {
            ne5 ne5Var = this.a;
            String str = tf2Var.c;
            Bundle bundle = tf2Var.r;
            Parcel parcelA0 = ne5Var.A0();
            parcelA0.writeString(str);
            bj5.c(parcelA0, bundle);
            ne5Var.C0(1, parcelA0);
        } catch (RemoteException unused) {
            b.b("Unable to call %s on %s.", "onRouteAdded", ne5.class.getSimpleName());
        }
    }

    @Override // defpackage.kf2
    public final void e(tf2 tf2Var) {
        try {
            ne5 ne5Var = this.a;
            String str = tf2Var.c;
            Bundle bundle = tf2Var.r;
            Parcel parcelA0 = ne5Var.A0();
            parcelA0.writeString(str);
            bj5.c(parcelA0, bundle);
            ne5Var.C0(2, parcelA0);
        } catch (RemoteException unused) {
            b.b("Unable to call %s on %s.", "onRouteChanged", ne5.class.getSimpleName());
        }
    }

    @Override // defpackage.kf2
    public final void f(tf2 tf2Var) {
        try {
            ne5 ne5Var = this.a;
            String str = tf2Var.c;
            Bundle bundle = tf2Var.r;
            Parcel parcelA0 = ne5Var.A0();
            parcelA0.writeString(str);
            bj5.c(parcelA0, bundle);
            ne5Var.C0(3, parcelA0);
        } catch (RemoteException unused) {
            b.b("Unable to call %s on %s.", "onRouteRemoved", ne5.class.getSimpleName());
        }
    }

    @Override // defpackage.kf2
    public final void h(vf2 vf2Var, tf2 tf2Var, int i) {
        CastDevice castDeviceD;
        String str;
        CastDevice castDeviceD2;
        ne5 ne5Var = this.a;
        Integer numValueOf = Integer.valueOf(i);
        String str2 = tf2Var.c;
        a72 a72Var = b;
        a72Var.d("onRouteSelected with reason = %d, routeId = %s", numValueOf, str2);
        if (tf2Var.k != 1) {
            return;
        }
        if (str2 == null) {
            str = str2;
            break;
        }
        try {
            if (str2.endsWith("-groupRoute") && (castDeviceD = CastDevice.d(tf2Var.r)) != null) {
                String strSubstring = castDeviceD.R;
                if (strSubstring.startsWith("__cast_nearby__")) {
                    strSubstring = strSubstring.substring(16);
                }
                Iterator it = vf2.f().iterator();
                while (true) {
                    if (it.hasNext()) {
                        tf2 tf2Var2 = (tf2) it.next();
                        str = tf2Var2.c;
                        if (str != null && !str.endsWith("-groupRoute") && (castDeviceD2 = CastDevice.d(tf2Var2.r)) != null) {
                            String strSubstring2 = castDeviceD2.R;
                            if (strSubstring2.startsWith("__cast_nearby__")) {
                                strSubstring2 = strSubstring2.substring(16);
                            }
                            if (TextUtils.equals(strSubstring2, strSubstring)) {
                                a72Var.a("routeId is changed from %s to %s", str2, str);
                                break;
                            }
                        }
                    }
                }
            }
            str = str2;
            break;
        } catch (RemoteException unused) {
            a72Var.b("Unable to call %s on %s.", "onRouteSelected", ne5.class.getSimpleName());
            return;
        }
        Parcel parcelB0 = ne5Var.B0(7, ne5Var.A0());
        int i2 = parcelB0.readInt();
        parcelB0.recycle();
        if (i2 < 220400000) {
            Bundle bundle = tf2Var.r;
            Parcel parcelA0 = ne5Var.A0();
            parcelA0.writeString(str);
            bj5.c(parcelA0, bundle);
            ne5Var.C0(4, parcelA0);
            return;
        }
        Bundle bundle2 = tf2Var.r;
        Parcel parcelA1 = ne5Var.A0();
        parcelA1.writeString(str);
        parcelA1.writeString(str2);
        bj5.c(parcelA1, bundle2);
        ne5Var.C0(8, parcelA1);
    }

    @Override // defpackage.kf2
    public final void j(vf2 vf2Var, tf2 tf2Var, int i) {
        Integer numValueOf = Integer.valueOf(i);
        String str = tf2Var.c;
        a72 a72Var = b;
        a72Var.d("onRouteUnselected with reason = %d, routeId = %s", numValueOf, str);
        if (tf2Var.k != 1) {
            a72Var.a("skip route unselection for non-cast route", new Object[0]);
            return;
        }
        try {
            ne5 ne5Var = this.a;
            Bundle bundle = tf2Var.r;
            Parcel parcelA0 = ne5Var.A0();
            parcelA0.writeString(str);
            bj5.c(parcelA0, bundle);
            parcelA0.writeInt(i);
            ne5Var.C0(6, parcelA0);
        } catch (RemoteException unused) {
            a72Var.b("Unable to call %s on %s.", "onRouteUnselected", ne5.class.getSimpleName());
        }
    }
}
