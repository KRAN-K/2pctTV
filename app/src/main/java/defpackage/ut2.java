package defpackage;

import java.net.ProxySelector;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ut2 implements Cloneable, lz {
    public static final List t0 = kw4.k(ed3.HTTP_2, ed3.HTTP_1_1);
    public static final List u0 = kw4.k(bh0.e, bh0.g);
    public final r74 R;
    public final qk5 S;
    public final List T;
    public final List U;
    public final ca4 V;
    public final boolean W;
    public final oi1 X;
    public final boolean Y;
    public final boolean Z;
    public final zj0 a0;
    public final dz b0;
    public final xw0 c0;
    public final ProxySelector d0;
    public final oi1 e0;
    public final SocketFactory f0;
    public final SSLSocketFactory g0;
    public final X509TrustManager h0;
    public final List i0;
    public final List j0;
    public final HostnameVerifier k0;
    public final p70 l0;
    public final k66 m0;
    public final int n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public final long r0;
    public final qd1 s0;

    public ut2(tt2 tt2Var) throws NoSuchAlgorithmException, KeyStoreException {
        this.R = tt2Var.a;
        this.S = tt2Var.b;
        this.T = kw4.w(tt2Var.c);
        this.U = kw4.w(tt2Var.d);
        this.V = tt2Var.e;
        this.W = tt2Var.f;
        this.X = tt2Var.g;
        this.Y = tt2Var.h;
        this.Z = tt2Var.i;
        this.a0 = tt2Var.j;
        this.b0 = tt2Var.k;
        this.c0 = tt2Var.l;
        ProxySelector proxySelector = tt2Var.m;
        proxySelector = proxySelector == null ? ProxySelector.getDefault() : proxySelector;
        this.d0 = proxySelector == null ? us2.a : proxySelector;
        this.e0 = tt2Var.n;
        this.f0 = tt2Var.o;
        List list = tt2Var.r;
        this.i0 = list;
        this.j0 = tt2Var.s;
        this.k0 = tt2Var.t;
        this.n0 = tt2Var.w;
        this.o0 = tt2Var.x;
        this.p0 = tt2Var.y;
        this.q0 = tt2Var.z;
        this.r0 = tt2Var.A;
        qd1 qd1Var = tt2Var.B;
        this.s0 = qd1Var == null ? new qd1(25) : qd1Var;
        if (list != null && list.isEmpty()) {
            this.g0 = null;
            this.m0 = null;
            this.h0 = null;
            this.l0 = p70.c;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.g0 = null;
                this.m0 = null;
                this.h0 = null;
                this.l0 = p70.c;
                break;
            }
            if (((bh0) it.next()).a) {
                SSLSocketFactory sSLSocketFactory = tt2Var.p;
                if (sSLSocketFactory == null) {
                    yy2 yy2Var = yy2.a;
                    X509TrustManager x509TrustManagerN = yy2.a.n();
                    this.h0 = x509TrustManagerN;
                    this.g0 = yy2.a.m(x509TrustManagerN);
                    k66 k66VarB = yy2.a.b(x509TrustManagerN);
                    this.m0 = k66VarB;
                    p70 p70Var = tt2Var.u;
                    p70Var.getClass();
                    this.l0 = xv1.a(p70Var.b, k66VarB) ? p70Var : new p70(p70Var.a, k66VarB);
                    break;
                }
                this.g0 = sSLSocketFactory;
                k66 k66Var = tt2Var.v;
                xv1.c(k66Var);
                this.m0 = k66Var;
                X509TrustManager x509TrustManager = tt2Var.q;
                xv1.c(x509TrustManager);
                this.h0 = x509TrustManager;
                p70 p70Var2 = tt2Var.u;
                p70Var2.getClass();
                this.l0 = xv1.a(p70Var2.b, k66Var) ? p70Var2 : new p70(p70Var2.a, k66Var);
                break;
            }
        }
        X509TrustManager x509TrustManager2 = this.h0;
        k66 k66Var2 = this.m0;
        SSLSocketFactory sSLSocketFactory2 = this.g0;
        List list2 = this.U;
        List list3 = this.T;
        xv1.d(list3, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list3.contains(null)) {
            throw new IllegalStateException(("Null interceptor: " + list3).toString());
        }
        xv1.d(list2, "null cannot be cast to non-null type kotlin.collections.List<okhttp3.Interceptor?>");
        if (list2.contains(null)) {
            throw new IllegalStateException(("Null network interceptor: " + list2).toString());
        }
        List list4 = this.i0;
        if (list4 == null || !list4.isEmpty()) {
            Iterator it2 = list4.iterator();
            while (it2.hasNext()) {
                if (((bh0) it2.next()).a) {
                    if (sSLSocketFactory2 == null) {
                        throw new IllegalStateException("sslSocketFactory == null");
                    }
                    if (k66Var2 == null) {
                        throw new IllegalStateException("certificateChainCleaner == null");
                    }
                    if (x509TrustManager2 == null) {
                        throw new IllegalStateException("x509TrustManager == null");
                    }
                    return;
                }
            }
        }
        if (sSLSocketFactory2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (k66Var2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (x509TrustManager2 != null) {
            throw new IllegalStateException("Check failed.");
        }
        if (!xv1.a(this.l0, p70.c)) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final tt2 a() {
        tt2 tt2Var = new tt2();
        tt2Var.a = this.R;
        tt2Var.b = this.S;
        oc0.F(this.T, tt2Var.c);
        oc0.F(this.U, tt2Var.d);
        tt2Var.e = this.V;
        tt2Var.f = this.W;
        tt2Var.g = this.X;
        tt2Var.h = this.Y;
        tt2Var.i = this.Z;
        tt2Var.j = this.a0;
        tt2Var.k = this.b0;
        tt2Var.l = this.c0;
        tt2Var.m = this.d0;
        tt2Var.n = this.e0;
        tt2Var.o = this.f0;
        tt2Var.p = this.g0;
        tt2Var.q = this.h0;
        tt2Var.r = this.i0;
        tt2Var.s = this.j0;
        tt2Var.t = this.k0;
        tt2Var.u = this.l0;
        tt2Var.v = this.m0;
        tt2Var.w = this.n0;
        tt2Var.x = this.o0;
        tt2Var.y = this.p0;
        tt2Var.z = this.q0;
        tt2Var.A = this.r0;
        tt2Var.B = this.s0;
        return tt2Var;
    }

    public final gg3 b(dk3 dk3Var) {
        xv1.f(dk3Var, "request");
        return new gg3(this, dk3Var);
    }

    public final Object clone() {
        return super.clone();
    }

    public ut2() {
        this(new tt2());
    }
}
