package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class j52 {
    public final it2 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ k52 d;

    public j52(k52 k52Var, it2 it2Var) {
        this.d = k52Var;
        this.a = it2Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        k52 k52Var = this.d;
        int i2 = k52Var.c;
        k52Var.c = i + i2;
        if (!k52Var.d) {
            k52Var.d = true;
            while (true) {
                try {
                    int i3 = k52Var.c;
                    if (i2 == i3) {
                        break;
                    }
                    boolean z2 = i2 == 0 && i3 > 0;
                    boolean z3 = i2 > 0 && i3 == 0;
                    if (z2) {
                        k52Var.e();
                    } else if (z3) {
                        k52Var.f();
                    }
                    i2 = i3;
                } catch (Throwable th) {
                    k52Var.d = false;
                    throw th;
                }
            }
            k52Var.d = false;
        }
        if (this.b) {
            k52Var.b(this);
        }
    }
}
