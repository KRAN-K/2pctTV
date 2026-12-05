package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l8 {
    public final xw0 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final p70 e;
    public final oi1 f;
    public final ProxySelector g;
    public final cq1 h;
    public final List i;
    public final List j;

    public l8(String str, int i, xw0 xw0Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, p70 p70Var, oi1 oi1Var, List list, List list2, ProxySelector proxySelector) {
        xv1.f(str, "uriHost");
        xv1.f(xw0Var, "dns");
        xv1.f(socketFactory, "socketFactory");
        xv1.f(oi1Var, "proxyAuthenticator");
        xv1.f(list, "protocols");
        xv1.f(list2, "connectionSpecs");
        xv1.f(proxySelector, "proxySelector");
        this.a = xw0Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = p70Var;
        this.f = oi1Var;
        this.g = proxySelector;
        bq1 bq1Var = new bq1();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            bq1Var.a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            bq1Var.a = "https";
        }
        String strC = ye6.c(hl0.E(0, str, 0, 7));
        if (strC == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        bq1Var.d = strC;
        if (1 > i || i >= 65536) {
            throw new IllegalArgumentException(cd2.l(i, "unexpected port: ").toString());
        }
        bq1Var.e = i;
        this.h = bq1Var.c();
        this.i = kw4.w(list);
        this.j = kw4.w(list2);
    }

    public final boolean a(l8 l8Var) {
        xv1.f(l8Var, "that");
        return xv1.a(this.a, l8Var.a) && xv1.a(this.f, l8Var.f) && xv1.a(this.i, l8Var.i) && xv1.a(this.j, l8Var.j) && xv1.a(this.g, l8Var.g) && xv1.a(this.c, l8Var.c) && xv1.a(this.d, l8Var.d) && xv1.a(this.e, l8Var.e) && this.h.e == l8Var.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l8)) {
            return false;
        }
        l8 l8Var = (l8) obj;
        return xv1.a(this.h, l8Var.h) && a(l8Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + cd2.i(this.j, cd2.i(this.i, (this.f.hashCode() + ((this.a.hashCode() + sc0.c(527, 31, this.h.i)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        cq1 cq1Var = this.h;
        sb.append(cq1Var.d);
        sb.append(':');
        sb.append(cq1Var.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
