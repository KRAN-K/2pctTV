package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class zw2 extends l16 {
    public final /* synthetic */ int a = 0;
    public final Method b;
    public final int c;
    public final xj0 d;
    public final Object e;

    public zw2(Method method, int i, xj0 xj0Var, String str) {
        this.b = method;
        this.c = i;
        this.d = xj0Var;
        this.e = str;
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        switch (this.a) {
            case 0:
                if (obj == null) {
                    return;
                }
                try {
                    ik3Var.c((sk1) this.e, (hk3) this.d.convert(obj));
                    return;
                } catch (IOException e) {
                    throw k06.k(this.b, this.c, "Unable to convert " + obj + " to RequestBody", e);
                }
            default:
                Map map = (Map) obj;
                int i = this.c;
                Method method = this.b;
                if (map == null) {
                    throw k06.k(method, i, "Part map was null.", new Object[0]);
                }
                for (Map.Entry entry : map.entrySet()) {
                    String str = (String) entry.getKey();
                    if (str == null) {
                        throw k06.k(method, i, "Part map contained null key.", new Object[0]);
                    }
                    Object value = entry.getValue();
                    if (value == null) {
                        throw k06.k(method, i, cd2.p("Part map contained null value for key '", str, "'."), new Object[0]);
                    }
                    ik3Var.c(zc6.g("Content-Disposition", cd2.p("form-data; name=\"", str, "\""), "Content-Transfer-Encoding", (String) this.e), (hk3) this.d.convert(value));
                }
                return;
        }
    }

    public zw2(Method method, int i, sk1 sk1Var, xj0 xj0Var) {
        this.b = method;
        this.c = i;
        this.e = sk1Var;
        this.d = xj0Var;
    }
}
