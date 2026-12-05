package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fl0 {
    public static final String A;
    public static final String B;
    public static final String C;
    public static final String D;
    public static final String E;
    public static final String F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String r;
    public static final String s;
    public static final String t;
    public static final String u;
    public static final String v;
    public static final String w;
    public static final String x;
    public static final String y;
    public static final String z;
    public final CharSequence a;
    public final Layout.Alignment b;
    public final Layout.Alignment c;
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;

    static {
        new fl0("", null, null, null, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, -3.4028235E38f, false, -16777216, Integer.MIN_VALUE, 0.0f);
        int i = lw4.a;
        r = Integer.toString(0, 36);
        s = Integer.toString(17, 36);
        t = Integer.toString(1, 36);
        u = Integer.toString(2, 36);
        v = Integer.toString(3, 36);
        w = Integer.toString(18, 36);
        x = Integer.toString(4, 36);
        y = Integer.toString(5, 36);
        z = Integer.toString(6, 36);
        A = Integer.toString(7, 36);
        B = Integer.toString(8, 36);
        C = Integer.toString(9, 36);
        D = Integer.toString(10, 36);
        E = Integer.toString(11, 36);
        F = Integer.toString(12, 36);
        G = Integer.toString(13, 36);
        H = Integer.toString(14, 36);
        I = Integer.toString(15, 36);
        J = Integer.toString(16, 36);
    }

    public fl0(CharSequence charSequence, Layout.Alignment alignment, Layout.Alignment alignment2, Bitmap bitmap, float f, int i, int i2, float f2, int i3, int i4, float f3, float f4, float f5, boolean z2, int i5, int i6, float f6) {
        if (charSequence == null) {
            bitmap.getClass();
        } else {
            r26.c(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = alignment;
        this.c = alignment2;
        this.d = bitmap;
        this.e = f;
        this.f = i;
        this.g = i2;
        this.h = f2;
        this.i = i3;
        this.j = f4;
        this.k = f5;
        this.l = z2;
        this.m = i5;
        this.n = i4;
        this.o = f3;
        this.p = i6;
        this.q = f6;
    }

    public final el0 a() {
        el0 el0Var = new el0();
        el0Var.a = this.a;
        el0Var.b = this.d;
        el0Var.c = this.b;
        el0Var.d = this.c;
        el0Var.e = this.e;
        el0Var.f = this.f;
        el0Var.g = this.g;
        el0Var.h = this.h;
        el0Var.i = this.i;
        el0Var.j = this.n;
        el0Var.k = this.o;
        el0Var.l = this.j;
        el0Var.m = this.k;
        el0Var.n = this.l;
        el0Var.o = this.m;
        el0Var.p = this.p;
        el0Var.q = this.q;
        return el0Var;
    }

    public final Bundle b() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(r, charSequence);
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                String str = nl0.a;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                for (vn3 vn3Var : (vn3[]) spanned.getSpans(0, spanned.length(), vn3.class)) {
                    vn3Var.getClass();
                    Bundle bundle2 = new Bundle();
                    bundle2.putString(vn3.c, vn3Var.a);
                    bundle2.putInt(vn3.d, vn3Var.b);
                    arrayList.add(nl0.a(spanned, vn3Var, 1, bundle2));
                }
                for (aa4 aa4Var : (aa4[]) spanned.getSpans(0, spanned.length(), aa4.class)) {
                    aa4Var.getClass();
                    Bundle bundle3 = new Bundle();
                    bundle3.putInt(aa4.d, aa4Var.a);
                    bundle3.putInt(aa4.e, aa4Var.b);
                    bundle3.putInt(aa4.f, aa4Var.c);
                    arrayList.add(nl0.a(spanned, aa4Var, 2, bundle3));
                }
                for (gn1 gn1Var : (gn1[]) spanned.getSpans(0, spanned.length(), gn1.class)) {
                    arrayList.add(nl0.a(spanned, gn1Var, 3, null));
                }
                if (!arrayList.isEmpty()) {
                    bundle.putParcelableArrayList(s, arrayList);
                }
            }
        }
        bundle.putSerializable(t, this.b);
        bundle.putSerializable(u, this.c);
        bundle.putFloat(x, this.e);
        bundle.putInt(y, this.f);
        bundle.putInt(z, this.g);
        bundle.putFloat(A, this.h);
        bundle.putInt(B, this.i);
        bundle.putInt(C, this.n);
        bundle.putFloat(D, this.o);
        bundle.putFloat(E, this.j);
        bundle.putFloat(F, this.k);
        bundle.putBoolean(H, this.l);
        bundle.putInt(G, this.m);
        bundle.putInt(I, this.p);
        bundle.putFloat(J, this.q);
        return bundle;
    }

    public final boolean equals(Object obj) {
        Bitmap bitmap;
        if (this == obj) {
            return true;
        }
        if (obj != null && fl0.class == obj.getClass()) {
            fl0 fl0Var = (fl0) obj;
            Bitmap bitmap2 = fl0Var.d;
            if (TextUtils.equals(this.a, fl0Var.a) && this.b == fl0Var.b && this.c == fl0Var.c && ((bitmap = this.d) != null ? !(bitmap2 == null || !bitmap.sameAs(bitmap2)) : bitmap2 == null) && this.e == fl0Var.e && this.f == fl0Var.f && this.g == fl0Var.g && this.h == fl0Var.h && this.i == fl0Var.i && this.j == fl0Var.j && this.k == fl0Var.k && this.l == fl0Var.l && this.m == fl0Var.m && this.n == fl0Var.n && this.o == fl0Var.o && this.p == fl0Var.p && this.q == fl0Var.q) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, this.c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.h), Integer.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q)});
    }
}
