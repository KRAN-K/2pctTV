package defpackage;

import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fj2 {
    public final int a;
    public final aj2 b;
    public final CopyOnWriteArrayList c;

    public fj2(CopyOnWriteArrayList copyOnWriteArrayList, int i, aj2 aj2Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = aj2Var;
    }

    public final void a(int i, mc1 mc1Var, int i2, Object obj, long j) {
        b(new xc2(1, i, mc1Var, i2, obj, lw4.e0(j), -9223372036854775807L));
    }

    public final void b(xc2 xc2Var) {
        for (ej2 ej2Var : this.c) {
            lw4.U(ej2Var.a, new q7(this, ej2Var.b, xc2Var, 21));
        }
    }

    public final void c(r52 r52Var, int i, int i2, mc1 mc1Var, int i3, Object obj, long j, long j2) {
        d(r52Var, new xc2(i, i2, mc1Var, i3, obj, lw4.e0(j), lw4.e0(j2)));
    }

    public final void d(r52 r52Var, xc2 xc2Var) {
        for (ej2 ej2Var : this.c) {
            lw4.U(ej2Var.a, new dj2(this, ej2Var.b, r52Var, xc2Var, 2));
        }
    }

    public final void e(r52 r52Var, int i, int i2, mc1 mc1Var, int i3, Object obj, long j, long j2) {
        f(r52Var, new xc2(i, i2, mc1Var, i3, obj, lw4.e0(j), lw4.e0(j2)));
    }

    public final void f(r52 r52Var, xc2 xc2Var) {
        for (ej2 ej2Var : this.c) {
            lw4.U(ej2Var.a, new dj2(this, ej2Var.b, r52Var, xc2Var, 1));
        }
    }

    public final void g(r52 r52Var, int i, int i2, mc1 mc1Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        i(r52Var, new xc2(i, i2, mc1Var, i3, obj, lw4.e0(j), lw4.e0(j2)), iOException, z);
    }

    public final void h(r52 r52Var, int i, IOException iOException, boolean z) {
        g(r52Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public final void i(r52 r52Var, xc2 xc2Var, IOException iOException, boolean z) {
        for (ej2 ej2Var : this.c) {
            lw4.U(ej2Var.a, new el1(this, ej2Var.b, r52Var, xc2Var, iOException, z, 1));
        }
    }

    public final void j(r52 r52Var, int i, int i2, mc1 mc1Var, int i3, Object obj, long j, long j2) {
        k(r52Var, new xc2(i, i2, mc1Var, i3, obj, lw4.e0(j), lw4.e0(j2)));
    }

    public final void k(r52 r52Var, xc2 xc2Var) {
        for (ej2 ej2Var : this.c) {
            lw4.U(ej2Var.a, new dj2(this, ej2Var.b, r52Var, xc2Var, 0));
        }
    }

    public final void l(xc2 xc2Var) {
        aj2 aj2Var = this.b;
        aj2Var.getClass();
        for (ej2 ej2Var : this.c) {
            lw4.U(ej2Var.a, new p7(this, ej2Var.b, aj2Var, xc2Var, 11));
        }
    }
}
