package defpackage;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class nq2 {
    public static final String a;

    static {
        String strE = z62.e("NetworkStateTracker");
        xv1.e(strE, "tagWithPrefix(\"NetworkStateTracker\")");
        a = strE;
    }

    public static final kq2 a(ConnectivityManager connectivityManager) {
        boolean zB;
        xv1.f(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        try {
            NetworkCapabilities networkCapabilitiesA = cq2.a(connectivityManager, dq2.a(connectivityManager));
            zB = networkCapabilitiesA != null ? cq2.b(networkCapabilitiesA, 16) : false;
        } catch (SecurityException e) {
            z62.d().b(a, "Unable to validate active network", e);
        }
        return new kq2(z, zB, connectivityManager.isActiveNetworkMetered(), (activeNetworkInfo == null || activeNetworkInfo.isRoaming()) ? false : true);
    }
}
