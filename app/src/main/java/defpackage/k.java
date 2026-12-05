package defpackage;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import org.clipbox.player.ui.AboutActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class k implements View.OnTouchListener {
    public final /* synthetic */ int R;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.R) {
            case 0:
                int i = AboutActivity.q0;
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
                break;
            default:
                int action = motionEvent.getAction();
                if (action == 0) {
                    ViewPropertyAnimator viewPropertyAnimatorScaleY = view.animate().scaleX(0.94f).scaleY(0.94f);
                    xv1.e(viewPropertyAnimatorScaleY, "scaleY(...)");
                    e26.a(viewPropertyAnimatorScaleY, 120L).setInterpolator(new DecelerateInterpolator()).start();
                } else if (action == 1 || action == 3) {
                    ViewPropertyAnimator viewPropertyAnimatorScaleY2 = view.animate().scaleX(1.0f).scaleY(1.0f);
                    xv1.e(viewPropertyAnimatorScaleY2, "scaleY(...)");
                    e26.a(viewPropertyAnimatorScaleY2, 120L).setInterpolator(new AccelerateInterpolator()).start();
                }
                break;
        }
        return false;
    }
}
