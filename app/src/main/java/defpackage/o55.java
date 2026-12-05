package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o55 extends n55 {
    public static final r55 q = r55.h(null, WindowInsets.CONSUMED);

    public o55(r55 r55Var, WindowInsets windowInsets) {
        super(r55Var, windowInsets);
    }

    @Override // defpackage.k55, defpackage.p55
    public bv1 f(int i) {
        return bv1.c(this.c.getInsets(q55.a(i)));
    }

    @Override // defpackage.k55, defpackage.p55
    public boolean o(int i) {
        return this.c.isVisible(q55.a(i));
    }

    @Override // defpackage.k55, defpackage.p55
    public final void d(View view) {
    }
}
