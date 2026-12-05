package defpackage;

import android.view.animation.Animation;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y54 implements Animation.AnimationListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ SwipeRefreshLayout b;

    public /* synthetic */ y54(SwipeRefreshLayout swipeRefreshLayout, int i) {
        this.a = i;
        this.b = swipeRefreshLayout;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        b64 b64Var;
        switch (this.a) {
            case 0:
                SwipeRefreshLayout swipeRefreshLayout = this.b;
                if (!swipeRefreshLayout.T) {
                    swipeRefreshLayout.l();
                } else {
                    swipeRefreshLayout.t0.setAlpha(255);
                    swipeRefreshLayout.t0.start();
                    if (swipeRefreshLayout.y0 && (b64Var = swipeRefreshLayout.S) != null) {
                        b64Var.a();
                    }
                    swipeRefreshLayout.h0 = swipeRefreshLayout.n0.getTop();
                }
                break;
            default:
                SwipeRefreshLayout swipeRefreshLayout2 = this.b;
                z54 z54Var = new z54(swipeRefreshLayout2, 1);
                swipeRefreshLayout2.v0 = z54Var;
                z54Var.setDuration(150L);
                ja0 ja0Var = swipeRefreshLayout2.n0;
                ja0Var.R = null;
                ja0Var.clearAnimation();
                swipeRefreshLayout2.n0.startAnimation(swipeRefreshLayout2.v0);
                break;
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationRepeat(Animation animation) {
        int i = this.a;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationStart(Animation animation) {
        int i = this.a;
    }

    private final void a(Animation animation) {
    }

    private final void b(Animation animation) {
    }

    private final void c(Animation animation) {
    }

    private final void d(Animation animation) {
    }
}
