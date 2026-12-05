package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nn3 {
    public final l8 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public nn3(l8 l8Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        xv1.f(inetSocketAddress, "socketAddress");
        this.a = l8Var;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nn3)) {
            return false;
        }
        nn3 nn3Var = (nn3) obj;
        return xv1.a(nn3Var.a, this.a) && xv1.a(nn3Var.b, this.b) && xv1.a(nn3Var.c, this.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}
