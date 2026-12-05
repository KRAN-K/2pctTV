package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class w9 extends yy2 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = gl0.x() && Build.VERSION.SDK_INT >= 29;
    }

    public w9() {
        int i = 0;
        List listV = yg.v(new jx3[]{(!gl0.x() || Build.VERSION.SDK_INT < 29) ? null : new x9(), new dt0(la.f), new dt0(lh0.a), new dt0(iv.a)});
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = (ArrayList) listV;
        int size = arrayList2.size();
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            if (((jx3) obj).b()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.yy2
    public final k66 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        y9 y9Var = x509TrustManagerExtensions != null ? new y9(x509TrustManager, x509TrustManagerExtensions) : null;
        return y9Var != null ? y9Var : new gt(c(x509TrustManager));
    }

    @Override // defpackage.yy2
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        xv1.f(list, "protocols");
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i);
                i++;
            }
        } while (!((jx3) obj).a(sSLSocket));
        jx3 jx3Var = (jx3) obj;
        if (jx3Var != null) {
            jx3Var.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.yy2
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        do {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
        } while (!((jx3) obj).a(sSLSocket));
        jx3 jx3Var = (jx3) obj;
        if (jx3Var != null) {
            return jx3Var.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.yy2
    public final boolean h(String str) {
        xv1.f(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
