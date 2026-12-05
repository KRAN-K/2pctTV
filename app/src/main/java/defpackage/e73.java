package defpackage;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Parcelable;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class e73 {
    public static final e73 F;
    public static final String G;
    public static final String H;
    public static final String I;
    public static final String J;
    public static final String K;
    public static final String L;
    public static final String M;
    public static final String N;
    public static final String O;
    public static final String P;
    public static final String Q;
    public static final String R;
    public static final String S;
    public static final String T;
    public static final String U;
    public static final String V;
    public static final String W;
    public static final String X;
    public static final String Y;
    public static final String Z;
    public static final String a0;
    public static final String b0;
    public static final String c0;
    public static final String d0;
    public static final String e0;
    public static final String f0;
    public static final String g0;
    public static final String h0;
    public static final String i0;
    public static final String j0;
    public static final String k0;
    public final long A;
    public final long B;
    public final long C;
    public final mj4 D;
    public final jj4 E;
    public final ez2 a;
    public final int b;
    public final qt3 c;
    public final rz2 d;
    public final rz2 e;
    public final int f;
    public final gz2 g;
    public final int h;
    public final boolean i;
    public final qb4 j;
    public final int k;
    public final bz4 l;
    public final bd2 m;
    public final float n;
    public final ui o;
    public final il0 p;
    public final su0 q;
    public final int r;
    public final boolean s;
    public final boolean t;
    public final int u;
    public final boolean v;
    public final boolean w;
    public final int x;
    public final int y;
    public final bd2 z;

    static {
        qt3 qt3Var = qt3.l;
        rz2 rz2Var = qt3.k;
        gz2 gz2Var = gz2.d;
        bz4 bz4Var = bz4.e;
        qb4 qb4Var = qb4.EMPTY;
        bd2 bd2Var = bd2.J;
        F = new e73(null, 0, qt3Var, rz2Var, rz2Var, 0, gz2Var, 0, false, bz4Var, qb4Var, 0, bd2Var, 1.0f, ui.g, il0.c, su0.c, 0, false, false, 1, 0, 1, false, false, bd2Var, 5000L, 15000L, 3000L, mj4.b, jj4.C);
        int i = lw4.a;
        G = Integer.toString(1, 36);
        H = Integer.toString(2, 36);
        I = Integer.toString(3, 36);
        J = Integer.toString(4, 36);
        K = Integer.toString(5, 36);
        L = Integer.toString(6, 36);
        M = Integer.toString(7, 36);
        N = Integer.toString(8, 36);
        O = Integer.toString(9, 36);
        P = Integer.toString(10, 36);
        Q = Integer.toString(11, 36);
        R = Integer.toString(12, 36);
        S = Integer.toString(13, 36);
        T = Integer.toString(14, 36);
        U = Integer.toString(15, 36);
        V = Integer.toString(16, 36);
        W = Integer.toString(17, 36);
        X = Integer.toString(18, 36);
        Y = Integer.toString(19, 36);
        Z = Integer.toString(20, 36);
        a0 = Integer.toString(21, 36);
        b0 = Integer.toString(22, 36);
        c0 = Integer.toString(23, 36);
        d0 = Integer.toString(24, 36);
        e0 = Integer.toString(25, 36);
        f0 = Integer.toString(26, 36);
        g0 = Integer.toString(27, 36);
        h0 = Integer.toString(28, 36);
        i0 = Integer.toString(29, 36);
        j0 = Integer.toString(30, 36);
        k0 = Integer.toString(31, 36);
        Integer.toString(32, 36);
    }

    public e73(ez2 ez2Var, int i, qt3 qt3Var, rz2 rz2Var, rz2 rz2Var2, int i2, gz2 gz2Var, int i3, boolean z, bz4 bz4Var, qb4 qb4Var, int i4, bd2 bd2Var, float f, ui uiVar, il0 il0Var, su0 su0Var, int i5, boolean z2, boolean z3, int i6, int i7, int i8, boolean z4, boolean z5, bd2 bd2Var2, long j, long j2, long j3, mj4 mj4Var, jj4 jj4Var) {
        this.a = ez2Var;
        this.b = i;
        this.c = qt3Var;
        this.d = rz2Var;
        this.e = rz2Var2;
        this.f = i2;
        this.g = gz2Var;
        this.h = i3;
        this.i = z;
        this.l = bz4Var;
        this.j = qb4Var;
        this.k = i4;
        this.m = bd2Var;
        this.n = f;
        this.o = uiVar;
        this.p = il0Var;
        this.q = su0Var;
        this.r = i5;
        this.s = z2;
        this.t = z3;
        this.u = i6;
        this.x = i7;
        this.y = i8;
        this.v = z4;
        this.w = z5;
        this.z = bd2Var2;
        this.A = j;
        this.B = j2;
        this.C = j3;
        this.D = mj4Var;
        this.E = jj4Var;
    }

    public final e73 a(mj4 mj4Var) {
        qb4 qb4Var = this.j;
        boolean zIsEmpty = qb4Var.isEmpty();
        qt3 qt3Var = this.c;
        r26.g(zIsEmpty || qt3Var.a.b < qb4Var.getWindowCount());
        return new e73(this.a, this.b, qt3Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qb4Var, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, mj4Var, this.E);
    }

    public final e73 b(int i, int i2, boolean z) {
        int i3 = this.y;
        boolean z2 = i3 == 3 && z && i2 == 0;
        qb4 qb4Var = this.j;
        boolean zIsEmpty = qb4Var.isEmpty();
        qt3 qt3Var = this.c;
        r26.g(zIsEmpty || qt3Var.a.b < qb4Var.getWindowCount());
        return new e73(this.a, this.b, qt3Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qb4Var, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, z, i, i2, i3, z2, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final e73 c(qb4 qb4Var, qt3 qt3Var, int i) {
        r26.g(qb4Var.isEmpty() || qt3Var.a.b < qb4Var.getWindowCount());
        return new e73(this.a, this.b, qt3Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qb4Var, i, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, this.E);
    }

    public final e73 d(jj4 jj4Var) {
        qb4 qb4Var = this.j;
        boolean zIsEmpty = qb4Var.isEmpty();
        qt3 qt3Var = this.c;
        r26.g(zIsEmpty || qt3Var.a.b < qb4Var.getWindowCount());
        return new e73(this.a, this.b, qt3Var, this.d, this.e, this.f, this.g, this.h, this.i, this.l, qb4Var, this.k, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.x, this.y, this.v, this.w, this.z, this.A, this.B, this.C, this.D, jj4Var);
    }

    public final e73 e(oz2 oz2Var, boolean z, boolean z2) {
        int i;
        boolean z3;
        boolean zA = oz2Var.a(16);
        boolean zA2 = oz2Var.a(17);
        qt3 qt3Var = this.c;
        qt3 qt3VarA = qt3Var.a(zA, zA2);
        rz2 rz2VarB = this.d.b(zA, zA2);
        rz2 rz2VarB2 = this.e.b(zA, zA2);
        qb4 qb4VarCopyWithSingleWindow = this.j;
        if (!zA2 && zA && !qb4VarCopyWithSingleWindow.isEmpty()) {
            qb4VarCopyWithSingleWindow = qb4VarCopyWithSingleWindow.copyWithSingleWindow(qt3Var.a.b);
        } else if (z || !zA2) {
            qb4VarCopyWithSingleWindow = qb4.EMPTY;
        }
        qb4 qb4Var = qb4VarCopyWithSingleWindow;
        bd2 bd2Var = !oz2Var.a(18) ? bd2.J : this.m;
        float f = !oz2Var.a(22) ? 1.0f : this.n;
        ui uiVar = !oz2Var.a(21) ? ui.g : this.o;
        il0 il0Var = !oz2Var.a(28) ? il0.c : this.p;
        if (oz2Var.a(23)) {
            i = this.r;
            z3 = this.s;
        } else {
            i = 0;
            z3 = false;
        }
        bd2 bd2Var2 = !oz2Var.a(18) ? bd2.J : this.z;
        mj4 mj4Var = (z2 || !oz2Var.a(30)) ? mj4.b : this.D;
        r26.g(qb4Var.isEmpty() || qt3VarA.a.b < qb4Var.getWindowCount());
        return new e73(this.a, this.b, qt3VarA, rz2VarB, rz2VarB2, this.f, this.g, this.h, this.i, this.l, qb4Var, this.k, bd2Var, f, uiVar, il0Var, this.q, i, z3, this.t, this.u, this.x, this.y, this.v, this.w, bd2Var2, this.A, this.B, this.C, mj4Var, this.E);
    }

    public final Bundle f(int i) {
        Bundle bundle = new Bundle();
        ez2 ez2Var = this.a;
        if (ez2Var != null) {
            q61 q61Var = (q61) ez2Var;
            Bundle bundle2 = new Bundle();
            bundle2.putInt(ez2.U, q61Var.R);
            bundle2.putLong(ez2.V, q61Var.S);
            bundle2.putString(ez2.W, q61Var.getMessage());
            bundle2.putBundle(ez2.Z, q61Var.T);
            Throwable cause = q61Var.getCause();
            if (cause != null) {
                bundle2.putString(ez2.X, cause.getClass().getName());
                bundle2.putString(ez2.Y, cause.getMessage());
            }
            bundle2.putInt(q61.h0, q61Var.a0);
            bundle2.putString(q61.i0, q61Var.b0);
            bundle2.putInt(q61.j0, q61Var.c0);
            mc1 mc1Var = q61Var.d0;
            if (mc1Var != null) {
                bundle2.putBundle(q61.k0, mc1Var.c(false));
            }
            bundle2.putInt(q61.l0, q61Var.e0);
            bundle2.putBoolean(q61.m0, q61Var.g0);
            bundle.putBundle(X, bundle2);
        }
        int i2 = this.b;
        if (i2 != 0) {
            bundle.putInt(Z, i2);
        }
        qt3 qt3Var = this.c;
        if (i < 3 || !qt3Var.equals(qt3.l)) {
            bundle.putBundle(Y, qt3Var.b(i));
        }
        rz2 rz2Var = this.d;
        if (i < 3 || !qt3.k.a(rz2Var)) {
            bundle.putBundle(a0, rz2Var.c(i));
        }
        rz2 rz2Var2 = this.e;
        if (i < 3 || !qt3.k.a(rz2Var2)) {
            bundle.putBundle(b0, rz2Var2.c(i));
        }
        int i3 = this.f;
        if (i3 != 0) {
            bundle.putInt(c0, i3);
        }
        gz2 gz2Var = gz2.d;
        gz2 gz2Var2 = this.g;
        if (!gz2Var2.equals(gz2Var)) {
            Bundle bundle3 = new Bundle();
            bundle3.putFloat(gz2.e, gz2Var2.a);
            bundle3.putFloat(gz2.f, gz2Var2.b);
            bundle.putBundle(G, bundle3);
        }
        int i4 = this.h;
        if (i4 != 0) {
            bundle.putInt(H, i4);
        }
        boolean z = this.i;
        if (z) {
            bundle.putBoolean(I, z);
        }
        qb4 qb4Var = qb4.EMPTY;
        qb4 qb4Var2 = this.j;
        if (!qb4Var2.equals(qb4Var)) {
            bundle.putBundle(J, qb4Var2.toBundle());
        }
        int i5 = this.k;
        if (i5 != 0) {
            bundle.putInt(k0, i5);
        }
        bz4 bz4Var = bz4.e;
        bz4 bz4Var2 = this.l;
        if (!bz4Var2.equals(bz4Var)) {
            Bundle bundle4 = new Bundle();
            bundle4.putInt(bz4.f, bz4Var2.a);
            bundle4.putInt(bz4.g, bz4Var2.b);
            bundle4.putInt(bz4.h, bz4Var2.c);
            bundle4.putFloat(bz4.i, bz4Var2.d);
            bundle.putBundle(K, bundle4);
        }
        bd2 bd2Var = bd2.J;
        bd2 bd2Var2 = this.m;
        if (!bd2Var2.equals(bd2Var)) {
            bundle.putBundle(L, bd2Var2.c());
        }
        float f = this.n;
        if (f != 1.0f) {
            bundle.putFloat(M, f);
        }
        ui uiVar = ui.g;
        ui uiVar2 = this.o;
        if (!uiVar2.equals(uiVar)) {
            Bundle bundle5 = new Bundle();
            bundle5.putInt(ui.h, uiVar2.a);
            bundle5.putInt(ui.i, uiVar2.b);
            bundle5.putInt(ui.j, uiVar2.c);
            bundle5.putInt(ui.k, uiVar2.d);
            bundle5.putInt(ui.l, uiVar2.e);
            bundle.putBundle(N, bundle5);
        }
        il0 il0Var = il0.c;
        il0 il0Var2 = this.p;
        if (!il0Var2.equals(il0Var)) {
            Bundle bundle6 = new Bundle();
            String str = il0.d;
            st1 st1Var = il0Var2.a;
            pt1 pt1VarL = st1.l();
            for (int i6 = 0; i6 < st1Var.size(); i6++) {
                if (((fl0) st1Var.get(i6)).d == null) {
                    pt1VarL.a((fl0) st1Var.get(i6));
                }
            }
            dj3 dj3VarF = pt1VarL.f();
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(dj3VarF.U);
            qt1 qt1VarListIterator = dj3VarF.listIterator(0);
            while (qt1VarListIterator.hasNext()) {
                fl0 fl0Var = (fl0) qt1VarListIterator.next();
                Bundle bundleB = fl0Var.b();
                Bitmap bitmap = fl0Var.d;
                if (bitmap != null) {
                    bundleB.putParcelable(fl0.v, bitmap);
                }
                arrayList.add(bundleB);
            }
            bundle6.putParcelableArrayList(str, arrayList);
            bundle6.putLong(il0.e, il0Var2.b);
            bundle.putBundle(d0, bundle6);
        }
        su0 su0Var = su0.c;
        su0 su0Var2 = this.q;
        if (!su0Var2.equals(su0Var)) {
            Bundle bundle7 = new Bundle();
            int i7 = su0Var2.a;
            if (i7 != 0) {
                bundle7.putInt(su0.d, i7);
            }
            int i8 = su0Var2.b;
            if (i8 != 0) {
                bundle7.putInt(su0.e, i8);
            }
            bundle.putBundle(O, bundle7);
        }
        int i9 = this.r;
        if (i9 != 0) {
            bundle.putInt(P, i9);
        }
        boolean z2 = this.s;
        if (z2) {
            bundle.putBoolean(Q, z2);
        }
        boolean z3 = this.t;
        if (z3) {
            bundle.putBoolean(R, z3);
        }
        int i10 = this.u;
        if (i10 != 1) {
            bundle.putInt(S, i10);
        }
        int i11 = this.x;
        if (i11 != 0) {
            bundle.putInt(T, i11);
        }
        int i12 = this.y;
        if (i12 != 1) {
            bundle.putInt(U, i12);
        }
        boolean z4 = this.v;
        if (z4) {
            bundle.putBoolean(V, z4);
        }
        boolean z5 = this.w;
        if (z5) {
            bundle.putBoolean(W, z5);
        }
        bd2 bd2Var3 = bd2.J;
        bd2 bd2Var4 = this.z;
        if (!bd2Var4.equals(bd2Var3)) {
            bundle.putBundle(e0, bd2Var4.c());
        }
        long j = i < 6 ? 0L : 5000L;
        long j2 = this.A;
        if (j2 != j) {
            bundle.putLong(f0, j2);
        }
        long j3 = i < 6 ? 0L : 15000L;
        long j4 = this.B;
        if (j4 != j3) {
            bundle.putLong(g0, j4);
        }
        long j5 = i >= 6 ? 3000L : 0L;
        long j6 = this.C;
        if (j6 != j5) {
            bundle.putLong(h0, j6);
        }
        mj4 mj4Var = mj4.b;
        mj4 mj4Var2 = this.D;
        if (!mj4Var2.equals(mj4Var)) {
            Bundle bundle8 = new Bundle();
            bundle8.putParcelableArrayList(mj4.c, xx.e(mj4Var2.a, new ca4(6)));
            bundle.putBundle(j0, bundle8);
        }
        jj4 jj4Var = jj4.C;
        jj4 jj4Var2 = this.E;
        if (!jj4Var2.equals(jj4Var)) {
            bundle.putBundle(i0, jj4Var2.c());
        }
        return bundle;
    }
}
