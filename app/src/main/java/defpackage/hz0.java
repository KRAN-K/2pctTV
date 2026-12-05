package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import com.streamflixreborn.streamflix.utils.WebViewResolver;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hz0 implements View.OnTouchListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ hz0(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.R) {
            case 0:
                jz0 jz0Var = (jz0) this.S;
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - jz0Var.o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        jz0Var.m = false;
                    }
                    jz0Var.t();
                    jz0Var.m = true;
                    jz0Var.o = System.currentTimeMillis();
                }
                return false;
            case 1:
                View view2 = (View) this.S;
                xv1.f(view2, "$targetView");
                int action = motionEvent.getAction();
                if (action == 0) {
                    ViewPropertyAnimator viewPropertyAnimatorScaleY = view2.animate().scaleX(0.94f).scaleY(0.94f);
                    xv1.e(viewPropertyAnimatorScaleY, "scaleY(...)");
                    e26.a(viewPropertyAnimatorScaleY, 120L).setInterpolator(new DecelerateInterpolator()).start();
                    return false;
                }
                if (action != 1 && action != 3) {
                    return false;
                }
                ViewPropertyAnimator viewPropertyAnimatorScaleY2 = view2.animate().scaleX(1.0f).scaleY(1.0f);
                xv1.e(viewPropertyAnimatorScaleY2, "scaleY(...)");
                e26.a(viewPropertyAnimatorScaleY2, 120L).setInterpolator(new AccelerateInterpolator()).start();
                return false;
            default:
                return WebViewResolver.setupWebView$lambda$3$lambda$2((WebViewResolver) this.S, view, motionEvent);
        }
    }
}
