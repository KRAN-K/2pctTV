package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.ViewParent;
import android.widget.ImageView;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class x75 extends fe {
    public bf1 U;
    public final float V;
    public final float W;
    public final float a0;
    public float b0;
    public final ScaleGestureDetector c0;
    public final GestureDetector d0;

    public x75(Context context) {
        super(context, null, 0);
        this.V = 1.0f;
        this.W = 5.0f;
        this.a0 = 2.5f;
        this.b0 = 1.0f;
        this.c0 = new ScaleGestureDetector(context, new w75(this));
        this.d0 = new GestureDetector(context, new u75(this, 1));
        setScaleType(ImageView.ScaleType.FIT_CENTER);
        setClickable(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getZoomed() {
        return this.b0 > this.V * 1.01f;
    }

    public final void d() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return;
        }
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0.0f || intrinsicHeight <= 0.0f || getWidth() == 0 || getHeight() == 0) {
            return;
        }
        float fMin = Math.min(getWidth() / intrinsicWidth, getHeight() / intrinsicHeight);
        float f = this.b0;
        float f2 = intrinsicHeight * fMin * f;
        float width = (((intrinsicWidth * fMin) * f) - getWidth()) / 2.0f;
        if (width < 0.0f) {
            width = 0.0f;
        }
        float height = (f2 - getHeight()) / 2.0f;
        float f3 = height >= 0.0f ? height : 0.0f;
        setTranslationX(q46.c(getTranslationX(), -width, width));
        setTranslationY(q46.c(getTranslationY(), -f3, f3));
    }

    public final void e(float f) {
        if (getZoomed()) {
            setTranslationX(getTranslationX() + f);
            setTranslationY(getTranslationY() + 0.0f);
            d();
        }
    }

    public final void f(float f, float f2, float f3) {
        float fC = q46.c(f, this.V, this.W);
        if (fC == this.b0) {
            return;
        }
        float width = f2 - (getWidth() / 2.0f);
        float height = f3 - (getHeight() / 2.0f);
        setTranslationX(width - ((fC / this.b0) * (width - getTranslationX())));
        setTranslationY(height - ((fC / this.b0) * (height - getTranslationY())));
        this.b0 = fC;
        setScaleX(fC);
        setScaleY(this.b0);
        d();
    }

    public final bf1 getOnSingleTap() {
        return this.U;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        ViewParent parent;
        ViewParent parent2;
        xv1.f(motionEvent, "event");
        if ((motionEvent.getPointerCount() > 1 || getZoomed()) && (parent = getParent()) != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        this.c0.onTouchEvent(motionEvent);
        this.d0.onTouchEvent(motionEvent);
        if ((motionEvent.getActionMasked() == 1 || motionEvent.getActionMasked() == 3) && !getZoomed() && (parent2 = getParent()) != null) {
            parent2.requestDisallowInterceptTouchEvent(false);
        }
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public final void setOnSingleTap(bf1 bf1Var) {
        this.U = bf1Var;
    }
}
