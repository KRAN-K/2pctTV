package defpackage;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class b01 implements e11 {
    public final /* synthetic */ int a;
    public boolean b;
    public long c;
    public int d;
    public int e;
    public final Object f;
    public Object g;

    public b01(List list) {
        this.a = 0;
        this.f = list;
        this.g = new dj4[list.size()];
        this.c = -9223372036854775807L;
    }

    @Override // defpackage.e11
    public final void b(jx2 jx2Var) {
        boolean z;
        boolean z2;
        switch (this.a) {
            case 0:
                if (this.b) {
                    if (this.d == 2) {
                        if (jx2Var.a() == 0) {
                            z2 = false;
                        } else {
                            if (jx2Var.u() != 32) {
                                this.b = false;
                            }
                            this.d--;
                            z2 = this.b;
                        }
                        if (!z2) {
                        }
                    }
                    if (this.d == 1) {
                        if (jx2Var.a() == 0) {
                            z = false;
                        } else {
                            if (jx2Var.u() != 0) {
                                this.b = false;
                            }
                            this.d--;
                            z = this.b;
                        }
                        if (!z) {
                        }
                    }
                    int i = jx2Var.b;
                    int iA = jx2Var.a();
                    for (dj4 dj4Var : (dj4[]) this.g) {
                        jx2Var.G(i);
                        dj4Var.b(jx2Var, iA, 0);
                    }
                    this.e += iA;
                }
                break;
            default:
                jx2 jx2Var2 = (jx2) this.f;
                r26.h((dj4) this.g);
                if (this.b) {
                    int iA2 = jx2Var.a();
                    int i2 = this.e;
                    if (i2 < 10) {
                        int iMin = Math.min(iA2, 10 - i2);
                        System.arraycopy(jx2Var.a, jx2Var.b, jx2Var2.a, this.e, iMin);
                        if (this.e + iMin == 10) {
                            jx2Var2.G(0);
                            if (73 == jx2Var2.u() && 68 == jx2Var2.u() && 51 == jx2Var2.u()) {
                                jx2Var2.H(3);
                                this.d = jx2Var2.t() + 10;
                            } else {
                                qi5.g("Discarding invalid ID3 tag");
                                this.b = false;
                            }
                        }
                    }
                    int iMin2 = Math.min(iA2, this.d - this.e);
                    ((dj4) this.g).b(jx2Var, iMin2, 0);
                    this.e += iMin2;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.e11
    public final void d() {
        switch (this.a) {
            case 0:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
            default:
                this.b = false;
                this.c = -9223372036854775807L;
                break;
        }
    }

    @Override // defpackage.e11
    public final void e(boolean z) {
        int i;
        switch (this.a) {
            case 0:
                if (this.b) {
                    r26.g(this.c != -9223372036854775807L);
                    for (dj4 dj4Var : (dj4[]) this.g) {
                        dj4Var.a(this.c, 1, this.e, 0, null);
                    }
                    this.b = false;
                }
                break;
            default:
                r26.h((dj4) this.g);
                if (this.b && (i = this.d) != 0 && this.e == i) {
                    r26.g(this.c != -9223372036854775807L);
                    ((dj4) this.g).a(this.c, 1, this.d, 0, null);
                    this.b = false;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.e11
    public final void f(int i, long j) {
        switch (this.a) {
            case 0:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.e = 0;
                    this.d = 2;
                    break;
                }
                break;
            default:
                if ((i & 4) != 0) {
                    this.b = true;
                    this.c = j;
                    this.d = 0;
                    this.e = 0;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.e11
    public final void g(w71 w71Var, cl4 cl4Var) {
        switch (this.a) {
            case 0:
                dj4[] dj4VarArr = (dj4[]) this.g;
                for (int i = 0; i < dj4VarArr.length; i++) {
                    bl4 bl4Var = (bl4) ((List) this.f).get(i);
                    cl4Var.a();
                    cl4Var.b();
                    dj4 dj4VarZ = w71Var.z(cl4Var.d, 3);
                    lc1 lc1Var = new lc1();
                    cl4Var.b();
                    lc1Var.a = cl4Var.e;
                    lc1Var.l = nl2.n("application/dvbsubs");
                    lc1Var.o = Collections.singletonList(bl4Var.b);
                    lc1Var.d = bl4Var.a;
                    cd2.x(lc1Var, dj4VarZ);
                    dj4VarArr[i] = dj4VarZ;
                }
                break;
            default:
                cl4Var.a();
                cl4Var.b();
                dj4 dj4VarZ2 = w71Var.z(cl4Var.d, 5);
                this.g = dj4VarZ2;
                lc1 lc1Var2 = new lc1();
                cl4Var.b();
                lc1Var2.a = cl4Var.e;
                lc1Var2.l = nl2.n("application/id3");
                cd2.x(lc1Var2, dj4VarZ2);
                break;
        }
    }

    public b01() {
        this.a = 1;
        this.f = new jx2(10);
        this.c = -9223372036854775807L;
    }
}
