package defpackage;

import android.content.res.ColorStateList;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ca2 extends Drawable.ConstantState {
    public uu3 a;
    public g11 b;
    public ColorStateList c;
    public ColorStateList d;
    public ColorStateList e;
    public PorterDuff.Mode f;
    public Rect g;
    public final float h;
    public float i;
    public float j;
    public int k;
    public float l;
    public float m;
    public int n;
    public int o;
    public int p;
    public final Paint.Style q;

    public ca2(uu3 uu3Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = Paint.Style.FILL_AND_STROKE;
        this.a = uu3Var;
        this.b = null;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final int getChangingConfigurations() {
        return 0;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public Drawable newDrawable() {
        da2 da2Var = new da2(this);
        da2Var.V = true;
        return da2Var;
    }

    public ca2(ca2 ca2Var) {
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = PorterDuff.Mode.SRC_IN;
        this.g = null;
        this.h = 1.0f;
        this.i = 1.0f;
        this.k = 255;
        this.l = 0.0f;
        this.m = 0.0f;
        this.n = 0;
        this.o = 0;
        this.p = 0;
        this.q = Paint.Style.FILL_AND_STROKE;
        this.a = ca2Var.a;
        this.b = ca2Var.b;
        this.j = ca2Var.j;
        this.c = ca2Var.c;
        this.d = ca2Var.d;
        this.f = ca2Var.f;
        this.e = ca2Var.e;
        this.k = ca2Var.k;
        this.h = ca2Var.h;
        this.p = ca2Var.p;
        this.n = ca2Var.n;
        this.i = ca2Var.i;
        this.l = ca2Var.l;
        this.m = ca2Var.m;
        this.o = ca2Var.o;
        this.q = ca2Var.q;
        if (ca2Var.g != null) {
            this.g = new Rect(ca2Var.g);
        }
    }
}
