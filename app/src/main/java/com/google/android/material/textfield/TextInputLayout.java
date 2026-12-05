package com.google.android.material.textfield;

import android.R;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.animation.LinearInterpolator;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.material.internal.CheckableImageButton;
import defpackage.ab;
import defpackage.ae;
import defpackage.af3;
import defpackage.c40;
import defpackage.ca2;
import defpackage.ca4;
import defpackage.d81;
import defpackage.da2;
import defpackage.da4;
import defpackage.e92;
import defpackage.ea4;
import defpackage.ed0;
import defpackage.ek4;
import defpackage.fa4;
import defpackage.fc0;
import defpackage.ga4;
import defpackage.gu1;
import defpackage.gv1;
import defpackage.hj0;
import defpackage.hk0;
import defpackage.hn3;
import defpackage.hu1;
import defpackage.j73;
import defpackage.jf;
import defpackage.jz0;
import defpackage.ka;
import defpackage.kk5;
import defpackage.l26;
import defpackage.l65;
import defpackage.mn3;
import defpackage.mx0;
import defpackage.o06;
import defpackage.os;
import defpackage.q31;
import defpackage.qj5;
import defpackage.qz4;
import defpackage.r31;
import defpackage.rl0;
import defpackage.s4;
import defpackage.sc0;
import defpackage.sc6;
import defpackage.si5;
import defpackage.sj5;
import defpackage.sl0;
import defpackage.tj5;
import defpackage.tu3;
import defpackage.uj5;
import defpackage.ut;
import defpackage.ut0;
import defpackage.uu3;
import defpackage.v01;
import defpackage.v94;
import defpackage.vx0;
import defpackage.w76;
import defpackage.w94;
import defpackage.x;
import defpackage.yf3;
import defpackage.yz3;
import defpackage.zz4;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int[][] t1 = {new int[]{R.attr.state_pressed}, new int[0]};
    public da2 A0;
    public StateListDrawable B0;
    public boolean C0;
    public da2 D0;
    public da2 E0;
    public uu3 F0;
    public boolean G0;
    public final int H0;
    public int I0;
    public int J0;
    public int K0;
    public int L0;
    public int M0;
    public int N0;
    public int O0;
    public final Rect P0;
    public final Rect Q0;
    public final FrameLayout R;
    public final RectF R0;
    public final yz3 S;
    public Typeface S0;
    public final r31 T;
    public ColorDrawable T0;
    public EditText U;
    public int U0;
    public CharSequence V;
    public final LinkedHashSet V0;
    public int W;
    public ColorDrawable W0;
    public int X0;
    public Drawable Y0;
    public ColorStateList Z0;
    public int a0;
    public ColorStateList a1;
    public int b0;
    public int b1;
    public int c0;
    public int c1;
    public final hu1 d0;
    public int d1;
    public boolean e0;
    public ColorStateList e1;
    public int f0;
    public int f1;
    public boolean g0;
    public int g1;
    public fa4 h0;
    public int h1;
    public jf i0;
    public int i1;
    public int j0;
    public int j1;
    public int k0;
    public int k1;
    public CharSequence l0;
    public boolean l1;
    public boolean m0;
    public final fc0 m1;
    public jf n0;
    public boolean n1;
    public ColorStateList o0;
    public boolean o1;
    public int p0;
    public ValueAnimator p1;
    public d81 q0;
    public boolean q1;
    public d81 r0;
    public boolean r1;
    public ColorStateList s0;
    public boolean s1;
    public ColorStateList t0;
    public ColorStateList u0;
    public ColorStateList v0;
    public boolean w0;
    public CharSequence x0;
    public boolean y0;
    public da2 z0;

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        super(si5.c(context, attributeSet, org.clipbox.player.R.attr.textInputStyle, org.clipbox.player.R.style.Widget_Design_TextInputLayout), attributeSet, org.clipbox.player.R.attr.textInputStyle);
        this.W = -1;
        this.a0 = -1;
        this.b0 = -1;
        this.c0 = -1;
        this.d0 = new hu1(this);
        this.h0 = new ca4(0);
        this.P0 = new Rect();
        this.Q0 = new Rect();
        this.R0 = new RectF();
        this.V0 = new LinkedHashSet();
        fc0 fc0Var = new fc0(this);
        this.m1 = fc0Var;
        this.s1 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.R = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        LinearInterpolator linearInterpolator = ab.a;
        fc0Var.Q = linearInterpolator;
        fc0Var.h(false);
        fc0Var.P = linearInterpolator;
        fc0Var.h(false);
        if (fc0Var.g != 8388659) {
            fc0Var.g = 8388659;
            fc0Var.h(false);
        }
        kk5.a(context2, attributeSet, org.clipbox.player.R.attr.textInputStyle, org.clipbox.player.R.style.Widget_Design_TextInputLayout);
        int[] iArr = af3.O;
        kk5.b(context2, attributeSet, iArr, org.clipbox.player.R.attr.textInputStyle, org.clipbox.player.R.style.Widget_Design_TextInputLayout, 22, 20, 40, 45, 49);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, org.clipbox.player.R.attr.textInputStyle, org.clipbox.player.R.style.Widget_Design_TextInputLayout);
        l65 l65Var = new l65(context2, typedArrayObtainStyledAttributes);
        yz3 yz3Var = new yz3(this, l65Var);
        this.S = yz3Var;
        this.w0 = typedArrayObtainStyledAttributes.getBoolean(48, true);
        setHint(typedArrayObtainStyledAttributes.getText(4));
        this.o1 = typedArrayObtainStyledAttributes.getBoolean(47, true);
        this.n1 = typedArrayObtainStyledAttributes.getBoolean(42, true);
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            setMinEms(typedArrayObtainStyledAttributes.getInt(6, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(3)) {
            setMinWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(3, -1));
        }
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            setMaxEms(typedArrayObtainStyledAttributes.getInt(5, -1));
        } else if (typedArrayObtainStyledAttributes.hasValue(2)) {
            setMaxWidth(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, -1));
        }
        this.F0 = uu3.b(context2, attributeSet, org.clipbox.player.R.attr.textInputStyle, org.clipbox.player.R.style.Widget_Design_TextInputLayout).a();
        this.H0 = context2.getResources().getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_textinput_box_label_cutout_padding);
        this.J0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(9, 0);
        this.L0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(16, context2.getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.mtrl_textinput_box_stroke_width_default));
        this.M0 = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, context2.getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.mtrl_textinput_box_stroke_width_focused));
        this.K0 = this.L0;
        float dimension = typedArrayObtainStyledAttributes.getDimension(13, -1.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(12, -1.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(10, -1.0f);
        float dimension4 = typedArrayObtainStyledAttributes.getDimension(11, -1.0f);
        tu3 tu3VarE = this.F0.e();
        if (dimension >= 0.0f) {
            tu3VarE.e = new x(dimension);
        }
        if (dimension2 >= 0.0f) {
            tu3VarE.f = new x(dimension2);
        }
        if (dimension3 >= 0.0f) {
            tu3VarE.g = new x(dimension3);
        }
        if (dimension4 >= 0.0f) {
            tu3VarE.h = new x(dimension4);
        }
        this.F0 = tu3VarE.a();
        ColorStateList colorStateListA = tj5.a(context2, l65Var, 7);
        if (colorStateListA != null) {
            int defaultColor = colorStateListA.getDefaultColor();
            this.f1 = defaultColor;
            this.O0 = defaultColor;
            if (colorStateListA.isStateful()) {
                this.g1 = colorStateListA.getColorForState(new int[]{-16842910}, -1);
                this.h1 = colorStateListA.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.i1 = colorStateListA.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.h1 = this.f1;
                ColorStateList colorStateListB = yf3.b(context2, org.clipbox.player.R.color.mtrl_filled_background_color);
                this.g1 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.i1 = colorStateListB.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.O0 = 0;
            this.f1 = 0;
            this.g1 = 0;
            this.h1 = 0;
            this.i1 = 0;
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            ColorStateList colorStateListL = l65Var.l(1);
            this.a1 = colorStateListL;
            this.Z0 = colorStateListL;
        }
        ColorStateList colorStateListA2 = tj5.a(context2, l65Var, 14);
        this.d1 = typedArrayObtainStyledAttributes.getColor(14, 0);
        this.b1 = hj0.a(context2, org.clipbox.player.R.color.mtrl_textinput_default_box_stroke_color);
        this.j1 = hj0.a(context2, org.clipbox.player.R.color.mtrl_textinput_disabled_color);
        this.c1 = hj0.a(context2, org.clipbox.player.R.color.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListA2 != null) {
            setBoxStrokeColorStateList(colorStateListA2);
        }
        if (typedArrayObtainStyledAttributes.hasValue(15)) {
            setBoxStrokeErrorColor(tj5.a(context2, l65Var, 15));
        }
        if (typedArrayObtainStyledAttributes.getResourceId(49, -1) != -1) {
            setHintTextAppearance(typedArrayObtainStyledAttributes.getResourceId(49, 0));
        }
        this.u0 = l65Var.l(24);
        this.v0 = l65Var.l(25);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(40, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(35);
        int i = typedArrayObtainStyledAttributes.getInt(34, 1);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(36, false);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(45, 0);
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(44, false);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(43);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(57, 0);
        CharSequence text3 = typedArrayObtainStyledAttributes.getText(56);
        boolean z3 = typedArrayObtainStyledAttributes.getBoolean(18, false);
        setCounterMaxLength(typedArrayObtainStyledAttributes.getInt(19, -1));
        this.k0 = typedArrayObtainStyledAttributes.getResourceId(22, 0);
        this.j0 = typedArrayObtainStyledAttributes.getResourceId(20, 0);
        setBoxBackgroundMode(typedArrayObtainStyledAttributes.getInt(8, 0));
        setErrorContentDescription(text);
        setErrorAccessibilityLiveRegion(i);
        setCounterOverflowTextAppearance(this.j0);
        setHelperTextTextAppearance(resourceId2);
        setErrorTextAppearance(resourceId);
        setCounterTextAppearance(this.k0);
        setPlaceholderText(text3);
        setPlaceholderTextAppearance(resourceId3);
        if (typedArrayObtainStyledAttributes.hasValue(41)) {
            setErrorTextColor(l65Var.l(41));
        }
        if (typedArrayObtainStyledAttributes.hasValue(46)) {
            setHelperTextColor(l65Var.l(46));
        }
        if (typedArrayObtainStyledAttributes.hasValue(50)) {
            setHintTextColor(l65Var.l(50));
        }
        if (typedArrayObtainStyledAttributes.hasValue(23)) {
            setCounterTextColor(l65Var.l(23));
        }
        if (typedArrayObtainStyledAttributes.hasValue(21)) {
            setCounterOverflowTextColor(l65Var.l(21));
        }
        if (typedArrayObtainStyledAttributes.hasValue(58)) {
            setPlaceholderTextColor(l65Var.l(58));
        }
        r31 r31Var = new r31(this, l65Var);
        this.T = r31Var;
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, true);
        l65Var.G();
        setImportantForAccessibility(2);
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 26 && i2 >= 26) {
            qz4.m(this, 1);
        }
        frameLayout.addView(yz3Var);
        frameLayout.addView(r31Var);
        addView(frameLayout);
        setEnabled(z4);
        setHelperTextEnabled(z2);
        setErrorEnabled(z);
        setCounterEnabled(z3);
        setHelperText(text2);
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.U;
        if (!(editText instanceof AutoCompleteTextView) || editText.getInputType() != 0) {
            return this.z0;
        }
        int iB = sj5.b(org.clipbox.player.R.attr.colorControlHighlight, this.U);
        int i = this.I0;
        int[][] iArr = t1;
        if (i != 2) {
            if (i != 1) {
                return null;
            }
            da2 da2Var = this.z0;
            int i2 = this.O0;
            return new RippleDrawable(new ColorStateList(iArr, new int[]{sj5.f(iB, 0.1f, i2), i2}), da2Var, da2Var);
        }
        Context context = getContext();
        da2 da2Var2 = this.z0;
        int iD = sj5.d(context, org.clipbox.player.R.attr.colorSurface, "TextInputLayout");
        da2 da2Var3 = new da2(da2Var2.R.a);
        int iF = sj5.f(iB, 0.1f, iD);
        da2Var3.k(new ColorStateList(iArr, new int[]{iF, 0}));
        da2Var3.setTint(iD);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iF, iD});
        da2 da2Var4 = new da2(da2Var2.R.a);
        da2Var4.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, da2Var3, da2Var4), da2Var2});
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.B0 == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.B0 = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.B0.addState(new int[0], f(false));
        }
        return this.B0;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.A0 == null) {
            this.A0 = f(true);
        }
        return this.A0;
    }

    public static void k(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                k((ViewGroup) childAt, z);
            }
        }
    }

    private void setEditText(EditText editText) {
        if (this.U != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        getEndIconMode();
        this.U = editText;
        int i = this.W;
        if (i != -1) {
            setMinEms(i);
        } else {
            setMinWidth(this.b0);
        }
        int i2 = this.a0;
        if (i2 != -1) {
            setMaxEms(i2);
        } else {
            setMaxWidth(this.c0);
        }
        this.C0 = false;
        i();
        setTextInputAccessibilityDelegate(new ea4(this));
        Typeface typeface = this.U.getTypeface();
        fc0 fc0Var = this.m1;
        fc0Var.m(typeface);
        float textSize = this.U.getTextSize();
        if (fc0Var.h != textSize) {
            fc0Var.h = textSize;
            fc0Var.h(false);
        }
        int i3 = Build.VERSION.SDK_INT;
        float letterSpacing = this.U.getLetterSpacing();
        if (fc0Var.W != letterSpacing) {
            fc0Var.W = letterSpacing;
            fc0Var.h(false);
        }
        int gravity = this.U.getGravity();
        int i4 = (gravity & (-113)) | 48;
        if (fc0Var.g != i4) {
            fc0Var.g = i4;
            fc0Var.h(false);
        }
        if (fc0Var.f != gravity) {
            fc0Var.f = gravity;
            fc0Var.h(false);
        }
        WeakHashMap weakHashMap = zz4.a;
        this.k1 = editText.getMinimumHeight();
        this.U.addTextChangedListener(new da4(this, editText));
        if (this.Z0 == null) {
            this.Z0 = this.U.getHintTextColors();
        }
        if (this.w0) {
            if (TextUtils.isEmpty(this.x0)) {
                CharSequence hint = this.U.getHint();
                this.V = hint;
                setHint(hint);
                this.U.setHint((CharSequence) null);
            }
            this.y0 = true;
        }
        if (i3 >= 29) {
            p();
        }
        if (this.i0 != null) {
            n(this.U.getText());
        }
        r();
        this.d0.b();
        this.S.bringToFront();
        r31 r31Var = this.T;
        r31Var.bringToFront();
        Iterator it = this.V0.iterator();
        while (it.hasNext()) {
            ((q31) it.next()).a(this);
        }
        r31Var.m();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        u(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.x0)) {
            return;
        }
        this.x0 = charSequence;
        fc0 fc0Var = this.m1;
        if (charSequence == null || !TextUtils.equals(fc0Var.A, charSequence)) {
            fc0Var.A = charSequence;
            fc0Var.B = null;
            Bitmap bitmap = fc0Var.E;
            if (bitmap != null) {
                bitmap.recycle();
                fc0Var.E = null;
            }
            fc0Var.h(false);
        }
        if (this.l1) {
            return;
        }
        j();
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.m0 == z) {
            return;
        }
        if (z) {
            jf jfVar = this.n0;
            if (jfVar != null) {
                this.R.addView(jfVar);
                this.n0.setVisibility(0);
            }
        } else {
            jf jfVar2 = this.n0;
            if (jfVar2 != null) {
                jfVar2.setVisibility(8);
            }
            this.n0 = null;
        }
        this.m0 = z;
    }

    public final void a(float f) {
        fc0 fc0Var = this.m1;
        if (fc0Var.b == f) {
            return;
        }
        if (this.p1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.p1 = valueAnimator;
            valueAnimator.setInterpolator(o06.d(getContext(), org.clipbox.player.R.attr.motionEasingEmphasizedInterpolator, ab.b));
            this.p1.setDuration(o06.c(getContext(), org.clipbox.player.R.attr.motionDurationMedium4, 167));
            this.p1.addUpdateListener(new os(this, 4));
        }
        this.p1.setFloatValues(fc0Var.b, f);
        this.p1.start();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        FrameLayout frameLayout = this.R;
        frameLayout.addView(view, layoutParams2);
        frameLayout.setLayoutParams(layoutParams);
        t();
        setEditText((EditText) view);
    }

    public final void b() {
        int i;
        int i2;
        da2 da2Var = this.z0;
        if (da2Var == null) {
            return;
        }
        uu3 uu3Var = da2Var.R.a;
        uu3 uu3Var2 = this.F0;
        if (uu3Var != uu3Var2) {
            da2Var.setShapeAppearanceModel(uu3Var2);
        }
        if (this.I0 == 2 && (i = this.K0) > -1 && (i2 = this.N0) != 0) {
            da2 da2Var2 = this.z0;
            da2Var2.R.j = i;
            da2Var2.invalidateSelf();
            da2Var2.m(ColorStateList.valueOf(i2));
        }
        int iF = this.O0;
        if (this.I0 == 1) {
            iF = ed0.f(this.O0, sj5.c(getContext(), org.clipbox.player.R.attr.colorSurface, 0));
        }
        this.O0 = iF;
        this.z0.k(ColorStateList.valueOf(iF));
        da2 da2Var3 = this.D0;
        if (da2Var3 != null && this.E0 != null) {
            if (this.K0 > -1 && this.N0 != 0) {
                da2Var3.k(this.U.isFocused() ? ColorStateList.valueOf(this.b1) : ColorStateList.valueOf(this.N0));
                this.E0.k(ColorStateList.valueOf(this.N0));
            }
            invalidate();
        }
        s();
    }

    public final int c() {
        float fD;
        if (!this.w0) {
            return 0;
        }
        int i = this.I0;
        fc0 fc0Var = this.m1;
        if (i == 0) {
            fD = fc0Var.d();
        } else {
            if (i != 2) {
                return 0;
            }
            fD = fc0Var.d() / 2.0f;
        }
        return (int) fD;
    }

    public final d81 d() {
        d81 d81Var = new d81();
        d81Var.T = o06.c(getContext(), org.clipbox.player.R.attr.motionDurationShort2, 87);
        d81Var.U = o06.d(getContext(), org.clipbox.player.R.attr.motionEasingLinearInterpolator, ab.a);
        return d81Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        EditText editText = this.U;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.V != null) {
            boolean z = this.y0;
            this.y0 = false;
            CharSequence hint = editText.getHint();
            this.U.setHint(this.V);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i);
                return;
            } finally {
                this.U.setHint(hint);
                this.y0 = z;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i);
        onProvideAutofillVirtualStructure(viewStructure, i);
        FrameLayout frameLayout = this.R;
        viewStructure.setChildCount(frameLayout.getChildCount());
        for (int i2 = 0; i2 < frameLayout.getChildCount(); i2++) {
            View childAt = frameLayout.getChildAt(i2);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i2);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i);
            if (childAt == this.U) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.r1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.r1 = false;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        da2 da2Var;
        super.draw(canvas);
        boolean z = this.w0;
        fc0 fc0Var = this.m1;
        if (z) {
            TextPaint textPaint = fc0Var.N;
            RectF rectF = fc0Var.e;
            int iSave = canvas.save();
            if (fc0Var.B != null && rectF.width() > 0.0f && rectF.height() > 0.0f) {
                textPaint.setTextSize(fc0Var.G);
                float f = fc0Var.p;
                float f2 = fc0Var.q;
                float f3 = fc0Var.F;
                if (f3 != 1.0f) {
                    canvas.scale(f3, f3, f, f2);
                }
                if (fc0Var.d0 <= 1 || fc0Var.C) {
                    canvas.translate(f, f2);
                    fc0Var.Y.draw(canvas);
                } else {
                    float lineStart = fc0Var.p - fc0Var.Y.getLineStart(0);
                    int alpha = textPaint.getAlpha();
                    canvas.translate(lineStart, f2);
                    float f4 = alpha;
                    textPaint.setAlpha((int) (fc0Var.b0 * f4));
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 31) {
                        textPaint.setShadowLayer(fc0Var.H, fc0Var.I, fc0Var.J, sj5.a(fc0Var.K, textPaint.getAlpha()));
                    }
                    fc0Var.Y.draw(canvas);
                    textPaint.setAlpha((int) (fc0Var.a0 * f4));
                    if (i >= 31) {
                        textPaint.setShadowLayer(fc0Var.H, fc0Var.I, fc0Var.J, sj5.a(fc0Var.K, textPaint.getAlpha()));
                    }
                    int lineBaseline = fc0Var.Y.getLineBaseline(0);
                    CharSequence charSequence = fc0Var.c0;
                    float f5 = lineBaseline;
                    canvas.drawText(charSequence, 0, charSequence.length(), 0.0f, f5, textPaint);
                    if (i >= 31) {
                        textPaint.setShadowLayer(fc0Var.H, fc0Var.I, fc0Var.J, fc0Var.K);
                    }
                    String strTrim = fc0Var.c0.toString().trim();
                    if (strTrim.endsWith("…")) {
                        strTrim = strTrim.substring(0, strTrim.length() - 1);
                    }
                    String str = strTrim;
                    textPaint.setAlpha(alpha);
                    canvas.drawText(str, 0, Math.min(fc0Var.Y.getLineEnd(0), str.length()), 0.0f, f5, (Paint) textPaint);
                    canvas = canvas;
                }
                canvas.restoreToCount(iSave);
            }
        }
        if (this.E0 == null || (da2Var = this.D0) == null) {
            return;
        }
        da2Var.draw(canvas);
        if (this.U.isFocused()) {
            Rect bounds = this.E0.getBounds();
            Rect bounds2 = this.D0.getBounds();
            float f6 = fc0Var.b;
            int iCenterX = bounds2.centerX();
            bounds.left = ab.c(iCenterX, f6, bounds2.left);
            bounds.right = ab.c(iCenterX, f6, bounds2.right);
            this.E0.draw(canvas);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002f  */
    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        boolean z;
        ColorStateList colorStateList;
        if (this.q1) {
            return;
        }
        this.q1 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        fc0 fc0Var = this.m1;
        if (fc0Var != null) {
            fc0Var.L = drawableState;
            ColorStateList colorStateList2 = fc0Var.k;
            if ((colorStateList2 == null || !colorStateList2.isStateful()) && ((colorStateList = fc0Var.j) == null || !colorStateList.isStateful())) {
                z = false;
            } else {
                fc0Var.h(false);
                z = true;
            }
        } else {
            z = false;
        }
        if (this.U != null) {
            WeakHashMap weakHashMap = zz4.a;
            u(isLaidOut() && isEnabled(), false);
        }
        r();
        x();
        if (z) {
            invalidate();
        }
        this.q1 = false;
    }

    public final boolean e() {
        return this.w0 && !TextUtils.isEmpty(this.x0) && (this.z0 instanceof sl0);
    }

    public final da2 f(boolean z) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_shape_corner_size_small_component);
        float f = z ? dimensionPixelOffset : 0.0f;
        EditText editText = this.U;
        float popupElevation = editText instanceof e92 ? ((e92) editText).getPopupElevation() : getResources().getDimensionPixelOffset(org.clipbox.player.R.dimen.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        mn3 mn3Var = new mn3();
        mn3 mn3Var2 = new mn3();
        mn3 mn3Var3 = new mn3();
        mn3 mn3Var4 = new mn3();
        int i = 0;
        v01 v01Var = new v01(i);
        v01 v01Var2 = new v01(i);
        v01 v01Var3 = new v01(i);
        v01 v01Var4 = new v01(i);
        x xVar = new x(f);
        x xVar2 = new x(f);
        x xVar3 = new x(dimensionPixelOffset);
        x xVar4 = new x(dimensionPixelOffset);
        uu3 uu3Var = new uu3();
        uu3Var.a = mn3Var;
        uu3Var.b = mn3Var2;
        uu3Var.c = mn3Var3;
        uu3Var.d = mn3Var4;
        uu3Var.e = xVar;
        uu3Var.f = xVar2;
        uu3Var.g = xVar4;
        uu3Var.h = xVar3;
        uu3Var.i = v01Var;
        uu3Var.j = v01Var2;
        uu3Var.k = v01Var3;
        uu3Var.l = v01Var4;
        EditText editText2 = this.U;
        ColorStateList dropDownBackgroundTintList = editText2 instanceof e92 ? ((e92) editText2).getDropDownBackgroundTintList() : null;
        Context context = getContext();
        if (dropDownBackgroundTintList == null) {
            Paint paint = da2.o0;
            dropDownBackgroundTintList = ColorStateList.valueOf(sj5.d(context, org.clipbox.player.R.attr.colorSurface, da2.class.getSimpleName()));
        }
        da2 da2Var = new da2();
        da2Var.i(context);
        da2Var.k(dropDownBackgroundTintList);
        da2Var.j(popupElevation);
        da2Var.setShapeAppearanceModel(uu3Var);
        ca2 ca2Var = da2Var.R;
        if (ca2Var.g == null) {
            ca2Var.g = new Rect();
        }
        da2Var.R.g.set(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        da2Var.invalidateSelf();
        return da2Var;
    }

    public final int g(int i, boolean z) {
        int compoundPaddingLeft;
        if (z || getPrefixText() == null) {
            compoundPaddingLeft = (!z || getSuffixText() == null) ? this.U.getCompoundPaddingLeft() : this.T.c();
        } else {
            compoundPaddingLeft = this.S.a();
        }
        return compoundPaddingLeft + i;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.U;
        if (editText == null) {
            return super.getBaseline();
        }
        return c() + getPaddingTop() + editText.getBaseline();
    }

    public da2 getBoxBackground() {
        int i = this.I0;
        if (i == 1 || i == 2) {
            return this.z0;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.O0;
    }

    public int getBoxBackgroundMode() {
        return this.I0;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.J0;
    }

    public float getBoxCornerRadiusBottomEnd() {
        boolean zD = sc6.d(this);
        RectF rectF = this.R0;
        return zD ? this.F0.h.a(rectF) : this.F0.g.a(rectF);
    }

    public float getBoxCornerRadiusBottomStart() {
        boolean zD = sc6.d(this);
        RectF rectF = this.R0;
        return zD ? this.F0.g.a(rectF) : this.F0.h.a(rectF);
    }

    public float getBoxCornerRadiusTopEnd() {
        boolean zD = sc6.d(this);
        RectF rectF = this.R0;
        return zD ? this.F0.e.a(rectF) : this.F0.f.a(rectF);
    }

    public float getBoxCornerRadiusTopStart() {
        boolean zD = sc6.d(this);
        RectF rectF = this.R0;
        return zD ? this.F0.f.a(rectF) : this.F0.e.a(rectF);
    }

    public int getBoxStrokeColor() {
        return this.d1;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.e1;
    }

    public int getBoxStrokeWidth() {
        return this.L0;
    }

    public int getBoxStrokeWidthFocused() {
        return this.M0;
    }

    public int getCounterMaxLength() {
        return this.f0;
    }

    public CharSequence getCounterOverflowDescription() {
        jf jfVar;
        if (this.e0 && this.g0 && (jfVar = this.i0) != null) {
            return jfVar.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.t0;
    }

    public ColorStateList getCounterTextColor() {
        return this.s0;
    }

    public ColorStateList getCursorColor() {
        return this.u0;
    }

    public ColorStateList getCursorErrorColor() {
        return this.v0;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.Z0;
    }

    public EditText getEditText() {
        return this.U;
    }

    public CharSequence getEndIconContentDescription() {
        return this.T.a0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.T.a0.getDrawable();
    }

    public int getEndIconMinSize() {
        return this.T.g0;
    }

    public int getEndIconMode() {
        return this.T.c0;
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.T.h0;
    }

    public CheckableImageButton getEndIconView() {
        return this.T.a0;
    }

    public CharSequence getError() {
        hu1 hu1Var = this.d0;
        if (hu1Var.q) {
            return hu1Var.p;
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.d0.t;
    }

    public CharSequence getErrorContentDescription() {
        return this.d0.s;
    }

    public int getErrorCurrentTextColors() {
        jf jfVar = this.d0.r;
        if (jfVar != null) {
            return jfVar.getCurrentTextColor();
        }
        return -1;
    }

    public Drawable getErrorIconDrawable() {
        return this.T.T.getDrawable();
    }

    public CharSequence getHelperText() {
        hu1 hu1Var = this.d0;
        if (hu1Var.x) {
            return hu1Var.w;
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        jf jfVar = this.d0.y;
        if (jfVar != null) {
            return jfVar.getCurrentTextColor();
        }
        return -1;
    }

    public CharSequence getHint() {
        if (this.w0) {
            return this.x0;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.m1.d();
    }

    public final int getHintCurrentCollapsedTextColor() {
        fc0 fc0Var = this.m1;
        return fc0Var.e(fc0Var.k);
    }

    public ColorStateList getHintTextColor() {
        return this.a1;
    }

    public fa4 getLengthCounter() {
        return this.h0;
    }

    public int getMaxEms() {
        return this.a0;
    }

    public int getMaxWidth() {
        return this.c0;
    }

    public int getMinEms() {
        return this.W;
    }

    public int getMinWidth() {
        return this.b0;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.T.a0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.T.a0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.m0) {
            return this.l0;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.p0;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.o0;
    }

    public CharSequence getPrefixText() {
        return this.S.T;
    }

    public ColorStateList getPrefixTextColor() {
        return this.S.S.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.S.S;
    }

    public uu3 getShapeAppearanceModel() {
        return this.F0;
    }

    public CharSequence getStartIconContentDescription() {
        return this.S.U.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.S.U.getDrawable();
    }

    public int getStartIconMinSize() {
        return this.S.a0;
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.S.b0;
    }

    public CharSequence getSuffixText() {
        return this.T.j0;
    }

    public ColorStateList getSuffixTextColor() {
        return this.T.k0.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.T.k0;
    }

    public Typeface getTypeface() {
        return this.S0;
    }

    public final int h(int i, boolean z) {
        int compoundPaddingRight;
        if (z || getSuffixText() == null) {
            compoundPaddingRight = (!z || getPrefixText() == null) ? this.U.getCompoundPaddingRight() : this.S.a();
        } else {
            compoundPaddingRight = this.T.c();
        }
        return i - compoundPaddingRight;
    }

    public final void i() {
        int i = this.I0;
        if (i == 0) {
            this.z0 = null;
            this.D0 = null;
            this.E0 = null;
        } else if (i == 1) {
            this.z0 = new da2(this.F0);
            this.D0 = new da2();
            this.E0 = new da2();
        } else {
            if (i != 2) {
                throw new IllegalArgumentException(sc0.h(new StringBuilder(), this.I0, " is illegal; only @BoxBackgroundMode constants are supported."));
            }
            if (!this.w0 || (this.z0 instanceof sl0)) {
                this.z0 = new da2(this.F0);
            } else {
                uu3 uu3Var = this.F0;
                int i2 = sl0.q0;
                if (uu3Var == null) {
                    uu3Var = new uu3();
                }
                rl0 rl0Var = new rl0(uu3Var, new RectF());
                sl0 sl0Var = new sl0(rl0Var);
                sl0Var.p0 = rl0Var;
                this.z0 = sl0Var;
            }
            this.D0 = null;
            this.E0 = null;
        }
        s();
        x();
        if (this.I0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                this.J0 = getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (tj5.e(getContext())) {
                this.J0 = getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
        if (this.U != null && this.I0 == 1) {
            if (getContext().getResources().getConfiguration().fontScale >= 2.0f) {
                EditText editText = this.U;
                WeakHashMap weakHashMap = zz4.a;
                editText.setPaddingRelative(editText.getPaddingStart(), getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.material_filled_edittext_font_2_0_padding_top), this.U.getPaddingEnd(), getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (tj5.e(getContext())) {
                EditText editText2 = this.U;
                WeakHashMap weakHashMap2 = zz4.a;
                editText2.setPaddingRelative(editText2.getPaddingStart(), getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.material_filled_edittext_font_1_3_padding_top), this.U.getPaddingEnd(), getResources().getDimensionPixelSize(org.clipbox.player.R.dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
        if (this.I0 != 0) {
            t();
        }
        EditText editText3 = this.U;
        if (editText3 instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText3;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i3 = this.I0;
                if (i3 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i3 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x008d  */
    public final void j() {
        float f;
        float f2;
        float f3;
        RectF rectF;
        float f4;
        int i;
        float f5;
        int i2;
        if (e()) {
            int width = this.U.getWidth();
            int gravity = this.U.getGravity();
            fc0 fc0Var = this.m1;
            boolean zB = fc0Var.b(fc0Var.A);
            fc0Var.C = zB;
            Rect rect = fc0Var.d;
            if (gravity != 17 && (gravity & 7) != 1) {
                if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (zB) {
                        i2 = rect.left;
                        f3 = i2;
                    } else {
                        f = rect.right;
                        f2 = fc0Var.Z;
                    }
                } else if (zB) {
                    f = rect.right;
                    f2 = fc0Var.Z;
                } else {
                    i2 = rect.left;
                    f3 = i2;
                }
                float fMax = Math.max(f3, rect.left);
                rectF = this.R0;
                rectF.left = fMax;
                rectF.top = rect.top;
                if (gravity != 17 || (gravity & 7) == 1) {
                    f4 = (width / 2.0f) + (fc0Var.Z / 2.0f);
                } else if ((gravity & 8388613) == 8388613 || (gravity & 5) == 5) {
                    if (fc0Var.C) {
                        f5 = fc0Var.Z;
                        f4 = f5 + fMax;
                    } else {
                        i = rect.right;
                        f4 = i;
                    }
                } else if (fc0Var.C) {
                    i = rect.right;
                    f4 = i;
                } else {
                    f5 = fc0Var.Z;
                    f4 = f5 + fMax;
                }
                rectF.right = Math.min(f4, rect.right);
                rectF.bottom = fc0Var.d() + rect.top;
                if (rectF.width() > 0.0f || rectF.height() <= 0.0f) {
                }
                float f6 = rectF.left;
                float f7 = this.H0;
                rectF.left = f6 - f7;
                rectF.right += f7;
                rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.K0);
                sl0 sl0Var = (sl0) this.z0;
                sl0Var.getClass();
                sl0Var.q(rectF.left, rectF.top, rectF.right, rectF.bottom);
                return;
            }
            f = width / 2.0f;
            f2 = fc0Var.Z / 2.0f;
            f3 = f - f2;
            float fMax2 = Math.max(f3, rect.left);
            rectF = this.R0;
            rectF.left = fMax2;
            rectF.top = rect.top;
            if (gravity != 17) {
                f4 = (width / 2.0f) + (fc0Var.Z / 2.0f);
            } else {
                f4 = (width / 2.0f) + (fc0Var.Z / 2.0f);
            }
            rectF.right = Math.min(f4, rect.right);
            rectF.bottom = fc0Var.d() + rect.top;
            if (rectF.width() > 0.0f) {
            }
        }
    }

    public final void l(jf jfVar, int i) {
        try {
            jfVar.setTextAppearance(i);
            if (jfVar.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        jfVar.setTextAppearance(org.clipbox.player.R.style.TextAppearance_AppCompat_Caption);
        jfVar.setTextColor(hj0.a(getContext(), org.clipbox.player.R.color.design_error));
    }

    public final boolean m() {
        hu1 hu1Var = this.d0;
        return (hu1Var.o != 1 || hu1Var.r == null || TextUtils.isEmpty(hu1Var.p)) ? false : true;
    }

    public final void n(Editable editable) {
        ((ca4) this.h0).getClass();
        int length = editable != null ? editable.length() : 0;
        boolean z = this.g0;
        int i = this.f0;
        if (i == -1) {
            this.i0.setText(String.valueOf(length));
            this.i0.setContentDescription(null);
            this.g0 = false;
        } else {
            this.g0 = length > i;
            Context context = getContext();
            this.i0.setContentDescription(context.getString(this.g0 ? org.clipbox.player.R.string.character_counter_overflowed_content_description : org.clipbox.player.R.string.character_counter_content_description, Integer.valueOf(length), Integer.valueOf(this.f0)));
            if (z != this.g0) {
                o();
            }
            ut utVarC = ut.c();
            jf jfVar = this.i0;
            String string = getContext().getString(org.clipbox.player.R.string.character_counter_pattern, Integer.valueOf(length), Integer.valueOf(this.f0));
            utVarC.getClass();
            ka kaVar = w94.a;
            jfVar.setText(string != null ? utVarC.d(string).toString() : null);
        }
        if (this.U == null || z == this.g0) {
            return;
        }
        u(false, false);
        x();
        r();
    }

    public final void o() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        jf jfVar = this.i0;
        if (jfVar != null) {
            l(jfVar, this.g0 ? this.j0 : this.k0);
            if (!this.g0 && (colorStateList2 = this.s0) != null) {
                this.i0.setTextColor(colorStateList2);
            }
            if (!this.g0 || (colorStateList = this.t0) == null) {
                return;
            }
            this.i0.setTextColor(colorStateList);
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.m1.g(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iMax;
        r31 r31Var = this.T;
        r31Var.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        boolean z = false;
        this.s1 = false;
        if (this.U != null && this.U.getMeasuredHeight() < (iMax = Math.max(r31Var.getMeasuredHeight(), this.S.getMeasuredHeight()))) {
            this.U.setMinimumHeight(iMax);
            z = true;
        }
        boolean zQ = q();
        if (z || zQ) {
            this.U.post(new j73(this, 15));
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.U;
        if (editText != null) {
            ThreadLocal threadLocal = ut0.a;
            int width = editText.getWidth();
            int height = editText.getHeight();
            Rect rect = this.P0;
            rect.set(0, 0, width, height);
            ut0.b(this, editText, rect);
            da2 da2Var = this.D0;
            if (da2Var != null) {
                int i5 = rect.bottom;
                da2Var.setBounds(rect.left, i5 - this.L0, rect.right, i5);
            }
            da2 da2Var2 = this.E0;
            if (da2Var2 != null) {
                int i6 = rect.bottom;
                da2Var2.setBounds(rect.left, i6 - this.M0, rect.right, i6);
            }
            if (this.w0) {
                float textSize = this.U.getTextSize();
                fc0 fc0Var = this.m1;
                if (fc0Var.h != textSize) {
                    fc0Var.h = textSize;
                    fc0Var.h(false);
                }
                int gravity = this.U.getGravity();
                int i7 = (gravity & (-113)) | 48;
                if (fc0Var.g != i7) {
                    fc0Var.g = i7;
                    fc0Var.h(false);
                }
                if (fc0Var.f != gravity) {
                    fc0Var.f = gravity;
                    fc0Var.h(false);
                }
                if (this.U == null) {
                    throw new IllegalStateException();
                }
                boolean zD = sc6.d(this);
                int i8 = rect.bottom;
                Rect rect2 = this.Q0;
                rect2.bottom = i8;
                int i9 = this.I0;
                if (i9 == 1) {
                    rect2.left = g(rect.left, zD);
                    rect2.top = rect.top + this.J0;
                    rect2.right = h(rect.right, zD);
                } else if (i9 != 2) {
                    rect2.left = g(rect.left, zD);
                    rect2.top = getPaddingTop();
                    rect2.right = h(rect.right, zD);
                } else {
                    rect2.left = this.U.getPaddingLeft() + rect.left;
                    rect2.top = rect.top - c();
                    rect2.right = rect.right - this.U.getPaddingRight();
                }
                int i10 = rect2.left;
                int i11 = rect2.top;
                int i12 = rect2.right;
                int i13 = rect2.bottom;
                Rect rect3 = fc0Var.d;
                if (rect3.left != i10 || rect3.top != i11 || rect3.right != i12 || rect3.bottom != i13) {
                    rect3.set(i10, i11, i12, i13);
                    fc0Var.M = true;
                }
                if (this.U == null) {
                    throw new IllegalStateException();
                }
                TextPaint textPaint = fc0Var.O;
                textPaint.setTextSize(fc0Var.h);
                textPaint.setTypeface(fc0Var.u);
                textPaint.setLetterSpacing(fc0Var.W);
                float f = -textPaint.ascent();
                rect2.left = this.U.getCompoundPaddingLeft() + rect.left;
                rect2.top = (this.I0 != 1 || this.U.getMinLines() > 1) ? rect.top + this.U.getCompoundPaddingTop() : (int) (rect.centerY() - (f / 2.0f));
                rect2.right = rect.right - this.U.getCompoundPaddingRight();
                int compoundPaddingBottom = (this.I0 != 1 || this.U.getMinLines() > 1) ? rect.bottom - this.U.getCompoundPaddingBottom() : (int) (rect2.top + f);
                rect2.bottom = compoundPaddingBottom;
                int i14 = rect2.left;
                int i15 = rect2.top;
                int i16 = rect2.right;
                Rect rect4 = fc0Var.c;
                if (rect4.left != i14 || rect4.top != i15 || rect4.right != i16 || rect4.bottom != compoundPaddingBottom) {
                    rect4.set(i14, i15, i16, compoundPaddingBottom);
                    fc0Var.M = true;
                }
                fc0Var.h(false);
                if (!e() || this.l1) {
                    return;
                }
                j();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        EditText editText;
        super.onMeasure(i, i2);
        boolean z = this.s1;
        r31 r31Var = this.T;
        if (!z) {
            r31Var.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.s1 = true;
        }
        if (this.n0 != null && (editText = this.U) != null) {
            this.n0.setGravity(editText.getGravity());
            this.n0.setPadding(this.U.getCompoundPaddingLeft(), this.U.getCompoundPaddingTop(), this.U.getCompoundPaddingRight(), this.U.getCompoundPaddingBottom());
        }
        r31Var.m();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof ga4)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ga4 ga4Var = (ga4) parcelable;
        super.onRestoreInstanceState(ga4Var.R);
        setError(ga4Var.T);
        if (ga4Var.U) {
            post(new s4(this, 28));
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onRtlPropertiesChanged(int i) {
        super.onRtlPropertiesChanged(i);
        boolean z = i == 1;
        if (z != this.G0) {
            hk0 hk0Var = this.F0.e;
            RectF rectF = this.R0;
            float fA = hk0Var.a(rectF);
            float fA2 = this.F0.f.a(rectF);
            float fA3 = this.F0.h.a(rectF);
            float fA4 = this.F0.g.a(rectF);
            uu3 uu3Var = this.F0;
            w76 w76Var = uu3Var.a;
            w76 w76Var2 = uu3Var.b;
            w76 w76Var3 = uu3Var.d;
            w76 w76Var4 = uu3Var.c;
            v01 v01Var = new v01(0);
            v01 v01Var2 = new v01(0);
            v01 v01Var3 = new v01(0);
            v01 v01Var4 = new v01(0);
            x xVar = new x(fA2);
            x xVar2 = new x(fA);
            x xVar3 = new x(fA4);
            x xVar4 = new x(fA3);
            uu3 uu3Var2 = new uu3();
            uu3Var2.a = w76Var2;
            uu3Var2.b = w76Var;
            uu3Var2.c = w76Var3;
            uu3Var2.d = w76Var4;
            uu3Var2.e = xVar;
            uu3Var2.f = xVar2;
            uu3Var2.g = xVar4;
            uu3Var2.h = xVar3;
            uu3Var2.i = v01Var;
            uu3Var2.j = v01Var2;
            uu3Var2.k = v01Var3;
            uu3Var2.l = v01Var4;
            this.G0 = z;
            setShapeAppearanceModel(uu3Var2);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ga4 ga4Var = new ga4(super.onSaveInstanceState());
        if (m()) {
            ga4Var.T = getError();
        }
        r31 r31Var = this.T;
        ga4Var.U = r31Var.c0 != 0 && r31Var.a0.U;
        return ga4Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void p() {
        ColorStateList colorStateList;
        ColorStateList colorStateListValueOf = this.u0;
        if (colorStateListValueOf == null) {
            Context context = getContext();
            TypedValue typedValueB = qj5.b(context, org.clipbox.player.R.attr.colorControlActivated);
            if (typedValueB != null) {
                int i = typedValueB.resourceId;
                if (i != 0) {
                    colorStateListValueOf = yf3.b(context, i);
                } else {
                    int i2 = typedValueB.data;
                    if (i2 != 0) {
                        colorStateListValueOf = ColorStateList.valueOf(i2);
                    } else {
                        colorStateListValueOf = null;
                    }
                }
            } else {
                colorStateListValueOf = null;
            }
        }
        EditText editText = this.U;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = this.U.getTextCursorDrawable().mutate();
        if ((m() || (this.i0 != null && this.g0)) && (colorStateList = this.v0) != null) {
            colorStateListValueOf = colorStateList;
        }
        mx0.h(drawableMutate, colorStateListValueOf);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078  */
    public final boolean q() {
        boolean z;
        if (this.U == null) {
            return false;
        }
        CheckableImageButton checkableImageButton = null;
        boolean z2 = true;
        if (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) {
            yz3 yz3Var = this.S;
            if (yz3Var.getMeasuredWidth() > 0) {
                int measuredWidth = yz3Var.getMeasuredWidth() - this.U.getPaddingLeft();
                if (this.T0 == null || this.U0 != measuredWidth) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    this.T0 = colorDrawable;
                    this.U0 = measuredWidth;
                    colorDrawable.setBounds(0, 0, measuredWidth, 1);
                }
                Drawable[] compoundDrawablesRelative = this.U.getCompoundDrawablesRelative();
                Drawable drawable = compoundDrawablesRelative[0];
                ColorDrawable colorDrawable2 = this.T0;
                if (drawable != colorDrawable2) {
                    this.U.setCompoundDrawablesRelative(colorDrawable2, compoundDrawablesRelative[1], compoundDrawablesRelative[2], compoundDrawablesRelative[3]);
                    z = true;
                } else {
                    z = false;
                }
            } else if (this.T0 != null) {
                Drawable[] compoundDrawablesRelative2 = this.U.getCompoundDrawablesRelative();
                this.U.setCompoundDrawablesRelative(null, compoundDrawablesRelative2[1], compoundDrawablesRelative2[2], compoundDrawablesRelative2[3]);
                this.T0 = null;
                z = true;
            } else {
                z = false;
            }
        } else if (this.T0 != null) {
            Drawable[] compoundDrawablesRelative3 = this.U.getCompoundDrawablesRelative();
            this.U.setCompoundDrawablesRelative(null, compoundDrawablesRelative3[1], compoundDrawablesRelative3[2], compoundDrawablesRelative3[3]);
            this.T0 = null;
            z = true;
        } else {
            z = false;
        }
        r31 r31Var = this.T;
        if ((r31Var.e() || ((r31Var.c0 != 0 && r31Var.d()) || r31Var.j0 != null)) && r31Var.getMeasuredWidth() > 0) {
            int measuredWidth2 = r31Var.k0.getMeasuredWidth() - this.U.getPaddingRight();
            if (r31Var.e()) {
                checkableImageButton = r31Var.T;
            } else if (r31Var.c0 != 0 && r31Var.d()) {
                checkableImageButton = r31Var.a0;
            }
            if (checkableImageButton != null) {
                measuredWidth2 = ((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams()).getMarginStart() + checkableImageButton.getMeasuredWidth() + measuredWidth2;
            }
            Drawable[] compoundDrawablesRelative4 = this.U.getCompoundDrawablesRelative();
            ColorDrawable colorDrawable3 = this.W0;
            if (colorDrawable3 != null && this.X0 != measuredWidth2) {
                this.X0 = measuredWidth2;
                colorDrawable3.setBounds(0, 0, measuredWidth2, 1);
                this.U.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], this.W0, compoundDrawablesRelative4[3]);
                return true;
            }
            if (colorDrawable3 == null) {
                ColorDrawable colorDrawable4 = new ColorDrawable();
                this.W0 = colorDrawable4;
                this.X0 = measuredWidth2;
                colorDrawable4.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable2 = compoundDrawablesRelative4[2];
            ColorDrawable colorDrawable5 = this.W0;
            if (drawable2 != colorDrawable5) {
                this.Y0 = drawable2;
                this.U.setCompoundDrawablesRelative(compoundDrawablesRelative4[0], compoundDrawablesRelative4[1], colorDrawable5, compoundDrawablesRelative4[3]);
                return true;
            }
        } else if (this.W0 != null) {
            Drawable[] compoundDrawablesRelative5 = this.U.getCompoundDrawablesRelative();
            if (compoundDrawablesRelative5[2] == this.W0) {
                this.U.setCompoundDrawablesRelative(compoundDrawablesRelative5[0], compoundDrawablesRelative5[1], this.Y0, compoundDrawablesRelative5[3]);
            } else {
                z2 = z;
            }
            this.W0 = null;
            return z2;
        }
        return z;
    }

    public final void r() {
        Drawable background;
        jf jfVar;
        EditText editText = this.U;
        if (editText == null || this.I0 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        int[] iArr = vx0.a;
        Drawable drawableMutate = background.mutate();
        if (m()) {
            drawableMutate.setColorFilter(ae.c(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.g0 && (jfVar = this.i0) != null) {
            drawableMutate.setColorFilter(ae.c(jfVar.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            drawableMutate.clearColorFilter();
            this.U.refreshDrawableState();
        }
    }

    public final void s() {
        EditText editText = this.U;
        if (editText == null || this.z0 == null) {
            return;
        }
        if ((this.C0 || editText.getBackground() == null) && this.I0 != 0) {
            Drawable editTextBoxBackground = getEditTextBoxBackground();
            EditText editText2 = this.U;
            WeakHashMap weakHashMap = zz4.a;
            editText2.setBackground(editTextBoxBackground);
            this.C0 = true;
        }
    }

    public void setBoxBackgroundColor(int i) {
        if (this.O0 != i) {
            this.O0 = i;
            this.f1 = i;
            this.h1 = i;
            this.i1 = i;
            b();
        }
    }

    public void setBoxBackgroundColorResource(int i) {
        setBoxBackgroundColor(hj0.a(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.f1 = defaultColor;
        this.O0 = defaultColor;
        this.g1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.h1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.i1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        b();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.I0) {
            return;
        }
        this.I0 = i;
        if (this.U != null) {
            i();
        }
    }

    public void setBoxCollapsedPaddingTop(int i) {
        this.J0 = i;
    }

    public void setBoxCornerFamily(int i) {
        tu3 tu3VarE = this.F0.e();
        hk0 hk0Var = this.F0.e;
        tu3VarE.a = uj5.a(i);
        tu3VarE.e = hk0Var;
        hk0 hk0Var2 = this.F0.f;
        tu3VarE.b = uj5.a(i);
        tu3VarE.f = hk0Var2;
        hk0 hk0Var3 = this.F0.h;
        tu3VarE.d = uj5.a(i);
        tu3VarE.h = hk0Var3;
        hk0 hk0Var4 = this.F0.g;
        tu3VarE.c = uj5.a(i);
        tu3VarE.g = hk0Var4;
        this.F0 = tu3VarE.a();
        b();
    }

    public void setBoxStrokeColor(int i) {
        if (this.d1 != i) {
            this.d1 = i;
            x();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.b1 = colorStateList.getDefaultColor();
            this.j1 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.c1 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.d1 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.d1 != colorStateList.getDefaultColor()) {
            this.d1 = colorStateList.getDefaultColor();
        }
        x();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.e1 != colorStateList) {
            this.e1 = colorStateList;
            x();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.L0 = i;
        x();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.M0 = i;
        x();
    }

    public void setBoxStrokeWidthFocusedResource(int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.e0 != z) {
            hu1 hu1Var = this.d0;
            if (z) {
                jf jfVar = new jf(getContext(), null);
                this.i0 = jfVar;
                jfVar.setId(org.clipbox.player.R.id.textinput_counter);
                Typeface typeface = this.S0;
                if (typeface != null) {
                    this.i0.setTypeface(typeface);
                }
                this.i0.setMaxLines(1);
                hu1Var.a(this.i0, 2);
                ((ViewGroup.MarginLayoutParams) this.i0.getLayoutParams()).setMarginStart(getResources().getDimensionPixelOffset(org.clipbox.player.R.dimen.mtrl_textinput_counter_margin_start));
                o();
                if (this.i0 != null) {
                    EditText editText = this.U;
                    n(editText != null ? editText.getText() : null);
                }
            } else {
                hu1Var.g(this.i0, 2);
                this.i0 = null;
            }
            this.e0 = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.f0 != i) {
            if (i > 0) {
                this.f0 = i;
            } else {
                this.f0 = -1;
            }
            if (!this.e0 || this.i0 == null) {
                return;
            }
            EditText editText = this.U;
            n(editText == null ? null : editText.getText());
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.j0 != i) {
            this.j0 = i;
            o();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.t0 != colorStateList) {
            this.t0 = colorStateList;
            o();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.k0 != i) {
            this.k0 = i;
            o();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.s0 != colorStateList) {
            this.s0 = colorStateList;
            o();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.u0 != colorStateList) {
            this.u0 = colorStateList;
            p();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.v0 != colorStateList) {
            this.v0 = colorStateList;
            if (m() || (this.i0 != null && this.g0)) {
                p();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.Z0 = colorStateList;
        this.a1 = colorStateList;
        if (this.U != null) {
            u(false, false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        k(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.T.a0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.T.a0.setCheckable(z);
    }

    public void setEndIconContentDescription(int i) {
        r31 r31Var = this.T;
        CharSequence text = i != 0 ? r31Var.getResources().getText(i) : null;
        CheckableImageButton checkableImageButton = r31Var.a0;
        if (checkableImageButton.getContentDescription() != text) {
            checkableImageButton.setContentDescription(text);
        }
    }

    public void setEndIconDrawable(int i) {
        r31 r31Var = this.T;
        Drawable drawableH = i != 0 ? l26.h(r31Var.getContext(), i) : null;
        TextInputLayout textInputLayout = r31Var.R;
        CheckableImageButton checkableImageButton = r31Var.a0;
        checkableImageButton.setImageDrawable(drawableH);
        if (drawableH != null) {
            gv1.a(textInputLayout, checkableImageButton, r31Var.e0, r31Var.f0);
            gv1.f(textInputLayout, checkableImageButton, r31Var.e0);
        }
    }

    public void setEndIconMinSize(int i) {
        r31 r31Var = this.T;
        if (i < 0) {
            r31Var.getClass();
            throw new IllegalArgumentException("endIconSize cannot be less than 0");
        }
        if (i != r31Var.g0) {
            r31Var.g0 = i;
            CheckableImageButton checkableImageButton = r31Var.a0;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
            CheckableImageButton checkableImageButton2 = r31Var.T;
            checkableImageButton2.setMinimumWidth(i);
            checkableImageButton2.setMinimumHeight(i);
        }
    }

    public void setEndIconMode(int i) {
        this.T.g(i);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        r31 r31Var = this.T;
        CheckableImageButton checkableImageButton = r31Var.a0;
        View.OnLongClickListener onLongClickListener = r31Var.i0;
        checkableImageButton.setOnClickListener(onClickListener);
        gv1.g(checkableImageButton, onLongClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        r31 r31Var = this.T;
        r31Var.i0 = onLongClickListener;
        CheckableImageButton checkableImageButton = r31Var.a0;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        gv1.g(checkableImageButton, onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        r31 r31Var = this.T;
        r31Var.h0 = scaleType;
        r31Var.a0.setScaleType(scaleType);
        r31Var.T.setScaleType(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        r31 r31Var = this.T;
        if (r31Var.e0 != colorStateList) {
            r31Var.e0 = colorStateList;
            gv1.a(r31Var.R, r31Var.a0, colorStateList, r31Var.f0);
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        r31 r31Var = this.T;
        if (r31Var.f0 != mode) {
            r31Var.f0 = mode;
            gv1.a(r31Var.R, r31Var.a0, r31Var.e0, mode);
        }
    }

    public void setEndIconVisible(boolean z) {
        this.T.h(z);
    }

    public void setError(CharSequence charSequence) {
        hu1 hu1Var = this.d0;
        if (!hu1Var.q) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            hu1Var.f();
            return;
        }
        hu1Var.c();
        hu1Var.p = charSequence;
        hu1Var.r.setText(charSequence);
        int i = hu1Var.n;
        if (i != 1) {
            hu1Var.o = 1;
        }
        hu1Var.i(i, hu1Var.o, hu1Var.h(hu1Var.r, charSequence));
    }

    public void setErrorAccessibilityLiveRegion(int i) {
        hu1 hu1Var = this.d0;
        hu1Var.t = i;
        jf jfVar = hu1Var.r;
        if (jfVar != null) {
            WeakHashMap weakHashMap = zz4.a;
            jfVar.setAccessibilityLiveRegion(i);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        hu1 hu1Var = this.d0;
        hu1Var.s = charSequence;
        jf jfVar = hu1Var.r;
        if (jfVar != null) {
            jfVar.setContentDescription(charSequence);
        }
    }

    public void setErrorEnabled(boolean z) {
        hu1 hu1Var = this.d0;
        TextInputLayout textInputLayout = hu1Var.h;
        if (hu1Var.q == z) {
            return;
        }
        hu1Var.c();
        if (z) {
            jf jfVar = new jf(hu1Var.g, null);
            hu1Var.r = jfVar;
            jfVar.setId(org.clipbox.player.R.id.textinput_error);
            hu1Var.r.setTextAlignment(5);
            Typeface typeface = hu1Var.B;
            if (typeface != null) {
                hu1Var.r.setTypeface(typeface);
            }
            int i = hu1Var.u;
            hu1Var.u = i;
            jf jfVar2 = hu1Var.r;
            if (jfVar2 != null) {
                hu1Var.h.l(jfVar2, i);
            }
            ColorStateList colorStateList = hu1Var.v;
            hu1Var.v = colorStateList;
            jf jfVar3 = hu1Var.r;
            if (jfVar3 != null && colorStateList != null) {
                jfVar3.setTextColor(colorStateList);
            }
            CharSequence charSequence = hu1Var.s;
            hu1Var.s = charSequence;
            jf jfVar4 = hu1Var.r;
            if (jfVar4 != null) {
                jfVar4.setContentDescription(charSequence);
            }
            int i2 = hu1Var.t;
            hu1Var.t = i2;
            jf jfVar5 = hu1Var.r;
            if (jfVar5 != null) {
                WeakHashMap weakHashMap = zz4.a;
                jfVar5.setAccessibilityLiveRegion(i2);
            }
            hu1Var.r.setVisibility(4);
            hu1Var.a(hu1Var.r, 0);
        } else {
            hu1Var.f();
            hu1Var.g(hu1Var.r, 0);
            hu1Var.r = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        hu1Var.q = z;
    }

    public void setErrorIconDrawable(int i) {
        r31 r31Var = this.T;
        r31Var.i(i != 0 ? l26.h(r31Var.getContext(), i) : null);
        gv1.f(r31Var.R, r31Var.T, r31Var.U);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        r31 r31Var = this.T;
        CheckableImageButton checkableImageButton = r31Var.T;
        View.OnLongClickListener onLongClickListener = r31Var.W;
        checkableImageButton.setOnClickListener(onClickListener);
        gv1.g(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        r31 r31Var = this.T;
        r31Var.W = onLongClickListener;
        CheckableImageButton checkableImageButton = r31Var.T;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        gv1.g(checkableImageButton, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        r31 r31Var = this.T;
        if (r31Var.U != colorStateList) {
            r31Var.U = colorStateList;
            gv1.a(r31Var.R, r31Var.T, colorStateList, r31Var.V);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        r31 r31Var = this.T;
        if (r31Var.V != mode) {
            r31Var.V = mode;
            gv1.a(r31Var.R, r31Var.T, r31Var.U, mode);
        }
    }

    public void setErrorTextAppearance(int i) {
        hu1 hu1Var = this.d0;
        hu1Var.u = i;
        jf jfVar = hu1Var.r;
        if (jfVar != null) {
            hu1Var.h.l(jfVar, i);
        }
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        hu1 hu1Var = this.d0;
        hu1Var.v = colorStateList;
        jf jfVar = hu1Var.r;
        if (jfVar == null || colorStateList == null) {
            return;
        }
        jfVar.setTextColor(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.n1 != z) {
            this.n1 = z;
            u(false, false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        boolean zIsEmpty = TextUtils.isEmpty(charSequence);
        hu1 hu1Var = this.d0;
        if (zIsEmpty) {
            if (hu1Var.x) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!hu1Var.x) {
            setHelperTextEnabled(true);
        }
        hu1Var.c();
        hu1Var.w = charSequence;
        hu1Var.y.setText(charSequence);
        int i = hu1Var.n;
        if (i != 2) {
            hu1Var.o = 2;
        }
        hu1Var.i(i, hu1Var.o, hu1Var.h(hu1Var.y, charSequence));
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        hu1 hu1Var = this.d0;
        hu1Var.A = colorStateList;
        jf jfVar = hu1Var.y;
        if (jfVar == null || colorStateList == null) {
            return;
        }
        jfVar.setTextColor(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        hu1 hu1Var = this.d0;
        TextInputLayout textInputLayout = hu1Var.h;
        if (hu1Var.x == z) {
            return;
        }
        hu1Var.c();
        if (z) {
            jf jfVar = new jf(hu1Var.g, null);
            hu1Var.y = jfVar;
            jfVar.setId(org.clipbox.player.R.id.textinput_helper_text);
            hu1Var.y.setTextAlignment(5);
            Typeface typeface = hu1Var.B;
            if (typeface != null) {
                hu1Var.y.setTypeface(typeface);
            }
            hu1Var.y.setVisibility(4);
            hu1Var.y.setAccessibilityLiveRegion(1);
            int i = hu1Var.z;
            hu1Var.z = i;
            jf jfVar2 = hu1Var.y;
            if (jfVar2 != null) {
                jfVar2.setTextAppearance(i);
            }
            ColorStateList colorStateList = hu1Var.A;
            hu1Var.A = colorStateList;
            jf jfVar3 = hu1Var.y;
            if (jfVar3 != null && colorStateList != null) {
                jfVar3.setTextColor(colorStateList);
            }
            hu1Var.a(hu1Var.y, 1);
            hu1Var.y.setAccessibilityDelegate(new gu1(hu1Var, 0));
        } else {
            hu1Var.c();
            int i2 = hu1Var.n;
            if (i2 == 2) {
                hu1Var.o = 0;
            }
            hu1Var.i(i2, hu1Var.o, hu1Var.h(hu1Var.y, ""));
            hu1Var.g(hu1Var.y, 1);
            hu1Var.y = null;
            textInputLayout.r();
            textInputLayout.x();
        }
        hu1Var.x = z;
    }

    public void setHelperTextTextAppearance(int i) {
        hu1 hu1Var = this.d0;
        hu1Var.z = i;
        jf jfVar = hu1Var.y;
        if (jfVar != null) {
            jfVar.setTextAppearance(i);
        }
    }

    public void setHint(CharSequence charSequence) {
        if (this.w0) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.o1 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.w0) {
            this.w0 = z;
            if (z) {
                CharSequence hint = this.U.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.x0)) {
                        setHint(hint);
                    }
                    this.U.setHint((CharSequence) null);
                }
                this.y0 = true;
            } else {
                this.y0 = false;
                if (!TextUtils.isEmpty(this.x0) && TextUtils.isEmpty(this.U.getHint())) {
                    this.U.setHint(this.x0);
                }
                setHintInternal(null);
            }
            if (this.U != null) {
                t();
            }
        }
    }

    public void setHintTextAppearance(int i) {
        fc0 fc0Var = this.m1;
        TextInputLayout textInputLayout = fc0Var.a;
        v94 v94Var = new v94(textInputLayout.getContext(), i);
        ColorStateList colorStateList = v94Var.j;
        if (colorStateList != null) {
            fc0Var.k = colorStateList;
        }
        float f = v94Var.k;
        if (f != 0.0f) {
            fc0Var.i = f;
        }
        ColorStateList colorStateList2 = v94Var.a;
        if (colorStateList2 != null) {
            fc0Var.U = colorStateList2;
        }
        fc0Var.S = v94Var.e;
        fc0Var.T = v94Var.f;
        fc0Var.R = v94Var.g;
        fc0Var.V = v94Var.i;
        c40 c40Var = fc0Var.y;
        if (c40Var != null) {
            c40Var.c = true;
        }
        hn3 hn3Var = new hn3(fc0Var, 17);
        v94Var.a();
        fc0Var.y = new c40(hn3Var, v94Var.n);
        v94Var.c(textInputLayout.getContext(), fc0Var.y);
        fc0Var.h(false);
        this.a1 = fc0Var.k;
        if (this.U != null) {
            u(false, false);
            t();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.a1 != colorStateList) {
            if (this.Z0 == null) {
                fc0 fc0Var = this.m1;
                if (fc0Var.k != colorStateList) {
                    fc0Var.k = colorStateList;
                    fc0Var.h(false);
                }
            }
            this.a1 = colorStateList;
            if (this.U != null) {
                u(false, false);
            }
        }
    }

    public void setLengthCounter(fa4 fa4Var) {
        this.h0 = fa4Var;
    }

    public void setMaxEms(int i) {
        this.a0 = i;
        EditText editText = this.U;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxEms(i);
    }

    public void setMaxWidth(int i) {
        this.c0 = i;
        EditText editText = this.U;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMaxWidth(i);
    }

    public void setMaxWidthResource(int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinEms(int i) {
        this.W = i;
        EditText editText = this.U;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinEms(i);
    }

    public void setMinWidth(int i) {
        this.b0 = i;
        EditText editText = this.U;
        if (editText == null || i == -1) {
            return;
        }
        editText.setMinWidth(i);
    }

    public void setMinWidthResource(int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i) {
        r31 r31Var = this.T;
        r31Var.a0.setContentDescription(i != 0 ? r31Var.getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i) {
        r31 r31Var = this.T;
        r31Var.a0.setImageDrawable(i != 0 ? l26.h(r31Var.getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        r31 r31Var = this.T;
        if (z && r31Var.c0 != 1) {
            r31Var.g(1);
        } else if (z) {
            r31Var.getClass();
        } else {
            r31Var.g(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        r31 r31Var = this.T;
        r31Var.e0 = colorStateList;
        gv1.a(r31Var.R, r31Var.a0, colorStateList, r31Var.f0);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        r31 r31Var = this.T;
        r31Var.f0 = mode;
        gv1.a(r31Var.R, r31Var.a0, r31Var.e0, mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.n0 == null) {
            jf jfVar = new jf(getContext(), null);
            this.n0 = jfVar;
            jfVar.setId(org.clipbox.player.R.id.textinput_placeholder);
            this.n0.setImportantForAccessibility(2);
            d81 d81VarD = d();
            this.q0 = d81VarD;
            d81VarD.S = 67L;
            this.r0 = d();
            setPlaceholderTextAppearance(this.p0);
            setPlaceholderTextColor(this.o0);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.m0) {
                setPlaceholderTextEnabled(true);
            }
            this.l0 = charSequence;
        }
        EditText editText = this.U;
        v(editText != null ? editText.getText() : null);
    }

    public void setPlaceholderTextAppearance(int i) {
        this.p0 = i;
        jf jfVar = this.n0;
        if (jfVar != null) {
            jfVar.setTextAppearance(i);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.o0 != colorStateList) {
            this.o0 = colorStateList;
            jf jfVar = this.n0;
            if (jfVar == null || colorStateList == null) {
                return;
            }
            jfVar.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        yz3 yz3Var = this.S;
        yz3Var.getClass();
        yz3Var.T = TextUtils.isEmpty(charSequence) ? null : charSequence;
        yz3Var.S.setText(charSequence);
        yz3Var.e();
    }

    public void setPrefixTextAppearance(int i) {
        this.S.S.setTextAppearance(i);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.S.S.setTextColor(colorStateList);
    }

    public void setShapeAppearanceModel(uu3 uu3Var) {
        da2 da2Var = this.z0;
        if (da2Var == null || da2Var.R.a == uu3Var) {
            return;
        }
        this.F0 = uu3Var;
        b();
    }

    public void setStartIconCheckable(boolean z) {
        this.S.U.setCheckable(z);
    }

    public void setStartIconContentDescription(int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(int i) {
        setStartIconDrawable(i != 0 ? l26.h(getContext(), i) : null);
    }

    public void setStartIconMinSize(int i) {
        yz3 yz3Var = this.S;
        if (i < 0) {
            yz3Var.getClass();
            throw new IllegalArgumentException("startIconSize cannot be less than 0");
        }
        if (i != yz3Var.a0) {
            yz3Var.a0 = i;
            CheckableImageButton checkableImageButton = yz3Var.U;
            checkableImageButton.setMinimumWidth(i);
            checkableImageButton.setMinimumHeight(i);
        }
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        yz3 yz3Var = this.S;
        CheckableImageButton checkableImageButton = yz3Var.U;
        View.OnLongClickListener onLongClickListener = yz3Var.c0;
        checkableImageButton.setOnClickListener(onClickListener);
        gv1.g(checkableImageButton, onLongClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        yz3 yz3Var = this.S;
        yz3Var.c0 = onLongClickListener;
        CheckableImageButton checkableImageButton = yz3Var.U;
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        gv1.g(checkableImageButton, onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        yz3 yz3Var = this.S;
        yz3Var.b0 = scaleType;
        yz3Var.U.setScaleType(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        yz3 yz3Var = this.S;
        if (yz3Var.V != colorStateList) {
            yz3Var.V = colorStateList;
            gv1.a(yz3Var.R, yz3Var.U, colorStateList, yz3Var.W);
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        yz3 yz3Var = this.S;
        if (yz3Var.W != mode) {
            yz3Var.W = mode;
            gv1.a(yz3Var.R, yz3Var.U, yz3Var.V, mode);
        }
    }

    public void setStartIconVisible(boolean z) {
        this.S.c(z);
    }

    public void setSuffixText(CharSequence charSequence) {
        r31 r31Var = this.T;
        r31Var.getClass();
        r31Var.j0 = TextUtils.isEmpty(charSequence) ? null : charSequence;
        r31Var.k0.setText(charSequence);
        r31Var.n();
    }

    public void setSuffixTextAppearance(int i) {
        this.T.k0.setTextAppearance(i);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.T.k0.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(ea4 ea4Var) {
        EditText editText = this.U;
        if (editText != null) {
            zz4.m(editText, ea4Var);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.S0) {
            this.S0 = typeface;
            this.m1.m(typeface);
            hu1 hu1Var = this.d0;
            if (typeface != hu1Var.B) {
                hu1Var.B = typeface;
                jf jfVar = hu1Var.r;
                if (jfVar != null) {
                    jfVar.setTypeface(typeface);
                }
                jf jfVar2 = hu1Var.y;
                if (jfVar2 != null) {
                    jfVar2.setTypeface(typeface);
                }
            }
            jf jfVar3 = this.i0;
            if (jfVar3 != null) {
                jfVar3.setTypeface(typeface);
            }
        }
    }

    public final void t() {
        if (this.I0 != 1) {
            FrameLayout frameLayout = this.R;
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout.getLayoutParams();
            int iC = c();
            if (iC != layoutParams.topMargin) {
                layoutParams.topMargin = iC;
                frameLayout.requestLayout();
            }
        }
    }

    public final void u(boolean z, boolean z2) {
        ColorStateList colorStateList;
        jf jfVar;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.U;
        boolean z3 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.U;
        boolean z4 = editText2 != null && editText2.hasFocus();
        ColorStateList colorStateList2 = this.Z0;
        fc0 fc0Var = this.m1;
        if (colorStateList2 != null) {
            fc0Var.i(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.Z0;
            fc0Var.i(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.j1) : this.j1));
        } else if (m()) {
            jf jfVar2 = this.d0.r;
            fc0Var.i(jfVar2 != null ? jfVar2.getTextColors() : null);
        } else if (this.g0 && (jfVar = this.i0) != null) {
            fc0Var.i(jfVar.getTextColors());
        } else if (z4 && (colorStateList = this.a1) != null && fc0Var.k != colorStateList) {
            fc0Var.k = colorStateList;
            fc0Var.h(false);
        }
        r31 r31Var = this.T;
        yz3 yz3Var = this.S;
        if (z3 || !this.n1 || (isEnabled() && z4)) {
            if (z2 || this.l1) {
                ValueAnimator valueAnimator = this.p1;
                if (valueAnimator != null && valueAnimator.isRunning()) {
                    this.p1.cancel();
                }
                if (z && this.o1) {
                    a(1.0f);
                } else {
                    fc0Var.k(1.0f);
                }
                this.l1 = false;
                if (e()) {
                    j();
                }
                EditText editText3 = this.U;
                v(editText3 != null ? editText3.getText() : null);
                yz3Var.d0 = false;
                yz3Var.e();
                r31Var.l0 = false;
                r31Var.n();
                return;
            }
            return;
        }
        if (z2 || !this.l1) {
            ValueAnimator valueAnimator2 = this.p1;
            if (valueAnimator2 != null && valueAnimator2.isRunning()) {
                this.p1.cancel();
            }
            if (z && this.o1) {
                a(0.0f);
            } else {
                fc0Var.k(0.0f);
            }
            if (e() && !((sl0) this.z0).p0.r.isEmpty() && e()) {
                ((sl0) this.z0).q(0.0f, 0.0f, 0.0f, 0.0f);
            }
            this.l1 = true;
            jf jfVar3 = this.n0;
            if (jfVar3 != null && this.m0) {
                jfVar3.setText((CharSequence) null);
                ek4.a(this.R, this.r0);
                this.n0.setVisibility(4);
            }
            yz3Var.d0 = true;
            yz3Var.e();
            r31Var.l0 = true;
            r31Var.n();
        }
    }

    public final void v(Editable editable) {
        ((ca4) this.h0).getClass();
        int length = editable != null ? editable.length() : 0;
        FrameLayout frameLayout = this.R;
        if (length != 0 || this.l1) {
            jf jfVar = this.n0;
            if (jfVar == null || !this.m0) {
                return;
            }
            jfVar.setText((CharSequence) null);
            ek4.a(frameLayout, this.r0);
            this.n0.setVisibility(4);
            return;
        }
        if (this.n0 == null || !this.m0 || TextUtils.isEmpty(this.l0)) {
            return;
        }
        this.n0.setText(this.l0);
        ek4.a(frameLayout, this.q0);
        this.n0.setVisibility(0);
        this.n0.bringToFront();
        announceForAccessibility(this.l0);
    }

    public final void w(boolean z, boolean z2) {
        int defaultColor = this.e1.getDefaultColor();
        int colorForState = this.e1.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.e1.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z) {
            this.N0 = colorForState2;
        } else if (z2) {
            this.N0 = colorForState;
        } else {
            this.N0 = defaultColor;
        }
    }

    public final void x() {
        jf jfVar;
        EditText editText;
        EditText editText2;
        if (this.z0 == null || this.I0 == 0) {
            return;
        }
        boolean z = false;
        boolean z2 = isFocused() || ((editText2 = this.U) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.U) != null && editText.isHovered())) {
            z = true;
        }
        if (!isEnabled()) {
            this.N0 = this.j1;
        } else if (m()) {
            if (this.e1 != null) {
                w(z2, z);
            } else {
                this.N0 = getErrorCurrentTextColors();
            }
        } else if (!this.g0 || (jfVar = this.i0) == null) {
            if (z2) {
                this.N0 = this.d1;
            } else if (z) {
                this.N0 = this.c1;
            } else {
                this.N0 = this.b1;
            }
        } else if (this.e1 != null) {
            w(z2, z);
        } else {
            this.N0 = jfVar.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            p();
        }
        r31 r31Var = this.T;
        TextInputLayout textInputLayout = r31Var.R;
        CheckableImageButton checkableImageButton = r31Var.a0;
        TextInputLayout textInputLayout2 = r31Var.R;
        r31Var.l();
        gv1.f(textInputLayout2, r31Var.T, r31Var.U);
        gv1.f(textInputLayout2, checkableImageButton, r31Var.e0);
        if (r31Var.b() instanceof jz0) {
            if (!textInputLayout.m() || checkableImageButton.getDrawable() == null) {
                gv1.a(textInputLayout, checkableImageButton, r31Var.e0, r31Var.f0);
            } else {
                Drawable drawableMutate = checkableImageButton.getDrawable().mutate();
                mx0.g(drawableMutate, textInputLayout.getErrorCurrentTextColors());
                checkableImageButton.setImageDrawable(drawableMutate);
            }
        }
        yz3 yz3Var = this.S;
        gv1.f(yz3Var.R, yz3Var.U, yz3Var.V);
        if (this.I0 == 2) {
            int i = this.K0;
            if (z2 && isEnabled()) {
                this.K0 = this.M0;
            } else {
                this.K0 = this.L0;
            }
            if (this.K0 != i && e() && !this.l1) {
                if (e()) {
                    ((sl0) this.z0).q(0.0f, 0.0f, 0.0f, 0.0f);
                }
                j();
            }
        }
        if (this.I0 == 1) {
            if (!isEnabled()) {
                this.O0 = this.g1;
            } else if (z && !z2) {
                this.O0 = this.i1;
            } else if (z2) {
                this.O0 = this.h1;
            } else {
                this.O0 = this.f1;
            }
        }
        b();
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.S.U;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.S.b(drawable);
    }

    public void setHint(int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.T.a0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.T.a0.setImageDrawable(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.T.i(drawable);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        CheckableImageButton checkableImageButton = this.T.a0;
        if (checkableImageButton.getContentDescription() != charSequence) {
            checkableImageButton.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        r31 r31Var = this.T;
        TextInputLayout textInputLayout = r31Var.R;
        CheckableImageButton checkableImageButton = r31Var.a0;
        checkableImageButton.setImageDrawable(drawable);
        if (drawable != null) {
            gv1.a(textInputLayout, checkableImageButton, r31Var.e0, r31Var.f0);
            gv1.f(textInputLayout, checkableImageButton, r31Var.e0);
        }
    }
}
