package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ja extends yy2 {
    public static final boolean e;
    public final ArrayList c;
    public final l65 d;

    static {
        boolean z = false;
        if (gl0.x() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public ja() throws NoSuchMethodException {
        uz3 uz3Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            uz3Var = new uz3(cls);
        } catch (Exception e2) {
            yy2.a.getClass();
            yy2.i("unable to load android socket classes", 5, e2);
            uz3Var = null;
        }
        int i = 0;
        List listV = yg.v(new jx3[]{uz3Var, new dt0(la.f), new dt0(lh0.a), new dt0(iv.a)});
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
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new l65(method3, method2, method, 8);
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
    public final xk4 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new ia(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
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
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        xv1.f(inetSocketAddress, "address");
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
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
    public final Object g() {
        l65 l65Var = this.d;
        l65Var.getClass();
        Method method = (Method) l65Var.S;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                Method method2 = (Method) l65Var.T;
                xv1.c(method2);
                method2.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.yy2
    public final boolean h(String str) {
        xv1.f(str, "hostname");
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.yy2
    public final void k(Object obj, String str) {
        xv1.f(str, "message");
        l65 l65Var = this.d;
        l65Var.getClass();
        if (obj != null) {
            try {
                Method method = (Method) l65Var.U;
                xv1.c(method);
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        yy2.j(this, str, 4);
    }
}
