package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.crypto.tink.subtle.Base64;
import defpackage.af3;
import defpackage.cd;
import defpackage.d90;
import defpackage.e90;
import defpackage.ev3;
import defpackage.f90;
import defpackage.g90;
import defpackage.h90;
import defpackage.k6;
import defpackage.ka;
import defpackage.kk5;
import defpackage.l26;
import defpackage.nx0;
import defpackage.nz4;
import defpackage.sc6;
import defpackage.si5;
import defpackage.tj5;
import defpackage.uj5;
import defpackage.ut;
import defpackage.uu3;
import defpackage.v94;
import defpackage.vj5;
import defpackage.w94;
import defpackage.xm2;
import defpackage.y92;
import defpackage.y94;
import defpackage.yf3;
import defpackage.z65;
import defpackage.z92;
import defpackage.zz4;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class Chip extends cd implements g90, ev3, z92 {
    public static final Rect r0 = new Rect();
    public static final int[] s0 = {R.attr.state_selected};
    public static final int[] t0 = {R.attr.state_checkable};
    public h90 V;
    public InsetDrawable W;
    public RippleDrawable a0;
    public View.OnClickListener b0;
    public CompoundButton.OnCheckedChangeListener c0;
    public y92 d0;
    public boolean e0;
    public boolean f0;
    public boolean g0;
    public boolean h0;
    public boolean i0;
    public int j0;
    public int k0;
    public CharSequence l0;
    public final f90 m0;
    public boolean n0;
    public final Rect o0;
    public final RectF p0;
    public final e90 q0;

    public Chip(Context context, AttributeSet attributeSet) {
        int resourceId;
        int resourceId2;
        int resourceId3;
        super(si5.c(context, attributeSet, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, org.clipbox.player.R.attr.chipStyle);
        this.o0 = new Rect();
        this.p0 = new RectF();
        this.q0 = new e90(this, 0);
        Context context2 = getContext();
        if (attributeSet != null) {
            attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background");
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") != null) {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") != null) {
                throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") != null) {
                throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
            }
            if (!attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) != 1 || attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) != 1) {
                throw new UnsupportedOperationException("Chip does not support multi-line text");
            }
            attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627);
        }
        h90 h90Var = new h90(context2, attributeSet);
        Context context3 = h90Var.W0;
        int[] iArr = af3.g;
        TypedArray typedArrayL = kk5.l(context3, attributeSet, iArr, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        h90Var.w1 = typedArrayL.hasValue(37);
        Context context4 = h90Var.W0;
        ColorStateList colorStateListB = tj5.b(context4, typedArrayL, 24);
        if (h90Var.p0 != colorStateListB) {
            h90Var.p0 = colorStateListB;
            h90Var.onStateChange(h90Var.getState());
        }
        ColorStateList colorStateListB2 = tj5.b(context4, typedArrayL, 11);
        if (h90Var.q0 != colorStateListB2) {
            h90Var.q0 = colorStateListB2;
            h90Var.onStateChange(h90Var.getState());
        }
        float dimension = typedArrayL.getDimension(19, 0.0f);
        if (h90Var.r0 != dimension) {
            h90Var.r0 = dimension;
            h90Var.invalidateSelf();
            h90Var.x();
        }
        if (typedArrayL.hasValue(12)) {
            h90Var.D(typedArrayL.getDimension(12, 0.0f));
        }
        h90Var.I(tj5.b(context4, typedArrayL, 22));
        h90Var.J(typedArrayL.getDimension(23, 0.0f));
        h90Var.S(tj5.b(context4, typedArrayL, 36));
        String text = typedArrayL.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(h90Var.w0, text);
        y94 y94Var = h90Var.c1;
        if (!zEquals) {
            h90Var.w0 = text;
            y94Var.e = true;
            h90Var.invalidateSelf();
            h90Var.x();
        }
        v94 v94Var = (!typedArrayL.hasValue(0) || (resourceId3 = typedArrayL.getResourceId(0, 0)) == 0) ? null : new v94(context4, resourceId3);
        v94Var.k = typedArrayL.getDimension(1, v94Var.k);
        y94Var.c(v94Var, context4);
        int i = typedArrayL.getInt(3, 0);
        if (i == 1) {
            h90Var.t1 = TextUtils.TruncateAt.START;
        } else if (i == 2) {
            h90Var.t1 = TextUtils.TruncateAt.MIDDLE;
        } else if (i == 3) {
            h90Var.t1 = TextUtils.TruncateAt.END;
        }
        h90Var.H(typedArrayL.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            h90Var.H(typedArrayL.getBoolean(15, false));
        }
        h90Var.E(tj5.d(context4, typedArrayL, 14));
        if (typedArrayL.hasValue(17)) {
            h90Var.G(tj5.b(context4, typedArrayL, 17));
        }
        h90Var.F(typedArrayL.getDimension(16, -1.0f));
        h90Var.P(typedArrayL.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            h90Var.P(typedArrayL.getBoolean(26, false));
        }
        h90Var.K(tj5.d(context4, typedArrayL, 25));
        h90Var.O(tj5.b(context4, typedArrayL, 30));
        h90Var.M(typedArrayL.getDimension(28, 0.0f));
        h90Var.z(typedArrayL.getBoolean(6, false));
        h90Var.C(typedArrayL.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            h90Var.C(typedArrayL.getBoolean(8, false));
        }
        h90Var.A(tj5.d(context4, typedArrayL, 7));
        if (typedArrayL.hasValue(9)) {
            h90Var.B(tj5.b(context4, typedArrayL, 9));
        }
        h90Var.M0 = (!typedArrayL.hasValue(39) || (resourceId2 = typedArrayL.getResourceId(39, 0)) == 0) ? null : xm2.a(context4, resourceId2);
        h90Var.N0 = (!typedArrayL.hasValue(33) || (resourceId = typedArrayL.getResourceId(33, 0)) == 0) ? null : xm2.a(context4, resourceId);
        float dimension2 = typedArrayL.getDimension(21, 0.0f);
        if (h90Var.O0 != dimension2) {
            h90Var.O0 = dimension2;
            h90Var.invalidateSelf();
            h90Var.x();
        }
        h90Var.R(typedArrayL.getDimension(35, 0.0f));
        h90Var.Q(typedArrayL.getDimension(34, 0.0f));
        float dimension3 = typedArrayL.getDimension(41, 0.0f);
        if (h90Var.R0 != dimension3) {
            h90Var.R0 = dimension3;
            h90Var.invalidateSelf();
            h90Var.x();
        }
        float dimension4 = typedArrayL.getDimension(40, 0.0f);
        if (h90Var.S0 != dimension4) {
            h90Var.S0 = dimension4;
            h90Var.invalidateSelf();
            h90Var.x();
        }
        h90Var.N(typedArrayL.getDimension(29, 0.0f));
        h90Var.L(typedArrayL.getDimension(27, 0.0f));
        float dimension5 = typedArrayL.getDimension(13, 0.0f);
        if (h90Var.V0 != dimension5) {
            h90Var.V0 = dimension5;
            h90Var.invalidateSelf();
            h90Var.x();
        }
        h90Var.v1 = typedArrayL.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayL.recycle();
        kk5.a(context2, attributeSet, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action);
        kk5.b(context2, attributeSet, iArr, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action);
        this.i0 = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.k0 = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(sc6.b(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(h90Var);
        h90Var.j(nz4.i(this));
        kk5.a(context2, attributeSet, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action);
        kk5.b(context2, attributeSet, iArr, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, org.clipbox.player.R.attr.chipStyle, org.clipbox.player.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.m0 = new f90(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new k6(this, 1));
        }
        setChecked(this.e0);
        setText(h90Var.w0);
        setEllipsize(h90Var.t1);
        h();
        if (!this.V.u1) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.i0) {
            setMinHeight(this.k0);
        }
        this.j0 = getLayoutDirection();
        super.setOnCheckedChangeListener(new d90(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.p0;
        rectF.setEmpty();
        if (d() && this.b0 != null) {
            h90 h90Var = this.V;
            Rect bounds = h90Var.getBounds();
            rectF.setEmpty();
            if (h90Var.V()) {
                float f = h90Var.V0 + h90Var.U0 + h90Var.G0 + h90Var.T0 + h90Var.S0;
                if (nx0.a(h90Var) == 0) {
                    float f2 = bounds.right;
                    rectF.right = f2;
                    rectF.left = f2 - f;
                } else {
                    float f3 = bounds.left;
                    rectF.left = f3;
                    rectF.right = f3 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i = (int) closeIconTouchBounds.left;
        int i2 = (int) closeIconTouchBounds.top;
        int i3 = (int) closeIconTouchBounds.right;
        int i4 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.o0;
        rect.set(i, i2, i3, i4);
        return rect;
    }

    private v94 getTextAppearance() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.c1.g;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z) {
        if (this.g0 != z) {
            this.g0 = z;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z) {
        if (this.f0 != z) {
            this.f0 = z;
            refreshDrawableState();
        }
    }

    public final void c(int i) {
        this.k0 = i;
        if (!this.i0) {
            InsetDrawable insetDrawable = this.W;
            if (insetDrawable == null) {
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.W = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i - ((int) this.V.r0));
        int iMax2 = Math.max(0, i - this.V.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.W;
            if (insetDrawable2 == null) {
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.W = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    f();
                    return;
                }
                return;
            }
        }
        int i2 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i3 = iMax > 0 ? iMax / 2 : 0;
        if (this.W != null) {
            Rect rect = new Rect();
            this.W.getPadding(rect);
            if (rect.top == i3 && rect.bottom == i3 && rect.left == i2 && rect.right == i2) {
                f();
                return;
            }
        }
        if (getMinHeight() != i) {
            setMinHeight(i);
        }
        if (getMinWidth() != i) {
            setMinWidth(i);
        }
        this.W = new InsetDrawable((Drawable) this.V, i2, i3, i2, i3);
        f();
    }

    public final boolean d() {
        h90 h90Var = this.V;
        if (h90Var == null) {
            return false;
        }
        Object obj = h90Var.D0;
        if (obj == null) {
            obj = null;
        } else if (obj instanceof z65) {
            obj = null;
        }
        return obj != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.n0) {
            return this.m0.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i;
        if (!this.n0) {
            return super.dispatchKeyEvent(keyEvent);
        }
        f90 f90Var = this.m0;
        f90Var.getClass();
        boolean zQ = false;
        int i2 = 0;
        zQ = false;
        zQ = false;
        zQ = false;
        zQ = false;
        zQ = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i3 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case Base64.Encoder.LINE_GROUPS /* 19 */:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i3 = 33;
                                } else if (keyCode == 21) {
                                    i3 = 17;
                                } else if (keyCode != 22) {
                                    i3 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z = false;
                                while (i2 < repeatCount && f90Var.q(i3, null)) {
                                    i2++;
                                    z = true;
                                }
                                zQ = z;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i = f90Var.l;
                                if (i != Integer.MIN_VALUE) {
                                    f90Var.s(i, 16, null);
                                }
                                zQ = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i = f90Var.l;
                    if (i != Integer.MIN_VALUE) {
                        f90Var.s(i, 16, null);
                    }
                    zQ = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zQ = f90Var.q(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zQ = f90Var.q(1, null);
            }
        }
        if (!zQ || f90Var.l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // defpackage.cd, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i;
        super.drawableStateChanged();
        h90 h90Var = this.V;
        boolean zY = false;
        if (h90Var != null && h90.w(h90Var.D0)) {
            h90 h90Var2 = this.V;
            ?? IsEnabled = isEnabled();
            int i2 = IsEnabled;
            if (this.h0) {
                i2 = IsEnabled + 1;
            }
            int i3 = i2;
            if (this.g0) {
                i3 = i2 + 1;
            }
            int i4 = i3;
            if (this.f0) {
                i4 = i3 + 1;
            }
            int i5 = i4;
            if (isChecked()) {
                i5 = i4 + 1;
            }
            int[] iArr = new int[i5];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i = 1;
            } else {
                i = 0;
            }
            if (this.h0) {
                iArr[i] = 16842908;
                i++;
            }
            if (this.g0) {
                iArr[i] = 16843623;
                i++;
            }
            if (this.f0) {
                iArr[i] = 16842919;
                i++;
            }
            if (isChecked()) {
                iArr[i] = 16842913;
            }
            if (!Arrays.equals(h90Var2.q1, iArr)) {
                h90Var2.q1 = iArr;
                if (h90Var2.V()) {
                    zY = h90Var2.y(h90Var2.getState(), iArr);
                }
            }
        }
        if (zY) {
            invalidate();
        }
    }

    public final void e() {
        h90 h90Var;
        if (!d() || (h90Var = this.V) == null || !h90Var.C0 || this.b0 == null) {
            zz4.m(this, null);
            this.n0 = false;
        } else {
            zz4.m(this, this.m0);
            this.n0 = true;
        }
    }

    public final void f() {
        this.a0 = new RippleDrawable(vj5.c(this.V.v0), getBackgroundDrawable(), null);
        this.V.getClass();
        RippleDrawable rippleDrawable = this.a0;
        WeakHashMap weakHashMap = zz4.a;
        setBackground(rippleDrawable);
        g();
    }

    public final void g() {
        h90 h90Var;
        if (TextUtils.isEmpty(getText()) || (h90Var = this.V) == null) {
            return;
        }
        int iT = (int) (h90Var.t() + h90Var.V0 + h90Var.S0);
        h90 h90Var2 = this.V;
        int iS = (int) (h90Var2.s() + h90Var2.O0 + h90Var2.R0);
        if (this.W != null) {
            Rect rect = new Rect();
            this.W.getPadding(rect);
            iS += rect.left;
            iT += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = zz4.a;
        setPaddingRelative(iS, paddingTop, iT, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.l0)) {
            return this.l0;
        }
        h90 h90Var = this.V;
        if (h90Var == null || !h90Var.I0) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).b0.a) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.W;
        return insetDrawable == null ? this.V : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.K0;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.L0;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.q0;
        }
        return null;
    }

    public float getChipCornerRadius() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return Math.max(0.0f, h90Var.u());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.V;
    }

    public float getChipEndPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.V0;
        }
        return 0.0f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getChipIcon() {
        Drawable drawable;
        h90 h90Var = this.V;
        if (h90Var == null || (drawable = h90Var.y0) == 0) {
            return null;
        }
        if (!(drawable instanceof z65)) {
            return drawable;
        }
        return null;
    }

    public float getChipIconSize() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.A0;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.z0;
        }
        return null;
    }

    public float getChipMinHeight() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.r0;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.O0;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.t0;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.u0;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Drawable getCloseIcon() {
        Drawable drawable;
        h90 h90Var = this.V;
        if (h90Var == null || (drawable = h90Var.D0) == 0) {
            return null;
        }
        if (!(drawable instanceof z65)) {
            return drawable;
        }
        return null;
    }

    public CharSequence getCloseIconContentDescription() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.H0;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.U0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.G0;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.T0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.F0;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.t1;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.n0) {
            f90 f90Var = this.m0;
            if (f90Var.l == 1 || f90Var.k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public xm2 getHideMotionSpec() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.N0;
        }
        return null;
    }

    public float getIconEndPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.Q0;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.P0;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.v0;
        }
        return null;
    }

    public uu3 getShapeAppearanceModel() {
        return this.V.R.a;
    }

    public xm2 getShowMotionSpec() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.M0;
        }
        return null;
    }

    public float getTextEndPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.S0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        h90 h90Var = this.V;
        if (h90Var != null) {
            return h90Var.R0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        h90 h90Var = this.V;
        if (h90Var != null) {
            paint.drawableState = h90Var.getState();
        }
        v94 textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.q0);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        uj5.c(this, this.V);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, s0);
        }
        h90 h90Var = this.V;
        if (h90Var != null && h90Var.I0) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, t0);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.n0) {
            f90 f90Var = this.m0;
            int i2 = f90Var.l;
            if (i2 != Integer.MIN_VALUE) {
                f90Var.j(i2);
            }
            if (z) {
                f90Var.q(i, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        h90 h90Var = this.V;
        int i2 = 0;
        accessibilityNodeInfo.setCheckable(h90Var != null && h90Var.I0);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            AccessibilityNodeInfoCompat accessibilityNodeInfoCompatWrap = AccessibilityNodeInfoCompat.wrap(accessibilityNodeInfo);
            if (chipGroup.T) {
                int i3 = 0;
                while (true) {
                    if (i2 >= chipGroup.getChildCount()) {
                        i3 = -1;
                        break;
                    }
                    View childAt = chipGroup.getChildAt(i2);
                    if ((childAt instanceof Chip) && chipGroup.getChildAt(i2).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i3++;
                        }
                    }
                    i2++;
                }
                i = i3;
            } else {
                i = -1;
            }
            Object tag = getTag(org.clipbox.player.R.id.row_index_key);
            accessibilityNodeInfoCompatWrap.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i, 1, false, isChecked()));
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i) {
        return (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) ? PointerIcon.getSystemIcon(getContext(), 1002) : super.onResolvePointerIcon(motionEvent, i);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        if (this.j0 != i) {
            this.j0 = i;
            g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f0) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z = true;
                }
                z = false;
            } else {
                if (this.f0) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.b0;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.n0) {
                        this.m0.x(1, 1);
                    }
                    z = true;
                }
                setCloseIconPressed(false);
            }
            z = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z = true;
        } else {
            z = false;
        }
        return z || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.l0 = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.a0) {
            super.setBackground(drawable);
        }
    }

    @Override // defpackage.cd, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.a0) {
            super.setBackgroundDrawable(drawable);
        }
    }

    public void setCheckable(boolean z) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.z(z);
        }
    }

    public void setCheckableResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.z(h90Var.W0.getResources().getBoolean(i));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z) {
        h90 h90Var = this.V;
        if (h90Var == null) {
            this.e0 = z;
        } else if (h90Var.I0) {
            super.setChecked(z);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.A(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z) {
        setCheckedIconVisible(z);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i) {
        setCheckedIconVisible(i);
    }

    public void setCheckedIconResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.A(l26.h(h90Var.W0, i));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.B(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.B(yf3.b(h90Var.W0, i));
        }
    }

    public void setCheckedIconVisible(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.C(h90Var.W0.getResources().getBoolean(i));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.q0 == colorStateList) {
            return;
        }
        h90Var.q0 = colorStateList;
        h90Var.onStateChange(h90Var.getState());
    }

    public void setChipBackgroundColorResource(int i) {
        ColorStateList colorStateListB;
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.q0 == (colorStateListB = yf3.b(h90Var.W0, i))) {
            return;
        }
        h90Var.q0 = colorStateListB;
        h90Var.onStateChange(h90Var.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.D(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.D(h90Var.W0.getResources().getDimension(i));
        }
    }

    public void setChipDrawable(h90 h90Var) {
        h90 h90Var2 = this.V;
        if (h90Var2 != h90Var) {
            if (h90Var2 != null) {
                h90Var2.s1 = new WeakReference(null);
            }
            this.V = h90Var;
            h90Var.u1 = false;
            h90Var.s1 = new WeakReference(this);
            c(this.k0);
        }
    }

    public void setChipEndPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.V0 == f) {
            return;
        }
        h90Var.V0 = f;
        h90Var.invalidateSelf();
        h90Var.x();
    }

    public void setChipEndPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            float dimension = h90Var.W0.getResources().getDimension(i);
            if (h90Var.V0 != dimension) {
                h90Var.V0 = dimension;
                h90Var.invalidateSelf();
                h90Var.x();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.E(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z) {
        setChipIconVisible(z);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i) {
        setChipIconVisible(i);
    }

    public void setChipIconResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.E(l26.h(h90Var.W0, i));
        }
    }

    public void setChipIconSize(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.F(f);
        }
    }

    public void setChipIconSizeResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.F(h90Var.W0.getResources().getDimension(i));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.G(colorStateList);
        }
    }

    public void setChipIconTintResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.G(yf3.b(h90Var.W0, i));
        }
    }

    public void setChipIconVisible(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.H(h90Var.W0.getResources().getBoolean(i));
        }
    }

    public void setChipMinHeight(float f) {
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.r0 == f) {
            return;
        }
        h90Var.r0 = f;
        h90Var.invalidateSelf();
        h90Var.x();
    }

    public void setChipMinHeightResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            float dimension = h90Var.W0.getResources().getDimension(i);
            if (h90Var.r0 != dimension) {
                h90Var.r0 = dimension;
                h90Var.invalidateSelf();
                h90Var.x();
            }
        }
    }

    public void setChipStartPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.O0 == f) {
            return;
        }
        h90Var.O0 = f;
        h90Var.invalidateSelf();
        h90Var.x();
    }

    public void setChipStartPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            float dimension = h90Var.W0.getResources().getDimension(i);
            if (h90Var.O0 != dimension) {
                h90Var.O0 = dimension;
                h90Var.invalidateSelf();
                h90Var.x();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.I(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.I(yf3.b(h90Var.W0, i));
        }
    }

    public void setChipStrokeWidth(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.J(f);
        }
    }

    public void setChipStrokeWidthResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.J(h90Var.W0.getResources().getDimension(i));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i) {
        setText(getResources().getString(i));
    }

    public void setCloseIcon(Drawable drawable) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.K(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.H0 == charSequence) {
            return;
        }
        ut utVarC = ut.c();
        utVarC.getClass();
        ka kaVar = w94.a;
        h90Var.H0 = utVarC.d(charSequence);
        h90Var.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z) {
        setCloseIconVisible(z);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i) {
        setCloseIconVisible(i);
    }

    public void setCloseIconEndPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.L(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.L(h90Var.W0.getResources().getDimension(i));
        }
    }

    public void setCloseIconResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.K(l26.h(h90Var.W0, i));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.M(f);
        }
    }

    public void setCloseIconSizeResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.M(h90Var.W0.getResources().getDimension(i));
        }
    }

    public void setCloseIconStartPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.N(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.N(h90Var.W0.getResources().getDimension(i));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.O(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.O(yf3.b(h90Var.W0, i));
        }
    }

    public void setCloseIconVisible(int i) {
        setCloseIconVisible(getResources().getBoolean(i));
    }

    @Override // defpackage.cd, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // defpackage.cd, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i, int i2, int i3, int i4) {
        if (i != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i, i2, i3, i4);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.j(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.V == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.t1 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z) {
        this.i0 = z;
        c(this.k0);
    }

    @Override // android.widget.TextView
    public void setGravity(int i) {
        if (i != 8388627) {
            return;
        }
        super.setGravity(i);
    }

    public void setHideMotionSpec(xm2 xm2Var) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.N0 = xm2Var;
        }
    }

    public void setHideMotionSpecResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.N0 = xm2.a(h90Var.W0, i);
        }
    }

    public void setIconEndPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.Q(f);
        }
    }

    public void setIconEndPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.Q(h90Var.W0.getResources().getDimension(i));
        }
    }

    public void setIconStartPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.R(f);
        }
    }

    public void setIconStartPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.R(h90Var.W0.getResources().getDimension(i));
        }
    }

    @Override // defpackage.z92
    public void setInternalOnCheckedChangeListener(y92 y92Var) {
        this.d0 = y92Var;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i) {
        if (this.V == null) {
            return;
        }
        super.setLayoutDirection(i);
    }

    @Override // android.widget.TextView
    public void setLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i) {
        super.setMaxWidth(i);
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.v1 = i;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i) {
        if (i > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.c0 = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.b0 = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.S(colorStateList);
        }
        this.V.getClass();
        f();
    }

    public void setRippleColorResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.S(yf3.b(h90Var.W0, i));
            this.V.getClass();
            f();
        }
    }

    @Override // defpackage.ev3
    public void setShapeAppearanceModel(uu3 uu3Var) {
        this.V.setShapeAppearanceModel(uu3Var);
    }

    public void setShowMotionSpec(xm2 xm2Var) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.M0 = xm2Var;
        }
    }

    public void setShowMotionSpecResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.M0 = xm2.a(h90Var.W0, i);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        if (!z) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        h90 h90Var = this.V;
        if (h90Var == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(h90Var.u1 ? null : charSequence, bufferType);
        h90 h90Var2 = this.V;
        if (h90Var2 == null || TextUtils.equals(h90Var2.w0, charSequence)) {
            return;
        }
        h90Var2.w0 = charSequence;
        h90Var2.c1.e = true;
        h90Var2.invalidateSelf();
        h90Var2.x();
    }

    public void setTextAppearance(v94 v94Var) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.c1.c(v94Var, h90Var.W0);
        }
        h();
    }

    public void setTextAppearanceResource(int i) {
        setTextAppearance(getContext(), i);
    }

    public void setTextEndPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.S0 == f) {
            return;
        }
        h90Var.S0 = f;
        h90Var.invalidateSelf();
        h90Var.x();
    }

    public void setTextEndPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            float dimension = h90Var.W0.getResources().getDimension(i);
            if (h90Var.S0 != dimension) {
                h90Var.S0 = dimension;
                h90Var.invalidateSelf();
                h90Var.x();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i, float f) {
        super.setTextSize(i, f);
        h90 h90Var = this.V;
        if (h90Var != null) {
            float fApplyDimension = TypedValue.applyDimension(i, f, getResources().getDisplayMetrics());
            y94 y94Var = h90Var.c1;
            v94 v94Var = y94Var.g;
            if (v94Var != null) {
                v94Var.k = fApplyDimension;
                y94Var.a.setTextSize(fApplyDimension);
                h90Var.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        h90 h90Var = this.V;
        if (h90Var == null || h90Var.R0 == f) {
            return;
        }
        h90Var.R0 = f;
        h90Var.invalidateSelf();
        h90Var.x();
    }

    public void setTextStartPaddingResource(int i) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            float dimension = h90Var.W0.getResources().getDimension(i);
            if (h90Var.R0 != dimension) {
                h90Var.R0 = dimension;
                h90Var.invalidateSelf();
                h90Var.x();
            }
        }
    }

    public void setCloseIconVisible(boolean z) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.P(z);
        }
        e();
    }

    public void setCheckedIconVisible(boolean z) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.C(z);
        }
    }

    public void setChipIconVisible(boolean z) {
        h90 h90Var = this.V;
        if (h90Var != null) {
            h90Var.H(z);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i) {
        super.setTextAppearance(context, i);
        h90 h90Var = this.V;
        if (h90Var != null) {
            Context context2 = h90Var.W0;
            h90Var.c1.c(new v94(context2, i), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i) {
        super.setTextAppearance(i);
        h90 h90Var = this.V;
        if (h90Var != null) {
            Context context = h90Var.W0;
            h90Var.c1.c(new v94(context, i), context);
        }
        h();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
    }

    @Override // defpackage.cd, android.view.View
    public void setBackgroundResource(int i) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
    }
}
