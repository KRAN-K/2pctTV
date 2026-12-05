package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class dq2 {
    public static final Network a(ConnectivityManager connectivityManager) {
        xv1.f(connectivityManager, "<this>");
        return connectivityManager.getActiveNetwork();
    }
}
