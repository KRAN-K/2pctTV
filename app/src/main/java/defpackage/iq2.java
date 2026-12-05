package defpackage;

import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class iq2 extends rh0 {
    public final int b;

    static {
        xv1.e(z62.e("NetworkMeteredCtrlr"), "tagWithPrefix(\"NetworkMeteredCtrlr\")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq2(fi0 fi0Var) {
        super(fi0Var);
        xv1.f(fi0Var, "tracker");
        this.b = 7;
    }

    @Override // defpackage.rh0
    public final int a() {
        return this.b;
    }

    @Override // defpackage.rh0
    public final boolean b(q65 q65Var) {
        return q65Var.j.a == 5;
    }

    @Override // defpackage.rh0
    public final boolean c(Object obj) {
        kq2 kq2Var = (kq2) obj;
        xv1.f(kq2Var, "value");
        boolean z = kq2Var.a;
        if (Build.VERSION.SDK_INT >= 26) {
            return (z && kq2Var.c) ? false : true;
        }
        z62.d().getClass();
        return !z;
    }
}
