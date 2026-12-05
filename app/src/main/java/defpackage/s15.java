package defpackage;

import android.graphics.Matrix;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class s15 extends r15 {
    @Override // defpackage.vc6
    public final float b(View view) {
        return view.getTransitionAlpha();
    }

    @Override // defpackage.vc6
    public final void c(View view, float f) {
        view.setTransitionAlpha(f);
    }

    @Override // defpackage.r15, defpackage.vc6
    public final void d(View view, int i) {
        view.setTransitionVisibility(i);
    }

    @Override // defpackage.r15
    public final void e(View view, int i, int i2, int i3, int i4) {
        view.setLeftTopRightBottom(i, i2, i3, i4);
    }

    @Override // defpackage.r15
    public final void f(View view, Matrix matrix) {
        view.transformMatrixToGlobal(matrix);
    }

    @Override // defpackage.r15
    public final void g(View view, Matrix matrix) {
        view.transformMatrixToLocal(matrix);
    }
}
