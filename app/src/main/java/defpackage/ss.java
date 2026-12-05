package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewOverlay;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityManager;
import com.google.android.material.slider.Slider;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ss extends View {
    public int A0;
    public int B0;
    public int C0;
    public int D0;
    public int E0;
    public int F0;
    public final int G0;
    public float H0;
    public MotionEvent I0;
    public t02 J0;
    public boolean K0;
    public float L0;
    public float M0;
    public ArrayList N0;
    public int O0;
    public int P0;
    public float Q0;
    public final Paint R;
    public float[] R0;
    public final Paint S;
    public boolean S0;
    public final Paint T;
    public int T0;
    public final Paint U;
    public int U0;
    public final Paint V;
    public int V0;
    public final Paint W;
    public boolean W0;
    public boolean X0;
    public ColorStateList Y0;
    public ColorStateList Z0;
    public final Paint a0;
    public ColorStateList a1;
    public final qs b0;
    public ColorStateList b1;
    public final AccessibilityManager c0;
    public ColorStateList c1;
    public ps d0;
    public final Path d1;
    public final int e0;
    public final RectF e1;
    public final ArrayList f0;
    public final RectF f1;
    public final ArrayList g0;
    public final da2 g1;
    public final ArrayList h0;
    public Drawable h1;
    public boolean i0;
    public List i1;
    public ValueAnimator j0;
    public float j1;
    public ValueAnimator k0;
    public int k1;
    public final int l0;
    public final e6 l1;
    public final int m0;
    public final int n0;
    public final int o0;
    public final int p0;
    public final int q0;
    public final int r0;
    public final int s0;
    public final int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public int z0;

    public ss(Context context, AttributeSet attributeSet) {
        super(si5.c(context, attributeSet, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider), attributeSet, R.attr.sliderStyle);
        this.f0 = new ArrayList();
        this.g0 = new ArrayList();
        this.h0 = new ArrayList();
        this.i0 = false;
        this.C0 = -1;
        this.D0 = -1;
        this.K0 = false;
        this.N0 = new ArrayList();
        this.O0 = -1;
        this.P0 = -1;
        this.Q0 = 0.0f;
        this.S0 = true;
        this.W0 = false;
        this.d1 = new Path();
        this.e1 = new RectF();
        this.f1 = new RectF();
        da2 da2Var = new da2();
        this.g1 = da2Var;
        this.i1 = Collections.EMPTY_LIST;
        this.k1 = 0;
        Slider slider = (Slider) this;
        this.l1 = new e6(slider, 1);
        Context context2 = getContext();
        this.R = new Paint();
        this.S = new Paint();
        Paint paint = new Paint(1);
        this.T = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.U = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.V = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.W = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.a0 = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        Resources resources = context2.getResources();
        this.t0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_slider_track_side_padding);
        this.m0 = dimensionPixelOffset;
        this.x0 = dimensionPixelOffset;
        this.n0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_thumb_radius);
        this.o0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_track_height);
        this.p0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.q0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_radius);
        this.r0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_tick_min_spacing);
        this.G0 = resources.getDimensionPixelSize(R.dimen.mtrl_slider_label_padding);
        kk5.a(context2, attributeSet, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = af3.H;
        kk5.b(context2, attributeSet, iArr, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, R.attr.sliderStyle, R.style.Widget_MaterialComponents_Slider);
        this.e0 = typedArrayObtainStyledAttributes.getResourceId(8, R.style.Widget_MaterialComponents_Tooltip);
        this.L0 = typedArrayObtainStyledAttributes.getFloat(3, 0.0f);
        this.M0 = typedArrayObtainStyledAttributes.getFloat(4, 1.0f);
        setValues(Float.valueOf(this.L0));
        this.Q0 = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        this.s0 = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(9, (float) Math.ceil(sc6.b(getContext(), 48))));
        boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(24);
        int i = zHasValue ? 24 : 26;
        int i2 = zHasValue ? 24 : 25;
        ColorStateList colorStateListB = tj5.b(context2, typedArrayObtainStyledAttributes, i);
        setTrackInactiveTintList(colorStateListB == null ? yf3.b(context2, R.color.material_slider_inactive_track_color) : colorStateListB);
        ColorStateList colorStateListB2 = tj5.b(context2, typedArrayObtainStyledAttributes, i2);
        setTrackActiveTintList(colorStateListB2 == null ? yf3.b(context2, R.color.material_slider_active_track_color) : colorStateListB2);
        da2Var.k(tj5.b(context2, typedArrayObtainStyledAttributes, 10));
        if (typedArrayObtainStyledAttributes.hasValue(14)) {
            setThumbStrokeColor(tj5.b(context2, typedArrayObtainStyledAttributes, 14));
        }
        setThumbStrokeWidth(typedArrayObtainStyledAttributes.getDimension(15, 0.0f));
        ColorStateList colorStateListB3 = tj5.b(context2, typedArrayObtainStyledAttributes, 5);
        setHaloTintList(colorStateListB3 == null ? yf3.b(context2, R.color.material_slider_halo_color) : colorStateListB3);
        this.S0 = typedArrayObtainStyledAttributes.getBoolean(23, true);
        boolean zHasValue2 = typedArrayObtainStyledAttributes.hasValue(18);
        int i3 = zHasValue2 ? 18 : 20;
        int i4 = zHasValue2 ? 18 : 19;
        ColorStateList colorStateListB4 = tj5.b(context2, typedArrayObtainStyledAttributes, i3);
        setTickInactiveTintList(colorStateListB4 == null ? yf3.b(context2, R.color.material_slider_inactive_tick_marks_color) : colorStateListB4);
        ColorStateList colorStateListB5 = tj5.b(context2, typedArrayObtainStyledAttributes, i4);
        setTickActiveTintList(colorStateListB5 == null ? yf3.b(context2, R.color.material_slider_active_tick_marks_color) : colorStateListB5);
        setThumbTrackGapSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(16, 0));
        setTrackStopIndicatorSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(29, 0));
        setTrackInsideCornerSize(typedArrayObtainStyledAttributes.getDimensionPixelSize(28, 0));
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, 0) * 2;
        int dimensionPixelSize2 = typedArrayObtainStyledAttributes.getDimensionPixelSize(17, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0));
        setThumbElevation(typedArrayObtainStyledAttributes.getDimension(11, 0.0f));
        setTrackHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(27, 0));
        setTickActiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(21, this.E0 / 2));
        setTickInactiveRadius(typedArrayObtainStyledAttributes.getDimensionPixelSize(22, this.E0 / 2));
        setLabelBehavior(typedArrayObtainStyledAttributes.getInt(7, 0));
        if (!typedArrayObtainStyledAttributes.getBoolean(0, true)) {
            setEnabled(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        setFocusable(true);
        setClickable(true);
        da2Var.l();
        this.l0 = ViewConfiguration.get(context2).getScaledTouchSlop();
        qs qsVar = new qs(slider);
        this.b0 = qsVar;
        zz4.m(this, qsVar);
        this.c0 = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public final void A() {
        if (this.X0) {
            float f = this.L0;
            float f2 = this.M0;
            if (f >= f2) {
                throw new IllegalStateException("valueFrom(" + this.L0 + ") must be smaller than valueTo(" + this.M0 + ")");
            }
            if (f2 <= f) {
                throw new IllegalStateException("valueTo(" + this.M0 + ") must be greater than valueFrom(" + this.L0 + ")");
            }
            if (this.Q0 > 0.0f && !B(f2)) {
                throw new IllegalStateException("The stepSize(" + this.Q0 + ") must be 0, or a factor of the valueFrom(" + this.L0 + ")-valueTo(" + this.M0 + ") range");
            }
            ArrayList arrayList = this.N0;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Float f3 = (Float) obj;
                if (f3.floatValue() < this.L0 || f3.floatValue() > this.M0) {
                    throw new IllegalStateException("Slider value(" + f3 + ") must be greater or equal to valueFrom(" + this.L0 + "), and lower or equal to valueTo(" + this.M0 + ")");
                }
                if (this.Q0 > 0.0f && !B(f3.floatValue())) {
                    float f4 = this.L0;
                    float f5 = this.Q0;
                    throw new IllegalStateException("Value(" + f3 + ") must be equal to valueFrom(" + f4 + ") plus a multiple of stepSize(" + f5 + ") when using stepSize(" + f5 + ")");
                }
            }
            float minSeparation = getMinSeparation();
            if (minSeparation < 0.0f) {
                throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal to 0");
            }
            float f6 = this.Q0;
            if (f6 > 0.0f && minSeparation > 0.0f) {
                if (this.k1 != 1) {
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") cannot be set as a dimension when using stepSize(" + this.Q0 + ")");
                }
                if (minSeparation < f6 || !j(minSeparation)) {
                    float f7 = this.Q0;
                    throw new IllegalStateException("minSeparation(" + minSeparation + ") must be greater or equal and a multiple of stepSize(" + f7 + ") when using stepSize(" + f7 + ")");
                }
            }
            if (this.Q0 != 0.0f) {
                float f8 = this.M0;
                int i2 = (((int) f8) > f8 ? 1 : (((int) f8) == f8 ? 0 : -1));
            }
            this.X0 = false;
        }
    }

    public final boolean B(float f) {
        return j(new BigDecimal(Float.toString(f)).subtract(new BigDecimal(Float.toString(this.L0)), MathContext.DECIMAL64).doubleValue());
    }

    public final float C(float f) {
        return (p(f) * this.V0) + this.x0;
    }

    public final void a(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.y0, this.z0);
        } else {
            float fMax = Math.max(this.y0, this.z0) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    public final int b() {
        int i = this.u0 / 2;
        int i2 = this.v0;
        return i + ((i2 == 1 || i2 == 3) ? ((pi4) this.f0.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator c(boolean z) {
        int iC;
        TimeInterpolator timeInterpolatorD;
        float fFloatValue = z ? 0.0f : 1.0f;
        ValueAnimator valueAnimator = z ? this.k0 : this.j0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            valueAnimator.cancel();
        }
        int i = 0;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, z ? 1.0f : 0.0f);
        if (z) {
            iC = o06.c(getContext(), R.attr.motionDurationMedium4, 83);
            timeInterpolatorD = o06.d(getContext(), R.attr.motionEasingEmphasizedInterpolator, ab.e);
        } else {
            iC = o06.c(getContext(), R.attr.motionDurationShort3, 117);
            timeInterpolatorD = o06.d(getContext(), R.attr.motionEasingEmphasizedAccelerateInterpolator, ab.c);
        }
        valueAnimatorOfFloat.setDuration(iC);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorD);
        valueAnimatorOfFloat.addUpdateListener(new os(this, i));
        return valueAnimatorOfFloat;
    }

    public final void d(Canvas canvas, int i, int i2, float f, Drawable drawable) {
        canvas.save();
        canvas.translate((this.x0 + ((int) (p(f) * i))) - (drawable.getBounds().width() / 2.0f), i2 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.b0.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        this.R.setColor(i(this.c1));
        this.S.setColor(i(this.b1));
        this.V.setColor(i(this.a1));
        this.W.setColor(i(this.Z0));
        this.a0.setColor(i(this.b1));
        ArrayList arrayList = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pi4 pi4Var = (pi4) obj;
            if (pi4Var.isStateful()) {
                pi4Var.setState(getDrawableState());
            }
        }
        da2 da2Var = this.g1;
        if (da2Var.isStateful()) {
            da2Var.setState(getDrawableState());
        }
        int i2 = i(this.Y0);
        Paint paint = this.U;
        paint.setColor(i2);
        paint.setAlpha(63);
    }

    public final void e() {
        if (!this.i0) {
            this.i0 = true;
            ValueAnimator valueAnimatorC = c(true);
            this.j0 = valueAnimatorC;
            this.k0 = null;
            valueAnimatorC.start();
        }
        ArrayList arrayList = this.f0;
        Iterator it = arrayList.iterator();
        for (int i = 0; i < this.N0.size() && it.hasNext(); i++) {
            if (i != this.P0) {
                r((pi4) it.next(), ((Float) this.N0.get(i)).floatValue());
            }
        }
        if (!it.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(arrayList.size()), Integer.valueOf(this.N0.size())));
        }
        r((pi4) it.next(), ((Float) this.N0.get(this.P0)).floatValue());
    }

    public final void f() {
        if (this.i0) {
            this.i0 = false;
            ValueAnimator valueAnimatorC = c(false);
            this.k0 = valueAnimatorC;
            this.j0 = null;
            valueAnimatorC.addListener(new x3(this, 2));
            this.k0.start();
        }
    }

    public final String g(float f) {
        t02 t02Var = this.J0;
        if (t02Var != null) {
            return t02Var.e(f);
        }
        return String.format(((float) ((int) f)) == f ? "%.0f" : "%.2f", Float.valueOf(f));
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.b0.k;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public abstract int getThumbRadius();

    public List<Float> getValues() {
        return new ArrayList(this.N0);
    }

    public final float[] h() {
        float fFloatValue = ((Float) this.N0.get(0)).floatValue();
        float fFloatValue2 = ((Float) t00.h(1, this.N0)).floatValue();
        if (this.N0.size() == 1) {
            fFloatValue = this.L0;
        }
        float fP = p(fFloatValue);
        float fP2 = p(fFloatValue2);
        return l() ? new float[]{fP2, fP} : new float[]{fP, fP2};
    }

    public final int i(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final boolean j(double d) {
        double dDoubleValue = new BigDecimal(Double.toString(d)).divide(new BigDecimal(Float.toString(this.Q0)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean k(MotionEvent motionEvent) {
        if (motionEvent.getToolType(0) != 3) {
            for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                ViewGroup viewGroup = (ViewGroup) parent;
                if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean l() {
        WeakHashMap weakHashMap = zz4.a;
        return getLayoutDirection() == 1;
    }

    public final void m() {
        if (this.Q0 <= 0.0f) {
            return;
        }
        A();
        int iMin = Math.min((int) (((this.M0 - this.L0) / this.Q0) + 1.0f), (this.V0 / this.r0) + 1);
        float[] fArr = this.R0;
        if (fArr == null || fArr.length != iMin * 2) {
            this.R0 = new float[iMin * 2];
        }
        float f = this.V0 / (iMin - 1);
        for (int i = 0; i < iMin * 2; i += 2) {
            float[] fArr2 = this.R0;
            fArr2[i] = ((i / 2.0f) * f) + this.x0;
            fArr2[i + 1] = b();
        }
    }

    public final boolean n(int i) {
        int i2 = this.P0;
        long j = ((long) i2) + ((long) i);
        long size = this.N0.size() - 1;
        if (j < 0) {
            j = 0;
        } else if (j > size) {
            j = size;
        }
        int i3 = (int) j;
        this.P0 = i3;
        if (i3 == i2) {
            return false;
        }
        if (this.O0 != -1) {
            this.O0 = i3;
        }
        w();
        postInvalidate();
        return true;
    }

    public final void o(int i) {
        if (l()) {
            i = i == Integer.MIN_VALUE ? Integer.MAX_VALUE : -i;
        }
        n(i);
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.l1);
        ArrayList arrayList = this.f0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pi4 pi4Var = (pi4) obj;
            ViewGroup viewGroupC = sc6.c(this);
            if (viewGroupC == null) {
                pi4Var.getClass();
            } else {
                pi4Var.getClass();
                int[] iArr = new int[2];
                viewGroupC.getLocationOnScreen(iArr);
                pi4Var.B0 = iArr[0];
                viewGroupC.getWindowVisibleDisplayFrame(pi4Var.u0);
                viewGroupC.addOnLayoutChangeListener(pi4Var.t0);
            }
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ps psVar = this.d0;
        if (psVar != null) {
            removeCallbacks(psVar);
        }
        int i = 0;
        this.i0 = false;
        ArrayList arrayList = this.f0;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            pi4 pi4Var = (pi4) obj;
            ViewGroup viewGroupC = sc6.c(this);
            f34 f34Var = viewGroupC == null ? null : new f34(viewGroupC);
            if (f34Var != null) {
                ((ViewOverlay) f34Var.S).remove(pi4Var);
                ViewGroup viewGroupC2 = sc6.c(this);
                if (viewGroupC2 == null) {
                    pi4Var.getClass();
                } else {
                    viewGroupC2.removeOnLayoutChangeListener(pi4Var.t0);
                }
            }
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.l1);
        super.onDetachedFromWindow();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x0185 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f6  */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        int i;
        int i2;
        float f2;
        ss ssVar = this;
        Canvas canvas2 = canvas;
        if (ssVar.X0) {
            ssVar.A();
            ssVar.m();
        }
        super.onDraw(canvas);
        int iB = ssVar.b();
        int i3 = 0;
        float fFloatValue = ((Float) ssVar.N0.get(0)).floatValue();
        float fFloatValue2 = ((Float) t00.h(1, ssVar.N0)).floatValue();
        float f3 = ssVar.M0;
        RectF rectF = ssVar.e1;
        if (fFloatValue2 < f3 || (ssVar.N0.size() > 1 && fFloatValue > ssVar.L0)) {
            int i4 = ssVar.V0;
            float[] fArrH = ssVar.h();
            int i5 = ssVar.x0;
            float f4 = i4;
            float f5 = (fArrH[1] * f4) + i5;
            float f6 = i5 + i4;
            Paint paint = ssVar.R;
            if (f5 < f6) {
                int i6 = ssVar.B0;
                if (i6 > 0) {
                    float f7 = f5 + i6;
                    float f8 = iB;
                    f = 2.0f;
                    float f9 = ssVar.w0 / 2.0f;
                    rectF.set(f7, f8 - f9, i5 + i4 + f9, f9 + f8);
                    ssVar.y(canvas2, paint, rectF, 3);
                } else {
                    f = 2.0f;
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    float f10 = iB;
                    canvas2.drawLine(f5, f10, ssVar.x0 + i4, f10, paint);
                }
            } else {
                f = 2.0f;
            }
            int i7 = ssVar.x0;
            float f11 = i7;
            float f12 = (fArrH[i3] * f4) + f11;
            if (f12 > f11) {
                int i8 = ssVar.B0;
                if (i8 > 0) {
                    float f13 = ssVar.w0 / f;
                    float f14 = iB;
                    rectF.set(i7 - f13, f14 - f13, f12 - i8, f13 + f14);
                    ssVar.y(canvas2, paint, rectF, 2);
                } else {
                    paint.setStyle(Paint.Style.STROKE);
                    paint.setStrokeCap(Paint.Cap.ROUND);
                    float f15 = iB;
                    canvas2.drawLine(ssVar.x0, f15, f12, f15, paint);
                }
            }
        } else {
            i3 = 0;
            f = 2.0f;
        }
        if (fFloatValue2 > ssVar.L0) {
            int i9 = ssVar.V0;
            float[] fArrH2 = ssVar.h();
            float f16 = ssVar.x0;
            float f17 = i9;
            float fC = (fArrH2[1] * f17) + f16;
            float fC2 = (fArrH2[i3] * f17) + f16;
            int i10 = ssVar.B0;
            Paint paint2 = ssVar.S;
            if (i10 > 0) {
                int i11 = ssVar.N0.size() == 1 ? ssVar.l() ? 3 : 2 : 4;
                for (int i12 = i3; i12 < ssVar.N0.size(); i12++) {
                    if (ssVar.N0.size() > 1) {
                        if (i12 > 0) {
                            fC2 = ssVar.C(((Float) ssVar.N0.get(i12 - 1)).floatValue());
                        }
                        fC = ssVar.C(((Float) ssVar.N0.get(i12)).floatValue());
                        if (ssVar.l()) {
                            fC = fC2;
                            fC2 = fC;
                        }
                    }
                    int iB2 = t00.B(i11);
                    if (iB2 != 1) {
                        if (iB2 == 2) {
                            fC2 += ssVar.B0;
                            fC = (ssVar.w0 / f) + fC;
                        } else if (iB2 == 3) {
                            f2 = ssVar.B0;
                            fC2 += f2;
                        }
                        if (fC2 >= fC) {
                            float f18 = iB;
                            float f19 = ssVar.w0 / f;
                            rectF.set(fC2, f18 - f19, fC, f19 + f18);
                            ssVar.y(canvas2, paint2, rectF, i11);
                        }
                    } else {
                        fC2 -= ssVar.w0 / f;
                        f2 = ssVar.B0;
                    }
                    fC -= f2;
                    if (fC2 >= fC) {
                        float f110 = iB;
                        float f111 = ssVar.w0 / f;
                        rectF.set(fC2, f110 - f111, fC, f111 + f110);
                        ssVar.y(canvas2, paint2, rectF, i11);
                    }
                }
            } else {
                paint2.setStyle(Paint.Style.STROKE);
                paint2.setStrokeCap(Paint.Cap.ROUND);
                float f20 = iB;
                canvas2.drawLine(fC2, f20, fC, f20, paint2);
            }
        }
        if (ssVar.S0 && ssVar.Q0 > 0.0f) {
            float[] fArrH3 = ssVar.h();
            int iCeil = (int) Math.ceil(((ssVar.R0.length / f) - 1.0f) * fArrH3[i3]);
            int iFloor = (int) Math.floor(((ssVar.R0.length / f) - 1.0f) * fArrH3[1]);
            Paint paint3 = ssVar.V;
            if (iCeil > 0) {
                canvas2.drawPoints(ssVar.R0, i3, iCeil * 2, paint3);
            }
            if (iCeil <= iFloor) {
                canvas2.drawPoints(ssVar.R0, iCeil * 2, ((iFloor - iCeil) + 1) * 2, ssVar.W);
            }
            int i13 = (iFloor + 1) * 2;
            float[] fArr = ssVar.R0;
            if (i13 < fArr.length) {
                canvas2.drawPoints(fArr, i13, fArr.length - i13, paint3);
            }
        }
        if (ssVar.E0 <= 0) {
            i = 0;
        } else {
            int size = ssVar.N0.size();
            Paint paint4 = ssVar.a0;
            if (size >= 1) {
                float fFloatValue3 = ((Float) t00.h(1, ssVar.N0)).floatValue();
                float f21 = ssVar.M0;
                if (fFloatValue3 < f21) {
                    canvas2.drawPoint(ssVar.C(f21), iB, paint4);
                }
            }
            if (ssVar.N0.size() > 1) {
                i = 0;
                float fFloatValue4 = ((Float) ssVar.N0.get(0)).floatValue();
                float f22 = ssVar.L0;
                if (fFloatValue4 > f22) {
                    canvas2.drawPoint(ssVar.C(f22), iB, paint4);
                }
            } else {
                i = 0;
            }
        }
        if ((ssVar.K0 || ssVar.isFocused()) && ssVar.isEnabled()) {
            int i14 = ssVar.V0;
            if (!(ssVar.getBackground() instanceof RippleDrawable)) {
                int iP = (int) ((ssVar.p(((Float) ssVar.N0.get(ssVar.P0)).floatValue()) * i14) + ssVar.x0);
                if (Build.VERSION.SDK_INT < 28) {
                    int i15 = ssVar.A0;
                    canvas2.clipRect(iP - i15, iB - i15, iP + i15, i15 + iB, Region.Op.UNION);
                }
                canvas2.drawCircle(iP, iB, ssVar.A0, ssVar.U);
            }
        }
        ssVar.x();
        int i16 = ssVar.V0;
        while (i < ssVar.N0.size()) {
            float fFloatValue5 = ((Float) ssVar.N0.get(i)).floatValue();
            Drawable drawable = ssVar.h1;
            if (drawable != null) {
                i2 = iB;
                ssVar.d(canvas2, i16, i2, fFloatValue5, drawable);
            } else {
                i2 = iB;
                if (i < ssVar.i1.size()) {
                    ssVar.d(canvas, i16, i2, fFloatValue5, (Drawable) ssVar.i1.get(i));
                } else {
                    if (!ssVar.isEnabled()) {
                        canvas.drawCircle((ssVar.p(fFloatValue5) * i16) + ssVar.x0, i2, ssVar.getThumbRadius(), ssVar.T);
                    }
                    ssVar.d(canvas, i16, i2, fFloatValue5, ssVar.g1);
                }
            }
            i++;
            ssVar = this;
            canvas2 = canvas;
            iB = i2;
        }
    }

    @Override // android.view.View
    public final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        qs qsVar = this.b0;
        if (!z) {
            this.O0 = -1;
            qsVar.j(this.P0);
            return;
        }
        if (i == 1) {
            n(Integer.MAX_VALUE);
        } else if (i == 2) {
            n(Integer.MIN_VALUE);
        } else if (i == 17) {
            o(Integer.MAX_VALUE);
        } else if (i == 66) {
            o(Integer.MIN_VALUE);
        }
        qsVar.w(this.P0);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047  */
    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i, keyEvent);
        }
        if (this.N0.size() == 1) {
            this.O0 = 0;
        }
        Float fValueOf = null;
        Boolean boolValueOf = null;
        if (this.O0 == -1) {
            if (i != 61) {
                if (i == 66) {
                    this.O0 = this.P0;
                    postInvalidate();
                    boolValueOf = Boolean.TRUE;
                } else if (i == 81) {
                    n(1);
                    boolValueOf = Boolean.TRUE;
                } else if (i == 69) {
                    n(-1);
                    boolValueOf = Boolean.TRUE;
                } else if (i != 70) {
                    switch (i) {
                        case 21:
                            o(-1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 22:
                            o(1);
                            boolValueOf = Boolean.TRUE;
                            break;
                        case 23:
                            this.O0 = this.P0;
                            postInvalidate();
                            boolValueOf = Boolean.TRUE;
                            break;
                    }
                } else {
                    n(1);
                    boolValueOf = Boolean.TRUE;
                }
            } else if (keyEvent.hasNoModifiers()) {
                boolValueOf = Boolean.valueOf(n(1));
            } else {
                boolValueOf = keyEvent.isShiftPressed() ? Boolean.valueOf(n(-1)) : Boolean.FALSE;
            }
            return boolValueOf != null ? boolValueOf.booleanValue() : super.onKeyDown(i, keyEvent);
        }
        boolean zIsLongPress = this.W0 | keyEvent.isLongPress();
        this.W0 = zIsLongPress;
        float fRound = 1.0f;
        if (zIsLongPress) {
            float f = this.Q0;
            fRound = f != 0.0f ? f : 1.0f;
            float f2 = (this.M0 - this.L0) / fRound;
            float f3 = 20;
            if (f2 > f3) {
                fRound *= Math.round(f2 / f3);
            }
        } else {
            float f4 = this.Q0;
            if (f4 != 0.0f) {
                fRound = f4;
            }
        }
        if (i == 21) {
            if (!l()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i == 22) {
            if (l()) {
                fRound = -fRound;
            }
            fValueOf = Float.valueOf(fRound);
        } else if (i == 69) {
            fValueOf = Float.valueOf(-fRound);
        } else if (i == 70 || i == 81) {
            fValueOf = Float.valueOf(fRound);
        }
        if (fValueOf != null) {
            if (t(fValueOf.floatValue() + ((Float) this.N0.get(this.O0)).floatValue(), this.O0)) {
                w();
                postInvalidate();
            }
            return true;
        }
        if (i != 23) {
            if (i == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return n(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return n(-1);
                }
                return false;
            }
            if (i != 66) {
                return super.onKeyDown(i, keyEvent);
            }
        }
        this.O0 = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        this.W0 = false;
        return super.onKeyUp(i, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = this.u0;
        int i4 = this.v0;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(i3 + ((i4 == 1 || i4 == 3) ? ((pi4) this.f0.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        rs rsVar = (rs) parcelable;
        super.onRestoreInstanceState(rsVar.getSuperState());
        this.L0 = rsVar.R;
        this.M0 = rsVar.S;
        s(rsVar.T);
        this.Q0 = rsVar.U;
        if (rsVar.V) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        rs rsVar = new rs(super.onSaveInstanceState());
        rsVar.R = this.L0;
        rsVar.S = this.M0;
        rsVar.T = new ArrayList(this.N0);
        rsVar.U = this.Q0;
        rsVar.V = hasFocus();
        return rsVar;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        this.V0 = Math.max(i - (this.x0 * 2), 0);
        m();
        w();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e0 A[LOOP:0: B:49:0x00de->B:50:0x00e0, LOOP_END] */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        ArrayList arrayList;
        int size;
        int i;
        float f;
        Slider slider;
        int i2 = 0;
        if (isEnabled()) {
            float x = motionEvent.getX();
            float f2 = (x - this.x0) / this.V0;
            this.j1 = f2;
            float fMax = Math.max(0.0f, f2);
            this.j1 = fMax;
            this.j1 = Math.min(1.0f, fMax);
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
                int i3 = this.l0;
                if (actionMasked == 1) {
                    this.K0 = false;
                    motionEvent2 = this.I0;
                    if (motionEvent2 != null && motionEvent2.getActionMasked() == 0) {
                        f = i3;
                        if (Math.abs(this.I0.getX() - motionEvent.getX()) <= f && Math.abs(this.I0.getY() - motionEvent.getY()) <= f) {
                            slider = (Slider) this;
                            if (slider.getActiveThumbIndex() == -1) {
                                slider.setActiveThumbIndex(0);
                            }
                            q();
                        }
                    }
                    if (this.O0 != -1) {
                        u();
                        w();
                        if (this.B0 > 0 && (i = this.C0) != -1 && this.D0 != -1) {
                            setThumbWidth(i);
                            setThumbTrackGapSize(this.D0);
                        }
                        this.O0 = -1;
                        arrayList = this.h0;
                        size = arrayList.size();
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ((hs) obj).b(this);
                        }
                    }
                    invalidate();
                } else if (actionMasked == 2) {
                    if (!this.K0) {
                        if (!k(motionEvent) || Math.abs(x - this.H0) >= i3) {
                            getParent().requestDisallowInterceptTouchEvent(true);
                            q();
                        }
                    }
                    Slider slider2 = (Slider) this;
                    if (slider2.getActiveThumbIndex() == -1) {
                        slider2.setActiveThumbIndex(0);
                    }
                    this.K0 = true;
                    u();
                    w();
                    invalidate();
                } else if (actionMasked == 3) {
                    this.K0 = false;
                    motionEvent2 = this.I0;
                    if (motionEvent2 != null) {
                        f = i3;
                        if (Math.abs(this.I0.getX() - motionEvent.getX()) <= f) {
                            slider = (Slider) this;
                            if (slider.getActiveThumbIndex() == -1) {
                                slider.setActiveThumbIndex(0);
                            }
                            q();
                        }
                    }
                    if (this.O0 != -1) {
                        u();
                        w();
                        if (this.B0 > 0) {
                            setThumbWidth(i);
                            setThumbTrackGapSize(this.D0);
                        }
                        this.O0 = -1;
                        arrayList = this.h0;
                        size = arrayList.size();
                        while (i2 < size) {
                            Object obj2 = arrayList.get(i2);
                            i2++;
                            ((hs) obj2).b(this);
                        }
                    }
                    invalidate();
                }
            } else {
                this.H0 = x;
                if (!k(motionEvent)) {
                    getParent().requestDisallowInterceptTouchEvent(true);
                    Slider slider3 = (Slider) this;
                    if (slider3.getActiveThumbIndex() == -1) {
                        slider3.setActiveThumbIndex(0);
                    }
                    requestFocus();
                    this.K0 = true;
                    u();
                    w();
                    int i4 = this.B0;
                    if (i4 > 0) {
                        int i5 = this.y0;
                        this.C0 = i5;
                        this.D0 = i4;
                        int iRound = Math.round(i5 * 0.5f);
                        int i6 = this.y0 - iRound;
                        setThumbWidth(iRound);
                        setThumbTrackGapSize(this.B0 - (i6 / 2));
                    }
                    invalidate();
                    q();
                }
            }
            setPressed(this.K0);
            this.I0 = MotionEvent.obtain(motionEvent);
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (i != 0) {
            ViewGroup viewGroupC = sc6.c(this);
            f34 f34Var = viewGroupC == null ? null : new f34(viewGroupC);
            if (f34Var == null) {
                return;
            }
            ArrayList arrayList = this.f0;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ((ViewOverlay) f34Var.S).remove((pi4) obj);
            }
        }
    }

    public final float p(float f) {
        float f2 = this.L0;
        float f3 = (f - f2) / (this.M0 - f2);
        return l() ? 1.0f - f3 : f3;
    }

    public final void q() {
        ArrayList arrayList = this.h0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((hs) obj).a(this);
        }
    }

    public final void r(pi4 pi4Var, float f) {
        String strG = g(f);
        if (!TextUtils.equals(pi4Var.p0, strG)) {
            pi4Var.p0 = strG;
            pi4Var.s0.e = true;
            pi4Var.invalidateSelf();
        }
        int iP = (this.x0 + ((int) (p(f) * this.V0))) - (pi4Var.getIntrinsicWidth() / 2);
        int iB = b() - ((this.z0 / 2) + this.G0);
        pi4Var.setBounds(iP, iB - pi4Var.getIntrinsicHeight(), pi4Var.getIntrinsicWidth() + iP, iB);
        Rect rect = new Rect(pi4Var.getBounds());
        ut0.b(sc6.c(this), this, rect);
        pi4Var.setBounds(rect);
        ViewGroup viewGroupC = sc6.c(this);
        ((ViewOverlay) (viewGroupC == null ? null : new f34(viewGroupC)).S).add(pi4Var);
    }

    public final void s(ArrayList arrayList) {
        ViewGroup viewGroupC;
        int resourceId;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.N0.size() == arrayList.size() && this.N0.equals(arrayList)) {
            return;
        }
        this.N0 = arrayList;
        this.X0 = true;
        this.P0 = 0;
        w();
        ArrayList arrayList2 = this.f0;
        if (arrayList2.size() > this.N0.size()) {
            List<pi4> listSubList = arrayList2.subList(this.N0.size(), arrayList2.size());
            for (pi4 pi4Var : listSubList) {
                WeakHashMap weakHashMap = zz4.a;
                if (isAttachedToWindow()) {
                    ViewGroup viewGroupC2 = sc6.c(this);
                    f34 f34Var = viewGroupC2 == null ? null : new f34(viewGroupC2);
                    if (f34Var != null) {
                        ((ViewOverlay) f34Var.S).remove(pi4Var);
                        ViewGroup viewGroupC3 = sc6.c(this);
                        if (viewGroupC3 == null) {
                            pi4Var.getClass();
                        } else {
                            viewGroupC3.removeOnLayoutChangeListener(pi4Var.t0);
                        }
                    }
                }
            }
            listSubList.clear();
        }
        while (arrayList2.size() < this.N0.size()) {
            Context context = getContext();
            int i = this.e0;
            pi4 pi4Var2 = new pi4(context, i);
            TypedArray typedArrayL = kk5.l(pi4Var2.q0, null, af3.Q, 0, i, new int[0]);
            Context context2 = pi4Var2.q0;
            pi4Var2.A0 = context2.getResources().getDimensionPixelSize(R.dimen.mtrl_tooltip_arrowSize);
            boolean z = typedArrayL.getBoolean(8, true);
            pi4Var2.z0 = z;
            if (z) {
                tu3 tu3VarE = pi4Var2.R.a.e();
                tu3VarE.k = pi4Var2.r();
                pi4Var2.setShapeAppearanceModel(tu3VarE.a());
            } else {
                pi4Var2.A0 = 0;
            }
            CharSequence text = typedArrayL.getText(6);
            boolean zEquals = TextUtils.equals(pi4Var2.p0, text);
            y94 y94Var = pi4Var2.s0;
            if (!zEquals) {
                pi4Var2.p0 = text;
                y94Var.e = true;
                pi4Var2.invalidateSelf();
            }
            v94 v94Var = (!typedArrayL.hasValue(0) || (resourceId = typedArrayL.getResourceId(0, 0)) == 0) ? null : new v94(context2, resourceId);
            if (v94Var != null && typedArrayL.hasValue(1)) {
                v94Var.j = tj5.b(context2, typedArrayL, 1);
            }
            y94Var.c(v94Var, context2);
            pi4Var2.k(ColorStateList.valueOf(typedArrayL.getColor(7, ed0.f(ed0.h(sj5.d(context2, R.attr.colorOnBackground, pi4.class.getCanonicalName()), 153), ed0.h(sj5.d(context2, android.R.attr.colorBackground, pi4.class.getCanonicalName()), 229)))));
            pi4Var2.m(ColorStateList.valueOf(sj5.d(context2, R.attr.colorSurface, pi4.class.getCanonicalName())));
            pi4Var2.v0 = typedArrayL.getDimensionPixelSize(2, 0);
            pi4Var2.w0 = typedArrayL.getDimensionPixelSize(4, 0);
            pi4Var2.x0 = typedArrayL.getDimensionPixelSize(5, 0);
            pi4Var2.y0 = typedArrayL.getDimensionPixelSize(3, 0);
            typedArrayL.recycle();
            arrayList2.add(pi4Var2);
            WeakHashMap weakHashMap2 = zz4.a;
            if (isAttachedToWindow() && (viewGroupC = sc6.c(this)) != null) {
                int[] iArr = new int[2];
                viewGroupC.getLocationOnScreen(iArr);
                pi4Var2.B0 = iArr[0];
                viewGroupC.getWindowVisibleDisplayFrame(pi4Var2.u0);
                viewGroupC.addOnLayoutChangeListener(pi4Var2.t0);
            }
        }
        int i2 = arrayList2.size() == 1 ? 0 : 1;
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            pi4 pi4Var3 = (pi4) obj;
            pi4Var3.R.j = i2;
            pi4Var3.invalidateSelf();
        }
        ArrayList arrayList3 = this.g0;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            gs gsVar = (gs) obj2;
            ArrayList arrayList4 = this.N0;
            int size3 = arrayList4.size();
            int i5 = 0;
            while (i5 < size3) {
                Object obj3 = arrayList4.get(i5);
                i5++;
                gsVar.a(this, ((Float) obj3).floatValue(), false);
            }
        }
        postInvalidate();
    }

    public void setActiveThumbIndex(int i) {
        this.O0 = i;
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            drawableArr[i] = getResources().getDrawable(iArr[i]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        setLayerType(z ? 0 : 2, null);
    }

    public abstract void setHaloRadius(int i);

    public abstract void setHaloTintList(ColorStateList colorStateList);

    public abstract void setLabelBehavior(int i);

    public void setSeparationUnit(int i) {
        this.k1 = i;
        this.X0 = true;
        postInvalidate();
    }

    public abstract void setThumbElevation(float f);

    public abstract void setThumbHeight(int i);

    public abstract void setThumbStrokeColor(ColorStateList colorStateList);

    public abstract void setThumbStrokeWidth(float f);

    public abstract void setThumbTrackGapSize(int i);

    public abstract void setThumbWidth(int i);

    public abstract void setTickActiveRadius(int i);

    public abstract void setTickActiveTintList(ColorStateList colorStateList);

    public abstract void setTickInactiveRadius(int i);

    public abstract void setTickInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackActiveTintList(ColorStateList colorStateList);

    public abstract void setTrackHeight(int i);

    public abstract void setTrackInactiveTintList(ColorStateList colorStateList);

    public abstract void setTrackInsideCornerSize(int i);

    public abstract void setTrackStopIndicatorSize(int i);

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        s(arrayList);
    }

    public final boolean t(float f, int i) {
        this.P0 = i;
        int i2 = 0;
        if (Math.abs(f - ((Float) this.N0.get(i)).floatValue()) < 1.0E-4d) {
            return false;
        }
        float minSeparation = getMinSeparation();
        if (this.k1 == 0) {
            if (minSeparation == 0.0f) {
                minSeparation = 0.0f;
            } else {
                float f2 = (minSeparation - this.x0) / this.V0;
                float f3 = this.L0;
                minSeparation = sc0.b(f3, this.M0, f2, f3);
            }
        }
        if (l()) {
            minSeparation = -minSeparation;
        }
        int i3 = i + 1;
        int i4 = i - 1;
        this.N0.set(i, Float.valueOf(zj5.a(f, i4 < 0 ? this.L0 : minSeparation + ((Float) this.N0.get(i4)).floatValue(), i3 >= this.N0.size() ? this.M0 : ((Float) this.N0.get(i3)).floatValue() - minSeparation)));
        ArrayList arrayList = this.g0;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((gs) obj).a(this, ((Float) this.N0.get(i)).floatValue(), true);
        }
        AccessibilityManager accessibilityManager = this.c0;
        if (accessibilityManager != null && accessibilityManager.isEnabled()) {
            Runnable runnable = this.d0;
            if (runnable == null) {
                this.d0 = new ps(this);
            } else {
                removeCallbacks(runnable);
            }
            ps psVar = this.d0;
            psVar.S = i;
            postDelayed(psVar, 200L);
        }
        return true;
    }

    public final void u() {
        double dRound;
        float f = this.j1;
        float f2 = this.Q0;
        if (f2 > 0.0f) {
            int i = (int) ((this.M0 - this.L0) / f2);
            dRound = ((double) Math.round(f * i)) / ((double) i);
        } else {
            dRound = f;
        }
        if (l()) {
            dRound = 1.0d - dRound;
        }
        float f3 = this.M0;
        float f4 = this.L0;
        t((float) ((dRound * ((double) (f3 - f4))) + ((double) f4)), this.O0);
    }

    public final void v(int i, Rect rect) {
        int iP = this.x0 + ((int) (p(getValues().get(i).floatValue()) * this.V0));
        int iB = b();
        int iMax = Math.max(this.y0 / 2, this.s0 / 2);
        int iMax2 = Math.max(this.z0 / 2, this.s0 / 2);
        rect.set(iP - iMax, iB - iMax2, iP + iMax, iB + iMax2);
    }

    public final void w() {
        if (!(getBackground() instanceof RippleDrawable) || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iP = (int) ((p(((Float) this.N0.get(this.P0)).floatValue()) * this.V0) + this.x0);
            int iB = b();
            int i = this.A0;
            mx0.f(background, iP - i, iB - i, iP + i, iB + i);
        }
    }

    public final void x() {
        int i = this.v0;
        if (i == 0 || i == 1) {
            if (this.O0 == -1 || !isEnabled()) {
                f();
                return;
            } else {
                e();
                return;
            }
        }
        if (i == 2) {
            f();
            return;
        }
        if (i != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.v0);
        }
        if (isEnabled()) {
            Rect rect = new Rect();
            sc6.c(this).getHitRect(rect);
            if (getLocalVisibleRect(rect)) {
                e();
                return;
            }
        }
        f();
    }

    public final void y(Canvas canvas, Paint paint, RectF rectF, int i) {
        float f;
        float f2 = this.w0 / 2.0f;
        int iB = t00.B(i);
        if (iB == 1) {
            f = this.F0;
        } else if (iB != 2) {
            if (iB == 3) {
                f2 = this.F0;
            }
            f = f2;
        } else {
            f = f2;
            f2 = this.F0;
        }
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        Path path = this.d1;
        path.reset();
        if (rectF.width() >= f2 + f) {
            path.addRoundRect(rectF, new float[]{f2, f2, f, f, f, f, f2, f2}, Path.Direction.CW);
            canvas.drawPath(path, paint);
            return;
        }
        float fMin = Math.min(f2, f);
        float fMax = Math.max(f2, f);
        canvas.save();
        path.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
        canvas.clipPath(path);
        int iB2 = t00.B(i);
        RectF rectF2 = this.f1;
        if (iB2 == 1) {
            float f3 = rectF.left;
            rectF2.set(f3, rectF.top, (2.0f * fMax) + f3, rectF.bottom);
        } else if (iB2 != 2) {
            rectF2.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            float f4 = rectF.right;
            rectF2.set(f4 - (2.0f * fMax), rectF.top, f4, rectF.bottom);
        }
        canvas.drawRoundRect(rectF2, fMax, fMax, paint);
        canvas.restore();
    }

    public final void z() {
        boolean z;
        int iMax = Math.max(this.t0, Math.max(this.w0 + getPaddingBottom() + getPaddingTop(), getPaddingBottom() + getPaddingTop() + this.z0));
        boolean z2 = true;
        if (iMax == this.u0) {
            z = false;
        } else {
            this.u0 = iMax;
            z = true;
        }
        int iMax2 = Math.max(Math.max(Math.max((this.y0 / 2) - this.n0, 0), Math.max((this.w0 - this.o0) / 2, 0)), Math.max(Math.max(this.T0 - this.p0, 0), Math.max(this.U0 - this.q0, 0))) + this.m0;
        if (this.x0 == iMax2) {
            z2 = false;
        } else {
            this.x0 = iMax2;
            WeakHashMap weakHashMap = zz4.a;
            if (isLaidOut()) {
                this.V0 = Math.max(getWidth() - (this.x0 * 2), 0);
                m();
            }
        }
        if (z) {
            requestLayout();
        } else if (z2) {
            postInvalidate();
        }
    }

    public void setValues(List<Float> list) {
        s(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.h1 = null;
        this.i1 = new ArrayList();
        for (Drawable drawable : drawableArr) {
            List list = this.i1;
            Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
            a(drawableNewDrawable);
            list.add(drawableNewDrawable);
        }
        postInvalidate();
    }
}
