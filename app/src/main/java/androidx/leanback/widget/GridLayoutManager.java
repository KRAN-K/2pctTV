package androidx.leanback.widget;

import android.content.Context;
import android.graphics.Rect;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.FocusFinder;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.GridView;
import android.widget.LinearLayout;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import androidx.recyclerview.widget.f;
import androidx.recyclerview.widget.g;
import defpackage.as;
import defpackage.bw3;
import defpackage.cd2;
import defpackage.dh3;
import defpackage.ei;
import defpackage.j11;
import defpackage.ka0;
import defpackage.kw1;
import defpackage.l65;
import defpackage.lt2;
import defpackage.lu2;
import defpackage.lw1;
import defpackage.mh3;
import defpackage.ml4;
import defpackage.mz3;
import defpackage.o32;
import defpackage.oa0;
import defpackage.pv2;
import defpackage.q45;
import defpackage.qd1;
import defpackage.ql4;
import defpackage.r74;
import defpackage.ri1;
import defpackage.s4;
import defpackage.si1;
import defpackage.ti1;
import defpackage.vi1;
import defpackage.wi1;
import defpackage.xi1;
import defpackage.xv1;
import defpackage.z62;
import defpackage.zz4;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class GridLayoutManager extends e {
    public static final Rect f0 = new Rect();
    public static final int[] g0 = new int[2];
    public AudioManager A;
    public f B;
    public int C;
    public ArrayList D;
    public int E;
    public ti1 F;
    public wi1 G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int[] M;
    public int N;
    public int O;
    public int P;
    public int Q;
    public int R;
    public int S;
    public int T;
    public int U;
    public ri1 V;
    public int W;
    public final r74 X;
    public final l65 Y;
    public int Z;
    public int a0;
    public final int[] b0;
    public final lt2 c0;
    public final s4 d0;
    public final qd1 e0;
    public float p;
    public int q;
    public as r;
    public int s;
    public j11 t;
    public int u;
    public mh3 v;
    public int w;
    public int x;
    public final SparseIntArray y;
    public int[] z;

    public GridLayoutManager() {
        this(null);
    }

    public static int W0(View view) {
        vi1 vi1Var;
        if (view == null || (vi1Var = (vi1) view.getLayoutParams()) == null || vi1Var.a.isRemoved()) {
            return -1;
        }
        return vi1Var.a.getAbsoluteAdapterPosition();
    }

    public static int X0(View view) {
        vi1 vi1Var = (vi1) view.getLayoutParams();
        return e.D(view) + ((ViewGroup.MarginLayoutParams) vi1Var).topMargin + ((ViewGroup.MarginLayoutParams) vi1Var).bottomMargin;
    }

    public static int Y0(View view) {
        vi1 vi1Var = (vi1) view.getLayoutParams();
        return e.E(view) + ((ViewGroup.MarginLayoutParams) vi1Var).leftMargin + ((ViewGroup.MarginLayoutParams) vi1Var).rightMargin;
    }

    @Override // androidx.recyclerview.widget.e
    public final int A(View view) {
        return super.A(view) - ((vi1) view.getLayoutParams()).h;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean A0(RecyclerView recyclerView, View view, Rect rect, boolean z) {
        return false;
    }

    public final void A1() {
        if (x() <= 0) {
            this.w = 0;
        } else {
            this.w = this.V.f - ((vi1) w(0).getLayoutParams()).a.getLayoutPosition();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void B(View view, Rect rect) {
        super.B(view, rect);
        vi1 vi1Var = (vi1) view.getLayoutParams();
        rect.left += vi1Var.e;
        rect.top += vi1Var.f;
        rect.right -= vi1Var.g;
        rect.bottom -= vi1Var.h;
    }

    public final void B1() {
        int i = (this.C & (-1025)) | (l1(false) ? 1024 : 0);
        this.C = i;
        if ((i & 1024) != 0) {
            as asVar = this.r;
            WeakHashMap weakHashMap = zz4.a;
            asVar.postOnAnimation(this.d0);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int C(View view) {
        return super.C(view) + ((vi1) view.getLayoutParams()).e;
    }

    public final void C1() {
        int iB;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int top;
        int i6;
        int top2;
        int i7;
        if (this.v.b() == 0) {
            return;
        }
        if ((this.C & 262144) == 0) {
            i = this.V.g;
            int iB2 = this.v.b() - 1;
            i2 = this.V.f;
            i3 = iB2;
            iB = 0;
        } else {
            ri1 ri1Var = this.V;
            int i8 = ri1Var.f;
            int i9 = ri1Var.g;
            iB = this.v.b() - 1;
            i = i8;
            i2 = i9;
            i3 = 0;
        }
        if (i < 0 || i2 < 0) {
            return;
        }
        boolean z = i == i3;
        boolean z2 = i2 == iB;
        int iH = Integer.MIN_VALUE;
        int iF = Integer.MAX_VALUE;
        r74 r74Var = this.X;
        if (!z) {
            q45 q45Var = (q45) r74Var.U;
            if (q45Var.a == Integer.MAX_VALUE && !z2 && q45Var.b == Integer.MIN_VALUE) {
                return;
            }
        }
        int[] iArr = g0;
        if (z) {
            iF = this.V.f(true, iArr);
            View viewS = s(iArr[1]);
            if (this.s == 0) {
                vi1 vi1Var = (vi1) viewS.getLayoutParams();
                vi1Var.getClass();
                top2 = viewS.getLeft() + vi1Var.e;
                i7 = vi1Var.i;
            } else {
                vi1 vi1Var2 = (vi1) viewS.getLayoutParams();
                vi1Var2.getClass();
                top2 = viewS.getTop() + vi1Var2.f;
                i7 = vi1Var2.j;
            }
            i4 = top2 + i7;
            ((vi1) viewS.getLayoutParams()).getClass();
        } else {
            i4 = Integer.MAX_VALUE;
        }
        if (z2) {
            iH = this.V.h(false, iArr);
            View viewS2 = s(iArr[1]);
            if (this.s == 0) {
                vi1 vi1Var3 = (vi1) viewS2.getLayoutParams();
                vi1Var3.getClass();
                top = viewS2.getLeft() + vi1Var3.e;
                i6 = vi1Var3.i;
            } else {
                vi1 vi1Var4 = (vi1) viewS2.getLayoutParams();
                vi1Var4.getClass();
                top = viewS2.getTop() + vi1Var4.f;
                i6 = vi1Var4.j;
            }
            i5 = top + i6;
        } else {
            i5 = Integer.MIN_VALUE;
        }
        ((q45) r74Var.U).c(iH, iF, i5, i4);
    }

    public final void D1() {
        q45 q45Var = (q45) this.X.V;
        int i = q45Var.j - this.J;
        int iD1 = d1() + i;
        q45Var.c(i, iD1, i, iD1);
    }

    @Override // androidx.recyclerview.widget.e
    public final int E0(int i, mh3 mh3Var, f fVar) {
        if ((this.C & 512) == 0 || this.V == null) {
            return 0;
        }
        p1(fVar, mh3Var);
        this.C = (this.C & (-4)) | 2;
        int iQ1 = this.s == 0 ? q1(i) : r1(i);
        h1();
        this.C &= -4;
        return iQ1;
    }

    @Override // androidx.recyclerview.widget.e
    public final int F(View view) {
        return super.F(view) - ((vi1) view.getLayoutParams()).g;
    }

    @Override // androidx.recyclerview.widget.e
    public final void F0(int i) {
        x1(i, false);
    }

    @Override // androidx.recyclerview.widget.e
    public final int G(View view) {
        return super.G(view) + ((vi1) view.getLayoutParams()).f;
    }

    @Override // androidx.recyclerview.widget.e
    public final int G0(int i, mh3 mh3Var, f fVar) {
        int i2 = this.C;
        if ((i2 & 512) == 0 || this.V == null) {
            return 0;
        }
        this.C = (i2 & (-4)) | 2;
        p1(fVar, mh3Var);
        int iQ1 = this.s == 1 ? q1(i) : r1(i);
        h1();
        this.C &= -4;
        return iQ1;
    }

    @Override // androidx.recyclerview.widget.e
    public final int P(f fVar, mh3 mh3Var) {
        ri1 ri1Var;
        if (this.s != 0 || (ri1Var = this.V) == null) {
            return -1;
        }
        return ri1Var.e;
    }

    @Override // androidx.recyclerview.widget.e
    public final void P0(RecyclerView recyclerView, int i) {
        x1(i, true);
    }

    @Override // androidx.recyclerview.widget.e
    public final void Q0(o32 o32Var) {
        ti1 ti1Var = this.F;
        if (ti1Var != null) {
            ti1Var.p = true;
        }
        super.Q0(o32Var);
        if (!o32Var.e || !(o32Var instanceof ti1)) {
            this.F = null;
            this.G = null;
            return;
        }
        ti1 ti1Var2 = (ti1) o32Var;
        this.F = ti1Var2;
        if (ti1Var2 instanceof wi1) {
            this.G = (wi1) ti1Var2;
        } else {
            this.G = null;
        }
    }

    public final void S0() {
        this.V.b((this.C & 262144) != 0 ? (-this.a0) - this.x : this.Z + this.a0 + this.x, false);
    }

    public final void T0() {
        ArrayList arrayList = this.D;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int i = this.E;
        View viewS = i == -1 ? null : s(i);
        if (viewS != null) {
            V0(this.r, this.r.M(viewS));
        } else {
            V0(this.r, null);
        }
        if ((this.C & 3) == 1 || this.r.isLayoutRequested()) {
            return;
        }
        int iX = x();
        for (int i2 = 0; i2 < iX; i2++) {
            if (w(i2).isLayoutRequested()) {
                as asVar = this.r;
                WeakHashMap weakHashMap = zz4.a;
                asVar.postOnAnimation(this.d0);
                return;
            }
        }
    }

    public final void U0() {
        ArrayList arrayList = this.D;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        int i = this.E;
        View viewS = i == -1 ? null : s(i);
        if (viewS == null) {
            ArrayList arrayList2 = this.D;
            if (arrayList2 == null) {
                return;
            }
            for (int size = arrayList2.size() - 1; size >= 0; size--) {
                ((lu2) this.D.get(size)).getClass();
            }
            return;
        }
        this.r.M(viewS);
        ArrayList arrayList3 = this.D;
        if (arrayList3 == null) {
            return;
        }
        for (int size2 = arrayList3.size() - 1; size2 >= 0; size2--) {
            ((lu2) this.D.get(size2)).getClass();
        }
    }

    public final void V0(RecyclerView recyclerView, g gVar) {
        LinearLayout linearLayout;
        View childAt;
        ArrayList arrayList = this.D;
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((ql4) ((lu2) this.D.get(size))).getClass();
            xv1.f(recyclerView, "parent");
            ml4 ml4Var = gVar instanceof ml4 ? (ml4) gVar : null;
            if (ml4Var != null && (linearLayout = ml4Var.a) != null && (childAt = linearLayout.getChildAt(0)) != null && linearLayout.hasFocus() && !childAt.isFocused()) {
                childAt.requestFocus();
            }
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void X(c cVar) {
        if (cVar != null) {
            this.V = null;
            this.M = null;
            this.C &= -1025;
            this.E = -1;
            this.H = 0;
            ei eiVar = (ei) this.c0.U;
            if (eiVar != null) {
                eiVar.g(-1);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c6  */
    @Override // androidx.recyclerview.widget.e
    public final boolean Y(RecyclerView recyclerView, ArrayList arrayList, int i, int i2) {
        int i3;
        View viewW;
        boolean z;
        char c;
        char c2;
        as asVar;
        View viewR;
        boolean z2 = true;
        if ((this.C & 32768) == 0) {
            if (!recyclerView.hasFocus()) {
                int size = arrayList.size();
                if (this.W != 0) {
                    q45 q45Var = (q45) this.X.U;
                    int i4 = q45Var.j;
                    int i5 = ((q45Var.i - i4) - q45Var.k) + i4;
                    int iX = x();
                    for (int i6 = 0; i6 < iX; i6++) {
                        View viewW2 = w(i6);
                        if (viewW2.getVisibility() == 0 && this.t.e(viewW2) >= i4 && this.t.b(viewW2) <= i5) {
                            viewW2.addFocusables(arrayList, i, i2);
                        }
                    }
                    if (arrayList.size() == size) {
                        int iX2 = x();
                        for (int i7 = 0; i7 < iX2; i7++) {
                            View viewW3 = w(i7);
                            if (viewW3.getVisibility() == 0) {
                                viewW3.addFocusables(arrayList, i, i2);
                            }
                        }
                    }
                } else {
                    View viewS = s(this.E);
                    if (viewS != null) {
                        viewS.addFocusables(arrayList, i, i2);
                    }
                }
                if (arrayList.size() != size || !recyclerView.isFocusable()) {
                    return true;
                }
                arrayList.add(recyclerView);
                return true;
            }
            if (this.G == null) {
                int iZ0 = Z0(i);
                View viewFindFocus = recyclerView.findFocus();
                if (viewFindFocus == null || (asVar = this.r) == null || viewFindFocus == asVar || (viewR = r(viewFindFocus)) == null) {
                    i3 = -1;
                    break;
                }
                int iX3 = x();
                i3 = 0;
                while (true) {
                    if (i3 >= iX3) {
                        i3 = -1;
                        break;
                    }
                    if (w(i3) == viewR) {
                        break;
                    }
                    i3++;
                }
                int iW0 = W0(w(i3));
                View viewS2 = iW0 == -1 ? null : s(iW0);
                if (viewS2 != null) {
                    viewS2.addFocusables(arrayList, i, i2);
                }
                if (this.V != null && x() != 0) {
                    char c3 = 2;
                    char c4 = 3;
                    if ((iZ0 != 3 && iZ0 != 2) || this.V.e > 1) {
                        ri1 ri1Var = this.V;
                        int i8 = (ri1Var == null || viewS2 == null) ? -1 : ri1Var.k(iW0).R;
                        int size2 = arrayList.size();
                        int i9 = (iZ0 == 1 || iZ0 == 3) ? 1 : -1;
                        int iX4 = i9 > 0 ? x() - 1 : 0;
                        int iX5 = i3 == -1 ? i9 > 0 ? 0 : x() - 1 : i3 + i9;
                        while (true) {
                            if (i9 <= 0) {
                                if (iX5 < iX4) {
                                    break;
                                }
                                viewW = w(iX5);
                                if (viewW.getVisibility() == 0) {
                                    z = z2;
                                    c = c3;
                                    c2 = c4;
                                } else {
                                    z = z2;
                                    c = c3;
                                    c2 = c4;
                                }
                                iX5 += i9;
                                c4 = c2;
                                c3 = c;
                                z2 = z;
                            } else {
                                if (iX5 > iX4) {
                                    break;
                                }
                                viewW = w(iX5);
                                if (viewW.getVisibility() == 0 || !viewW.hasFocusable()) {
                                    z = z2;
                                    c = c3;
                                    c2 = c4;
                                } else if (viewS2 == null) {
                                    viewW.addFocusables(arrayList, i, i2);
                                    if (arrayList.size() > size2) {
                                        break;
                                    }
                                    z = z2;
                                    c = c3;
                                    c2 = c4;
                                } else {
                                    int iW1 = W0(w(iX5));
                                    z62 z62VarK = this.V.k(iW1);
                                    if (z62VarK == null) {
                                        z = z2;
                                        c = 2;
                                        c2 = 3;
                                    } else {
                                        int i10 = z62VarK.R;
                                        if (iZ0 == z2) {
                                            if (i10 == i8 && iW1 > iW0) {
                                                viewW.addFocusables(arrayList, i, i2);
                                                if (arrayList.size() > size2) {
                                                    break;
                                                }
                                            }
                                            z = z2;
                                            c = 2;
                                            c2 = 3;
                                        } else if (iZ0 == 0) {
                                            if (i10 == i8 && iW1 < iW0) {
                                                viewW.addFocusables(arrayList, i, i2);
                                                if (arrayList.size() > size2) {
                                                    break;
                                                }
                                            }
                                            z = z2;
                                            c = 2;
                                            c2 = 3;
                                        } else {
                                            c2 = 3;
                                            if (iZ0 == 3) {
                                                if (i10 != i8) {
                                                    if (i10 < i8) {
                                                        break;
                                                    }
                                                    viewW.addFocusables(arrayList, i, i2);
                                                }
                                                z = z2;
                                                c = 2;
                                            } else {
                                                z = z2;
                                                c = 2;
                                                if (iZ0 == 2 && i10 != i8) {
                                                    if (i10 > i8) {
                                                        return z;
                                                    }
                                                    viewW.addFocusables(arrayList, i, i2);
                                                }
                                            }
                                        }
                                    }
                                }
                                iX5 += i9;
                                c4 = c2;
                                c3 = c;
                                z2 = z;
                            }
                        }
                    }
                }
            }
        }
        return z2;
    }

    public final int Z0(int i) {
        int i2 = this.s;
        if (i2 != 0) {
            if (i2 == 1) {
                if (i == 17) {
                    return (this.C & 524288) == 0 ? 2 : 3;
                }
                if (i == 33) {
                    return 0;
                }
                if (i == 66) {
                    return (this.C & 524288) == 0 ? 3 : 2;
                }
                if (i == 130) {
                    return 1;
                }
            }
        }
        if (i != 17) {
            if (i == 33) {
                return 2;
            }
            if (i != 66) {
                return i != 130 ? 17 : 3;
            }
            if ((this.C & 262144) != 0) {
                return 0;
            }
        } else if ((this.C & 262144) == 0) {
            return 0;
        }
        return 1;
    }

    public final int a1(int i) {
        int i2 = this.L;
        if (i2 != 0) {
            return i2;
        }
        int[] iArr = this.M;
        if (iArr == null) {
            return 0;
        }
        return iArr[i];
    }

    public final int b1(int i) {
        int iA1 = 0;
        if ((this.C & 524288) != 0) {
            for (int i2 = this.T - 1; i2 > i; i2--) {
                iA1 += a1(i2) + this.R;
            }
            return iA1;
        }
        int iA2 = 0;
        while (iA1 < i) {
            iA2 += a1(iA1) + this.R;
            iA1++;
        }
        return iA2;
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0154  */
    /* JADX WARN: Code duplicated, block: B:72:0x0156 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:73:0x0158  */
    /* JADX WARN: Code duplicated, block: B:76:0x015d  */
    /* JADX WARN: Code duplicated, block: B:78:0x0171  */
    public final boolean c1(View view, View view2, int[] iArr) {
        View viewS;
        int i;
        int iB;
        int left;
        int i2;
        int iB2;
        int top;
        int i3;
        int left2;
        int i4;
        int i5 = this.W;
        r74 r74Var = this.X;
        if (i5 != 1 && i5 != 2) {
            q45 q45Var = (q45) r74Var.U;
            if (this.s == 0) {
                vi1 vi1Var = (vi1) view.getLayoutParams();
                vi1Var.getClass();
                top = view.getLeft() + vi1Var.e;
                i3 = vi1Var.i;
            } else {
                vi1 vi1Var2 = (vi1) view.getLayoutParams();
                vi1Var2.getClass();
                top = view.getTop() + vi1Var2.f;
                i3 = vi1Var2.j;
            }
            int iB3 = q45Var.b(top + i3);
            if (view2 != null) {
                ((vi1) view.getLayoutParams()).getClass();
            }
            if (this.s == 0) {
                vi1 vi1Var3 = (vi1) view.getLayoutParams();
                vi1Var3.getClass();
                left2 = view.getTop() + vi1Var3.f;
                i4 = vi1Var3.j;
            } else {
                vi1 vi1Var4 = (vi1) view.getLayoutParams();
                vi1Var4.getClass();
                left2 = view.getLeft() + vi1Var4.e;
                i4 = vi1Var4.i;
            }
            int iB4 = ((q45) r74Var.V).b(left2 + i4);
            if (iB3 == 0 && iB4 == 0) {
                iArr[0] = 0;
                iArr[1] = 0;
                return false;
            }
            iArr[0] = iB3;
            iArr[1] = iB4;
            return true;
        }
        int iW0 = W0(view);
        int iE = this.t.e(view);
        int iB5 = this.t.b(view);
        q45 q45Var2 = (q45) r74Var.U;
        int i6 = q45Var2.j;
        int i7 = (q45Var2.i - i6) - q45Var2.k;
        z62 z62VarK = this.V.k(iW0);
        int i8 = z62VarK == null ? -1 : z62VarK.R;
        View viewS2 = null;
        if (iE < i6) {
            if (this.W == 2) {
                View view3 = view;
                while (true) {
                    ri1 ri1Var = this.V;
                    if (!ri1Var.m(ri1Var.c ? Integer.MIN_VALUE : Integer.MAX_VALUE, true)) {
                        viewS = null;
                        viewS2 = view3;
                        break;
                    }
                    ri1 ri1Var2 = this.V;
                    oa0 oa0Var = ri1Var2.j(ri1Var2.f, iW0)[i8];
                    View viewS3 = s(oa0Var.d(0));
                    if (iB5 - this.t.e(viewS3) > i7) {
                        if (oa0Var.e() <= 2) {
                            viewS = null;
                            viewS2 = viewS3;
                            break;
                        }
                        viewS = null;
                        viewS2 = s(oa0Var.d(2));
                        break;
                    }
                    view3 = viewS3;
                }
            } else {
                viewS = null;
                viewS2 = view;
            }
        } else if (iB5 <= i7 + i6) {
            viewS = null;
        } else if (this.W == 2) {
            do {
                ri1 ri1Var3 = this.V;
                oa0 oa0Var2 = ri1Var3.j(iW0, ri1Var3.g)[i8];
                viewS = s(oa0Var2.d(oa0Var2.e() - 1));
                if (this.t.b(viewS) - iE > i7) {
                    viewS = null;
                    break;
                }
            } while (this.V.a());
            if (viewS == null) {
                viewS2 = view;
            }
        } else {
            viewS = view;
        }
        if (viewS2 == null) {
            if (viewS != null) {
                iB = this.t.b(viewS);
                i6 += i7;
            } else {
                i = 0;
            }
            if (viewS2 != null) {
                view = viewS2;
            } else if (viewS != null) {
                view = viewS;
            }
            if (this.s == 0) {
                vi1 vi1Var5 = (vi1) view.getLayoutParams();
                vi1Var5.getClass();
                left = view.getTop() + vi1Var5.f;
                i2 = vi1Var5.j;
            } else {
                vi1 vi1Var6 = (vi1) view.getLayoutParams();
                vi1Var6.getClass();
                left = view.getLeft() + vi1Var6.e;
                i2 = vi1Var6.i;
            }
            iB2 = ((q45) r74Var.V).b(left + i2);
            if (i != 0 && iB2 == 0) {
                return false;
            }
            iArr[0] = i;
            iArr[1] = iB2;
            return true;
        }
        iB = this.t.e(viewS2);
        i = iB - i6;
        if (viewS2 != null) {
            view = viewS2;
        } else if (viewS != null) {
            view = viewS;
        }
        if (this.s == 0) {
            vi1 vi1Var7 = (vi1) view.getLayoutParams();
            vi1Var7.getClass();
            left = view.getTop() + vi1Var7.f;
            i2 = vi1Var7.j;
        } else {
            vi1 vi1Var8 = (vi1) view.getLayoutParams();
            vi1Var8.getClass();
            left = view.getLeft() + vi1Var8.e;
            i2 = vi1Var8.i;
        }
        iB2 = ((q45) r74Var.V).b(left + i2);
        if (i != 0) {
        }
        iArr[0] = i;
        iArr[1] = iB2;
        return true;
    }

    @Override // androidx.recyclerview.widget.e
    public final void d0(f fVar, mh3 mh3Var, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        p1(fVar, mh3Var);
        int iB = mh3Var.b();
        int i = this.C;
        boolean z = (262144 & i) != 0;
        if ((i & 2048) == 0 || (iB > 1 && !f1(0))) {
            if (this.s == 0) {
                accessibilityNodeInfoCompat.addAction(z ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT);
            } else {
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP);
            }
            accessibilityNodeInfoCompat.setScrollable(true);
        }
        if ((this.C & 4096) == 0 || (iB > 1 && !f1(iB - 1))) {
            if (this.s == 0) {
                accessibilityNodeInfoCompat.addAction(z ? AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT : AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT);
            } else {
                accessibilityNodeInfoCompat.addAction(AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN);
            }
            accessibilityNodeInfoCompat.setScrollable(true);
        }
        accessibilityNodeInfoCompat.setCollectionInfo(AccessibilityNodeInfoCompat.CollectionInfoCompat.obtain(P(fVar, mh3Var), z(fVar, mh3Var), false, 0));
        accessibilityNodeInfoCompat.setClassName(GridView.class.getName());
        h1();
    }

    public final int d1() {
        int i = (this.C & 524288) != 0 ? 0 : this.T - 1;
        return a1(i) + b1(i);
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean e() {
        return this.s == 0 || this.T > 1;
    }

    public final boolean e1() {
        int iH = H();
        return iH == 0 || this.r.I(iH - 1) != null;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean f() {
        return this.s == 1 || this.T > 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final void f0(f fVar, mh3 mh3Var, View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
        z62 z62VarK;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (this.V == null || !(layoutParams instanceof vi1)) {
            return;
        }
        int absoluteAdapterPosition = ((vi1) layoutParams).a.getAbsoluteAdapterPosition();
        int i = -1;
        if (absoluteAdapterPosition >= 0 && (z62VarK = this.V.k(absoluteAdapterPosition)) != null) {
            i = z62VarK.R;
        }
        int i2 = i;
        if (i2 < 0) {
            return;
        }
        int i3 = absoluteAdapterPosition / this.V.e;
        if (this.s == 0) {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i2, 1, i3, 1, false, false));
        } else {
            accessibilityNodeInfoCompat.setCollectionItemInfo(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.obtain(i3, 1, i2, 1, false, false));
        }
    }

    public final boolean f1(int i) {
        g gVarI = this.r.I(i);
        return gVarI != null && gVarI.itemView.getLeft() >= 0 && gVarI.itemView.getRight() <= this.r.getWidth() && gVarI.itemView.getTop() >= 0 && gVarI.itemView.getBottom() <= this.r.getHeight();
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean g(dh3 dh3Var) {
        return dh3Var instanceof vi1;
    }

    @Override // androidx.recyclerview.widget.e
    public final View g0(int i, View view) {
        View viewFindNextFocus;
        View viewFindNextFocus2;
        if ((this.C & 32768) != 0) {
            return view;
        }
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (i == 2 || i == 1) {
            if (f()) {
                viewFindNextFocus = focusFinder.findNextFocus(this.r, view, i == 2 ? 130 : 33);
            } else {
                viewFindNextFocus = null;
            }
            if (e()) {
                viewFindNextFocus2 = focusFinder.findNextFocus(this.r, view, (I() == 1) ^ (i == 2) ? 66 : 17);
            } else {
                viewFindNextFocus2 = viewFindNextFocus;
            }
        } else {
            viewFindNextFocus2 = focusFinder.findNextFocus(this.r, view, i);
        }
        if (viewFindNextFocus2 != null) {
            return viewFindNextFocus2;
        }
        if (this.r.getDescendantFocusability() == 393216) {
            return this.r.getParent().focusSearch(view, i);
        }
        int iZ0 = Z0(i);
        boolean z = this.r.getScrollState() != 0;
        if (iZ0 == 1) {
            if (z || (this.C & 4096) == 0) {
                viewFindNextFocus2 = view;
            }
            if ((this.C & 131072) != 0 && !e1()) {
                k1(true);
                viewFindNextFocus2 = view;
            }
        } else if (iZ0 == 0) {
            if (z || (this.C & 2048) == 0) {
                viewFindNextFocus2 = view;
            }
            if ((this.C & 131072) != 0 && H() != 0 && this.r.I(0) == null) {
                k1(false);
                viewFindNextFocus2 = view;
            }
        } else if (iZ0 == 3) {
        }
        if (viewFindNextFocus2 != null) {
            return viewFindNextFocus2;
        }
        View viewFocusSearch = this.r.getParent().focusSearch(view, i);
        if (viewFocusSearch != null) {
            return viewFocusSearch;
        }
        return view != null ? view : this.r;
    }

    public final void g1(View view, int i, int i2, int i3, int i4) {
        int iA1;
        int i5;
        int iX0 = this.s == 0 ? X0(view) : Y0(view);
        int i6 = this.L;
        if (i6 > 0) {
            iX0 = Math.min(iX0, i6);
        }
        int i7 = this.S;
        int i8 = i7 & 112;
        int absoluteGravity = (this.C & 786432) != 0 ? Gravity.getAbsoluteGravity(i7 & 8388615, 1) : i7 & 7;
        int i9 = this.s;
        if ((i9 != 0 || i8 != 48) && (i9 != 1 || absoluteGravity != 3)) {
            if ((i9 == 0 && i8 == 80) || (i9 == 1 && absoluteGravity == 5)) {
                iA1 = a1(i) - iX0;
            } else if ((i9 == 0 && i8 == 16) || (i9 == 1 && absoluteGravity == 1)) {
                iA1 = (a1(i) - iX0) / 2;
            }
            i4 += iA1;
        }
        if (this.s == 0) {
            i5 = iX0 + i4;
        } else {
            int i10 = iX0 + i4;
            int i11 = i4;
            i4 = i2;
            i2 = i11;
            i5 = i3;
            i3 = i10;
        }
        vi1 vi1Var = (vi1) view.getLayoutParams();
        e.U(view, i2, i4, i3, i5);
        Rect rect = f0;
        super.B(view, rect);
        int i12 = i2 - rect.left;
        int i13 = i4 - rect.top;
        int i14 = rect.right - i3;
        int i15 = rect.bottom - i5;
        vi1Var.e = i12;
        vi1Var.f = i13;
        vi1Var.g = i14;
        vi1Var.h = i15;
        z1(view);
    }

    @Override // androidx.recyclerview.widget.e
    public final void h0(int i, int i2) {
        ri1 ri1Var;
        int i3;
        int i4 = this.E;
        if (i4 != -1 && (ri1Var = this.V) != null && ri1Var.f >= 0 && (i3 = this.H) != Integer.MIN_VALUE && i <= i4 + i3) {
            this.H = i3 + i2;
        }
        ei eiVar = (ei) this.c0.U;
        if (eiVar != null) {
            eiVar.g(-1);
        }
    }

    public final void h1() {
        int i = this.u - 1;
        this.u = i;
        if (i == 0) {
            this.B = null;
            this.v = null;
            this.w = 0;
            this.x = 0;
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void i(int i, int i2, mh3 mh3Var, oa0 oa0Var) {
        try {
            p1(null, mh3Var);
            if (this.s != 0) {
                i = i2;
            }
            if (x() != 0 && i != 0) {
                this.V.e(i < 0 ? -this.a0 : this.Z + this.a0, i, oa0Var);
            }
        } finally {
            h1();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void i0() {
        this.H = 0;
        ei eiVar = (ei) this.c0.U;
        if (eiVar != null) {
            eiVar.g(-1);
        }
    }

    public final void i1(View view) {
        int childMeasureSpec;
        int childMeasureSpec2;
        vi1 vi1Var = (vi1) view.getLayoutParams();
        Rect rect = f0;
        d(view, rect);
        int i = ((ViewGroup.MarginLayoutParams) vi1Var).leftMargin + ((ViewGroup.MarginLayoutParams) vi1Var).rightMargin + rect.left + rect.right;
        int i2 = ((ViewGroup.MarginLayoutParams) vi1Var).topMargin + ((ViewGroup.MarginLayoutParams) vi1Var).bottomMargin + rect.top + rect.bottom;
        int iMakeMeasureSpec = this.K == -2 ? View.MeasureSpec.makeMeasureSpec(0, 0) : View.MeasureSpec.makeMeasureSpec(this.L, 1073741824);
        if (this.s == 0) {
            childMeasureSpec = ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), i, ((ViewGroup.MarginLayoutParams) vi1Var).width);
            childMeasureSpec2 = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i2, ((ViewGroup.MarginLayoutParams) vi1Var).height);
        } else {
            int childMeasureSpec3 = ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(0, 0), i2, ((ViewGroup.MarginLayoutParams) vi1Var).height);
            childMeasureSpec = ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, i, ((ViewGroup.MarginLayoutParams) vi1Var).width);
            childMeasureSpec2 = childMeasureSpec3;
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    @Override // androidx.recyclerview.widget.e
    public final void j(int i, oa0 oa0Var) {
        int i2 = this.r.I1;
        if (i == 0 || i2 == 0) {
            return;
        }
        int iMax = Math.max(0, Math.min(this.E - ((i2 - 1) / 2), i - i2));
        for (int i3 = iMax; i3 < i && i3 < iMax + i2; i3++) {
            oa0Var.b(i3, 0);
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void j0(int i, int i2) {
        int i3;
        int i4 = this.E;
        if (i4 != -1 && (i3 = this.H) != Integer.MIN_VALUE) {
            int i5 = i4 + i3;
            if (i <= i5 && i5 < i + 1) {
                this.H = (i2 - i) + i3;
            } else if (i < i5 && i2 > i5 - 1) {
                this.H = i3 - 1;
            } else if (i > i5 && i2 < i5) {
                this.H = i3 + 1;
            }
        }
        ei eiVar = (ei) this.c0.U;
        if (eiVar != null) {
            eiVar.g(-1);
        }
    }

    public final void j1() {
        this.V.m((this.C & 262144) != 0 ? this.Z + this.a0 + this.x : (-this.a0) - this.x, false);
    }

    @Override // androidx.recyclerview.widget.e
    public final void k0(int i, int i2) {
        ri1 ri1Var;
        int i3;
        int i4;
        int i5 = this.E;
        if (i5 != -1 && (ri1Var = this.V) != null && ri1Var.f >= 0 && (i3 = this.H) != Integer.MIN_VALUE && i <= (i4 = i5 + i3)) {
            if (i + i2 > i4) {
                this.E = (i - i4) + i3 + i5;
                this.H = Integer.MIN_VALUE;
            } else {
                this.H = i3 - i2;
            }
        }
        ei eiVar = (ei) this.c0.U;
        if (eiVar != null) {
            eiVar.g(-1);
        }
    }

    public final void k1(boolean z) {
        int i;
        if (z) {
            if (e1()) {
                return;
            }
        } else if (H() == 0 || this.r.I(0) != null) {
            return;
        }
        wi1 wi1Var = this.G;
        if (wi1Var == null) {
            wi1 wi1Var2 = new wi1(this, z ? 1 : -1, this.T > 1);
            this.H = 0;
            Q0(wi1Var2);
        } else {
            GridLayoutManager gridLayoutManager = wi1Var.t;
            if (z) {
                int i2 = wi1Var.s;
                if (i2 < gridLayoutManager.q) {
                    wi1Var.s = i2 + 1;
                }
            } else {
                int i3 = wi1Var.s;
                if (i3 > (-gridLayoutManager.q)) {
                    wi1Var.s = i3 - 1;
                }
            }
        }
        if (this.s == 0) {
            i = 4;
            if (I() != 1 ? !z : z) {
                i = 3;
            }
        } else {
            i = z ? 2 : 1;
        }
        if (this.A == null) {
            this.A = (AudioManager) this.r.getContext().getSystemService("audio");
        }
        this.A.playSoundEffect(i);
    }

    @Override // androidx.recyclerview.widget.e
    public final void l0(int i, int i2) {
        int i3;
        int i4 = i2 + i;
        while (i < i4) {
            lt2 lt2Var = this.c0;
            ei eiVar = (ei) lt2Var.U;
            if (eiVar != null) {
                synchronized (eiVar) {
                    i3 = eiVar.S;
                }
                if (i3 != 0) {
                    ((ei) lt2Var.U).f(Integer.toString(i));
                }
            }
            i++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0148  */
    public final boolean l1(boolean z) {
        int i;
        int i2 = 0;
        if (this.L != 0 || this.M == null) {
            return false;
        }
        ri1 ri1Var = this.V;
        oa0[] oa0VarArrJ = ri1Var == null ? null : ri1Var.j(ri1Var.f, ri1Var.g);
        int i3 = 0;
        boolean z2 = false;
        int i4 = -1;
        while (i3 < this.T) {
            oa0 oa0Var = oa0VarArrJ == null ? null : oa0VarArrJ[i3];
            int iE = oa0Var == null ? i2 : oa0Var.e();
            int i5 = -1;
            for (int i6 = i2; i6 < iE; i6 += 2) {
                int iD = oa0Var.d(i6 + 1);
                for (int iD2 = oa0Var.d(i6); iD2 <= iD; iD2++) {
                    View viewS = s(iD2 - this.w);
                    if (viewS != null) {
                        if (z) {
                            i1(viewS);
                        }
                        int iX0 = this.s == 0 ? X0(viewS) : Y0(viewS);
                        if (iX0 > i5) {
                            i5 = iX0;
                        }
                    }
                }
            }
            int iB = this.v.b();
            if (this.r.o0 || !z || i5 >= 0 || iB <= 0) {
                i = i2;
            } else {
                if (i4 >= 0) {
                    i = i2;
                } else {
                    int i7 = this.E;
                    if (i7 < 0) {
                        i7 = i2;
                    } else if (i7 >= iB) {
                        i7 = iB - 1;
                    }
                    if (x() > 0) {
                        int layoutPosition = this.r.M(w(i2)).getLayoutPosition();
                        int layoutPosition2 = this.r.M(w(x() - 1)).getLayoutPosition();
                        if (i7 >= layoutPosition && i7 <= layoutPosition2) {
                            i7 = i7 - layoutPosition <= layoutPosition2 - i7 ? layoutPosition - 1 : layoutPosition2 + 1;
                            if (i7 < 0 && layoutPosition2 < iB - 1) {
                                i7 = layoutPosition2 + 1;
                            } else if (i7 >= iB && layoutPosition > 0) {
                                i7 = layoutPosition - 1;
                            }
                        }
                    }
                    if (i7 < 0 || i7 >= iB) {
                        i = i2;
                    } else {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i2, i2);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i2, i2);
                        View viewD = this.B.d(i7);
                        int[] iArr = this.b0;
                        if (viewD != null) {
                            vi1 vi1Var = (vi1) viewD.getLayoutParams();
                            Rect rect = f0;
                            d(viewD, rect);
                            i = i2;
                            viewD.measure(ViewGroup.getChildMeasureSpec(iMakeMeasureSpec, L() + K() + ((ViewGroup.MarginLayoutParams) vi1Var).leftMargin + ((ViewGroup.MarginLayoutParams) vi1Var).rightMargin + rect.left + rect.right, ((ViewGroup.MarginLayoutParams) vi1Var).width), ViewGroup.getChildMeasureSpec(iMakeMeasureSpec2, J() + M() + ((ViewGroup.MarginLayoutParams) vi1Var).topMargin + ((ViewGroup.MarginLayoutParams) vi1Var).bottomMargin + rect.top + rect.bottom, ((ViewGroup.MarginLayoutParams) vi1Var).height));
                            iArr[i] = Y0(viewD);
                            iArr[1] = X0(viewD);
                            this.B.i(viewD);
                        } else {
                            i = i2;
                        }
                        i4 = this.s == 0 ? iArr[1] : iArr[i];
                    }
                }
                if (i4 >= 0) {
                    i5 = i4;
                }
            }
            if (i5 < 0) {
                i5 = i;
            }
            int[] iArr2 = this.M;
            if (iArr2[i3] != i5) {
                iArr2[i3] = i5;
                z2 = true;
            }
            i3++;
            i2 = i;
        }
        return z2;
    }

    public final int m1(int i, boolean z) {
        z62 z62VarK;
        ri1 ri1Var = this.V;
        if (ri1Var == null) {
            return i;
        }
        int i2 = this.E;
        int i3 = (i2 == -1 || (z62VarK = ri1Var.k(i2)) == null) ? -1 : z62VarK.R;
        int iX = x();
        View view = null;
        for (int i4 = 0; i4 < iX && i != 0; i4++) {
            int i5 = i > 0 ? i4 : (iX - 1) - i4;
            View viewW = w(i5);
            if (viewW.getVisibility() == 0 && (!R() || viewW.hasFocusable())) {
                int iW0 = W0(w(i5));
                z62 z62VarK2 = this.V.k(iW0);
                int i6 = z62VarK2 == null ? -1 : z62VarK2.R;
                if (i3 == -1) {
                    i2 = iW0;
                    view = viewW;
                    i3 = i6;
                } else if (i6 == i3 && ((i > 0 && iW0 > i2) || (i < 0 && iW0 < i2))) {
                    i = i > 0 ? i - 1 : i + 1;
                    i2 = iW0;
                    view = viewW;
                }
            }
        }
        if (view != null) {
            if (z) {
                if (R()) {
                    this.C |= 32;
                    view.requestFocus();
                    this.C &= -33;
                }
                this.E = i2;
                return i;
            }
            t1(view, view.findFocus(), true);
        }
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:155:0x034c  */
    /* JADX WARN: Code duplicated, block: B:157:0x0352  */
    /* JADX WARN: Code duplicated, block: B:158:0x0358  */
    /* JADX WARN: Code duplicated, block: B:160:0x0368  */
    /* JADX WARN: Code duplicated, block: B:161:0x0370  */
    /* JADX WARN: Code duplicated, block: B:165:0x038e  */
    /* JADX WARN: Code duplicated, block: B:166:0x0390  */
    /* JADX WARN: Code duplicated, block: B:306:0x0623 A[PHI: r1 r2
  0x0623: PHI (r1v42 int) = (r1v38 int), (r1v45 int) binds: [B:317:0x0650, B:305:0x0621] A[DONT_GENERATE, DONT_INLINE]
  0x0623: PHI (r2v46 int) = (r2v42 int), (r2v50 int) binds: [B:317:0x0650, B:305:0x0621] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.e
    public final void n0(f fVar, mh3 mh3Var) {
        int i;
        int i2;
        int i3;
        boolean z;
        View view;
        boolean z2;
        int i4;
        int iHighestOneBit;
        ri1 bw3Var;
        boolean z3;
        int i5;
        int i6;
        int left;
        int right;
        int i7;
        List list;
        int size;
        ri1 ri1Var;
        int i8;
        int i9;
        z62 z62VarK;
        int i10;
        z62 z62VarK2;
        if (this.T != 0 && mh3Var.b() >= 0) {
            if ((this.C & 64) != 0 && x() > 0) {
                this.C |= 128;
                return;
            }
            int i11 = this.C;
            if ((i11 & 512) == 0) {
                this.V = null;
                this.M = null;
                this.C = i11 & (-1025);
                v0(fVar);
                return;
            }
            this.C = (i11 & (-4)) | 1;
            p1(fVar, mh3Var);
            int iMax = Integer.MIN_VALUE;
            if (mh3Var.g) {
                A1();
                int iX = x();
                if (this.V != null && iX > 0) {
                    int oldPosition = this.r.M(w(0)).getOldPosition();
                    int oldPosition2 = this.r.M(w(iX - 1)).getOldPosition();
                    int iMin = Integer.MAX_VALUE;
                    for (int i12 = 0; i12 < iX; i12++) {
                        View viewW = w(i12);
                        vi1 vi1Var = (vi1) viewW.getLayoutParams();
                        this.r.getClass();
                        int iL = RecyclerView.L(viewW);
                        if (vi1Var.a.isUpdated() || vi1Var.a.isRemoved() || viewW.isLayoutRequested() || ((!viewW.hasFocus() && this.E == vi1Var.a.getAbsoluteAdapterPosition()) || ((viewW.hasFocus() && this.E != vi1Var.a.getAbsoluteAdapterPosition()) || iL < oldPosition || iL > oldPosition2))) {
                            iMin = Math.min(iMin, this.t.e(viewW));
                            iMax = Math.max(iMax, this.t.b(viewW));
                        }
                    }
                    if (iMax > iMin) {
                        this.x = iMax - iMin;
                    }
                    S0();
                    j1();
                }
                this.C &= -4;
                h1();
                return;
            }
            boolean z4 = mh3Var.k;
            SparseIntArray sparseIntArray = this.y;
            if (z4) {
                sparseIntArray.clear();
                int iX2 = x();
                for (int i13 = 0; i13 < iX2; i13++) {
                    int oldPosition3 = this.r.M(w(i13)).getOldPosition();
                    if (oldPosition3 >= 0 && (z62VarK2 = this.V.k(oldPosition3)) != null) {
                        sparseIntArray.put(oldPosition3, z62VarK2.R);
                    }
                }
            }
            o32 o32Var = this.e;
            boolean z5 = (o32Var == null || !o32Var.e) && this.W == 0;
            int i14 = this.E;
            if (i14 != -1 && (i10 = this.H) != Integer.MIN_VALUE) {
                this.E = i14 + i10;
            }
            this.H = 0;
            View viewS = s(this.E);
            int i15 = this.E;
            boolean zHasFocus = this.r.hasFocus();
            ri1 ri1Var2 = this.V;
            int i16 = ri1Var2 != null ? ri1Var2.f : -1;
            int i17 = ri1Var2 != null ? ri1Var2.g : -1;
            if (this.s == 0) {
                i2 = mh3Var.o;
                i = mh3Var.p;
            } else {
                i = mh3Var.o;
                i2 = mh3Var.p;
            }
            int i18 = i2;
            int i19 = i;
            int i20 = i18;
            int iB = this.v.b();
            if (iB == 0) {
                this.E = -1;
            } else {
                int i21 = this.E;
                if (i21 >= iB) {
                    this.E = iB - 1;
                } else if (i21 == -1 && iB > 0) {
                    this.E = 0;
                }
            }
            boolean z6 = this.v.f;
            r74 r74Var = this.X;
            if (z6 || (ri1Var = this.V) == null || ri1Var.f < 0 || (this.C & 256) != 0 || ri1Var.e != this.T) {
                i3 = i20;
                z = z5;
                view = viewS;
                z2 = zHasFocus;
                int i22 = this.C;
                this.C = i22 & (-257);
                ri1 ri1Var3 = this.V;
                if (ri1Var3 == null || this.T != ri1Var3.e) {
                    i4 = this.T;
                    if (i4 == 1) {
                        bw3Var = new bw3();
                    } else {
                        mz3 mz3Var = new mz3();
                        ka0 ka0Var = new ka0();
                        if (Integer.bitCount(r2) != 1) {
                            iHighestOneBit = Integer.highestOneBit(63) << 1;
                        } else {
                            iHighestOneBit = 64;
                        }
                        ka0Var.c = iHighestOneBit - 1;
                        ka0Var.d = new Object[iHighestOneBit];
                        mz3Var.j = ka0Var;
                        mz3Var.k = -1;
                        mz3Var.n(i4);
                        bw3Var = mz3Var;
                    }
                    this.V = bw3Var;
                    bw3Var.b = this.e0;
                    if ((this.C & 262144) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bw3Var.c = z3;
                } else if (((i22 & 262144) != 0) != ri1Var3.c) {
                    i4 = this.T;
                    if (i4 == 1) {
                        bw3Var = new bw3();
                    } else {
                        mz3 mz3Var2 = new mz3();
                        ka0 ka0Var2 = new ka0();
                        if (Integer.bitCount(r2) != 1) {
                            iHighestOneBit = Integer.highestOneBit(63) << 1;
                        } else {
                            iHighestOneBit = 64;
                        }
                        ka0Var2.c = iHighestOneBit - 1;
                        ka0Var2.d = new Object[iHighestOneBit];
                        mz3Var2.j = ka0Var2;
                        mz3Var2.k = -1;
                        mz3Var2.n(i4);
                        bw3Var = mz3Var2;
                    }
                    this.V = bw3Var;
                    bw3Var.b = this.e0;
                    if ((this.C & 262144) != 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    bw3Var.c = z3;
                }
                q45 q45Var = (q45) r74Var.U;
                q45 q45Var2 = (q45) r74Var.S;
                q45Var.b = Integer.MIN_VALUE;
                q45Var.a = Integer.MAX_VALUE;
                q45 q45Var3 = (q45) r74Var.T;
                q45Var3.i = this.n;
                q45Var2.i = this.o;
                int iK = K();
                int iL2 = L();
                q45Var3.j = iK;
                q45Var3.k = iL2;
                int iM = M();
                int iJ = J();
                q45Var2.j = iM;
                q45Var2.k = iJ;
                this.Z = ((q45) r74Var.U).i;
                this.J = 0;
                D1();
                this.V.d = this.Q;
                q(this.B);
                ri1 ri1Var4 = this.V;
                ri1Var4.g = -1;
                ri1Var4.f = -1;
                q45 q45Var4 = (q45) r74Var.U;
                q45Var4.b = Integer.MIN_VALUE;
                q45Var4.d = Integer.MIN_VALUE;
                q45Var4.a = Integer.MAX_VALUE;
                q45Var4.c = Integer.MAX_VALUE;
                int i23 = this.C;
                this.C = i23 & (-5);
                this.C = (i23 & (-21)) | (z ? 16 : 0);
                if (z && (i16 < 0 || (i5 = this.E) > i17 || i5 < i16)) {
                    i16 = this.E;
                    i17 = i16;
                }
                ri1Var4.i = i16;
                if (i17 != -1) {
                    while (this.V.a() && s(i17) == null) {
                    }
                }
            } else {
                q45 q45Var5 = (q45) r74Var.T;
                q45 q45Var6 = (q45) r74Var.S;
                q45Var5.i = this.n;
                q45Var6.i = this.o;
                int iK2 = K();
                int iL3 = L();
                q45Var5.j = iK2;
                q45Var5.k = iL3;
                int iM2 = M();
                int iJ2 = J();
                q45Var6.j = iM2;
                q45Var6.k = iJ2;
                this.Z = ((q45) r74Var.U).i;
                D1();
                ri1 ri1Var5 = this.V;
                ri1Var5.d = this.Q;
                this.C |= 4;
                ri1Var5.i = this.E;
                int iX3 = x();
                int i24 = this.V.f;
                this.C &= -9;
                int i25 = i24;
                int i26 = 0;
                while (true) {
                    if (i26 < iX3) {
                        View viewW2 = w(i26);
                        if (i25 == W0(viewW2) && (z62VarK = this.V.k(i25)) != null) {
                            int i27 = i20;
                            int iB1 = (b1(z62VarK.R) + ((q45) r74Var.V).j) - this.J;
                            int iE = this.t.e(viewW2);
                            Rect rect = f0;
                            B(viewW2, rect);
                            int iWidth = this.s == 0 ? rect.width() : rect.height();
                            if (((vi1) viewW2.getLayoutParams()).a.needsUpdate()) {
                                this.C |= 8;
                                D0(this.B, this.a.D(viewW2), viewW2);
                                viewW2 = this.B.d(i25);
                                vi1 vi1Var2 = (vi1) viewW2.getLayoutParams();
                                this.r.M(viewW2);
                                vi1Var2.getClass();
                                b(viewW2, i26, false);
                            }
                            i1(viewW2);
                            int iY0 = this.s == 0 ? Y0(viewW2) : X0(viewW2);
                            i8 = iX3;
                            i9 = i26;
                            view = viewS;
                            r74 r74Var2 = r74Var;
                            z2 = zHasFocus;
                            int i28 = iY0;
                            i3 = i27;
                            z = z5;
                            g1(viewW2, z62VarK.R, iE, iE + iY0, iB1);
                            if (iWidth == i28) {
                                i26 = i9 + 1;
                                i25++;
                                iX3 = i8;
                                i20 = i3;
                                r74Var = r74Var2;
                                z5 = z;
                                zHasFocus = z2;
                                viewS = view;
                            }
                        } else {
                            i3 = i20;
                            i8 = iX3;
                            z = z5;
                            view = viewS;
                            z2 = zHasFocus;
                            i9 = i26;
                        }
                        int i29 = this.V.g;
                        for (int i30 = i8 - 1; i30 >= i9; i30--) {
                            View viewW3 = w(i30);
                            D0(this.B, this.a.D(viewW3), viewW3);
                        }
                        this.V.l(i25);
                        if ((this.C & 65536) != 0) {
                            S0();
                            int i31 = this.E;
                            if (i31 >= 0 && i31 <= i29) {
                                while (true) {
                                    ri1 ri1Var6 = this.V;
                                    if (ri1Var6.g >= this.E) {
                                        break;
                                    } else {
                                        ri1Var6.a();
                                    }
                                }
                            }
                        } else {
                            while (this.V.a() && this.V.g < i29) {
                            }
                        }
                    } else {
                        i3 = i20;
                        z = z5;
                        view = viewS;
                        z2 = zHasFocus;
                    }
                    C1();
                    D1();
                }
            }
            while (true) {
                C1();
                ri1 ri1Var7 = this.V;
                int i32 = ri1Var7.f;
                int i33 = ri1Var7.g;
                int i34 = -i3;
                int i35 = -i19;
                View viewS2 = s(this.E);
                if (viewS2 != null && z) {
                    u1(viewS2, viewS2.findFocus(), false, i34, i35);
                }
                if (viewS2 != null && z2 && !viewS2.hasFocus()) {
                    viewS2.requestFocus();
                } else if (!z2 && !this.r.hasFocus()) {
                    if (viewS2 == null || !viewS2.hasFocusable()) {
                        int iX4 = x();
                        for (int i36 = 0; i36 < iX4; i36++) {
                            viewS2 = w(i36);
                            if (viewS2 != null && viewS2.hasFocusable()) {
                                this.r.focusableViewAvailable(viewS2);
                                break;
                            }
                        }
                    } else {
                        this.r.focusableViewAvailable(viewS2);
                    }
                    if (z && viewS2 != null && viewS2.hasFocus()) {
                        u1(viewS2, viewS2.findFocus(), false, i34, i35);
                    }
                }
                S0();
                j1();
                ri1 ri1Var8 = this.V;
                if (ri1Var8.f == i32 && ri1Var8.g == i33) {
                    break;
                }
            }
            o1();
            n1();
            if (mh3Var.k && (size = (list = this.B.d).size()) != 0) {
                int[] iArr = this.z;
                if (iArr == null || size > iArr.length) {
                    int length = iArr == null ? 16 : iArr.length;
                    while (length < size) {
                        length <<= 1;
                    }
                    this.z = new int[length];
                }
                int i37 = 0;
                for (int i38 = 0; i38 < size; i38++) {
                    int absoluteAdapterPosition = ((g) list.get(i38)).getAbsoluteAdapterPosition();
                    if (absoluteAdapterPosition >= 0) {
                        this.z[i37] = absoluteAdapterPosition;
                        i37++;
                    }
                }
                if (i37 > 0) {
                    Arrays.sort(this.z, 0, i37);
                    ri1 ri1Var9 = this.V;
                    int[] iArr2 = this.z;
                    Object[] objArr = ri1Var9.a;
                    int i39 = ri1Var9.g;
                    int iBinarySearch = i39 >= 0 ? Arrays.binarySearch(iArr2, 0, i37, i39) : 0;
                    if (iBinarySearch < 0) {
                        int iX5 = ri1Var9.c ? (ri1Var9.b.X(i39) - ri1Var9.b.Y(i39)) - ri1Var9.d : ri1Var9.d + ri1Var9.b.Y(i39) + ri1Var9.b.X(i39);
                        for (int i40 = (-iBinarySearch) - 1; i40 < i37; i40++) {
                            int i41 = iArr2[i40];
                            int i42 = sparseIntArray.get(i41);
                            int i43 = i42 < 0 ? 0 : i42;
                            int iV = ri1Var9.b.V(i41, true, objArr, true);
                            ri1Var9.b.R(objArr[0], i41, iV, i43, iX5);
                            iX5 = ri1Var9.c ? (iX5 - iV) - ri1Var9.d : iX5 + iV + ri1Var9.d;
                        }
                    }
                    int i44 = ri1Var9.f;
                    int iBinarySearch2 = i44 >= 0 ? Arrays.binarySearch(iArr2, 0, i37, i44) : 0;
                    if (iBinarySearch2 < 0) {
                        int i45 = (-iBinarySearch2) - 2;
                        int iX6 = ri1Var9.c ? ri1Var9.b.X(i44) : ri1Var9.b.X(i44);
                        while (i45 >= 0) {
                            int i46 = iArr2[i45];
                            int i47 = sparseIntArray.get(i46);
                            int i48 = i47 < 0 ? 0 : i47;
                            int iV2 = ri1Var9.b.V(i46, false, objArr, true);
                            int i49 = ri1Var9.c ? iX6 + ri1Var9.d + iV2 : (iX6 - ri1Var9.d) - iV2;
                            ri1Var9.b.R(objArr[0], i46, iV2, i48, i49);
                            i45--;
                            iX6 = i49;
                        }
                    }
                }
                sparseIntArray.clear();
            }
            int i50 = this.C;
            if ((i50 & 1024) != 0) {
                this.C = i50 & (-1025);
            } else {
                B1();
            }
            if (((this.C & 4) != 0 && ((i7 = this.E) != i15 || s(i7) != view || (this.C & 8) != 0)) || (this.C & 20) == 16) {
                T0();
            }
            U0();
            int i51 = this.C;
            if ((i51 & 64) != 0) {
                if (this.s == 1) {
                    i6 = -this.o;
                    if (x() > 0 && (left = w(0).getTop()) < 0) {
                        i6 += left;
                    }
                } else if ((i51 & 262144) != 0) {
                    i6 = this.n;
                    if (x() > 0 && (right = w(0).getRight()) > i6) {
                        i6 = right;
                    }
                } else {
                    i6 = -this.n;
                    if (x() > 0 && (left = w(0).getLeft()) < 0) {
                        i6 += left;
                    }
                }
                q1(i6);
            }
            this.C &= -4;
            h1();
        }
    }

    public final void n1() {
        int i = this.C;
        if ((65600 & i) == 65536) {
            ri1 ri1Var = this.V;
            int i2 = this.E;
            int i3 = (i & 262144) != 0 ? -this.a0 : this.Z + this.a0;
            while (true) {
                int i4 = ri1Var.g;
                if (i4 >= ri1Var.f && i4 > i2) {
                    if (!ri1Var.c) {
                        if (ri1Var.b.X(i4) < i3) {
                            break;
                        }
                        ri1Var.b.e0(ri1Var.g);
                        ri1Var.g--;
                    } else {
                        if (ri1Var.b.X(i4) > i3) {
                            break;
                        }
                        ri1Var.b.e0(ri1Var.g);
                        ri1Var.g--;
                    }
                } else {
                    break;
                }
            }
            if (ri1Var.g < ri1Var.f) {
                ri1Var.g = -1;
                ri1Var.f = -1;
            }
        }
    }

    public final void o1() {
        int i = this.C;
        if ((65600 & i) == 65536) {
            ri1 ri1Var = this.V;
            int i2 = this.E;
            int i3 = (i & 262144) != 0 ? this.Z + this.a0 : -this.a0;
            while (true) {
                int i4 = ri1Var.g;
                int i5 = ri1Var.f;
                if (i4 >= i5 && i5 < i2) {
                    int iY = ri1Var.b.Y(i5);
                    if (!ri1Var.c) {
                        if (ri1Var.b.X(ri1Var.f) + iY > i3) {
                            break;
                        }
                        ri1Var.b.e0(ri1Var.f);
                        ri1Var.f++;
                    } else {
                        if (ri1Var.b.X(ri1Var.f) - iY < i3) {
                            break;
                        }
                        ri1Var.b.e0(ri1Var.f);
                        ri1Var.f++;
                    }
                } else {
                    break;
                }
            }
            if (ri1Var.g < ri1Var.f) {
                ri1Var.g = -1;
                ri1Var.f = -1;
            }
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void p0(f fVar, mh3 mh3Var, int i, int i2) {
        int size;
        int size2;
        int mode;
        int iK;
        int iL;
        int iD1;
        p1(fVar, mh3Var);
        if (this.s == 0) {
            size2 = View.MeasureSpec.getSize(i);
            size = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i2);
            iK = M();
            iL = J();
        } else {
            size = View.MeasureSpec.getSize(i);
            size2 = View.MeasureSpec.getSize(i2);
            mode = View.MeasureSpec.getMode(i);
            iK = K();
            iL = L();
        }
        int i3 = iL + iK;
        this.N = size;
        int i4 = this.K;
        if (i4 == -2) {
            int i5 = this.U;
            if (i5 == 0) {
                i5 = 1;
            }
            this.T = i5;
            this.L = 0;
            int[] iArr = this.M;
            if (iArr == null || iArr.length != i5) {
                this.M = new int[i5];
            }
            if (this.v.g) {
                A1();
            }
            l1(true);
            if (mode == Integer.MIN_VALUE) {
                size = Math.min(d1() + i3, this.N);
            } else if (mode == 0) {
                iD1 = d1();
                size = iD1 + i3;
            } else {
                if (mode != 1073741824) {
                    throw new IllegalStateException("wrong spec");
                }
                size = this.N;
            }
        } else {
            if (mode != Integer.MIN_VALUE) {
                if (mode == 0) {
                    if (i4 == 0) {
                        i4 = size - i3;
                    }
                    this.L = i4;
                    int i6 = this.U;
                    if (i6 == 0) {
                        i6 = 1;
                    }
                    this.T = i6;
                    iD1 = ((i6 - 1) * this.R) + (i4 * i6);
                    size = iD1 + i3;
                } else if (mode != 1073741824) {
                    throw new IllegalStateException("wrong spec");
                }
            }
            int i7 = this.U;
            if (i7 == 0 && i4 == 0) {
                this.T = 1;
                this.L = size - i3;
            } else if (i7 == 0) {
                this.L = i4;
                int i8 = this.R;
                this.T = (size + i8) / (i4 + i8);
            } else if (i4 == 0) {
                this.T = i7;
                this.L = ((size - i3) - ((i7 - 1) * this.R)) / i7;
            } else {
                this.T = i7;
                this.L = i4;
            }
            if (mode == Integer.MIN_VALUE) {
                int i9 = this.L;
                int i10 = this.T;
                int i11 = ((i10 - 1) * this.R) + (i9 * i10) + i3;
                if (i11 < size) {
                    size = i11;
                }
            }
        }
        if (this.s == 0) {
            this.b.setMeasuredDimension(size2, size);
        } else {
            this.b.setMeasuredDimension(size, size2);
        }
        h1();
    }

    public final void p1(f fVar, mh3 mh3Var) {
        int i = this.u;
        if (i == 0) {
            this.B = fVar;
            this.v = mh3Var;
            this.w = 0;
            this.x = 0;
        }
        this.u = i + 1;
    }

    @Override // androidx.recyclerview.widget.e
    public final boolean q0(RecyclerView recyclerView, View view, View view2) {
        if ((this.C & 32768) == 0 && W0(view) != -1 && (this.C & 35) == 0) {
            u1(view, view2, true, 0, 0);
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0031 A[PHI: r0
  0x0031: PHI (r0v9 int) = (r0v8 int), (r0v12 int) binds: [B:19:0x002f, B:12:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    public final int q1(int i) {
        int i2;
        int i3 = this.C;
        if ((i3 & 64) == 0 && (i3 & 3) != 1) {
            r74 r74Var = this.X;
            if (i > 0) {
                q45 q45Var = (q45) r74Var.U;
                if (q45Var.a != Integer.MAX_VALUE && i > (i2 = q45Var.c)) {
                    i = i2;
                }
            } else if (i < 0) {
                q45 q45Var2 = (q45) r74Var.U;
                if (q45Var2.b != Integer.MIN_VALUE && i < (i2 = q45Var2.d)) {
                    i = i2;
                }
            }
        }
        if (i == 0) {
            return 0;
        }
        int i4 = -i;
        int iX = x();
        if (this.s == 1) {
            for (int i5 = 0; i5 < iX; i5++) {
                w(i5).offsetTopAndBottom(i4);
            }
        } else {
            for (int i6 = 0; i6 < iX; i6++) {
                w(i6).offsetLeftAndRight(i4);
            }
        }
        if ((this.C & 3) == 1) {
            C1();
            return i;
        }
        int iX2 = x();
        if ((this.C & 262144) == 0 ? i >= 0 : i <= 0) {
            S0();
        } else {
            j1();
        }
        boolean z = x() > iX2;
        int iX3 = x();
        if ((262144 & this.C) == 0 ? i >= 0 : i <= 0) {
            o1();
        } else {
            n1();
        }
        if (z | (x() < iX3)) {
            B1();
        }
        this.r.invalidate();
        C1();
        return i;
    }

    @Override // androidx.recyclerview.widget.e
    public final void r0(Parcelable parcelable) {
        if (parcelable instanceof xi1) {
            xi1 xi1Var = (xi1) parcelable;
            this.E = xi1Var.R;
            this.H = 0;
            Bundle bundle = xi1Var.S;
            lt2 lt2Var = this.c0;
            ei eiVar = (ei) lt2Var.U;
            if (eiVar != null && bundle != null) {
                eiVar.g(-1);
                for (String str : bundle.keySet()) {
                    ((ei) lt2Var.U).e(str, bundle.getSparseParcelableArray(str));
                }
            }
            this.C |= 256;
            C0();
        }
    }

    public final int r1(int i) {
        int i2 = 0;
        if (i == 0) {
            return 0;
        }
        int i3 = -i;
        int iX = x();
        if (this.s == 0) {
            while (i2 < iX) {
                w(i2).offsetTopAndBottom(i3);
                i2++;
            }
        } else {
            while (i2 < iX) {
                w(i2).offsetLeftAndRight(i3);
                i2++;
            }
        }
        this.J += i;
        D1();
        this.r.invalidate();
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005a  */
    @Override // androidx.recyclerview.widget.e
    public final Parcelable s0() {
        Bundle bundle;
        int i;
        LinkedHashMap linkedHashMap;
        xi1 xi1Var = new xi1();
        xi1Var.S = Bundle.EMPTY;
        xi1Var.R = this.E;
        lt2 lt2Var = this.c0;
        ei eiVar = (ei) lt2Var.U;
        if (eiVar != null) {
            synchronized (eiVar) {
                i = eiVar.S;
            }
            if (i == 0) {
                bundle = null;
            } else {
                ei eiVar2 = (ei) lt2Var.U;
                synchronized (eiVar2) {
                    linkedHashMap = new LinkedHashMap((LinkedHashMap) eiVar2.W);
                }
                bundle = new Bundle();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    bundle.putSparseParcelableArray((String) entry.getKey(), (SparseArray) entry.getValue());
                }
            }
        } else {
            bundle = null;
        }
        int iX = x();
        for (int i2 = 0; i2 < iX; i2++) {
            View viewW = w(i2);
            int iW0 = W0(viewW);
            if (iW0 != -1 && this.c0.S != 0) {
                String string = Integer.toString(iW0);
                SparseArray<Parcelable> sparseArray = new SparseArray<>();
                viewW.saveHierarchyState(sparseArray);
                if (bundle == null) {
                    bundle = new Bundle();
                }
                bundle.putSparseParcelableArray(string, sparseArray);
            }
        }
        xi1Var.S = bundle;
        return xi1Var;
    }

    public final void s1(int i, boolean z) {
        View viewS = s(i);
        o32 o32Var = this.e;
        boolean z2 = o32Var != null && o32Var.e;
        if (!z2 && !this.r.isLayoutRequested() && viewS != null && W0(viewS) == i) {
            this.C |= 32;
            u1(viewS, viewS.findFocus(), z, 0, 0);
            this.C &= -33;
            return;
        }
        int i2 = this.C;
        if ((i2 & 512) == 0 || (i2 & 64) != 0) {
            this.E = i;
            this.H = Integer.MIN_VALUE;
            return;
        }
        if (z && !this.r.isLayoutRequested()) {
            this.E = i;
            this.H = Integer.MIN_VALUE;
            if (this.V == null) {
                this.r.getId();
                return;
            }
            si1 si1Var = new si1(this);
            si1Var.a = i;
            Q0(si1Var);
            int i3 = si1Var.a;
            if (i3 != this.E) {
                this.E = i3;
                return;
            }
            return;
        }
        if (z2) {
            ti1 ti1Var = this.F;
            if (ti1Var != null) {
                ti1Var.p = true;
            }
            this.r.r0();
        }
        if (!this.r.isLayoutRequested() && viewS != null && W0(viewS) == i) {
            this.C |= 32;
            u1(viewS, viewS.findFocus(), z, 0, 0);
            this.C &= -33;
        } else {
            this.E = i;
            this.H = Integer.MIN_VALUE;
            this.C |= 256;
            C0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 t() {
        return new vi1(-2, -2);
    }

    public final void t1(View view, View view2, boolean z) {
        u1(view, view2, z, 0, 0);
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 u(Context context, AttributeSet attributeSet) {
        return new vi1(context, attributeSet);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0046  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.recyclerview.widget.e
    public final boolean u0(f fVar, mh3 mh3Var, int i, Bundle bundle) {
        if ((this.C & 131072) != 0) {
            p1(fVar, mh3Var);
            boolean z = (this.C & 262144) != 0;
            if (this.s == 0) {
                if (i == AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_LEFT.getId()) {
                    if (z) {
                        i = 4096;
                    } else {
                        i = 8192;
                    }
                } else if (i == AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_RIGHT.getId()) {
                    if (z) {
                        i = 8192;
                    } else {
                        i = 4096;
                    }
                }
            } else if (i == AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_UP.getId()) {
                i = 8192;
            } else if (i == AccessibilityNodeInfoCompat.AccessibilityActionCompat.ACTION_SCROLL_DOWN.getId()) {
                i = 4096;
            }
            int i2 = this.E;
            boolean z2 = i2 == 0 && i == 8192;
            boolean z3 = i2 == mh3Var.b() - 1 && i == 4096;
            if (z2 || z3) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(4096);
                this.r.onInitializeAccessibilityEvent(accessibilityEventObtain);
                as asVar = this.r;
                asVar.requestSendAccessibilityEvent(asVar, accessibilityEventObtain);
            } else if (i == 4096) {
                k1(true);
                m1(1, false);
            } else if (i == 8192) {
                k1(false);
                m1(-1, false);
            }
            h1();
        }
        return true;
    }

    public final void u1(View view, View view2, boolean z, int i, int i2) {
        if ((this.C & 64) != 0) {
            return;
        }
        int iW0 = W0(view);
        if (view != null && view2 != null) {
            ((vi1) view.getLayoutParams()).getClass();
        }
        if (iW0 != this.E) {
            this.E = iW0;
            this.H = 0;
            if ((this.C & 3) != 1) {
                T0();
            }
            if (this.r.Q()) {
                this.r.invalidate();
            }
        }
        if (view == null) {
            return;
        }
        if (!view.hasFocus() && this.r.hasFocus()) {
            view.requestFocus();
        }
        if ((this.C & 131072) == 0 && z) {
            return;
        }
        int[] iArr = g0;
        if (!c1(view, view2, iArr) && i == 0 && i2 == 0) {
            return;
        }
        int i3 = iArr[0] + i;
        int i4 = iArr[1] + i2;
        if ((this.C & 3) == 1) {
            q1(i3);
            r1(i4);
            return;
        }
        if (this.s != 0) {
            i4 = i3;
            i3 = i4;
        }
        if (z) {
            this.r.m0(i3, i4, false);
        } else {
            this.r.scrollBy(i3, i4);
            U0();
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final dh3 v(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof vi1) {
            return new vi1((vi1) layoutParams);
        }
        if (layoutParams instanceof dh3) {
            return new vi1((dh3) layoutParams);
        }
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new vi1((ViewGroup.MarginLayoutParams) layoutParams) : new vi1(layoutParams);
    }

    @Override // androidx.recyclerview.widget.e
    public final void v0(f fVar) {
        for (int iX = x() - 1; iX >= 0; iX--) {
            y0(iX, fVar);
        }
    }

    public final void v1(int i) {
        if (i == 0 || i == 1) {
            this.s = i;
            this.t = j11.a(this, i);
            r74 r74Var = this.X;
            q45 q45Var = (q45) r74Var.S;
            q45 q45Var2 = (q45) r74Var.T;
            if (i == 0) {
                r74Var.U = q45Var2;
                r74Var.V = q45Var;
            } else {
                r74Var.U = q45Var;
                r74Var.V = q45Var2;
            }
            l65 l65Var = this.Y;
            l65Var.getClass();
            if (i == 0) {
                l65Var.U = (kw1) l65Var.T;
            } else {
                l65Var.U = (kw1) l65Var.S;
            }
            this.C |= 256;
        }
    }

    public final void w1(int i) {
        if (i < 0 && i != -2) {
            throw new IllegalArgumentException(cd2.l(i, "Invalid row height: "));
        }
        this.K = i;
    }

    public final void x1(int i, boolean z) {
        if (this.E == i || i == -1) {
            return;
        }
        s1(i, z);
    }

    public final void y1() {
        int iX = x();
        for (int i = 0; i < iX; i++) {
            z1(w(i));
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final int z(f fVar, mh3 mh3Var) {
        ri1 ri1Var;
        if (this.s != 1 || (ri1Var = this.V) == null) {
            return -1;
        }
        return ri1Var.e;
    }

    public final void z1(View view) {
        vi1 vi1Var = (vi1) view.getLayoutParams();
        vi1Var.getClass();
        l65 l65Var = this.Y;
        kw1 kw1Var = (kw1) l65Var.T;
        vi1Var.i = lw1.a(view, kw1Var, kw1Var.e);
        kw1 kw1Var2 = (kw1) l65Var.S;
        vi1Var.j = lw1.a(view, kw1Var2, kw1Var2.e);
    }

    public GridLayoutManager(as asVar) {
        this.p = 1.0f;
        this.q = 10;
        this.s = 0;
        this.t = new pv2(this, 0);
        this.y = new SparseIntArray();
        this.C = 221696;
        this.D = null;
        this.E = -1;
        this.H = 0;
        this.S = 8388659;
        this.U = 1;
        this.W = 0;
        this.X = new r74(27);
        this.Y = new l65(16);
        this.b0 = new int[2];
        lt2 lt2Var = new lt2(8, false);
        lt2Var.S = 0;
        lt2Var.T = 100;
        this.c0 = lt2Var;
        this.d0 = new s4(this, 11);
        this.e0 = new qd1(this, 2);
        this.r = asVar;
        this.I = -1;
        if (this.i) {
            this.i = false;
            this.j = 0;
            RecyclerView recyclerView = this.b;
            if (recyclerView != null) {
                recyclerView.T.n();
            }
        }
    }

    @Override // androidx.recyclerview.widget.e
    public final void o0(mh3 mh3Var) {
    }
}
