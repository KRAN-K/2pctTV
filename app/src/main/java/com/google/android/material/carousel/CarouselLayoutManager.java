package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.f;
import defpackage.a50;
import defpackage.af3;
import defpackage.b50;
import defpackage.cd2;
import defpackage.d01;
import defpackage.dh3;
import defpackage.lh3;
import defpackage.mh3;
import defpackage.wv;
import defpackage.z40;
import defpackage.zh;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CarouselLayoutManager extends e implements lh3 {
    public final d01 p;
    public zh q;
    public final View.OnLayoutChangeListener r;

    public CarouselLayoutManager() {
        d01 d01Var = new d01();
        new a50();
        this.r = new wv(this, 2);
        this.p = d01Var;
        C0();
        U0(0);
    }

    @Override // androidx.recyclerview.widget.e
    public final void B(View view, Rect rect) {
        super.B(view, rect);
        rect.centerY();
        if (S0()) {
            rect.centerX();
        }
        throw null;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean B0(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        return false;
    }

    @Override // androidx.recyclerview.widget.e
    public final int E0(int i, mh3 mh3Var, f fVar) {
        if (!S0() || x() == 0 || i == 0) {
            return 0;
        }
        fVar.d(0);
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.e
    public final int G0(int i, mh3 mh3Var, f fVar) {
        if (!f() || x() == 0 || i == 0) {
            return 0;
        }
        fVar.d(0);
        throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
    }

    @Override // androidx.recyclerview.widget.e
    public final void P0(RecyclerView recyclerView, int i) {
        z40 z40Var = new z40(this, recyclerView.getContext());
        z40Var.a = i;
        Q0(z40Var);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean S() {
        return true;
    }

    public final boolean S0() {
        return this.q.S == 0;
    }

    public final boolean T0() {
        return S0() && I() == 1;
    }

    public final void U0(int i) {
        b50 b50Var;
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException(cd2.l(i, "invalid orientation:"));
        }
        c(null);
        zh zhVar = this.q;
        if (zhVar == null || i != zhVar.S) {
            if (i == 0) {
                b50Var = new b50(this, 1);
            } else {
                if (i != 1) {
                    throw new IllegalArgumentException("invalid orientation");
                }
                b50Var = new b50(this, 0);
            }
            this.q = b50Var;
            C0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void Z(RecyclerView recyclerView) {
        Context context = recyclerView.getContext();
        d01 d01Var = this.p;
        float dimension = d01Var.a;
        if (dimension <= 0.0f) {
            dimension = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_min);
        }
        d01Var.a = dimension;
        float dimension2 = d01Var.b;
        if (dimension2 <= 0.0f) {
            dimension2 = context.getResources().getDimension(R.dimen.m3_carousel_small_item_size_max);
        }
        d01Var.b = dimension2;
        C0();
        recyclerView.addOnLayoutChangeListener(this.r);
    }

    @Override // defpackage.lh3
    public final PointF a(int i) {
        return null;
    }

    @Override // androidx.recyclerview.widget.e
    public final void a0(RecyclerView recyclerView) {
        recyclerView.removeOnLayoutChangeListener(this.r);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0025  */
    /* JADX WARN: Code duplicated, block: B:19:0x0029  */
    /* JADX WARN: Code duplicated, block: B:23:0x0033  */
    @Override // androidx.recyclerview.widget.e
    public final View b0(View view, int i, f fVar, mh3 mh3Var) {
        byte b;
        if (x() == 0) {
            return null;
        }
        int i2 = this.q.S;
        if (i == 1) {
            b = -1;
        } else if (i == 2) {
            b = 1;
        } else if (i != 17) {
            if (i != 33) {
                if (i != 66) {
                    if (i == 130 && i2 == 1) {
                        b = 1;
                    } else {
                        b = -2147483648;
                    }
                } else if (i2 != 0) {
                    b = -2147483648;
                } else if (T0()) {
                    b = -1;
                } else {
                    b = 1;
                }
            } else if (i2 == 1) {
                b = -1;
            } else {
                b = -2147483648;
            }
        } else if (i2 != 0) {
            b = -2147483648;
        } else if (T0()) {
            b = 1;
        } else {
            b = -1;
        }
        if (b == -2147483648) {
            return null;
        }
        if (b == -1) {
            if (e.N(view) == 0) {
                return null;
            }
            int iN = e.N(w(0)) - 1;
            if (iN < 0 || iN >= H()) {
                return w(T0() ? x() - 1 : 0);
            }
            this.q.i();
            throw null;
        }
        if (e.N(view) == H() - 1) {
            return null;
        }
        int iN2 = e.N(w(x() - 1)) + 1;
        if (iN2 < 0 || iN2 >= H()) {
            return w(T0() ? 0 : x() - 1);
        }
        this.q.i();
        throw null;
    }

    @Override // androidx.recyclerview.widget.e
    public final void c0(AccessibilityEvent accessibilityEvent) {
        super.c0(accessibilityEvent);
        if (x() > 0) {
            accessibilityEvent.setFromIndex(e.N(w(0)));
            accessibilityEvent.setToIndex(e.N(w(x() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean e() {
        return S0();
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean f() {
        return !S0();
    }

    @Override // androidx.recyclerview.widget.e
    public final void h0(int i, int i2) {
        H();
    }

    @Override // androidx.recyclerview.widget.e
    public final int k(mh3 mh3Var) {
        x();
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final void k0(int i, int i2) {
        H();
    }

    @Override // androidx.recyclerview.widget.e
    public final int l(mh3 mh3Var) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final int m(mh3 mh3Var) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final int n(mh3 mh3Var) {
        x();
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final void n0(f fVar, mh3 mh3Var) {
        if (mh3Var.b() > 0) {
            if ((S0() ? this.n : this.o) > 0.0f) {
                T0();
                fVar.d(0);
                throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
            }
        }
        v0(fVar);
    }

    @Override // androidx.recyclerview.widget.e
    public final int o(mh3 mh3Var) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final void o0(mh3 mh3Var) {
        if (x() == 0) {
            return;
        }
        e.N(w(0));
    }

    @Override // androidx.recyclerview.widget.e
    public final int p(mh3 mh3Var) {
        return 0;
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 t() {
        return new dh3(-2, -2);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        new a50();
        this.r = new wv(this, 2);
        this.p = new d01();
        C0();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, af3.f);
            typedArrayObtainStyledAttributes.getInt(0, 0);
            C0();
            U0(typedArrayObtainStyledAttributes.getInt(0, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void F0(int i) {
    }
}
