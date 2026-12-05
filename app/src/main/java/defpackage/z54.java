package defpackage;

import android.view.animation.Animation;
import android.view.animation.Transformation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z54 extends Animation {
    public final /* synthetic */ int R;
    public final /* synthetic */ SwipeRefreshLayout S;

    public /* synthetic */ z54(SwipeRefreshLayout swipeRefreshLayout, int i) {
        this.R = i;
        this.S = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation
    public final void applyTransformation(float f, Transformation transformation) {
        switch (this.R) {
            case 0:
                this.S.setAnimationProgress(f);
                break;
            case 1:
                this.S.setAnimationProgress(1.0f - f);
                break;
            case 2:
                SwipeRefreshLayout swipeRefreshLayout = this.S;
                int iAbs = !swipeRefreshLayout.A0 ? swipeRefreshLayout.r0 - Math.abs(swipeRefreshLayout.q0) : swipeRefreshLayout.r0;
                int i = swipeRefreshLayout.p0;
                swipeRefreshLayout.setTargetOffsetTopAndBottom((i + ((int) ((iAbs - i) * f))) - swipeRefreshLayout.n0.getTop());
                sa0 sa0Var = swipeRefreshLayout.t0;
                float f2 = 1.0f - f;
                ra0 ra0Var = sa0Var.R;
                if (f2 != ra0Var.p) {
                    ra0Var.p = f2;
                }
                sa0Var.invalidateSelf();
                break;
            default:
                this.S.k(f);
                break;
        }
    }
}
