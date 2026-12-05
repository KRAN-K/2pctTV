package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class u75 extends GestureDetector.SimpleOnGestureListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ u75(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.R) {
            case 0:
                xv1.f(motionEvent, "e");
                motionEvent.getX();
                motionEvent.getY();
                break;
            default:
                xv1.f(motionEvent, "e");
                x75 x75Var = (x75) this.S;
                if (!x75Var.getZoomed()) {
                    x75Var.f(x75Var.a0, motionEvent.getX(), motionEvent.getY());
                } else {
                    x75Var.b0 = x75Var.V;
                    x75Var.setScaleX(1.0f);
                    x75Var.setScaleY(1.0f);
                    x75Var.setTranslationX(0.0f);
                    x75Var.setTranslationY(0.0f);
                }
                break;
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        switch (this.R) {
            case 1:
                xv1.f(motionEvent, "e");
                return true;
            default:
                return super.onDown(motionEvent);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.R) {
            case 1:
                xv1.f(motionEvent2, "e2");
                x75 x75Var = (x75) this.S;
                if (!x75Var.getZoomed()) {
                    return false;
                }
                x75Var.setTranslationX(x75Var.getTranslationX() - f);
                x75Var.setTranslationY(x75Var.getTranslationY() - f2);
                x75Var.d();
                return true;
            default:
                return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
    public boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        switch (this.R) {
            case 1:
                xv1.f(motionEvent, "e");
                x75 x75Var = (x75) this.S;
                if (!x75Var.getZoomed()) {
                    bf1 onSingleTap = x75Var.getOnSingleTap();
                    if (onSingleTap == null) {
                        return true;
                    }
                    onSingleTap.invoke();
                    return true;
                }
                x75Var.b0 = x75Var.V;
                x75Var.setScaleX(1.0f);
                x75Var.setScaleY(1.0f);
                x75Var.setTranslationX(0.0f);
                x75Var.setTranslationY(0.0f);
                return true;
            default:
                return super.onSingleTapConfirmed(motionEvent);
        }
    }
}
