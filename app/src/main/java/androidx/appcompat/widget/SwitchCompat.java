package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import defpackage.c21;
import defpackage.de;
import defpackage.ef;
import defpackage.ha6;
import defpackage.jz4;
import defpackage.l15;
import defpackage.l26;
import defpackage.l65;
import defpackage.lf3;
import defpackage.mx0;
import defpackage.n11;
import defpackage.n9;
import defpackage.t70;
import defpackage.ua4;
import defpackage.vx0;
import defpackage.y86;
import defpackage.yf3;
import defpackage.zz4;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    public static final t70 L0 = new t70(Float.class, "thumbPos", 8);
    public static final int[] M0 = {R.attr.state_checked};
    public int A0;
    public boolean B0;
    public final TextPaint C0;
    public final ColorStateList D0;
    public StaticLayout E0;
    public StaticLayout F0;
    public final n9 G0;
    public ObjectAnimator H0;
    public de I0;
    public c21 J0;
    public final Rect K0;
    public Drawable R;
    public ColorStateList S;
    public PorterDuff.Mode T;
    public boolean U;
    public boolean V;
    public Drawable W;
    public ColorStateList a0;
    public PorterDuff.Mode b0;
    public boolean c0;
    public boolean d0;
    public int e0;
    public int f0;
    public int g0;
    public boolean h0;
    public CharSequence i0;
    public CharSequence j0;
    public CharSequence k0;
    public CharSequence l0;
    public boolean m0;
    public int n0;
    public final int o0;
    public float p0;
    public float q0;
    public final VelocityTracker r0;
    public final int s0;
    public float t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private de getEmojiTextViewHelper() {
        if (this.I0 == null) {
            this.I0 = new de(this);
        }
        return this.I0;
    }

    private boolean getTargetCheckedState() {
        return this.t0 > 0.5f;
    }

    private int getThumbOffset() {
        boolean z = l15.a;
        return (int) (((getLayoutDirection() == 1 ? 1.0f - this.t0 : this.t0) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.W;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.K0;
        drawable.getPadding(rect);
        Drawable drawable2 = this.R;
        Rect rectB = drawable2 != null ? vx0.b(drawable2) : vx0.c;
        return ((((this.u0 - this.w0) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.k0 = charSequence;
        TransformationMethod transformationMethodJ = ((ha6) getEmojiTextViewHelper().b.S).j(this.G0);
        if (transformationMethodJ != null) {
            charSequence = transformationMethodJ.getTransformation(charSequence, this);
        }
        this.l0 = charSequence;
        this.F0 = null;
        if (this.m0) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.i0 = charSequence;
        TransformationMethod transformationMethodJ = ((ha6) getEmojiTextViewHelper().b.S).j(this.G0);
        if (transformationMethodJ != null) {
            charSequence = transformationMethodJ.getTransformation(charSequence, this);
        }
        this.j0 = charSequence;
        this.E0 = null;
        if (this.m0) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.R;
        if (drawable != null) {
            if (this.U || this.V) {
                Drawable drawableMutate = drawable.mutate();
                this.R = drawableMutate;
                if (this.U) {
                    mx0.h(drawableMutate, this.S);
                }
                if (this.V) {
                    mx0.i(this.R, this.T);
                }
                if (this.R.isStateful()) {
                    this.R.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.W;
        if (drawable != null) {
            if (this.c0 || this.d0) {
                Drawable drawableMutate = drawable.mutate();
                this.W = drawableMutate;
                if (this.c0) {
                    mx0.h(drawableMutate, this.a0);
                }
                if (this.d0) {
                    mx0.i(this.W, this.b0);
                }
                if (this.W.isStateful()) {
                    this.W.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.i0);
        setTextOffInternal(this.k0);
        requestLayout();
    }

    public final void d() {
        if (this.J0 == null && ((ha6) this.I0.b.S).c() && n11.k != null) {
            n11 n11VarA = n11.a();
            int iB = n11VarA.b();
            if (iB == 3 || iB == 0) {
                c21 c21Var = new c21(this);
                this.J0 = c21Var;
                n11VarA.f(c21Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i;
        int i2;
        int i3 = this.x0;
        int i4 = this.y0;
        int i5 = this.z0;
        int i6 = this.A0;
        int thumbOffset = getThumbOffset() + i3;
        Drawable drawable = this.R;
        Rect rectB = drawable != null ? vx0.b(drawable) : vx0.c;
        Drawable drawable2 = this.W;
        Rect rect = this.K0;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i7 = rect.left;
            thumbOffset += i7;
            if (rectB != null) {
                int i8 = rectB.left;
                if (i8 > i7) {
                    i3 += i8 - i7;
                }
                int i9 = rectB.top;
                int i10 = rect.top;
                i = i9 > i10 ? (i9 - i10) + i4 : i4;
                int i11 = rectB.right;
                int i12 = rect.right;
                if (i11 > i12) {
                    i5 -= i11 - i12;
                }
                int i13 = rectB.bottom;
                int i14 = rect.bottom;
                if (i13 > i14) {
                    i2 = i6 - (i13 - i14);
                }
                this.W.setBounds(i3, i, i5, i2);
            } else {
                i = i4;
            }
            i2 = i6;
            this.W.setBounds(i3, i, i5, i2);
        }
        Drawable drawable3 = this.R;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i15 = thumbOffset - rect.left;
            int i16 = thumbOffset + this.w0 + rect.right;
            this.R.setBounds(i15, i4, i16, i6);
            Drawable background = getBackground();
            if (background != null) {
                mx0.f(background, i15, i4, i16, i6);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f2) {
        super.drawableHotspotChanged(f, f2);
        Drawable drawable = this.R;
        if (drawable != null) {
            mx0.e(drawable, f, f2);
        }
        Drawable drawable2 = this.W;
        if (drawable2 != null) {
            mx0.e(drawable2, f, f2);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.R;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.W;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        boolean z = l15.a;
        if (getLayoutDirection() != 1) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.u0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.g0 : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        boolean z = l15.a;
        if (getLayoutDirection() == 1) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.u0;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.g0 : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return y86.f(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.m0;
    }

    public boolean getSplitTrack() {
        return this.h0;
    }

    public int getSwitchMinWidth() {
        return this.f0;
    }

    public int getSwitchPadding() {
        return this.g0;
    }

    public CharSequence getTextOff() {
        return this.k0;
    }

    public CharSequence getTextOn() {
        return this.i0;
    }

    public Drawable getThumbDrawable() {
        return this.R;
    }

    public final float getThumbPosition() {
        return this.t0;
    }

    public int getThumbTextPadding() {
        return this.e0;
    }

    public ColorStateList getThumbTintList() {
        return this.S;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.T;
    }

    public Drawable getTrackDrawable() {
        return this.W;
    }

    public ColorStateList getTrackTintList() {
        return this.a0;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.b0;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.R;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.W;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.H0;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.H0.end();
        this.H0 = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, M0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.W;
        Rect rect = this.K0;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i = this.y0;
        int i2 = this.A0;
        int i3 = i + rect.top;
        int i4 = i2 - rect.bottom;
        Drawable drawable2 = this.R;
        if (drawable != null) {
            if (!this.h0 || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = vx0.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.E0 : this.F0;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.C0;
            ColorStateList colorStateList = this.D0;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i3 + i4) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.i0 : this.k0;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z, i, i2, i3, i4);
        int iMax2 = 0;
        if (this.R != null) {
            Drawable drawable = this.W;
            Rect rect = this.K0;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = vx0.b(this.R);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        boolean z2 = l15.a;
        if (getLayoutDirection() == 1) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.u0 + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.u0) + iMax + iMax2;
        }
        int gravity = getGravity() & 112;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i5 = this.v0;
            int i6 = height2 - (i5 / 2);
            height = i5 + i6;
            paddingTop = i6;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.v0 + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.v0;
        }
        this.x0 = paddingLeft;
        this.y0 = paddingTop;
        this.A0 = height;
        this.z0 = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i, int i2) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.m0) {
            StaticLayout staticLayout = this.E0;
            TextPaint textPaint = this.C0;
            if (staticLayout == null) {
                CharSequence charSequence = this.j0;
                this.E0 = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.F0 == null) {
                CharSequence charSequence2 = this.l0;
                this.F0 = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.R;
        Rect rect = this.K0;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.R.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.R.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.m0) {
            iMax = (this.e0 * 2) + Math.max(this.E0.getWidth(), this.F0.getWidth());
        } else {
            iMax = 0;
        }
        this.w0 = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.W;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.W.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.R;
        if (drawable3 != null) {
            Rect rectB = vx0.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = this.B0 ? Math.max(this.f0, (this.w0 * 2) + iMax2 + iMax3) : this.f0;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.u0 = iMax4;
        this.v0 = iMax5;
        super.onMeasure(i, i2);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.i0 : this.k0;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008e  */
    /* JADX WARN: Code duplicated, block: B:42:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:50:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:52:0x00be  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00db  */
    /* JADX WARN: Code duplicated, block: B:67:0x00f2  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f;
        VelocityTracker velocityTracker = this.r0;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i = this.o0;
        if (actionMasked != 0) {
            float f2 = 0.0f;
            if (actionMasked == 1) {
                if (this.n0 == 2) {
                    this.n0 = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.s0) {
                            boolean z2 = l15.a;
                            targetCheckedState = getLayoutDirection() == 1 ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.n0 = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i2 = this.n0;
                if (i2 == 1) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    float f3 = i;
                    if (Math.abs(x - this.p0) > f3 || Math.abs(y - this.q0) > f3) {
                        this.n0 = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.p0 = x;
                        this.q0 = y;
                        return true;
                    }
                } else if (i2 == 2) {
                    float x2 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f4 = x2 - this.p0;
                    if (thumbScrollRange != 0) {
                        f = f4 / thumbScrollRange;
                    } else {
                        f = f4 > 0.0f ? 1.0f : -1.0f;
                    }
                    boolean z3 = l15.a;
                    if (getLayoutDirection() == 1) {
                        f = -f;
                    }
                    float f5 = this.t0;
                    float f6 = f + f5;
                    if (f6 >= 0.0f) {
                        f2 = f6 > 1.0f ? 1.0f : f6;
                    }
                    if (f2 != f5) {
                        this.p0 = x2;
                        setThumbPosition(f2);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.n0 == 2) {
                    this.n0 = 0;
                    if (motionEvent.getAction() == 1) {
                        z = false;
                    } else {
                        z = false;
                    }
                    zIsChecked = isChecked();
                    if (z) {
                        velocityTracker.computeCurrentVelocity(1000);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) > this.s0) {
                            boolean z4 = l15.a;
                            if (getLayoutDirection() == 1) {
                            }
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.n0 = 0;
                velocityTracker.clear();
            }
        } else {
            float x3 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (isEnabled() && this.R != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.R;
                Rect rect = this.K0;
                drawable.getPadding(rect);
                int i3 = this.y0 - i;
                int i4 = (this.x0 + thumbOffset) - i;
                int i5 = this.w0 + i4 + rect.left + rect.right + i;
                int i6 = this.A0 + i;
                if (x3 > i4 && x3 < i5 && y2 > i3 && y2 < i6) {
                    this.n0 = 1;
                    this.p0 = x3;
                    this.q0 = y2;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z) {
        super.setAllCaps(z);
        getEmojiTextViewHelper().c(z);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        super.setChecked(z);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.i0;
                if (string == null) {
                    string = getResources().getString(org.clipbox.player.R.string.abc_capital_on);
                }
                Object obj = string;
                WeakHashMap weakHashMap = zz4.a;
                new jz4(org.clipbox.player.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.k0;
            if (string2 == null) {
                string2 = getResources().getString(org.clipbox.player.R.string.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = zz4.a;
            new jz4(org.clipbox.player.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, obj2);
        }
        if (getWindowToken() == null || !isLaidOut()) {
            ObjectAnimator objectAnimator = this.H0;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            setThumbPosition(zIsChecked ? 1.0f : 0.0f);
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, L0, zIsChecked ? 1.0f : 0.0f);
        this.H0 = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(250L);
        this.H0.setAutoCancel(true);
        this.H0.start();
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(y86.g(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z) {
        getEmojiTextViewHelper().d(z);
        setTextOnInternal(this.i0);
        setTextOffInternal(this.k0);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z) {
        this.B0 = z;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z) {
        if (this.m0 != z) {
            this.m0 = z;
            requestLayout();
            if (z) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z) {
        this.h0 = z;
        invalidate();
    }

    public void setSwitchMinWidth(int i) {
        this.f0 = i;
        requestLayout();
    }

    public void setSwitchPadding(int i) {
        this.g0 = i;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.C0;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.k0;
        if (string == null) {
            string = getResources().getString(org.clipbox.player.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = zz4.a;
        new jz4(org.clipbox.player.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.i0;
        if (string == null) {
            string = getResources().getString(org.clipbox.player.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = zz4.a;
        new jz4(org.clipbox.player.R.id.tag_state_description, CharSequence.class, 64, 30, 2).f(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.R;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.R = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.t0 = f;
        invalidate();
    }

    public void setThumbResource(int i) {
        setThumbDrawable(l26.h(getContext(), i));
    }

    public void setThumbTextPadding(int i) {
        this.e0 = i;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.S = colorStateList;
        this.U = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.T = mode;
        this.V = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.W;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.W = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i) {
        setTrackDrawable(l26.h(getContext(), i));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.a0 = colorStateList;
        this.c0 = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.b0 = mode;
        this.d0 = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.R || drawable == this.W;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i) {
        Typeface typeface;
        int resourceId;
        super(context, attributeSet, org.clipbox.player.R.attr.switchStyle);
        this.S = null;
        this.T = null;
        this.U = false;
        this.V = false;
        this.a0 = null;
        this.b0 = null;
        this.c0 = false;
        this.d0 = false;
        this.r0 = VelocityTracker.obtain();
        this.B0 = true;
        this.K0 = new Rect();
        ua4.a(getContext(), this);
        TextPaint textPaint = new TextPaint(1);
        this.C0 = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = lf3.v;
        l65 l65VarE = l65.E(context, attributeSet, iArr, org.clipbox.player.R.attr.switchStyle);
        TypedArray typedArray = (TypedArray) l65VarE.T;
        zz4.l(this, context, iArr, attributeSet, typedArray, org.clipbox.player.R.attr.switchStyle);
        Drawable drawableN = l65VarE.n(2);
        this.R = drawableN;
        if (drawableN != null) {
            drawableN.setCallback(this);
        }
        Drawable drawableN2 = l65VarE.n(11);
        this.W = drawableN2;
        if (drawableN2 != null) {
            drawableN2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.m0 = typedArray.getBoolean(3, true);
        this.e0 = typedArray.getDimensionPixelSize(8, 0);
        this.f0 = typedArray.getDimensionPixelSize(5, 0);
        this.g0 = typedArray.getDimensionPixelSize(6, 0);
        this.h0 = typedArray.getBoolean(4, false);
        ColorStateList colorStateListL = l65VarE.l(9);
        if (colorStateListL != null) {
            this.S = colorStateListL;
            this.U = true;
        }
        PorterDuff.Mode modeC = vx0.c(typedArray.getInt(10, -1), null);
        if (this.T != modeC) {
            this.T = modeC;
            this.V = true;
        }
        if (this.U || this.V) {
            a();
        }
        ColorStateList colorStateListL2 = l65VarE.l(12);
        if (colorStateListL2 != null) {
            this.a0 = colorStateListL2;
            this.c0 = true;
        }
        PorterDuff.Mode modeC2 = vx0.c(typedArray.getInt(13, -1), null);
        if (this.b0 != modeC2) {
            this.b0 = modeC2;
            this.d0 = true;
        }
        if (this.c0 || this.d0) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, lf3.w);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = yf3.b(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.D0 = colorStateList;
            } else {
                this.D0 = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i2 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i3 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i2 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i2 != 2) {
                typeface = i2 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i3 > 0) {
                Typeface typefaceDefaultFromStyle = typeface == null ? Typeface.defaultFromStyle(i3) : Typeface.create(typeface, i3);
                setSwitchTypeface(typefaceDefaultFromStyle);
                int i4 = (~(typefaceDefaultFromStyle != null ? typefaceDefaultFromStyle.getStyle() : 0)) & i3;
                textPaint.setFakeBoldText((i4 & 1) != 0);
                textPaint.setTextSkewX((2 & i4) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                n9 n9Var = new n9();
                n9Var.R = context2.getResources().getConfiguration().locale;
                this.G0 = n9Var;
            } else {
                this.G0 = null;
            }
            setTextOnInternal(this.i0);
            setTextOffInternal(this.k0);
            typedArrayObtainStyledAttributes.recycle();
        }
        new ef(this).f(attributeSet, org.clipbox.player.R.attr.switchStyle);
        l65VarE.G();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.o0 = viewConfiguration.getScaledTouchSlop();
        this.s0 = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, org.clipbox.player.R.attr.switchStyle);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
