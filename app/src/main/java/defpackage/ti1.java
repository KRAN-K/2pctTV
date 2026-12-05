package defpackage;

import android.util.DisplayMetrics;
import android.view.View;
import androidx.leanback.widget.GridLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ti1 extends o32 {
    public boolean p;
    public final /* synthetic */ GridLayoutManager q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ti1(GridLayoutManager gridLayoutManager) {
        super(gridLayoutManager.r.getContext());
        this.q = gridLayoutManager;
    }

    @Override // defpackage.o32
    public final float d(DisplayMetrics displayMetrics) {
        return super.d(displayMetrics) * this.q.p;
    }

    @Override // defpackage.o32
    public final int e(int i) {
        int iE = super.e(i);
        int i2 = ((q45) this.q.X.U).i;
        if (i2 > 0) {
            float f = (30.0f / i2) * i;
            if (iE < f) {
                return (int) f;
            }
        }
        return iE;
    }

    @Override // defpackage.o32
    public final void h() {
        super.h();
        if (!this.p) {
            k();
        }
        GridLayoutManager gridLayoutManager = this.q;
        if (gridLayoutManager.F == this) {
            gridLayoutManager.F = null;
        }
        if (gridLayoutManager.G == this) {
            gridLayoutManager.G = null;
        }
    }

    @Override // defpackage.o32
    public final void i(View view, kh3 kh3Var) {
        int i;
        int i2;
        int[] iArr = GridLayoutManager.g0;
        GridLayoutManager gridLayoutManager = this.q;
        if (gridLayoutManager.c1(view, null, iArr)) {
            if (gridLayoutManager.s == 0) {
                i = iArr[0];
                i2 = iArr[1];
            } else {
                i = iArr[1];
                i2 = iArr[0];
            }
            int iCeil = (int) Math.ceil(((double) e((int) Math.sqrt((i2 * i2) + (i * i)))) / 0.3356d);
            kh3Var.a = i;
            kh3Var.b = i2;
            kh3Var.c = iCeil;
            kh3Var.e = this.i;
            kh3Var.f = true;
        }
    }

    public void k() {
        View viewS = this.b.h0.s(this.a);
        GridLayoutManager gridLayoutManager = this.q;
        if (viewS == null) {
            int i = this.a;
            if (i >= 0) {
                gridLayoutManager.s1(i, false);
                return;
            }
            return;
        }
        int i2 = gridLayoutManager.E;
        int i3 = this.a;
        if (i2 != i3) {
            gridLayoutManager.E = i3;
        }
        if (gridLayoutManager.R()) {
            gridLayoutManager.C |= 32;
            viewS.requestFocus();
            gridLayoutManager.C &= -33;
        }
        gridLayoutManager.T0();
        gridLayoutManager.U0();
    }
}
