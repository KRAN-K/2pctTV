package defpackage;

import android.animation.ObjectAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.View;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.WeakHashMap;
import org.clipbox.player.R;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ls extends ProgressBar {
    public final ua0 R;
    public int S;
    public final boolean T;
    public final int U;
    public bb V;
    public boolean W;
    public int a0;
    public final js b0;
    public final js c0;
    public final ks d0;
    public final ks e0;

    public ls(PlayerActivity playerActivity) {
        super(si5.c(playerActivity, null, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_ProgressIndicator), null, R.attr.circularProgressIndicatorStyle);
        this.W = false;
        this.a0 = 4;
        this.b0 = new js(this, 0);
        this.c0 = new js(this, 1);
        this.d0 = new ks(0, this);
        this.e0 = new ks(1, this);
        Context context = getContext();
        ua0 ua0Var = new ua0();
        ua0Var.c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        kk5.a(context, null, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int[] iArr = af3.d;
        kk5.b(context, null, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        ua0Var.a = tj5.c(context, typedArrayObtainStyledAttributes, 9, dimensionPixelSize);
        ua0Var.b = Math.min(tj5.c(context, typedArrayObtainStyledAttributes, 8, 0), ua0Var.a / 2);
        ua0Var.e = typedArrayObtainStyledAttributes.getInt(5, 0);
        ua0Var.f = typedArrayObtainStyledAttributes.getInt(1, 0);
        ua0Var.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            ua0Var.c = new int[]{sj5.c(context, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            ua0Var.c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            ua0Var.c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(7)) {
            ua0Var.d = typedArrayObtainStyledAttributes.getColor(7, -1);
        } else {
            ua0Var.d = ua0Var.c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            ua0Var.d = sj5.a(ua0Var.d, (int) (f * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_size_medium);
        int dimensionPixelSize3 = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_circular_inset_medium);
        kk5.a(context, null, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        int[] iArr2 = af3.i;
        kk5.b(context, null, iArr2, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(null, iArr2, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        ua0Var.h = Math.max(tj5.c(context, typedArrayObtainStyledAttributes3, 2, dimensionPixelSize2), ua0Var.a * 2);
        ua0Var.i = tj5.c(context, typedArrayObtainStyledAttributes3, 1, dimensionPixelSize3);
        ua0Var.j = typedArrayObtainStyledAttributes3.getInt(0, 0);
        typedArrayObtainStyledAttributes3.recycle();
        ua0Var.a();
        this.R = ua0Var;
        kk5.a(context, null, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        kk5.b(context, null, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes4 = context.obtainStyledAttributes(null, iArr, R.attr.circularProgressIndicatorStyle, R.style.Widget_MaterialComponents_CircularProgressIndicator);
        typedArrayObtainStyledAttributes4.getInt(6, -1);
        this.U = Math.min(typedArrayObtainStyledAttributes4.getInt(4, -1), 1000);
        typedArrayObtainStyledAttributes4.recycle();
        this.V = new bb();
        this.T = true;
    }

    private jy0 getCurrentDrawingDelegate() {
        if (isIndeterminate()) {
            if (getIndeterminateDrawable() == null) {
                return null;
            }
            return getIndeterminateDrawable().c0;
        }
        if (getProgressDrawable() == null) {
            return null;
        }
        return getProgressDrawable().c0;
    }

    public final void a(int i) {
        if (!isIndeterminate()) {
            super.setProgress(i);
            if (getProgressDrawable() != null) {
                getProgressDrawable().jumpToCurrentState();
                return;
            }
            return;
        }
        if (getProgressDrawable() != null) {
            this.S = i;
            this.W = true;
            if (getIndeterminateDrawable().isVisible()) {
                bb bbVar = this.V;
                ContentResolver contentResolver = getContext().getContentResolver();
                bbVar.getClass();
                if (Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) != 0.0f) {
                    na0 na0Var = getIndeterminateDrawable().d0;
                    ObjectAnimator objectAnimator = na0Var.U;
                    if (objectAnimator == null || objectAnimator.isRunning()) {
                        return;
                    }
                    if (((au1) na0Var.R).isVisible()) {
                        na0Var.U.start();
                        return;
                    }
                    ObjectAnimator objectAnimator2 = na0Var.T;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                        return;
                    }
                    return;
                }
            }
            this.d0.a(getIndeterminateDrawable());
        }
    }

    public final boolean b() {
        WeakHashMap weakHashMap = zz4.a;
        if (!isAttachedToWindow() || getWindowVisibility() != 0) {
            return false;
        }
        View view = this;
        while (view.getVisibility() == 0) {
            Object parent = view.getParent();
            if (parent == null) {
                return getWindowVisibility() == 0;
            }
            if (!(parent instanceof View)) {
                return true;
            }
            view = (View) parent;
        }
        return false;
    }

    @Override // android.widget.ProgressBar
    public Drawable getCurrentDrawable() {
        return isIndeterminate() ? getIndeterminateDrawable() : getProgressDrawable();
    }

    public int getHideAnimationBehavior() {
        return this.R.f;
    }

    public int[] getIndicatorColor() {
        return this.R.c;
    }

    public int getIndicatorTrackGapSize() {
        return this.R.g;
    }

    public int getShowAnimationBehavior() {
        return this.R.e;
    }

    public int getTrackColor() {
        return this.R.d;
    }

    public int getTrackCornerRadius() {
        return this.R.b;
    }

    public int getTrackThickness() {
        return this.R.a;
    }

    @Override // android.view.View
    public final void invalidate() {
        super.invalidate();
        if (getCurrentDrawable() != null) {
            getCurrentDrawable().invalidateSelf();
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getProgressDrawable() != null && getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().d0.a0 = this.d0;
        }
        qu0 progressDrawable = getProgressDrawable();
        ks ksVar = this.e0;
        if (progressDrawable != null) {
            qu0 progressDrawable2 = getProgressDrawable();
            if (progressDrawable2.W == null) {
                progressDrawable2.W = new ArrayList();
            }
            if (!progressDrawable2.W.contains(ksVar)) {
                progressDrawable2.W.add(ksVar);
            }
        }
        if (getIndeterminateDrawable() != null) {
            au1 indeterminateDrawable = getIndeterminateDrawable();
            if (indeterminateDrawable.W == null) {
                indeterminateDrawable.W = new ArrayList();
            }
            if (!indeterminateDrawable.W.contains(ksVar)) {
                indeterminateDrawable.W.add(ksVar);
            }
        }
        if (b()) {
            if (this.U > 0) {
                SystemClock.uptimeMillis();
            }
            setVisibility(0);
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.c0);
        removeCallbacks(this.b0);
        ((xx0) getCurrentDrawable()).c(false, false, false);
        au1 indeterminateDrawable = getIndeterminateDrawable();
        ks ksVar = this.e0;
        if (indeterminateDrawable != null) {
            getIndeterminateDrawable().e(ksVar);
            getIndeterminateDrawable().d0.a0 = null;
        }
        if (getProgressDrawable() != null) {
            getProgressDrawable().e(ksVar);
        }
        super.onDetachedFromWindow();
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onDraw(Canvas canvas) {
        try {
            int iSave = canvas.save();
            if (getPaddingLeft() != 0 || getPaddingTop() != 0) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            if (getPaddingRight() != 0 || getPaddingBottom() != 0) {
                canvas.clipRect(0, 0, getWidth() - (getPaddingLeft() + getPaddingRight()), getHeight() - (getPaddingTop() + getPaddingBottom()));
            }
            getCurrentDrawable().draw(canvas);
            canvas.restoreToCount(iSave);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar, android.view.View
    public final synchronized void onMeasure(int i, int i2) {
        try {
            jy0 currentDrawingDelegate = getCurrentDrawingDelegate();
            if (currentDrawingDelegate == null) {
                return;
            }
            setMeasuredDimension(((la0) currentDrawingDelegate).d() < 0 ? View.getDefaultSize(getSuggestedMinimumWidth(), i) : ((la0) currentDrawingDelegate).d() + getPaddingLeft() + getPaddingRight(), ((la0) currentDrawingDelegate).d() < 0 ? View.getDefaultSize(getSuggestedMinimumHeight(), i2) : ((la0) currentDrawingDelegate).d() + getPaddingTop() + getPaddingBottom());
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        boolean z = i == 0;
        if (this.T) {
            ((xx0) getCurrentDrawable()).c(b(), false, z);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.T) {
            ((xx0) getCurrentDrawable()).c(b(), false, false);
        }
    }

    public void setAnimatorDurationScaleProvider(bb bbVar) {
        this.V = bbVar;
        if (getProgressDrawable() != null) {
            getProgressDrawable().T = bbVar;
        }
        if (getIndeterminateDrawable() != null) {
            getIndeterminateDrawable().T = bbVar;
        }
    }

    public void setHideAnimationBehavior(int i) {
        this.R.f = i;
        invalidate();
    }

    @Override // android.widget.ProgressBar
    public synchronized void setIndeterminate(boolean z) {
        try {
            if (z == isIndeterminate()) {
                return;
            }
            xx0 xx0Var = (xx0) getCurrentDrawable();
            if (xx0Var != null) {
                xx0Var.c(false, false, false);
            }
            super.setIndeterminate(z);
            xx0 xx0Var2 = (xx0) getCurrentDrawable();
            if (xx0Var2 != null) {
                xx0Var2.c(b(), false, false);
            }
            if ((xx0Var2 instanceof au1) && b()) {
                ((au1) xx0Var2).d0.l();
            }
            this.W = false;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.widget.ProgressBar
    public void setIndeterminateDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setIndeterminateDrawable(null);
        } else {
            if (!(drawable instanceof au1)) {
                throw new IllegalArgumentException("Cannot set framework drawable as indeterminate drawable.");
            }
            ((xx0) drawable).c(false, false, false);
            super.setIndeterminateDrawable(drawable);
        }
    }

    public void setIndicatorColor(int... iArr) {
        if (iArr.length == 0) {
            iArr = new int[]{sj5.c(getContext(), R.attr.colorPrimary, -1)};
        }
        if (Arrays.equals(getIndicatorColor(), iArr)) {
            return;
        }
        this.R.c = iArr;
        na0 na0Var = getIndeterminateDrawable().d0;
        na0Var.X = 0;
        ((iy0) ((ArrayList) na0Var.S).get(0)).c = na0Var.W.c[0];
        na0Var.Z = 0.0f;
        invalidate();
    }

    public void setIndicatorTrackGapSize(int i) {
        ua0 ua0Var = this.R;
        if (ua0Var.g != i) {
            ua0Var.g = i;
            ua0Var.a();
            invalidate();
        }
    }

    @Override // android.widget.ProgressBar
    public synchronized void setProgress(int i) {
        if (isIndeterminate()) {
            return;
        }
        a(i);
    }

    @Override // android.widget.ProgressBar
    public void setProgressDrawable(Drawable drawable) {
        if (drawable == null) {
            super.setProgressDrawable(null);
        } else {
            if (!(drawable instanceof qu0)) {
                throw new IllegalArgumentException("Cannot set framework drawable as progress drawable.");
            }
            qu0 qu0Var = (qu0) drawable;
            qu0Var.c(false, false, false);
            super.setProgressDrawable(qu0Var);
            qu0Var.setLevel((int) ((getProgress() / getMax()) * 10000.0f));
        }
    }

    public void setShowAnimationBehavior(int i) {
        this.R.e = i;
        invalidate();
    }

    public void setTrackColor(int i) {
        ua0 ua0Var = this.R;
        if (ua0Var.d != i) {
            ua0Var.d = i;
            invalidate();
        }
    }

    public void setTrackCornerRadius(int i) {
        ua0 ua0Var = this.R;
        if (ua0Var.b != i) {
            ua0Var.b = Math.min(i, ua0Var.a / 2);
            invalidate();
        }
    }

    public void setTrackThickness(int i) {
        ua0 ua0Var = this.R;
        if (ua0Var.a != i) {
            ua0Var.a = i;
            requestLayout();
        }
    }

    public void setVisibilityAfterHide(int i) {
        if (i != 0 && i != 4 && i != 8) {
            throw new IllegalArgumentException("The component's visibility must be one of VISIBLE, INVISIBLE, and GONE defined in View.");
        }
        this.a0 = i;
    }

    @Override // android.widget.ProgressBar
    public au1 getIndeterminateDrawable() {
        return (au1) super.getIndeterminateDrawable();
    }

    @Override // android.widget.ProgressBar
    public qu0 getProgressDrawable() {
        return (qu0) super.getProgressDrawable();
    }
}
