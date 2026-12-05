package defpackage;

import android.graphics.Typeface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t94 extends h56 {
    public final /* synthetic */ v86 a;
    public final /* synthetic */ v94 b;

    public t94(v94 v94Var, v86 v86Var) {
        this.b = v94Var;
        this.a = v86Var;
    }

    @Override // defpackage.h56
    public final void f(int i) {
        this.b.m = true;
        this.a.a(i);
    }

    @Override // defpackage.h56
    public final void g(Typeface typeface) {
        v94 v94Var = this.b;
        v94Var.n = Typeface.create(typeface, v94Var.c);
        v94Var.m = true;
        this.a.b(v94Var.n, false);
    }
}
