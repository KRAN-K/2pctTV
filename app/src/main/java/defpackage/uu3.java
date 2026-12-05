package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class uu3 {
    public w76 a = new mn3();
    public w76 b = new mn3();
    public w76 c = new mn3();
    public w76 d = new mn3();
    public hk0 e = new x(0.0f);
    public hk0 f = new x(0.0f);
    public hk0 g = new x(0.0f);
    public hk0 h = new x(0.0f);
    public v01 i;
    public v01 j;
    public v01 k;
    public v01 l;

    public uu3() {
        int i = 0;
        this.i = new v01(i);
        this.j = new v01(i);
        this.k = new v01(i);
        this.l = new v01(i);
    }

    public static tu3 a(Context context, int i, int i2, x xVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i);
        if (i2 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i2);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(af3.F);
        try {
            int i3 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i4 = typedArrayObtainStyledAttributes.getInt(3, i3);
            int i5 = typedArrayObtainStyledAttributes.getInt(4, i3);
            int i6 = typedArrayObtainStyledAttributes.getInt(2, i3);
            int i7 = typedArrayObtainStyledAttributes.getInt(1, i3);
            hk0 hk0VarC = c(typedArrayObtainStyledAttributes, 5, xVar);
            hk0 hk0VarC2 = c(typedArrayObtainStyledAttributes, 8, hk0VarC);
            hk0 hk0VarC3 = c(typedArrayObtainStyledAttributes, 9, hk0VarC);
            hk0 hk0VarC4 = c(typedArrayObtainStyledAttributes, 7, hk0VarC);
            hk0 hk0VarC5 = c(typedArrayObtainStyledAttributes, 6, hk0VarC);
            tu3 tu3Var = new tu3();
            tu3Var.a = uj5.a(i4);
            tu3Var.e = hk0VarC2;
            tu3Var.b = uj5.a(i5);
            tu3Var.f = hk0VarC3;
            tu3Var.c = uj5.a(i6);
            tu3Var.g = hk0VarC4;
            tu3Var.d = uj5.a(i7);
            tu3Var.h = hk0VarC5;
            return tu3Var;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static tu3 b(Context context, AttributeSet attributeSet, int i, int i2) {
        x xVar = new x(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.x, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, xVar);
    }

    public static hk0 c(TypedArray typedArray, int i, hk0 hk0Var) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i);
        if (typedValuePeekValue != null) {
            int i2 = typedValuePeekValue.type;
            if (i2 == 5) {
                return new x(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i2 == 6) {
                return new kj3(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return hk0Var;
    }

    public final boolean d(RectF rectF) {
        boolean z = this.l.getClass().equals(v01.class) && this.j.getClass().equals(v01.class) && this.i.getClass().equals(v01.class) && this.k.getClass().equals(v01.class);
        float fA = this.e.a(rectF);
        return z && ((this.f.a(rectF) > fA ? 1 : (this.f.a(rectF) == fA ? 0 : -1)) == 0 && (this.h.a(rectF) > fA ? 1 : (this.h.a(rectF) == fA ? 0 : -1)) == 0 && (this.g.a(rectF) > fA ? 1 : (this.g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.b instanceof mn3) && (this.a instanceof mn3) && (this.c instanceof mn3) && (this.d instanceof mn3));
    }

    public final tu3 e() {
        tu3 tu3Var = new tu3();
        tu3Var.a = this.a;
        tu3Var.b = this.b;
        tu3Var.c = this.c;
        tu3Var.d = this.d;
        tu3Var.e = this.e;
        tu3Var.f = this.f;
        tu3Var.g = this.g;
        tu3Var.h = this.h;
        tu3Var.i = this.i;
        tu3Var.j = this.j;
        tu3Var.k = this.k;
        tu3Var.l = this.l;
        return tu3Var;
    }
}
