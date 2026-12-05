package defpackage;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mw2 extends o32 {
    public final /* synthetic */ nw2 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mw2(nw2 nw2Var, Context context) {
        super(context);
        this.p = nw2Var;
    }

    @Override // defpackage.o32
    public final float d(DisplayMetrics displayMetrics) {
        return 100.0f / displayMetrics.densityDpi;
    }

    @Override // defpackage.o32
    public final int e(int i) {
        return Math.min(100, super.e(i));
    }

    @Override // defpackage.o32
    public final void i(View view, kh3 kh3Var) {
        nw2 nw2Var = this.p;
        int[] iArrB = nw2Var.b(nw2Var.a.getLayoutManager(), view);
        int i = iArrB[0];
        int i2 = iArrB[1];
        int iCeil = (int) Math.ceil(((double) e(Math.max(Math.abs(i), Math.abs(i2)))) / 0.3356d);
        if (iCeil > 0) {
            kh3Var.a = i;
            kh3Var.b = i2;
            kh3Var.c = iCeil;
            kh3Var.e = this.i;
            kh3Var.f = true;
        }
    }
}
