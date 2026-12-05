package defpackage;

import java.net.UnknownHostException;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wu implements xw0 {
    public final String b;
    public final List c;

    public wu(String str, List list) {
        xv1.f(str, "dnsHostname");
        this.b = str;
        this.c = list;
    }

    @Override // defpackage.xw0
    public final List lookup(String str) throws UnknownHostException {
        xv1.f(str, "hostname");
        String str2 = this.b;
        if (xv1.a(str2, str)) {
            return this.c;
        }
        throw new UnknownHostException(sc0.g("BootstrapDns called for ", str, " instead of ", str2));
    }
}
