package defpackage;

import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vw2 extends l16 {
    public final Method a;
    public final int b;
    public final xj0 c;

    public vw2(Method method, int i, xj0 xj0Var) {
        this.a = method;
        this.b = i;
        this.c = xj0Var;
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        int i = this.b;
        Method method = this.a;
        if (obj == null) {
            throw k06.k(method, i, "Body parameter value must not be null.", new Object[0]);
        }
        try {
            ik3Var.k = (hk3) this.c.convert(obj);
        } catch (IOException e) {
            throw k06.l(method, e, i, "Unable to convert " + obj + " to RequestBody", new Object[0]);
        }
    }
}
