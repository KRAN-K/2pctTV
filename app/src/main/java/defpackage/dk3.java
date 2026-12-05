package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class dk3 {
    public final cq1 a;
    public final String b;
    public final sk1 c;
    public final hk3 d;
    public final Map e;
    public ez f;

    public dk3(cq1 cq1Var, String str, sk1 sk1Var, hk3 hk3Var, Map map) {
        xv1.f(cq1Var, "url");
        xv1.f(str, "method");
        this.a = cq1Var;
        this.b = str;
        this.c = sk1Var;
        this.d = hk3Var;
        this.e = map;
    }

    public final String a(String str) {
        xv1.f(str, "name");
        return this.c.d(str);
    }

    public final ck3 b() {
        ck3 ck3Var = new ck3();
        ck3Var.e = new LinkedHashMap();
        ck3Var.a = this.a;
        ck3Var.b = this.b;
        ck3Var.d = this.d;
        Map map = this.e;
        ck3Var.e = map.isEmpty() ? new LinkedHashMap() : q82.n(map);
        ck3Var.c = this.c.f();
        return ck3Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        sk1 sk1Var = this.c;
        if (sk1Var.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : sk1Var) {
                int i2 = i + 1;
                if (i < 0) {
                    jc0.A();
                    throw null;
                }
                qw2 qw2Var = (qw2) obj;
                String str = (String) qw2Var.R;
                String str2 = (String) qw2Var.S;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        String string = sb.toString();
        xv1.e(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
