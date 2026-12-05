package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class k50 {
    public static final ArrayList a;
    public static final Object b;

    static {
        k26.e("CastButtonFactory", "The log tag cannot be null or empty.");
        TextUtils.isEmpty(null);
        new ArrayList();
        a = new ArrayList();
        b = new Object();
    }

    public static void a(Context context, zd2 zd2Var) {
        l50 l50VarA;
        k26.c();
        k26.c();
        a72 a72Var = l50.l;
        k26.c();
        jf2 jf2VarB = null;
        try {
            l50VarA = l50.a(context);
        } catch (RuntimeException e) {
            a72 a72Var2 = l50.l;
            Log.e(a72Var2.a, a72Var2.d("Failed to load module from Google Play services. Cast will not work properly. Might due to outdated Google Play services. Ignoring this failure silently.", e));
            l50VarA = null;
        }
        if (l50VarA != null) {
            k26.c();
            try {
                td5 td5Var = (td5) l50VarA.b;
                Parcel parcelB0 = td5Var.B0(1, td5Var.A0());
                Bundle bundle = (Bundle) bj5.a(parcelB0, Bundle.CREATOR);
                parcelB0.recycle();
                jf2VarB = jf2.b(bundle);
            } catch (RemoteException unused) {
                l50.l.b("Unable to call %s on %s.", "getMergedSelectorAsBundle", de5.class.getSimpleName());
            }
            if (jf2VarB != null) {
                zd2Var.setRouteSelector(jf2VarB);
            }
        }
        synchronized (b) {
            a.add(new WeakReference(zd2Var));
        }
        u56.a(t26.CAST_DEFAULT_MEDIA_ROUTER_DIALOG);
    }
}
