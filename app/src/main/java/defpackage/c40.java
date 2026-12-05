package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c40 extends v86 {
    public final Typeface a;
    public final hn3 b;
    public boolean c;

    public c40(hn3 hn3Var, Typeface typeface) {
        this.a = typeface;
        this.b = hn3Var;
    }

    @Override // defpackage.v86
    public final void a(int i) {
        if (this.c) {
            return;
        }
        fc0 fc0Var = (fc0) this.b.S;
        if (fc0Var.j(this.a)) {
            fc0Var.h(false);
        }
    }

    @Override // defpackage.v86
    public final void b(Typeface typeface, boolean z) {
        if (this.c) {
            return;
        }
        fc0 fc0Var = (fc0) this.b.S;
        if (fc0Var.j(typeface)) {
            fc0Var.h(false);
        }
    }
}
