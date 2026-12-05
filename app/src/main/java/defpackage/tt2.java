package defpackage;

import androidx.media3.exoplayer.ima.ImaServerSideAdInsertionUriBuilder;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tt2 {
    public long A;
    public qd1 B;
    public r74 a = new r74(14);
    public qk5 b;
    public final ArrayList c;
    public final ArrayList d;
    public ca4 e;
    public boolean f;
    public oi1 g;
    public boolean h;
    public boolean i;
    public zj0 j;
    public dz k;
    public xw0 l;
    public ProxySelector m;
    public oi1 n;
    public SocketFactory o;
    public SSLSocketFactory p;
    public X509TrustManager q;
    public List r;
    public List s;
    public HostnameVerifier t;
    public p70 u;
    public k66 v;
    public int w;
    public int x;
    public int y;
    public int z;

    public tt2() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.b = new qk5(5);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new ca4(14);
        this.f = true;
        oi1 oi1Var = oi1.T;
        this.g = oi1Var;
        this.h = true;
        this.i = true;
        this.j = zj0.g;
        this.l = xw0.a;
        this.n = oi1Var;
        SocketFactory socketFactory = SocketFactory.getDefault();
        xv1.e(socketFactory, "getDefault()");
        this.o = socketFactory;
        this.r = ut2.u0;
        this.s = ut2.t0;
        this.t = pt2.a;
        this.u = p70.c;
        this.x = ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
        this.y = ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
        this.z = ImaServerSideAdInsertionUriBuilder.DEFAULT_LOAD_VIDEO_TIMEOUT_MS;
        this.A = 1024L;
    }

    public final void a(long j, TimeUnit timeUnit) {
        xv1.f(timeUnit, "unit");
        this.w = kw4.b("timeout", j, timeUnit);
    }

    public final void b(long j, TimeUnit timeUnit) {
        xv1.f(timeUnit, "unit");
        this.x = kw4.b("timeout", j, timeUnit);
    }

    public final void c(xw0 xw0Var) {
        xv1.f(xw0Var, "dns");
        if (!xw0Var.equals(this.l)) {
            this.B = null;
        }
        this.l = xw0Var;
    }

    public final void d(HostnameVerifier hostnameVerifier) {
        if (!hostnameVerifier.equals(this.t)) {
            this.B = null;
        }
        this.t = hostnameVerifier;
    }

    public final void e(long j, TimeUnit timeUnit) {
        xv1.f(timeUnit, "unit");
        this.y = kw4.b("timeout", j, timeUnit);
    }

    public final void f(SSLSocketFactory sSLSocketFactory, X509TrustManager x509TrustManager) {
        if (!sSLSocketFactory.equals(this.p) || !x509TrustManager.equals(this.q)) {
            this.B = null;
        }
        this.p = sSLSocketFactory;
        yy2 yy2Var = yy2.a;
        this.v = yy2.a.b(x509TrustManager);
        this.q = x509TrustManager;
    }
}
