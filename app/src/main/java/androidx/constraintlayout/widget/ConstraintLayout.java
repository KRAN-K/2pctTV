package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import defpackage.ah2;
import defpackage.ef3;
import defpackage.ei0;
import defpackage.fj1;
import defpackage.gj1;
import defpackage.hn1;
import defpackage.ii0;
import defpackage.ji0;
import defpackage.jv3;
import defpackage.kb1;
import defpackage.lj5;
import defpackage.lr;
import defpackage.lt2;
import defpackage.mi0;
import defpackage.p32;
import defpackage.p45;
import defpackage.px4;
import defpackage.r70;
import defpackage.sh0;
import defpackage.st0;
import defpackage.th0;
import defpackage.uh0;
import defpackage.v06;
import defpackage.vh0;
import defpackage.xk1;
import defpackage.yc3;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintLayout extends ViewGroup {
    public static jv3 j0;
    public final SparseArray R;
    public final ArrayList S;
    public final ji0 T;
    public int U;
    public int V;
    public int W;
    public int a0;
    public boolean b0;
    public int c0;
    public ei0 d0;
    public v06 e0;
    public int f0;
    public HashMap g0;
    public final SparseArray h0;
    public final yc3 i0;

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.R = new SparseArray();
        this.S = new ArrayList(4);
        this.T = new ji0();
        this.U = 0;
        this.V = 0;
        this.W = Integer.MAX_VALUE;
        this.a0 = Integer.MAX_VALUE;
        this.b0 = true;
        this.c0 = 257;
        this.d0 = null;
        this.e0 = null;
        this.f0 = -1;
        this.g0 = new HashMap();
        this.h0 = new SparseArray();
        this.i0 = new yc3(this, this);
        i(attributeSet, 0);
    }

    public static uh0 g() {
        uh0 uh0Var = new uh0(-2, -2);
        uh0Var.a = -1;
        uh0Var.b = -1;
        uh0Var.c = -1.0f;
        uh0Var.d = true;
        uh0Var.e = -1;
        uh0Var.f = -1;
        uh0Var.g = -1;
        uh0Var.h = -1;
        uh0Var.i = -1;
        uh0Var.j = -1;
        uh0Var.k = -1;
        uh0Var.l = -1;
        uh0Var.m = -1;
        uh0Var.n = -1;
        uh0Var.o = -1;
        uh0Var.p = -1;
        uh0Var.q = 0;
        uh0Var.r = 0.0f;
        uh0Var.s = -1;
        uh0Var.t = -1;
        uh0Var.u = -1;
        uh0Var.v = -1;
        uh0Var.w = Integer.MIN_VALUE;
        uh0Var.x = Integer.MIN_VALUE;
        uh0Var.y = Integer.MIN_VALUE;
        uh0Var.z = Integer.MIN_VALUE;
        uh0Var.A = Integer.MIN_VALUE;
        uh0Var.B = Integer.MIN_VALUE;
        uh0Var.C = Integer.MIN_VALUE;
        uh0Var.D = 0;
        uh0Var.E = 0.5f;
        uh0Var.F = 0.5f;
        uh0Var.G = null;
        uh0Var.H = -1.0f;
        uh0Var.I = -1.0f;
        uh0Var.J = 0;
        uh0Var.K = 0;
        uh0Var.L = 0;
        uh0Var.M = 0;
        uh0Var.N = 0;
        uh0Var.O = 0;
        uh0Var.P = 0;
        uh0Var.Q = 0;
        uh0Var.R = 1.0f;
        uh0Var.S = 1.0f;
        uh0Var.T = -1;
        uh0Var.U = -1;
        uh0Var.V = -1;
        uh0Var.W = false;
        uh0Var.X = false;
        uh0Var.Y = null;
        uh0Var.Z = 0;
        uh0Var.a0 = true;
        uh0Var.b0 = true;
        uh0Var.c0 = false;
        uh0Var.d0 = false;
        uh0Var.e0 = false;
        uh0Var.f0 = -1;
        uh0Var.g0 = -1;
        uh0Var.h0 = -1;
        uh0Var.i0 = -1;
        uh0Var.j0 = Integer.MIN_VALUE;
        uh0Var.k0 = Integer.MIN_VALUE;
        uh0Var.l0 = 0.5f;
        uh0Var.p0 = new ii0();
        return uh0Var;
    }

    private int getPaddingWidth() {
        int iMax = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int iMax2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return iMax2 > 0 ? iMax2 : iMax;
    }

    public static jv3 getSharedValues() {
        if (j0 == null) {
            jv3 jv3Var = new jv3();
            new SparseIntArray();
            new HashMap();
            j0 = jv3Var;
        }
        return j0;
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof uh0;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList arrayList = this.S;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i = 0; i < size; i++) {
                ((sh0) arrayList.get(i)).getClass();
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] strArrSplit = ((String) tag).split(",");
                    if (strArrSplit.length == 4) {
                        int i3 = Integer.parseInt(strArrSplit[0]);
                        int i4 = Integer.parseInt(strArrSplit[1]);
                        int i5 = Integer.parseInt(strArrSplit[2]);
                        int i6 = (int) ((i3 / 1080.0f) * width);
                        int i7 = (int) ((i4 / 1920.0f) * height);
                        int i8 = (int) ((Integer.parseInt(strArrSplit[3]) / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i6;
                        float f2 = i7;
                        float f3 = i6 + ((int) ((i5 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float f4 = i7 + i8;
                        canvas.drawLine(f3, f2, f3, f4, paint);
                        canvas.drawLine(f3, f4, f, f4, paint);
                        canvas.drawLine(f, f4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, f4, paint);
                        canvas.drawLine(f, f4, f3, f2, paint);
                    }
                }
            }
        }
    }

    @Override // android.view.View
    public final void forceLayout() {
        this.b0 = true;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return g();
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        uh0 uh0Var = new uh0(context, attributeSet);
        uh0Var.a = -1;
        uh0Var.b = -1;
        uh0Var.c = -1.0f;
        uh0Var.d = true;
        uh0Var.e = -1;
        uh0Var.f = -1;
        uh0Var.g = -1;
        uh0Var.h = -1;
        uh0Var.i = -1;
        uh0Var.j = -1;
        uh0Var.k = -1;
        uh0Var.l = -1;
        uh0Var.m = -1;
        uh0Var.n = -1;
        uh0Var.o = -1;
        uh0Var.p = -1;
        uh0Var.q = 0;
        uh0Var.r = 0.0f;
        uh0Var.s = -1;
        uh0Var.t = -1;
        uh0Var.u = -1;
        uh0Var.v = -1;
        uh0Var.w = Integer.MIN_VALUE;
        uh0Var.x = Integer.MIN_VALUE;
        uh0Var.y = Integer.MIN_VALUE;
        uh0Var.z = Integer.MIN_VALUE;
        uh0Var.A = Integer.MIN_VALUE;
        uh0Var.B = Integer.MIN_VALUE;
        uh0Var.C = Integer.MIN_VALUE;
        uh0Var.D = 0;
        uh0Var.E = 0.5f;
        uh0Var.F = 0.5f;
        uh0Var.G = null;
        uh0Var.H = -1.0f;
        uh0Var.I = -1.0f;
        uh0Var.J = 0;
        uh0Var.K = 0;
        uh0Var.L = 0;
        uh0Var.M = 0;
        uh0Var.N = 0;
        uh0Var.O = 0;
        uh0Var.P = 0;
        uh0Var.Q = 0;
        uh0Var.R = 1.0f;
        uh0Var.S = 1.0f;
        uh0Var.T = -1;
        uh0Var.U = -1;
        uh0Var.V = -1;
        uh0Var.W = false;
        uh0Var.X = false;
        uh0Var.Y = null;
        uh0Var.Z = 0;
        uh0Var.a0 = true;
        uh0Var.b0 = true;
        uh0Var.c0 = false;
        uh0Var.d0 = false;
        uh0Var.e0 = false;
        uh0Var.f0 = -1;
        uh0Var.g0 = -1;
        uh0Var.h0 = -1;
        uh0Var.i0 = -1;
        uh0Var.j0 = Integer.MIN_VALUE;
        uh0Var.k0 = Integer.MIN_VALUE;
        uh0Var.l0 = 0.5f;
        uh0Var.p0 = new ii0();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ef3.b);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            int i2 = th0.a.get(index);
            switch (i2) {
                case 1:
                    uh0Var.V = typedArrayObtainStyledAttributes.getInt(index, uh0Var.V);
                    break;
                case 2:
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.p);
                    uh0Var.p = resourceId;
                    if (resourceId == -1) {
                        uh0Var.p = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 3:
                    uh0Var.q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.q);
                    break;
                case 4:
                    float f = typedArrayObtainStyledAttributes.getFloat(index, uh0Var.r) % 360.0f;
                    uh0Var.r = f;
                    if (f < 0.0f) {
                        uh0Var.r = (360.0f - f) % 360.0f;
                    }
                    break;
                case 5:
                    uh0Var.a = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uh0Var.a);
                    break;
                case 6:
                    uh0Var.b = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uh0Var.b);
                    break;
                case 7:
                    uh0Var.c = typedArrayObtainStyledAttributes.getFloat(index, uh0Var.c);
                    break;
                case 8:
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.e);
                    uh0Var.e = resourceId2;
                    if (resourceId2 == -1) {
                        uh0Var.e = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 9:
                    int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.f);
                    uh0Var.f = resourceId3;
                    if (resourceId3 == -1) {
                        uh0Var.f = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 10:
                    int resourceId4 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.g);
                    uh0Var.g = resourceId4;
                    if (resourceId4 == -1) {
                        uh0Var.g = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 11:
                    int resourceId5 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.h);
                    uh0Var.h = resourceId5;
                    if (resourceId5 == -1) {
                        uh0Var.h = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 12:
                    int resourceId6 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.i);
                    uh0Var.i = resourceId6;
                    if (resourceId6 == -1) {
                        uh0Var.i = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 13:
                    int resourceId7 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.j);
                    uh0Var.j = resourceId7;
                    if (resourceId7 == -1) {
                        uh0Var.j = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 14:
                    int resourceId8 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.k);
                    uh0Var.k = resourceId8;
                    if (resourceId8 == -1) {
                        uh0Var.k = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 15:
                    int resourceId9 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.l);
                    uh0Var.l = resourceId9;
                    if (resourceId9 == -1) {
                        uh0Var.l = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 16:
                    int resourceId10 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.m);
                    uh0Var.m = resourceId10;
                    if (resourceId10 == -1) {
                        uh0Var.m = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 17:
                    int resourceId11 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.s);
                    uh0Var.s = resourceId11;
                    if (resourceId11 == -1) {
                        uh0Var.s = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 18:
                    int resourceId12 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.t);
                    uh0Var.t = resourceId12;
                    if (resourceId12 == -1) {
                        uh0Var.t = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case Base64.Encoder.LINE_GROUPS /* 19 */:
                    int resourceId13 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.u);
                    uh0Var.u = resourceId13;
                    if (resourceId13 == -1) {
                        uh0Var.u = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 20:
                    int resourceId14 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.v);
                    uh0Var.v = resourceId14;
                    if (resourceId14 == -1) {
                        uh0Var.v = typedArrayObtainStyledAttributes.getInt(index, -1);
                    }
                    break;
                case 21:
                    uh0Var.w = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.w);
                    break;
                case 22:
                    uh0Var.x = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.x);
                    break;
                case 23:
                    uh0Var.y = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.y);
                    break;
                case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                    uh0Var.z = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.z);
                    break;
                case 25:
                    uh0Var.A = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.A);
                    break;
                case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                    uh0Var.B = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.B);
                    break;
                case 27:
                    uh0Var.W = typedArrayObtainStyledAttributes.getBoolean(index, uh0Var.W);
                    break;
                case 28:
                    uh0Var.X = typedArrayObtainStyledAttributes.getBoolean(index, uh0Var.X);
                    break;
                case 29:
                    uh0Var.E = typedArrayObtainStyledAttributes.getFloat(index, uh0Var.E);
                    break;
                case 30:
                    uh0Var.F = typedArrayObtainStyledAttributes.getFloat(index, uh0Var.F);
                    break;
                case 31:
                    int i3 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    uh0Var.L = i3;
                    if (i3 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintWidth_default=\"wrap\" is deprecated.\nUse layout_width=\"WRAP_CONTENT\" and layout_constrainedWidth=\"true\" instead.");
                    }
                    break;
                case 32:
                    int i4 = typedArrayObtainStyledAttributes.getInt(index, 0);
                    uh0Var.M = i4;
                    if (i4 == 1) {
                        Log.e("ConstraintLayout", "layout_constraintHeight_default=\"wrap\" is deprecated.\nUse layout_height=\"WRAP_CONTENT\" and layout_constrainedHeight=\"true\" instead.");
                    }
                    break;
                case 33:
                    try {
                        uh0Var.N = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.N);
                    } catch (Exception unused) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uh0Var.N) == -2) {
                            uh0Var.N = -2;
                        }
                    }
                    break;
                case 34:
                    try {
                        uh0Var.P = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.P);
                    } catch (Exception unused2) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uh0Var.P) == -2) {
                            uh0Var.P = -2;
                        }
                    }
                    break;
                case 35:
                    uh0Var.R = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, uh0Var.R));
                    uh0Var.L = 2;
                    break;
                case 36:
                    try {
                        uh0Var.O = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.O);
                    } catch (Exception unused3) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uh0Var.O) == -2) {
                            uh0Var.O = -2;
                        }
                    }
                    break;
                case 37:
                    try {
                        uh0Var.Q = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.Q);
                    } catch (Exception unused4) {
                        if (typedArrayObtainStyledAttributes.getInt(index, uh0Var.Q) == -2) {
                            uh0Var.Q = -2;
                        }
                    }
                    break;
                case 38:
                    uh0Var.S = Math.max(0.0f, typedArrayObtainStyledAttributes.getFloat(index, uh0Var.S));
                    uh0Var.M = 2;
                    break;
                default:
                    switch (i2) {
                        case 44:
                            ei0.h(uh0Var, typedArrayObtainStyledAttributes.getString(index));
                            break;
                        case 45:
                            uh0Var.H = typedArrayObtainStyledAttributes.getFloat(index, uh0Var.H);
                            break;
                        case 46:
                            uh0Var.I = typedArrayObtainStyledAttributes.getFloat(index, uh0Var.I);
                            break;
                        case 47:
                            uh0Var.J = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 48:
                            uh0Var.K = typedArrayObtainStyledAttributes.getInt(index, 0);
                            break;
                        case 49:
                            uh0Var.T = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uh0Var.T);
                            break;
                        case AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES /* 50 */:
                            uh0Var.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, uh0Var.U);
                            break;
                        case 51:
                            uh0Var.Y = typedArrayObtainStyledAttributes.getString(index);
                            break;
                        case 52:
                            int resourceId15 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.n);
                            uh0Var.n = resourceId15;
                            if (resourceId15 == -1) {
                                uh0Var.n = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 53:
                            int resourceId16 = typedArrayObtainStyledAttributes.getResourceId(index, uh0Var.o);
                            uh0Var.o = resourceId16;
                            if (resourceId16 == -1) {
                                uh0Var.o = typedArrayObtainStyledAttributes.getInt(index, -1);
                            }
                            break;
                        case 54:
                            uh0Var.D = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.D);
                            break;
                        case 55:
                            uh0Var.C = typedArrayObtainStyledAttributes.getDimensionPixelSize(index, uh0Var.C);
                            break;
                        default:
                            switch (i2) {
                                case 64:
                                    ei0.g(uh0Var, typedArrayObtainStyledAttributes, index, 0);
                                    break;
                                case 65:
                                    ei0.g(uh0Var, typedArrayObtainStyledAttributes, index, 1);
                                    break;
                                case 66:
                                    uh0Var.Z = typedArrayObtainStyledAttributes.getInt(index, uh0Var.Z);
                                    break;
                                case 67:
                                    uh0Var.d = typedArrayObtainStyledAttributes.getBoolean(index, uh0Var.d);
                                    break;
                            }
                            break;
                    }
                    break;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        uh0Var.a();
        return uh0Var;
    }

    public int getMaxHeight() {
        return this.a0;
    }

    public int getMaxWidth() {
        return this.W;
    }

    public int getMinHeight() {
        return this.V;
    }

    public int getMinWidth() {
        return this.U;
    }

    public int getOptimizationLevel() {
        return this.T.D0;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        ji0 ji0Var = this.T;
        if (ji0Var.j == null) {
            int id2 = getId();
            if (id2 != -1) {
                ji0Var.j = getContext().getResources().getResourceEntryName(id2);
            } else {
                ji0Var.j = "parent";
            }
        }
        if (ji0Var.h0 == null) {
            ji0Var.h0 = ji0Var.j;
        }
        ArrayList arrayList = ji0Var.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ii0 ii0Var = (ii0) obj;
            View view = ii0Var.f0;
            if (view != null) {
                if (ii0Var.j == null && (id = view.getId()) != -1) {
                    ii0Var.j = getContext().getResources().getResourceEntryName(id);
                }
                if (ii0Var.h0 == null) {
                    ii0Var.h0 = ii0Var.j;
                }
            }
        }
        ji0Var.n(sb);
        return sb.toString();
    }

    public final ii0 h(View view) {
        if (view == this) {
            return this.T;
        }
        if (view == null) {
            return null;
        }
        if (view.getLayoutParams() instanceof uh0) {
            return ((uh0) view.getLayoutParams()).p0;
        }
        view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
        if (view.getLayoutParams() instanceof uh0) {
            return ((uh0) view.getLayoutParams()).p0;
        }
        return null;
    }

    public final void i(AttributeSet attributeSet, int i) {
        ji0 ji0Var = this.T;
        ji0Var.f0 = this;
        yc3 yc3Var = this.i0;
        ji0Var.u0 = yc3Var;
        ji0Var.s0.f = yc3Var;
        this.R.put(getId(), this);
        this.d0 = null;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, ef3.b, i, 0);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i2);
                if (index == 16) {
                    this.U = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.U);
                } else if (index == 17) {
                    this.V = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.V);
                } else if (index == 14) {
                    this.W = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.W);
                } else if (index == 15) {
                    this.a0 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(index, this.a0);
                } else if (index == 113) {
                    this.c0 = typedArrayObtainStyledAttributes.getInt(index, this.c0);
                } else if (index == 56) {
                    int resourceId = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            j(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.e0 = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(index, 0);
                    try {
                        ei0 ei0Var = new ei0();
                        this.d0 = ei0Var;
                        ei0Var.e(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.d0 = null;
                    }
                    this.f0 = resourceId2;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        ji0Var.D0 = this.c0;
        p32.q = ji0Var.W(512);
    }

    public final void j(int i) {
        String str;
        Context context = getContext();
        v06 v06Var = new v06(5, false);
        v06Var.S = new SparseArray();
        v06Var.T = new SparseArray();
        XmlResourceParser xml = context.getResources().getXml(i);
        try {
            lt2 lt2Var = null;
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (name.equals("ConstraintSet")) {
                                v06Var.x(context, xml);
                            }
                            break;
                        case 80204913:
                            if (name.equals("State")) {
                                lt2 lt2Var2 = new lt2(context, xml);
                                ((SparseArray) v06Var.S).put(lt2Var2.S, lt2Var2);
                                lt2Var = lt2Var2;
                            }
                            break;
                        case 1382829617:
                            str = "StateSet";
                            name.equals(str);
                            break;
                        case 1657696882:
                            str = "layoutDescription";
                            name.equals(str);
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                vh0 vh0Var = new vh0(context, xml);
                                if (lt2Var != null) {
                                    ((ArrayList) lt2Var.U).add(vh0Var);
                                }
                            }
                            break;
                    }
                }
            }
        } catch (IOException e) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e);
        } catch (XmlPullParserException e2) {
            Log.e("ConstraintLayoutStates", "Error parsing resource: " + i, e2);
        }
        this.e0 = v06Var;
    }

    /* JADX WARN: Code duplicated, block: B:160:0x030c  */
    /* JADX WARN: Code duplicated, block: B:162:0x032a  */
    /* JADX WARN: Code duplicated, block: B:164:0x032d  */
    /* JADX WARN: Code duplicated, block: B:168:0x034c  */
    /* JADX WARN: Code duplicated, block: B:176:0x0368  */
    /* JADX WARN: Code duplicated, block: B:403:0x0399 A[SYNTHETIC] */
    public final void k(ji0 ji0Var, int i, int i2, int i3) {
        int iMin;
        int iMax;
        int iMin2;
        int iMax2;
        int i4;
        char c;
        boolean z;
        int i5;
        int i6;
        ArrayList arrayList;
        yc3 yc3Var;
        int i7;
        boolean zT;
        int i8;
        int i9;
        yc3 yc3Var2;
        int i10;
        boolean z2;
        yc3 yc3Var3;
        hn1 hn1Var;
        px4 px4Var;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        boolean z3;
        int size;
        int i18;
        int size2;
        int i19;
        p45 p45Var;
        p45 p45Var2;
        int mode = View.MeasureSpec.getMode(i2);
        int size3 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size4 = View.MeasureSpec.getSize(i3);
        int iMax3 = Math.max(0, getPaddingTop());
        int iMax4 = Math.max(0, getPaddingBottom());
        int i20 = iMax3 + iMax4;
        int paddingWidth = getPaddingWidth();
        yc3 yc3Var4 = this.i0;
        yc3Var4.a = iMax3;
        yc3Var4.b = iMax4;
        yc3Var4.c = paddingWidth;
        yc3Var4.d = i20;
        yc3Var4.e = i2;
        yc3Var4.f = i3;
        int iMax5 = Math.max(0, getPaddingStart());
        int iMax6 = Math.max(0, getPaddingEnd());
        int i21 = 1;
        if (iMax5 <= 0 && iMax6 <= 0) {
            iMax5 = Math.max(0, getPaddingLeft());
        } else if ((getContext().getApplicationInfo().flags & AccessibilityEventCompat.TYPE_WINDOWS_CHANGED) != 0 && 1 == getLayoutDirection()) {
            iMax5 = iMax6;
        }
        int i22 = size3 - paddingWidth;
        int i23 = size4 - i20;
        int i24 = yc3Var4.d;
        int i25 = yc3Var4.c;
        int childCount = getChildCount();
        if (mode == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax = Math.max(0, this.U);
                iMin = iMax;
            } else {
                iMin = i22;
            }
            i21 = 2;
        } else if (mode == 0) {
            if (childCount == 0) {
                iMax = Math.max(0, this.U);
                iMin = iMax;
            } else {
                iMin = 0;
            }
            i21 = 2;
        } else if (mode != 1073741824) {
            iMin = 0;
        } else {
            iMin = Math.min(this.W - i25, i22);
            i21 = 1;
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.V);
                iMin2 = iMax2;
            } else {
                iMin2 = i23;
            }
            i4 = 2;
        } else if (mode2 != 0) {
            iMin2 = mode2 != 1073741824 ? 0 : Math.min(this.a0 - i24, i23);
            i4 = 1;
        } else {
            if (childCount == 0) {
                iMax2 = Math.max(0, this.V);
                iMin2 = iMax2;
            } else {
                iMin2 = 0;
            }
            i4 = 2;
        }
        int iQ = ji0Var.q();
        st0 st0Var = ji0Var.s0;
        int[] iArr = ji0Var.C;
        int i26 = iMin;
        if (i26 == iQ && iMin2 == ji0Var.k()) {
            c = 1;
        } else {
            st0Var.c = true;
            c = 1;
        }
        ji0Var.Y = 0;
        ji0Var.Z = 0;
        iArr[0] = this.W - i25;
        iArr[c] = this.a0 - i24;
        ji0Var.b0 = 0;
        ji0Var.c0 = 0;
        ji0Var.M(i21);
        ji0Var.O(i26);
        ji0Var.N(i4);
        ji0Var.L(iMin2);
        int i27 = this.U - i25;
        if (i27 < 0) {
            ji0Var.b0 = 0;
        } else {
            ji0Var.b0 = i27;
        }
        int i28 = this.V - i24;
        if (i28 < 0) {
            ji0Var.c0 = 0;
        } else {
            ji0Var.c0 = i28;
        }
        ji0Var.x0 = iMax5;
        ji0Var.y0 = iMax3;
        ah2 ah2Var = ji0Var.r0;
        ji0 ji0Var2 = (ji0) ah2Var.S;
        ArrayList arrayList2 = (ArrayList) ah2Var.T;
        yc3 yc3Var5 = ji0Var.u0;
        int size5 = ji0Var.q0.size();
        int iQ2 = ji0Var.q();
        int iK = ji0Var.k();
        boolean zB = lj5.b(i, 128);
        boolean z4 = zB || lj5.b(i, 64);
        if (z4) {
            int i29 = 0;
            while (true) {
                if (i29 < size5) {
                    boolean z5 = z4;
                    ii0 ii0Var = (ii0) ji0Var.q0.get(i29);
                    int i30 = i29;
                    int[] iArr2 = ii0Var.p0;
                    i5 = size5;
                    boolean z6 = (iArr2[0] == 3) && (iArr2[1] == 3) && ii0Var.W > 0.0f;
                    if ((ii0Var.x() && z6) || ((ii0Var.y() && z6) || (ii0Var instanceof kb1) || ii0Var.x() || ii0Var.y())) {
                        i6 = 1073741824;
                        z = false;
                    } else {
                        i29 = i30 + 1;
                        z4 = z5;
                        size5 = i5;
                    }
                } else {
                    z = z4;
                    i5 = size5;
                    i6 = 1073741824;
                }
            }
        } else {
            z = z4;
            i5 = size5;
            i6 = 1073741824;
        }
        boolean z7 = z & ((mode == i6 && mode2 == i6) || zB);
        if (z7) {
            int iMin3 = Math.min(iArr[0], i22);
            int iMin4 = Math.min(iArr[1], i23);
            int i31 = 1073741824;
            if (mode == 1073741824) {
                if (ji0Var.q() != iMin3) {
                    ji0Var.O(iMin3);
                    st0Var.b = true;
                }
                i31 = 1073741824;
            }
            if (mode2 == i31 && ji0Var.k() != iMin4) {
                ji0Var.L(iMin4);
                st0Var.b = true;
            }
            if (mode == i31 && mode2 == i31) {
                ArrayList arrayList3 = st0Var.e;
                ji0 ji0Var3 = st0Var.a;
                if (st0Var.b || st0Var.c) {
                    ArrayList arrayList4 = ji0Var3.q0;
                    int size6 = arrayList4.size();
                    int i32 = 0;
                    while (i32 < size6) {
                        Object obj = arrayList4.get(i32);
                        int i33 = i32 + 1;
                        ii0 ii0Var2 = (ii0) obj;
                        ii0Var2.h();
                        ii0Var2.a = false;
                        ii0Var2.d.n();
                        ii0Var2.e.m();
                        arrayList4 = arrayList4;
                        i32 = i33;
                    }
                    ji0Var3.h();
                    i13 = 0;
                    ji0Var3.a = false;
                    ji0Var3.d.n();
                    ji0Var3.e.m();
                    st0Var.c = false;
                } else {
                    i13 = 0;
                }
                st0Var.b(st0Var.d);
                ji0Var3.Y = i13;
                int[] iArr3 = ji0Var3.p0;
                ji0Var3.Z = i13;
                int iJ = ji0Var3.j(i13);
                int iJ2 = ji0Var3.j(1);
                if (st0Var.b) {
                    st0Var.c();
                }
                int iR = ji0Var3.r();
                yc3Var = yc3Var5;
                int iS = ji0Var3.s();
                arrayList = arrayList2;
                ji0Var3.d.h.d(iR);
                ji0Var3.e.h.d(iS);
                st0Var.g();
                if (iJ == 2 || iJ2 == 2) {
                    if (zB) {
                        int size7 = arrayList3.size();
                        i14 = iR;
                        int i34 = 0;
                        while (i34 < size7) {
                            Object obj2 = arrayList3.get(i34);
                            i34++;
                            if (!((p45) obj2).k()) {
                                zB = false;
                                break;
                            }
                        }
                    } else {
                        i14 = iR;
                    }
                    if (zB && iJ == 2) {
                        ji0Var3.M(1);
                        ji0Var3.O(st0Var.d(ji0Var3, 0));
                        ji0Var3.d.e.d(ji0Var3.q());
                    }
                    if (zB && iJ2 == 2) {
                        i15 = 1;
                        ji0Var3.N(1);
                        ji0Var3.L(st0Var.d(ji0Var3, 1));
                        ji0Var3.e.e.d(ji0Var3.k());
                    }
                    i16 = iArr3[0];
                    if (i16 != i15 || i16 == 4) {
                        int iQ3 = ji0Var3.q() + i14;
                        ji0Var3.d.i.d(iQ3);
                        ji0Var3.d.e.d(iQ3 - i14);
                        st0Var.g();
                        i17 = iArr3[1];
                        if (i17 != 1 || i17 == 4) {
                            int iK2 = ji0Var3.k() + iS;
                            ji0Var3.e.i.d(iK2);
                            ji0Var3.e.e.d(iK2 - iS);
                        }
                        st0Var.g();
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    size = arrayList3.size();
                    i18 = 0;
                    while (i18 < size) {
                        Object obj3 = arrayList3.get(i18);
                        i18++;
                        p45Var2 = (p45) obj3;
                        if (p45Var2.b == ji0Var3 || p45Var2.g) {
                            p45Var2.e();
                        }
                    }
                    size2 = arrayList3.size();
                    i19 = 0;
                    while (true) {
                        if (i19 < size2) {
                            zT = true;
                            break;
                        }
                        Object obj4 = arrayList3.get(i19);
                        i19++;
                        p45Var = (p45) obj4;
                        if (!z3 || p45Var.b != ji0Var3) {
                            if (p45Var.h.j || ((!p45Var.i.j && !(p45Var instanceof gj1)) || (!p45Var.e.j && !(p45Var instanceof r70) && !(p45Var instanceof gj1)))) {
                                zT = false;
                                break;
                            }
                        }
                    }
                    ji0Var3.M(iJ);
                    ji0Var3.N(iJ2);
                    i7 = 2;
                    i12 = 1073741824;
                } else {
                    i14 = iR;
                }
                i15 = 1;
                i16 = iArr3[0];
                if (i16 != i15) {
                    int iQ4 = ji0Var3.q() + i14;
                    ji0Var3.d.i.d(iQ4);
                    ji0Var3.d.e.d(iQ4 - i14);
                    st0Var.g();
                    i17 = iArr3[1];
                    if (i17 != 1) {
                        int iK3 = ji0Var3.k() + iS;
                        ji0Var3.e.i.d(iK3);
                        ji0Var3.e.e.d(iK3 - iS);
                    } else {
                        int iK4 = ji0Var3.k() + iS;
                        ji0Var3.e.i.d(iK4);
                        ji0Var3.e.e.d(iK4 - iS);
                    }
                    st0Var.g();
                    z3 = true;
                } else {
                    int iQ5 = ji0Var3.q() + i14;
                    ji0Var3.d.i.d(iQ5);
                    ji0Var3.d.e.d(iQ5 - i14);
                    st0Var.g();
                    i17 = iArr3[1];
                    if (i17 != 1) {
                        int iK5 = ji0Var3.k() + iS;
                        ji0Var3.e.i.d(iK5);
                        ji0Var3.e.e.d(iK5 - iS);
                    } else {
                        int iK6 = ji0Var3.k() + iS;
                        ji0Var3.e.i.d(iK6);
                        ji0Var3.e.e.d(iK6 - iS);
                    }
                    st0Var.g();
                    z3 = true;
                }
                size = arrayList3.size();
                i18 = 0;
                while (i18 < size) {
                    Object obj5 = arrayList3.get(i18);
                    i18++;
                    p45Var2 = (p45) obj5;
                    if (p45Var2.b == ji0Var3) {
                    }
                    p45Var2.e();
                }
                size2 = arrayList3.size();
                i19 = 0;
                while (true) {
                    if (i19 < size2) {
                        zT = true;
                        break;
                    }
                    Object obj6 = arrayList3.get(i19);
                    i19++;
                    p45Var = (p45) obj6;
                    if (!z3) {
                    }
                    if (p45Var.h.j) {
                    }
                    zT = false;
                    break;
                }
                ji0Var3.M(iJ);
                ji0Var3.N(iJ2);
                i7 = 2;
                i12 = 1073741824;
            } else {
                z7 = z7;
                arrayList = arrayList2;
                yc3Var = yc3Var5;
                ji0 ji0Var4 = st0Var.a;
                if (st0Var.b) {
                    ArrayList arrayList5 = ji0Var4.q0;
                    int size8 = arrayList5.size();
                    int i35 = 0;
                    while (i35 < size8) {
                        Object obj7 = arrayList5.get(i35);
                        i35++;
                        ii0 ii0Var3 = (ii0) obj7;
                        ii0Var3.h();
                        ii0Var3.a = false;
                        hn1 hn1Var2 = ii0Var3.d;
                        ArrayList arrayList6 = arrayList5;
                        hn1Var2.e.j = false;
                        hn1Var2.g = false;
                        hn1Var2.n();
                        px4 px4Var2 = ii0Var3.e;
                        px4Var2.e.j = false;
                        px4Var2.g = false;
                        px4Var2.m();
                        arrayList5 = arrayList6;
                    }
                    i11 = 0;
                    ji0Var4.h();
                    ji0Var4.a = false;
                    hn1 hn1Var3 = ji0Var4.d;
                    hn1Var3.e.j = false;
                    hn1Var3.g = false;
                    hn1Var3.n();
                    px4 px4Var3 = ji0Var4.e;
                    px4Var3.e.j = false;
                    px4Var3.g = false;
                    px4Var3.m();
                    st0Var.c();
                } else {
                    i11 = 0;
                }
                st0Var.b(st0Var.d);
                ji0Var4.Y = i11;
                ji0Var4.Z = i11;
                ji0Var4.d.h.d(i11);
                ji0Var4.e.h.d(i11);
                i12 = 1073741824;
                if (mode == 1073741824) {
                    zT = ji0Var.T(i11, zB);
                    i7 = 1;
                } else {
                    i7 = 0;
                    zT = true;
                }
                if (mode2 == 1073741824) {
                    zT &= ji0Var.T(1, zB);
                    i7++;
                }
            }
            if (zT) {
                ji0Var.P(mode == i12, mode2 == i12);
            }
        } else {
            z7 = z7;
            arrayList = arrayList2;
            yc3Var = yc3Var5;
            i7 = 0;
            zT = false;
        }
        if (zT && i7 == 2) {
            return;
        }
        int i36 = ji0Var.D0;
        if (i5 > 0) {
            int size9 = ji0Var.q0.size();
            boolean zW = ji0Var.W(64);
            yc3 yc3Var6 = ji0Var.u0;
            for (int i37 = 0; i37 < size9; i37++) {
                ii0 ii0Var4 = (ii0) ji0Var.q0.get(i37);
                if (!(ii0Var4 instanceof fj1) && !(ii0Var4 instanceof lr) && !ii0Var4.F && (!zW || (hn1Var = ii0Var4.d) == null || (px4Var = ii0Var4.e) == null || !hn1Var.e.j || !px4Var.e.j)) {
                    int iJ3 = ii0Var4.j(0);
                    int iJ4 = ii0Var4.j(1);
                    boolean z8 = iJ3 == 3 && ii0Var4.r != 1 && iJ4 == 3 && ii0Var4.s != 1;
                    if (!z8 && ji0Var.W(1) && !(ii0Var4 instanceof kb1)) {
                        if (iJ3 == 3 && ii0Var4.r == 0 && iJ4 != 3 && !ii0Var4.x()) {
                            z8 = true;
                        }
                        if (iJ4 == 3 && ii0Var4.s == 0 && iJ3 != 3 && !ii0Var4.x()) {
                            z8 = true;
                        }
                        if ((iJ3 == 3 || iJ4 == 3) && ii0Var4.W > 0.0f) {
                            z8 = true;
                        }
                    }
                    if (!z8) {
                        ah2Var.N(0, ii0Var4, yc3Var6);
                    }
                }
            }
            ConstraintLayout constraintLayout = (ConstraintLayout) yc3Var6.g;
            int childCount2 = constraintLayout.getChildCount();
            ArrayList arrayList7 = constraintLayout.S;
            for (int i38 = 0; i38 < childCount2; i38++) {
                constraintLayout.getChildAt(i38);
            }
            int size10 = arrayList7.size();
            if (size10 > 0) {
                for (int i39 = 0; i39 < size10; i39++) {
                    ((sh0) arrayList7.get(i39)).getClass();
                }
            }
        }
        ah2Var.Y(ji0Var);
        int size11 = arrayList.size();
        if (i5 > 0) {
            ah2Var.V(ji0Var, 0, iQ2, iK);
        }
        if (size11 > 0) {
            int[] iArr4 = ji0Var.p0;
            boolean z9 = iArr4[0] == 2;
            boolean z10 = iArr4[1] == 2;
            int iMax7 = Math.max(ji0Var.q(), ji0Var2.b0);
            int iMax8 = Math.max(ji0Var.k(), ji0Var2.c0);
            int i40 = 0;
            boolean zN = false;
            while (i40 < size11) {
                ArrayList arrayList8 = arrayList;
                ii0 ii0Var5 = (ii0) arrayList8.get(i40);
                if (ii0Var5 instanceof kb1) {
                    int iQ6 = ii0Var5.q();
                    int iK7 = ii0Var5.k();
                    z2 = z10;
                    yc3Var3 = yc3Var;
                    boolean zN2 = zN | ah2Var.N(1, ii0Var5, yc3Var3);
                    int iQ7 = ii0Var5.q();
                    boolean z11 = zN2;
                    int iK8 = ii0Var5.k();
                    if (iQ7 != iQ6) {
                        ii0Var5.O(iQ7);
                        if (z9 && ii0Var5.r() + ii0Var5.U > iMax7) {
                            iMax7 = Math.max(iMax7, ii0Var5.i(4).e() + ii0Var5.r() + ii0Var5.U);
                        }
                        z11 = true;
                    }
                    if (iK8 != iK7) {
                        ii0Var5.L(iK8);
                        if (z2 && ii0Var5.s() + ii0Var5.V > iMax8) {
                            iMax8 = Math.max(iMax8, ii0Var5.i(5).e() + ii0Var5.s() + ii0Var5.V);
                        }
                        z11 = true;
                    }
                    zN = z11 | ((kb1) ii0Var5).y0;
                } else {
                    z2 = z10;
                    yc3Var3 = yc3Var;
                }
                i40++;
                yc3Var = yc3Var3;
                arrayList = arrayList8;
                z10 = z2;
            }
            boolean z12 = z10;
            ArrayList arrayList9 = arrayList;
            int i41 = 0;
            while (true) {
                yc3 yc3Var7 = yc3Var;
                if (i41 >= 2) {
                    break;
                }
                int i42 = 0;
                while (i42 < size11) {
                    ii0 ii0Var6 = (ii0) arrayList9.get(i42);
                    if ((!(ii0Var6 instanceof xk1) || (ii0Var6 instanceof kb1)) && !(ii0Var6 instanceof fj1)) {
                        i8 = size11;
                        if (ii0Var6.g0 != 8 && ((!z7 || !ii0Var6.d.e.j || !ii0Var6.e.e.j) && !(ii0Var6 instanceof kb1))) {
                            int iQ8 = ii0Var6.q();
                            int iK9 = ii0Var6.k();
                            i9 = i42;
                            int i43 = ii0Var6.a0;
                            zN |= ah2Var.N(i41 == 1 ? 2 : 1, ii0Var6, yc3Var7);
                            yc3Var2 = yc3Var7;
                            int iQ9 = ii0Var6.q();
                            i10 = i41;
                            int iK10 = ii0Var6.k();
                            if (iQ9 != iQ8) {
                                ii0Var6.O(iQ9);
                                if (z9 && ii0Var6.r() + ii0Var6.U > iMax7) {
                                    iMax7 = Math.max(iMax7, ii0Var6.i(4).e() + ii0Var6.r() + ii0Var6.U);
                                }
                                zN = true;
                            }
                            if (iK10 != iK9) {
                                ii0Var6.L(iK10);
                                if (z12 && ii0Var6.s() + ii0Var6.V > iMax8) {
                                    iMax8 = Math.max(iMax8, ii0Var6.i(5).e() + ii0Var6.s() + ii0Var6.V);
                                }
                                zN = true;
                            }
                            if (ii0Var6.E && i43 != ii0Var6.a0) {
                                zN = true;
                            }
                        }
                        i42 = i9 + 1;
                        size11 = i8;
                        yc3Var7 = yc3Var2;
                        i41 = i10;
                    } else {
                        i8 = size11;
                    }
                    yc3Var2 = yc3Var7;
                    i10 = i41;
                    i9 = i42;
                    i42 = i9 + 1;
                    size11 = i8;
                    yc3Var7 = yc3Var2;
                    i41 = i10;
                }
                int i44 = size11;
                yc3Var = yc3Var7;
                int i45 = i41;
                if (!zN) {
                    break;
                }
                int i46 = i45 + 1;
                ah2Var.V(ji0Var, i46, iQ2, iK);
                i41 = i46;
                size11 = i44;
                zN = false;
            }
        }
        ji0Var.D0 = i36;
        p32.q = ji0Var.W(512);
    }

    public final void l(ii0 ii0Var, uh0 uh0Var, SparseArray sparseArray, int i, int i2) {
        View view = (View) this.R.get(i);
        ii0 ii0Var2 = (ii0) sparseArray.get(i);
        if (ii0Var2 == null || view == null || !(view.getLayoutParams() instanceof uh0)) {
            return;
        }
        uh0Var.c0 = true;
        if (i2 == 6) {
            uh0 uh0Var2 = (uh0) view.getLayoutParams();
            uh0Var2.c0 = true;
            uh0Var2.p0.E = true;
        }
        ii0Var.i(6).b(ii0Var2.i(i2), uh0Var.D, uh0Var.C, true);
        ii0Var.E = true;
        ii0Var.i(3).j();
        ii0Var.i(5).j();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        boolean zIsInEditMode = isInEditMode();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            uh0 uh0Var = (uh0) childAt.getLayoutParams();
            ii0 ii0Var = uh0Var.p0;
            if (childAt.getVisibility() != 8 || uh0Var.d0 || uh0Var.e0 || zIsInEditMode) {
                int iR = ii0Var.r();
                int iS = ii0Var.s();
                childAt.layout(iR, iS, ii0Var.q() + iR, ii0Var.k() + iS);
            }
        }
        ArrayList arrayList = this.S;
        int size = arrayList.size();
        if (size > 0) {
            for (int i6 = 0; i6 < size; i6++) {
                ((sh0) arrayList.get(i6)).getClass();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:125:0x0229  */
    /* JADX WARN: Code duplicated, block: B:164:0x0334  */
    /* JADX WARN: Code duplicated, block: B:166:0x033e  */
    /* JADX WARN: Code duplicated, block: B:169:0x034c  */
    /* JADX WARN: Code duplicated, block: B:176:0x036a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0374  */
    /* JADX WARN: Code duplicated, block: B:179:0x0384  */
    /* JADX WARN: Code duplicated, block: B:181:0x038c  */
    /* JADX WARN: Code duplicated, block: B:186:0x03af  */
    /* JADX WARN: Code duplicated, block: B:189:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:191:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:192:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:194:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:201:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:203:0x0401  */
    /* JADX WARN: Code duplicated, block: B:205:0x0405  */
    /* JADX WARN: Code duplicated, block: B:206:0x040e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0418  */
    /* JADX WARN: Code duplicated, block: B:211:0x041f  */
    /* JADX WARN: Code duplicated, block: B:214:0x0427  */
    /* JADX WARN: Code duplicated, block: B:287:0x054c  */
    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        boolean z2;
        ii0 ii0Var;
        int i4;
        ii0 ii0Var2;
        int i5;
        int i6;
        int i7;
        ii0 ii0Var3;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        ii0 ii0Var4;
        int i14;
        int i15;
        int i16;
        ii0 ii0Var5;
        uh0 uh0Var;
        int i17;
        int i18;
        int i19;
        ii0 ii0Var6;
        int i20;
        float f;
        ii0 ii0Var7;
        ii0 ii0Var8;
        int i21;
        ii0 ii0Var9;
        int i22;
        int i23;
        int i24;
        int i25;
        float fAbs;
        int i26;
        byte b;
        SparseArray sparseArray;
        ArrayList arrayList;
        String str;
        int iF;
        int i27;
        ii0 ii0Var10;
        ConstraintLayout constraintLayout = this;
        boolean z3 = constraintLayout.b0;
        constraintLayout.b0 = z3;
        int i28 = 1;
        int i29 = 0;
        if (!z3) {
            int childCount = constraintLayout.getChildCount();
            for (int i30 = 0; i30 < childCount; i30++) {
                if (constraintLayout.getChildAt(i30).isLayoutRequested()) {
                    constraintLayout.b0 = true;
                    break;
                }
            }
        }
        boolean z4 = (constraintLayout.getContext().getApplicationInfo().flags & AccessibilityEventCompat.TYPE_WINDOWS_CHANGED) != 0 && 1 == constraintLayout.getLayoutDirection();
        ji0 ji0Var = constraintLayout.T;
        ji0Var.v0 = z4;
        if (constraintLayout.b0) {
            constraintLayout.b0 = false;
            int childCount2 = constraintLayout.getChildCount();
            int i31 = 0;
            while (true) {
                if (i31 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (constraintLayout.getChildAt(i31).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i31++;
                }
            }
            if (z) {
                boolean zIsInEditMode = constraintLayout.isInEditMode();
                int childCount3 = constraintLayout.getChildCount();
                for (int i32 = 0; i32 < childCount3; i32++) {
                    ii0 ii0VarH = constraintLayout.h(constraintLayout.getChildAt(i32));
                    if (ii0VarH != null) {
                        ii0VarH.C();
                    }
                }
                SparseArray sparseArray2 = constraintLayout.R;
                if (zIsInEditMode) {
                    int i33 = 0;
                    while (i33 < childCount3) {
                        View childAt = constraintLayout.getChildAt(i33);
                        try {
                            String resourceName = constraintLayout.getResources().getResourceName(childAt.getId());
                            Integer numValueOf = Integer.valueOf(childAt.getId());
                            if (resourceName != null) {
                                i27 = i28;
                                try {
                                    if (constraintLayout.g0 == null) {
                                        constraintLayout.g0 = new HashMap();
                                    }
                                    int iIndexOf = resourceName.indexOf("/");
                                    constraintLayout.g0.put(iIndexOf != -1 ? resourceName.substring(iIndexOf + 1) : resourceName, numValueOf);
                                } catch (Resources.NotFoundException unused) {
                                }
                            } else {
                                i27 = i28;
                            }
                            int iIndexOf2 = resourceName.indexOf(47);
                            if (iIndexOf2 != -1) {
                                resourceName = resourceName.substring(iIndexOf2 + 1);
                            }
                            int id = childAt.getId();
                            if (id != 0) {
                                View viewFindViewById = (View) sparseArray2.get(id);
                                if (viewFindViewById == null && (viewFindViewById = constraintLayout.findViewById(id)) != null && viewFindViewById != constraintLayout && viewFindViewById.getParent() == constraintLayout) {
                                    constraintLayout.onViewAdded(viewFindViewById);
                                }
                                ii0Var10 = viewFindViewById == constraintLayout ? ji0Var : viewFindViewById == null ? null : ((uh0) viewFindViewById.getLayoutParams()).p0;
                            }
                            ii0Var10.h0 = resourceName;
                        } catch (Resources.NotFoundException unused2) {
                            i27 = i28;
                        }
                        i33++;
                        i28 = i27;
                    }
                }
                int i34 = i28;
                if (constraintLayout.f0 != -1) {
                    for (int i35 = 0; i35 < childCount3; i35++) {
                        constraintLayout.getChildAt(i35).getId();
                    }
                }
                ei0 ei0Var = constraintLayout.d0;
                if (ei0Var != null) {
                    ei0Var.a(constraintLayout);
                }
                ji0Var.q0.clear();
                ArrayList arrayList2 = constraintLayout.S;
                int size = arrayList2.size();
                if (size > 0) {
                    int i36 = 0;
                    while (i36 < size) {
                        sh0 sh0Var = (sh0) arrayList2.get(i36);
                        HashMap map = sh0Var.a0;
                        if (sh0Var.isInEditMode()) {
                            sh0Var.setIds(sh0Var.V);
                        }
                        xk1 xk1Var = sh0Var.U;
                        if (xk1Var == null) {
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                        } else {
                            xk1Var.r0 = i29;
                            Arrays.fill(xk1Var.q0, (Object) null);
                            int i37 = i29;
                            while (i37 < sh0Var.S) {
                                int i38 = sh0Var.R[i37];
                                View view = (View) sparseArray2.get(i38);
                                if (view == null && (iF = sh0Var.f(constraintLayout, (str = (String) map.get(Integer.valueOf(i38))))) != 0) {
                                    sh0Var.R[i37] = iF;
                                    map.put(Integer.valueOf(iF), str);
                                    view = (View) sparseArray2.get(iF);
                                }
                                View view2 = view;
                                if (view2 != null) {
                                    xk1 xk1Var2 = sh0Var.U;
                                    ii0 ii0VarH2 = constraintLayout.h(view2);
                                    xk1Var2.getClass();
                                    if (ii0VarH2 != xk1Var2 && ii0VarH2 != null) {
                                        int i39 = xk1Var2.r0 + 1;
                                        ii0[] ii0VarArr = xk1Var2.q0;
                                        if (i39 > ii0VarArr.length) {
                                            xk1Var2.q0 = (ii0[]) Arrays.copyOf(ii0VarArr, ii0VarArr.length * 2);
                                        }
                                        ii0[] ii0VarArr2 = xk1Var2.q0;
                                        int i40 = xk1Var2.r0;
                                        ii0VarArr2[i40] = ii0VarH2;
                                        xk1Var2.r0 = i40 + 1;
                                    }
                                }
                                i37++;
                                sparseArray2 = sparseArray2;
                                arrayList2 = arrayList2;
                            }
                            sparseArray = sparseArray2;
                            arrayList = arrayList2;
                            sh0Var.U.S();
                        }
                        i36++;
                        sparseArray2 = sparseArray;
                        arrayList2 = arrayList;
                        i29 = 0;
                    }
                }
                int i41 = 2;
                for (int i42 = 0; i42 < childCount3; i42++) {
                    constraintLayout.getChildAt(i42);
                }
                SparseArray sparseArray3 = constraintLayout.h0;
                sparseArray3.clear();
                sparseArray3.put(0, ji0Var);
                sparseArray3.put(constraintLayout.getId(), ji0Var);
                for (int i43 = 0; i43 < childCount3; i43++) {
                    View childAt2 = constraintLayout.getChildAt(i43);
                    sparseArray3.put(childAt2.getId(), constraintLayout.h(childAt2));
                }
                int i44 = 0;
                while (i44 < childCount3) {
                    View childAt3 = constraintLayout.getChildAt(i44);
                    ii0 ii0VarH3 = constraintLayout.h(childAt3);
                    if (ii0VarH3 == null) {
                        i3 = i44;
                        z2 = z;
                        i23 = i41;
                    } else {
                        uh0 uh0Var2 = (uh0) childAt3.getLayoutParams();
                        ji0Var.q0.add(ii0VarH3);
                        ii0 ii0Var11 = ii0VarH3.T;
                        if (ii0Var11 != null) {
                            ((ji0) ii0Var11).q0.remove(ii0VarH3);
                            ii0VarH3.C();
                        }
                        ii0VarH3.T = ji0Var;
                        uh0Var2.a();
                        ii0VarH3.g0 = childAt3.getVisibility();
                        ii0VarH3.f0 = childAt3;
                        if (childAt3 instanceof sh0) {
                            ((sh0) childAt3).h(ii0VarH3, ji0Var.v0);
                        }
                        if (uh0Var2.d0) {
                            fj1 fj1Var = (fj1) ii0VarH3;
                            int i45 = uh0Var2.m0;
                            int i46 = uh0Var2.n0;
                            float f2 = uh0Var2.o0;
                            if (f2 == -1.0f) {
                                b = -1;
                                if (i45 != -1) {
                                    if (i45 > -1) {
                                        fj1Var.q0 = -1.0f;
                                        fj1Var.r0 = i45;
                                        fj1Var.s0 = -1;
                                    }
                                } else if (i46 != -1 && i46 > -1) {
                                    fj1Var.q0 = -1.0f;
                                    fj1Var.r0 = -1;
                                    fj1Var.s0 = i46;
                                    i3 = i44;
                                    z2 = z;
                                    i23 = i41;
                                }
                                i3 = i44;
                                z2 = z;
                                i23 = i41;
                            } else if (f2 > -1.0f) {
                                fj1Var.q0 = f2;
                                b = -1;
                                fj1Var.r0 = -1;
                                fj1Var.s0 = -1;
                                i3 = i44;
                                z2 = z;
                                i23 = i41;
                            } else {
                                i3 = i44;
                                z2 = z;
                                i23 = i41;
                            }
                        } else {
                            int i47 = uh0Var2.f0;
                            int i48 = uh0Var2.g0;
                            int i49 = uh0Var2.h0;
                            int i50 = uh0Var2.i0;
                            int i51 = uh0Var2.j0;
                            int i52 = uh0Var2.k0;
                            i3 = i44;
                            float f3 = uh0Var2.l0;
                            int i53 = uh0Var2.p;
                            z2 = z;
                            if (i53 != -1) {
                                ii0 ii0Var12 = (ii0) sparseArray3.get(i53);
                                if (ii0Var12 != null) {
                                    float f4 = uh0Var2.r;
                                    ii0VarH3.v(7, 7, uh0Var2.q, 0, ii0Var12);
                                    ii0VarH3.D = f4;
                                }
                                constraintLayout = this;
                                ii0Var6 = ii0VarH3;
                                uh0Var = uh0Var2;
                                i8 = 4;
                                i7 = 2;
                            } else {
                                if (i47 != -1) {
                                    ii0 ii0Var13 = (ii0) sparseArray3.get(i47);
                                    if (ii0Var13 != null) {
                                        ii0Var = ii0VarH3;
                                        i4 = 2;
                                        ii0Var.v(2, 2, ((ViewGroup.MarginLayoutParams) uh0Var2).leftMargin, i51, ii0Var13);
                                    } else {
                                        ii0Var = ii0VarH3;
                                        i4 = 2;
                                    }
                                } else {
                                    ii0Var = ii0VarH3;
                                    i4 = 2;
                                    if (i48 != -1 && (ii0Var2 = (ii0) sparseArray3.get(i48)) != null) {
                                        ii0Var.v(2, 4, ((ViewGroup.MarginLayoutParams) uh0Var2).leftMargin, i51, ii0Var2);
                                        i5 = 2;
                                        i6 = 4;
                                    }
                                    if (i49 != -1) {
                                        ii0Var9 = (ii0) sparseArray3.get(i49);
                                        if (ii0Var9 != null) {
                                            ii0Var.v(i6, i5, ((ViewGroup.MarginLayoutParams) uh0Var2).rightMargin, i52, ii0Var9);
                                        }
                                        i7 = i5;
                                    } else {
                                        i7 = i5;
                                        if (i50 != -1 && (ii0Var3 = (ii0) sparseArray3.get(i50)) != null) {
                                            ii0Var.v(i6, i6, ((ViewGroup.MarginLayoutParams) uh0Var2).rightMargin, i52, ii0Var3);
                                        }
                                    }
                                    i8 = i6;
                                    i9 = uh0Var2.i;
                                    if (i9 != -1) {
                                        ii0Var8 = (ii0) sparseArray3.get(i9);
                                        if (ii0Var8 != null) {
                                            i21 = 3;
                                            ii0Var.v(3, 3, ((ViewGroup.MarginLayoutParams) uh0Var2).topMargin, uh0Var2.x, ii0Var8);
                                        } else {
                                            i21 = 3;
                                        }
                                        i12 = i21;
                                        i13 = 5;
                                        i11 = -1;
                                    } else {
                                        i10 = uh0Var2.j;
                                        i11 = -1;
                                        if (i10 != -1 || (ii0Var4 = (ii0) sparseArray3.get(i10)) == null) {
                                            i12 = 3;
                                            i13 = 5;
                                        } else {
                                            ii0Var.v(3, 5, ((ViewGroup.MarginLayoutParams) uh0Var2).topMargin, uh0Var2.x, ii0Var4);
                                            i12 = 3;
                                            i13 = 5;
                                        }
                                    }
                                    i14 = uh0Var2.k;
                                    if (i14 != i11) {
                                        ii0Var7 = (ii0) sparseArray3.get(i14);
                                        if (ii0Var7 != null) {
                                            int i54 = i12;
                                            ii0Var.v(i13, i54, ((ViewGroup.MarginLayoutParams) uh0Var2).bottomMargin, uh0Var2.z, ii0Var7);
                                            i15 = i54;
                                        } else {
                                            i15 = i12;
                                        }
                                    } else {
                                        i15 = i12;
                                        i16 = uh0Var2.l;
                                        if (i16 != i11 && (ii0Var5 = (ii0) sparseArray3.get(i16)) != null) {
                                            ii0Var.v(i13, i13, ((ViewGroup.MarginLayoutParams) uh0Var2).bottomMargin, uh0Var2.z, ii0Var5);
                                        }
                                    }
                                    uh0Var = uh0Var2;
                                    i17 = uh0Var.m;
                                    if (i17 != -1) {
                                        constraintLayout = this;
                                        ii0Var6 = ii0Var;
                                        constraintLayout.l(ii0Var6, uh0Var, sparseArray3, i17, 6);
                                    } else {
                                        i18 = uh0Var.n;
                                        if (i18 != -1) {
                                            constraintLayout = this;
                                            ii0Var6 = ii0Var;
                                            constraintLayout.l(ii0Var6, uh0Var, sparseArray3, i18, i15);
                                        } else {
                                            i19 = uh0Var.o;
                                            constraintLayout = this;
                                            ii0Var6 = ii0Var;
                                            i20 = i13;
                                            if (i19 != -1) {
                                                constraintLayout.l(ii0Var6, uh0Var, sparseArray3, i19, i20);
                                            }
                                        }
                                        if (f3 >= 0.0f) {
                                            ii0Var6.d0 = f3;
                                        }
                                        f = uh0Var.F;
                                        if (f >= 0.0f) {
                                            ii0Var6.e0 = f;
                                        }
                                    }
                                    if (f3 >= 0.0f) {
                                        ii0Var6.d0 = f3;
                                    }
                                    f = uh0Var.F;
                                    if (f >= 0.0f) {
                                        ii0Var6.e0 = f;
                                    }
                                }
                                i5 = i4;
                                i6 = 4;
                                if (i49 != -1) {
                                    ii0Var9 = (ii0) sparseArray3.get(i49);
                                    if (ii0Var9 != null) {
                                        ii0Var.v(i6, i5, ((ViewGroup.MarginLayoutParams) uh0Var2).rightMargin, i52, ii0Var9);
                                    }
                                    i7 = i5;
                                } else {
                                    i7 = i5;
                                    if (i50 != -1) {
                                        ii0Var.v(i6, i6, ((ViewGroup.MarginLayoutParams) uh0Var2).rightMargin, i52, ii0Var3);
                                    }
                                }
                                i8 = i6;
                                i9 = uh0Var2.i;
                                if (i9 != -1) {
                                    ii0Var8 = (ii0) sparseArray3.get(i9);
                                    if (ii0Var8 != null) {
                                        i21 = 3;
                                        ii0Var.v(3, 3, ((ViewGroup.MarginLayoutParams) uh0Var2).topMargin, uh0Var2.x, ii0Var8);
                                    } else {
                                        i21 = 3;
                                    }
                                    i12 = i21;
                                    i13 = 5;
                                    i11 = -1;
                                } else {
                                    i10 = uh0Var2.j;
                                    i11 = -1;
                                    if (i10 != -1) {
                                        i12 = 3;
                                        i13 = 5;
                                    } else {
                                        i12 = 3;
                                        i13 = 5;
                                    }
                                }
                                i14 = uh0Var2.k;
                                if (i14 != i11) {
                                    ii0Var7 = (ii0) sparseArray3.get(i14);
                                    if (ii0Var7 != null) {
                                        int i55 = i12;
                                        ii0Var.v(i13, i55, ((ViewGroup.MarginLayoutParams) uh0Var2).bottomMargin, uh0Var2.z, ii0Var7);
                                        i15 = i55;
                                    } else {
                                        i15 = i12;
                                    }
                                } else {
                                    i15 = i12;
                                    i16 = uh0Var2.l;
                                    if (i16 != i11) {
                                        ii0Var.v(i13, i13, ((ViewGroup.MarginLayoutParams) uh0Var2).bottomMargin, uh0Var2.z, ii0Var5);
                                    }
                                }
                                uh0Var = uh0Var2;
                                i17 = uh0Var.m;
                                if (i17 != -1) {
                                    constraintLayout = this;
                                    ii0Var6 = ii0Var;
                                    constraintLayout.l(ii0Var6, uh0Var, sparseArray3, i17, 6);
                                } else {
                                    i18 = uh0Var.n;
                                    if (i18 != -1) {
                                        constraintLayout = this;
                                        ii0Var6 = ii0Var;
                                        constraintLayout.l(ii0Var6, uh0Var, sparseArray3, i18, i15);
                                    } else {
                                        i19 = uh0Var.o;
                                        constraintLayout = this;
                                        ii0Var6 = ii0Var;
                                        i20 = i13;
                                        if (i19 != -1) {
                                            constraintLayout.l(ii0Var6, uh0Var, sparseArray3, i19, i20);
                                        }
                                    }
                                    if (f3 >= 0.0f) {
                                        ii0Var6.d0 = f3;
                                    }
                                    f = uh0Var.F;
                                    if (f >= 0.0f) {
                                        ii0Var6.e0 = f;
                                    }
                                }
                                if (f3 >= 0.0f) {
                                    ii0Var6.d0 = f3;
                                }
                                f = uh0Var.F;
                                if (f >= 0.0f) {
                                    ii0Var6.e0 = f;
                                }
                            }
                            if (zIsInEditMode && ((i26 = uh0Var.T) != -1 || uh0Var.U != -1)) {
                                int i56 = uh0Var.U;
                                ii0Var6.Y = i26;
                                ii0Var6.Z = i56;
                            }
                            if (uh0Var.a0) {
                                ii0Var6.M(i34);
                                ii0Var6.O(((ViewGroup.MarginLayoutParams) uh0Var).width);
                                if (((ViewGroup.MarginLayoutParams) uh0Var).width == -2) {
                                    ii0Var6.M(i41);
                                }
                            } else if (((ViewGroup.MarginLayoutParams) uh0Var).width == -1) {
                                if (uh0Var.W) {
                                    ii0Var6.M(3);
                                } else {
                                    ii0Var6.M(4);
                                }
                                ii0Var6.i(i7).g = ((ViewGroup.MarginLayoutParams) uh0Var).leftMargin;
                                ii0Var6.i(i8).g = ((ViewGroup.MarginLayoutParams) uh0Var).rightMargin;
                            } else {
                                ii0Var6.M(3);
                                ii0Var6.O(0);
                            }
                            if (uh0Var.b0) {
                                i22 = -1;
                                ii0Var6.N(1);
                                ii0Var6.L(((ViewGroup.MarginLayoutParams) uh0Var).height);
                                if (((ViewGroup.MarginLayoutParams) uh0Var).height == -2) {
                                    ii0Var6.N(2);
                                }
                            } else {
                                i22 = -1;
                                if (((ViewGroup.MarginLayoutParams) uh0Var).height == -1) {
                                    if (uh0Var.X) {
                                        ii0Var6.N(3);
                                    } else {
                                        ii0Var6.N(4);
                                    }
                                    ii0Var6.i(3).g = ((ViewGroup.MarginLayoutParams) uh0Var).topMargin;
                                    ii0Var6.i(5).g = ((ViewGroup.MarginLayoutParams) uh0Var).bottomMargin;
                                } else {
                                    ii0Var6.N(3);
                                    ii0Var6.L(0);
                                }
                            }
                            String str2 = uh0Var.G;
                            if (str2 == null || str2.length() == 0) {
                                ii0Var6.W = 0.0f;
                            } else {
                                int length = str2.length();
                                int iIndexOf3 = str2.indexOf(44);
                                if (iIndexOf3 <= 0 || iIndexOf3 >= length - 1) {
                                    i24 = i22;
                                    i25 = 0;
                                } else {
                                    String strSubstring = str2.substring(0, iIndexOf3);
                                    i24 = strSubstring.equalsIgnoreCase("W") ? 0 : strSubstring.equalsIgnoreCase("H") ? 1 : i22;
                                    i25 = iIndexOf3 + 1;
                                }
                                int iIndexOf4 = str2.indexOf(58);
                                if (iIndexOf4 < 0 || iIndexOf4 >= length - 1) {
                                    String strSubstring2 = str2.substring(i25);
                                    if (strSubstring2.length() > 0) {
                                        fAbs = Float.parseFloat(strSubstring2);
                                    } else {
                                        fAbs = 0.0f;
                                    }
                                } else {
                                    String strSubstring3 = str2.substring(i25, iIndexOf4);
                                    String strSubstring4 = str2.substring(iIndexOf4 + 1);
                                    if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                                        fAbs = 0.0f;
                                    } else {
                                        try {
                                            float f5 = Float.parseFloat(strSubstring3);
                                            float f6 = Float.parseFloat(strSubstring4);
                                            if (f5 <= 0.0f || f6 <= 0.0f) {
                                                fAbs = 0.0f;
                                            } else {
                                                fAbs = i24 == 1 ? Math.abs(f6 / f5) : Math.abs(f5 / f6);
                                            }
                                        } catch (NumberFormatException unused3) {
                                        }
                                    }
                                }
                                if (fAbs > 0.0f) {
                                    ii0Var6.W = fAbs;
                                    ii0Var6.X = i24;
                                }
                            }
                            float f7 = uh0Var.H;
                            float[] fArr = ii0Var6.k0;
                            fArr[0] = f7;
                            i34 = 1;
                            fArr[1] = uh0Var.I;
                            ii0Var6.i0 = uh0Var.J;
                            ii0Var6.j0 = uh0Var.K;
                            int i57 = uh0Var.Z;
                            if (i57 >= 0 && i57 <= 3) {
                                ii0Var6.q = i57;
                            }
                            int i58 = uh0Var.L;
                            int i59 = uh0Var.N;
                            int i60 = uh0Var.P;
                            float f8 = uh0Var.R;
                            ii0Var6.r = i58;
                            ii0Var6.u = i59;
                            if (i60 == Integer.MAX_VALUE) {
                                i60 = 0;
                            }
                            ii0Var6.v = i60;
                            ii0Var6.w = f8;
                            if (f8 > 0.0f && f8 < 1.0f && i58 == 0) {
                                ii0Var6.r = 2;
                            }
                            int i61 = uh0Var.M;
                            int i62 = uh0Var.O;
                            int i63 = uh0Var.Q;
                            float f9 = uh0Var.S;
                            ii0Var6.s = i61;
                            ii0Var6.x = i62;
                            if (i63 == Integer.MAX_VALUE) {
                                i63 = 0;
                            }
                            ii0Var6.y = i63;
                            ii0Var6.z = f9;
                            if (f9 <= 0.0f || f9 >= 1.0f || i61 != 0) {
                                i23 = 2;
                            } else {
                                i23 = 2;
                                ii0Var6.s = 2;
                            }
                        }
                    }
                    i44 = i3 + 1;
                    i41 = i23;
                    z = z2;
                }
            }
            if (z) {
                ji0Var.r0.Y(ji0Var);
            }
        }
        ji0Var.w0.getClass();
        constraintLayout.k(ji0Var, constraintLayout.c0, i, i2);
        int iQ = ji0Var.q();
        int iK = ji0Var.k();
        boolean z5 = ji0Var.E0;
        boolean z6 = ji0Var.F0;
        yc3 yc3Var = constraintLayout.i0;
        int i64 = yc3Var.d;
        int iResolveSizeAndState = View.resolveSizeAndState(iQ + yc3Var.c, i, 0);
        int iResolveSizeAndState2 = View.resolveSizeAndState(iK + i64, i2, 0) & 16777215;
        int iMin = Math.min(constraintLayout.W, iResolveSizeAndState & 16777215);
        int iMin2 = Math.min(constraintLayout.a0, iResolveSizeAndState2);
        if (z5) {
            iMin |= AccessibilityEventCompat.TYPE_ASSIST_READING_CONTEXT;
        }
        if (z6) {
            iMin2 |= AccessibilityEventCompat.TYPE_ASSIST_READING_CONTEXT;
        }
        constraintLayout.setMeasuredDimension(iMin, iMin2);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        super.onViewAdded(view);
        ii0 ii0VarH = h(view);
        if ((view instanceof Guideline) && !(ii0VarH instanceof fj1)) {
            uh0 uh0Var = (uh0) view.getLayoutParams();
            fj1 fj1Var = new fj1();
            uh0Var.p0 = fj1Var;
            uh0Var.d0 = true;
            fj1Var.S(uh0Var.V);
        }
        if (view instanceof sh0) {
            sh0 sh0Var = (sh0) view;
            sh0Var.i();
            ((uh0) view.getLayoutParams()).e0 = true;
            ArrayList arrayList = this.S;
            if (!arrayList.contains(sh0Var)) {
                arrayList.add(sh0Var);
            }
        }
        this.R.put(view.getId(), view);
        this.b0 = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.R.remove(view.getId());
        ii0 ii0VarH = h(view);
        this.T.q0.remove(ii0VarH);
        ii0VarH.C();
        this.S.remove(view);
        this.b0 = true;
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        this.b0 = true;
        super.requestLayout();
    }

    public void setConstraintSet(ei0 ei0Var) {
        this.d0 = ei0Var;
    }

    @Override // android.view.View
    public void setId(int i) {
        int id = getId();
        SparseArray sparseArray = this.R;
        sparseArray.remove(id);
        super.setId(i);
        sparseArray.put(getId(), this);
    }

    public void setMaxHeight(int i) {
        if (i == this.a0) {
            return;
        }
        this.a0 = i;
        requestLayout();
    }

    public void setMaxWidth(int i) {
        if (i == this.W) {
            return;
        }
        this.W = i;
        requestLayout();
    }

    public void setMinHeight(int i) {
        if (i == this.V) {
            return;
        }
        this.V = i;
        requestLayout();
    }

    public void setMinWidth(int i) {
        if (i == this.U) {
            return;
        }
        this.U = i;
        requestLayout();
    }

    public void setOnConstraintsChanged(mi0 mi0Var) {
        v06 v06Var = this.e0;
        if (v06Var != null) {
            v06Var.getClass();
        }
    }

    public void setOptimizationLevel(int i) {
        this.c0 = i;
        ji0 ji0Var = this.T;
        ji0Var.D0 = i;
        p32.q = ji0Var.W(512);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.R = new SparseArray();
        this.S = new ArrayList(4);
        this.T = new ji0();
        this.U = 0;
        this.V = 0;
        this.W = Integer.MAX_VALUE;
        this.a0 = Integer.MAX_VALUE;
        this.b0 = true;
        this.c0 = 257;
        this.d0 = null;
        this.e0 = null;
        this.f0 = -1;
        this.g0 = new HashMap();
        this.h0 = new SparseArray();
        this.i0 = new yc3(this, this);
        i(attributeSet, i);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        uh0 uh0Var = new uh0(layoutParams);
        uh0Var.a = -1;
        uh0Var.b = -1;
        uh0Var.c = -1.0f;
        uh0Var.d = true;
        uh0Var.e = -1;
        uh0Var.f = -1;
        uh0Var.g = -1;
        uh0Var.h = -1;
        uh0Var.i = -1;
        uh0Var.j = -1;
        uh0Var.k = -1;
        uh0Var.l = -1;
        uh0Var.m = -1;
        uh0Var.n = -1;
        uh0Var.o = -1;
        uh0Var.p = -1;
        uh0Var.q = 0;
        uh0Var.r = 0.0f;
        uh0Var.s = -1;
        uh0Var.t = -1;
        uh0Var.u = -1;
        uh0Var.v = -1;
        uh0Var.w = Integer.MIN_VALUE;
        uh0Var.x = Integer.MIN_VALUE;
        uh0Var.y = Integer.MIN_VALUE;
        uh0Var.z = Integer.MIN_VALUE;
        uh0Var.A = Integer.MIN_VALUE;
        uh0Var.B = Integer.MIN_VALUE;
        uh0Var.C = Integer.MIN_VALUE;
        uh0Var.D = 0;
        uh0Var.E = 0.5f;
        uh0Var.F = 0.5f;
        uh0Var.G = null;
        uh0Var.H = -1.0f;
        uh0Var.I = -1.0f;
        uh0Var.J = 0;
        uh0Var.K = 0;
        uh0Var.L = 0;
        uh0Var.M = 0;
        uh0Var.N = 0;
        uh0Var.O = 0;
        uh0Var.P = 0;
        uh0Var.Q = 0;
        uh0Var.R = 1.0f;
        uh0Var.S = 1.0f;
        uh0Var.T = -1;
        uh0Var.U = -1;
        uh0Var.V = -1;
        uh0Var.W = false;
        uh0Var.X = false;
        uh0Var.Y = null;
        uh0Var.Z = 0;
        uh0Var.a0 = true;
        uh0Var.b0 = true;
        uh0Var.c0 = false;
        uh0Var.d0 = false;
        uh0Var.e0 = false;
        uh0Var.f0 = -1;
        uh0Var.g0 = -1;
        uh0Var.h0 = -1;
        uh0Var.i0 = -1;
        uh0Var.j0 = Integer.MIN_VALUE;
        uh0Var.k0 = Integer.MIN_VALUE;
        uh0Var.l0 = 0.5f;
        uh0Var.p0 = new ii0();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            ((ViewGroup.MarginLayoutParams) uh0Var).leftMargin = marginLayoutParams.leftMargin;
            ((ViewGroup.MarginLayoutParams) uh0Var).rightMargin = marginLayoutParams.rightMargin;
            ((ViewGroup.MarginLayoutParams) uh0Var).topMargin = marginLayoutParams.topMargin;
            ((ViewGroup.MarginLayoutParams) uh0Var).bottomMargin = marginLayoutParams.bottomMargin;
            uh0Var.setMarginStart(marginLayoutParams.getMarginStart());
            uh0Var.setMarginEnd(marginLayoutParams.getMarginEnd());
        }
        if (!(layoutParams instanceof uh0)) {
            return uh0Var;
        }
        uh0 uh0Var2 = (uh0) layoutParams;
        uh0Var.a = uh0Var2.a;
        uh0Var.b = uh0Var2.b;
        uh0Var.c = uh0Var2.c;
        uh0Var.d = uh0Var2.d;
        uh0Var.e = uh0Var2.e;
        uh0Var.f = uh0Var2.f;
        uh0Var.g = uh0Var2.g;
        uh0Var.h = uh0Var2.h;
        uh0Var.i = uh0Var2.i;
        uh0Var.j = uh0Var2.j;
        uh0Var.k = uh0Var2.k;
        uh0Var.l = uh0Var2.l;
        uh0Var.m = uh0Var2.m;
        uh0Var.n = uh0Var2.n;
        uh0Var.o = uh0Var2.o;
        uh0Var.p = uh0Var2.p;
        uh0Var.q = uh0Var2.q;
        uh0Var.r = uh0Var2.r;
        uh0Var.s = uh0Var2.s;
        uh0Var.t = uh0Var2.t;
        uh0Var.u = uh0Var2.u;
        uh0Var.v = uh0Var2.v;
        uh0Var.w = uh0Var2.w;
        uh0Var.x = uh0Var2.x;
        uh0Var.y = uh0Var2.y;
        uh0Var.z = uh0Var2.z;
        uh0Var.A = uh0Var2.A;
        uh0Var.B = uh0Var2.B;
        uh0Var.C = uh0Var2.C;
        uh0Var.D = uh0Var2.D;
        uh0Var.E = uh0Var2.E;
        uh0Var.F = uh0Var2.F;
        uh0Var.G = uh0Var2.G;
        uh0Var.H = uh0Var2.H;
        uh0Var.I = uh0Var2.I;
        uh0Var.J = uh0Var2.J;
        uh0Var.K = uh0Var2.K;
        uh0Var.W = uh0Var2.W;
        uh0Var.X = uh0Var2.X;
        uh0Var.L = uh0Var2.L;
        uh0Var.M = uh0Var2.M;
        uh0Var.N = uh0Var2.N;
        uh0Var.P = uh0Var2.P;
        uh0Var.O = uh0Var2.O;
        uh0Var.Q = uh0Var2.Q;
        uh0Var.R = uh0Var2.R;
        uh0Var.S = uh0Var2.S;
        uh0Var.T = uh0Var2.T;
        uh0Var.U = uh0Var2.U;
        uh0Var.V = uh0Var2.V;
        uh0Var.a0 = uh0Var2.a0;
        uh0Var.b0 = uh0Var2.b0;
        uh0Var.c0 = uh0Var2.c0;
        uh0Var.d0 = uh0Var2.d0;
        uh0Var.f0 = uh0Var2.f0;
        uh0Var.g0 = uh0Var2.g0;
        uh0Var.h0 = uh0Var2.h0;
        uh0Var.i0 = uh0Var2.i0;
        uh0Var.j0 = uh0Var2.j0;
        uh0Var.k0 = uh0Var2.k0;
        uh0Var.l0 = uh0Var2.l0;
        uh0Var.Y = uh0Var2.Y;
        uh0Var.Z = uh0Var2.Z;
        uh0Var.p0 = uh0Var2.p0;
        return uh0Var;
    }
}
