package defpackage;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qy0 {
    public final int a;
    public final aj2 b;
    public final CopyOnWriteArrayList c;

    public qy0(CopyOnWriteArrayList copyOnWriteArrayList, int i, aj2 aj2Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = aj2Var;
    }

    public final void a() {
        for (py0 py0Var : this.c) {
            lw4.U(py0Var.a, new oy0(this, py0Var.b, 2));
        }
    }

    public final void b() {
        for (py0 py0Var : this.c) {
            lw4.U(py0Var.a, new oy0(this, py0Var.b, 1));
        }
    }

    public final void c(int i) {
        for (py0 py0Var : this.c) {
            lw4.U(py0Var.a, new k7(this, py0Var.b, i, 9));
        }
    }

    public final void d(Exception exc) {
        for (py0 py0Var : this.c) {
            lw4.U(py0Var.a, new q7(this, py0Var.b, exc, 13));
        }
    }

    public final void e() {
        for (py0 py0Var : this.c) {
            lw4.U(py0Var.a, new oy0(this, py0Var.b, 0));
        }
    }
}
