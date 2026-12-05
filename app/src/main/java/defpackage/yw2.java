package defpackage;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yw2 extends l16 {
    public final /* synthetic */ int a;
    public final Method b;
    public final int c;

    public /* synthetic */ yw2(Method method, int i, int i2) {
        this.a = i2;
        this.b = method;
        this.c = i;
    }

    @Override // defpackage.l16
    public final void e(ik3 ik3Var, Object obj) {
        switch (this.a) {
            case 0:
                sk1 sk1Var = (sk1) obj;
                if (sk1Var == null) {
                    throw k06.k(this.b, this.c, "Headers parameter must not be null.", new Object[0]);
                }
                rk1 rk1Var = ik3Var.f;
                rk1Var.getClass();
                int size = sk1Var.size();
                for (int i = 0; i < size; i++) {
                    rk1Var.c(sk1Var.e(i), sk1Var.h(i));
                }
                return;
            default:
                if (obj == null) {
                    throw k06.k(this.b, this.c, "@Url parameter is null.", new Object[0]);
                }
                ik3Var.c = obj.toString();
                return;
        }
    }
}
