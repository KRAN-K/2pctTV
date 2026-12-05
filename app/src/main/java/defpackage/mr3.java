package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mr3 {
    public final /* synthetic */ int a;
    public final List b;
    public final dj4[] c;

    public mr3(List list, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = list;
                this.c = new dj4[list.size()];
                break;
            default:
                this.b = list;
                this.c = new dj4[list.size()];
                break;
        }
    }

    public void a(long j, jx2 jx2Var) {
        if (jx2Var.a() < 9) {
            return;
        }
        int iG = jx2Var.g();
        int iG2 = jx2Var.g();
        int iU = jx2Var.u();
        if (iG == 434 && iG2 == 1195456820 && iU == 3) {
            j66.b(j, jx2Var, this.c);
        }
    }

    public final void b(w71 w71Var, cl4 cl4Var) {
        switch (this.a) {
            case 0:
                int i = 0;
                while (true) {
                    dj4[] dj4VarArr = this.c;
                    if (i < dj4VarArr.length) {
                        cl4Var.a();
                        cl4Var.b();
                        dj4 dj4VarZ = w71Var.z(cl4Var.d, 3);
                        mc1 mc1Var = (mc1) this.b.get(i);
                        String str = mc1Var.m;
                        r26.b("Invalid closed caption MIME type provided: " + str, "application/cea-608".equals(str) || "application/cea-708".equals(str));
                        String str2 = mc1Var.a;
                        if (str2 == null) {
                            cl4Var.b();
                            str2 = cl4Var.e;
                        }
                        lc1 lc1Var = new lc1();
                        lc1Var.a = str2;
                        lc1Var.l = nl2.n(str);
                        lc1Var.e = mc1Var.e;
                        lc1Var.d = mc1Var.d;
                        lc1Var.E = mc1Var.F;
                        lc1Var.o = mc1Var.p;
                        cd2.x(lc1Var, dj4VarZ);
                        dj4VarArr[i] = dj4VarZ;
                        i++;
                    }
                    break;
                }
                break;
            default:
                int i2 = 0;
                while (true) {
                    dj4[] dj4VarArr2 = this.c;
                    if (i2 < dj4VarArr2.length) {
                        cl4Var.a();
                        cl4Var.b();
                        dj4 dj4VarZ2 = w71Var.z(cl4Var.d, 3);
                        mc1 mc1Var2 = (mc1) this.b.get(i2);
                        String str3 = mc1Var2.m;
                        r26.b("Invalid closed caption MIME type provided: " + str3, "application/cea-608".equals(str3) || "application/cea-708".equals(str3));
                        lc1 lc1Var2 = new lc1();
                        cl4Var.b();
                        lc1Var2.a = cl4Var.e;
                        lc1Var2.l = nl2.n(str3);
                        lc1Var2.e = mc1Var2.e;
                        lc1Var2.d = mc1Var2.d;
                        lc1Var2.E = mc1Var2.F;
                        lc1Var2.o = mc1Var2.p;
                        cd2.x(lc1Var2, dj4VarZ2);
                        dj4VarArr2[i2] = dj4VarZ2;
                        i2++;
                    }
                    break;
                }
                break;
        }
    }
}
