package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import androidx.core.view.accessibility.AccessibilityManagerCompat;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i6 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ i6(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.R;
        Object obj = this.S;
        switch (i) {
            case 0:
                xv1.f(view, "v");
                q6 q6Var = (q6) obj;
                view.getViewTreeObserver().addOnScrollChangedListener(q6Var.p);
                q6Var.h();
                break;
            case 1:
                xv1.f(view, "v");
                ((yw) obj).invoke();
                break;
            case 2:
                break;
            case 3:
                r31 r31Var = (r31) obj;
                AccessibilityManager accessibilityManager = r31Var.n0;
                if (r31Var.o0 != null && accessibilityManager != null) {
                    WeakHashMap weakHashMap = zz4.a;
                    if (r31Var.isAttachedToWindow()) {
                        AccessibilityManagerCompat.addTouchExplorationStateChangeListener(accessibilityManager, r31Var.o0);
                    }
                    break;
                }
                break;
            case 4:
                xv1.f(view, "v");
                break;
            case 5:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap2 = zz4.a;
                lz4.c(view2);
                break;
            case 6:
                xv1.f(view, "v");
                break;
            case 7:
                break;
            default:
                xv1.f(view, "v");
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.R) {
            case 0:
                xv1.f(view, "v");
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                q6 q6Var = (q6) this.S;
                viewTreeObserver.removeOnScrollChangedListener(q6Var.p);
                view.removeCallbacks(q6Var.o);
                q6Var.g(false);
                break;
            case 1:
                xv1.f(view, "v");
                break;
            case 2:
                e50 e50Var = (e50) this.S;
                ViewTreeObserver viewTreeObserver2 = e50Var.o0;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        e50Var.o0 = view.getViewTreeObserver();
                    }
                    e50Var.o0.removeGlobalOnLayoutListener(e50Var.Z);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 3:
                r31 r31Var = (r31) this.S;
                AccessibilityManagerCompat.TouchExplorationStateChangeListener touchExplorationStateChangeListener = r31Var.o0;
                if (touchExplorationStateChangeListener != null && (accessibilityManager = r31Var.n0) != null) {
                    AccessibilityManagerCompat.removeTouchExplorationStateChangeListener(accessibilityManager, touchExplorationStateChangeListener);
                    break;
                }
                break;
            case 4:
                xv1.f(view, "v");
                ((tz3) this.S).d(null);
                view.removeOnAttachStateChangeListener(this);
                break;
            case 5:
                break;
            case 6:
                xv1.f(view, "v");
                try {
                    view.getViewTreeObserver().removeOnGlobalFocusChangeListener((bl1) this.S);
                } catch (Throwable th) {
                    o56.a(th);
                    return;
                }
                break;
            case 7:
                wz3 wz3Var = (wz3) this.S;
                ViewTreeObserver viewTreeObserver3 = wz3Var.f0;
                if (viewTreeObserver3 != null) {
                    if (!viewTreeObserver3.isAlive()) {
                        wz3Var.f0 = view.getViewTreeObserver();
                    }
                    wz3Var.f0.removeGlobalOnLayoutListener(wz3Var.Z);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                xv1.f(view, "v");
                view.removeOnAttachStateChangeListener(this);
                ha6.d((vp4) this.S);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
