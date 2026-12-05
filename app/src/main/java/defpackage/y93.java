package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y93 extends uv4 {
    public static final w93 v = new w93();
    public static final zj1 w = a66.d();
    public x93 o;
    public Executor p;
    public et3 q;
    public it1 r;
    public k54 s;
    public r54 t;
    public ft3 u;

    public final void B() {
        ft3 ft3Var = this.u;
        if (ft3Var != null) {
            ft3Var.b();
            this.u = null;
        }
        it1 it1Var = this.r;
        if (it1Var != null) {
            it1Var.a();
            this.r = null;
        }
        k54 k54Var = this.s;
        if (k54Var != null) {
            k54Var.b();
            this.s = null;
        }
        this.t = null;
    }

    public final void C(x93 x93Var) {
        a96.a();
        if (x93Var == null) {
            this.o = null;
            this.c = 2;
            o();
            return;
        }
        this.o = x93Var;
        this.p = w;
        nm nmVar = this.g;
        if ((nmVar != null ? nmVar.a : null) != null) {
            D((z93) this.f, nmVar);
            n();
        }
        m();
    }

    public final void D(z93 z93Var, nm nmVar) {
        a96.a();
        x20 x20VarB = b();
        Objects.requireNonNull(x20VarB);
        B();
        n26.f(null, this.s == null);
        Matrix matrix = this.j;
        boolean zL = x20VarB.l();
        Size size = nmVar.a;
        Rect rect = this.i;
        if (rect == null) {
            rect = size != null ? new Rect(0, 0, size.getWidth(), size.getHeight()) : null;
        }
        Objects.requireNonNull(rect);
        int iG = g(x20VarB, k(x20VarB));
        us1 us1Var = (us1) this.f;
        pl plVar = us1.p;
        k54 k54Var = new k54(1, 34, nmVar, matrix, zL, rect, iG, ((Integer) us1Var.b(plVar, -1)).intValue(), x20VarB.l() && k(x20VarB));
        this.s = k54Var;
        j73 j73Var = new j73(this, 1);
        a96.a();
        k54Var.a();
        k54Var.m.add(j73Var);
        r54 r54VarC = this.s.c(x20VarB, true);
        this.t = r54VarC;
        this.r = r54VarC.k;
        if (this.o != null) {
            x20 x20VarB2 = b();
            k54 k54Var2 = this.s;
            if (x20VarB2 != null && k54Var2 != null) {
                a96.d(new vv(k54Var2, g(x20VarB2, k(x20VarB2)), ((Integer) ((us1) this.f).b(plVar, -1)).intValue(), 1));
            }
            x93 x93Var = this.o;
            x93Var.getClass();
            r54 r54Var = this.t;
            r54Var.getClass();
            this.p.execute(new mz0(x93Var, r54Var, 22));
        }
        et3 et3VarD = et3.d(z93Var, nmVar.a);
        m40 m40Var = et3VarD.b;
        Range range = nmVar.c;
        m40Var.getClass();
        ((co2) m40Var.U).m(n40.j, range);
        int iB = z93Var.B();
        if (iB != 0) {
            m40Var.getClass();
            if (iB != 0) {
                ((co2) m40Var.U).m(xv4.O, Integer.valueOf(iB));
            }
        }
        gg0 gg0Var = nmVar.d;
        if (gg0Var != null) {
            m40Var.c(gg0Var);
        }
        if (this.o != null) {
            et3VarD.b(this.r, nmVar.b, ((Integer) ((us1) this.f).b(us1.q, -1)).intValue());
        }
        ft3 ft3Var = this.u;
        if (ft3Var != null) {
            ft3Var.b();
        }
        ft3 ft3Var2 = new ft3(new tr1(this, 3));
        this.u = ft3Var2;
        et3VarD.f = ft3Var2;
        this.q = et3VarD;
        Object[] objArr = {et3VarD.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        A(Collections.unmodifiableList(arrayList));
    }

    @Override // defpackage.uv4
    public final xv4 e(boolean z, aw4 aw4Var) {
        v.getClass();
        z93 z93Var = w93.a;
        gg0 gg0VarA = aw4Var.a(z93Var.x(), 1);
        if (z) {
            gg0VarA = gg0.t(gg0VarA, z93Var);
        }
        if (gg0VarA == null) {
            return null;
        }
        return new z93(mv2.d(((g10) j(gg0VarA)).S));
    }

    @Override // defpackage.uv4
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(1);
        return hashSet;
    }

    @Override // defpackage.uv4
    public final wv4 j(gg0 gg0Var) {
        return new g10(co2.k(gg0Var), 3);
    }

    @Override // defpackage.uv4
    public final xv4 r(v20 v20Var, wv4 wv4Var) {
        ((co2) wv4Var.a()).m(ss1.l, 34);
        return wv4Var.e();
    }

    public final String toString() {
        return "Preview:".concat(f());
    }

    @Override // defpackage.uv4
    public final nm u(gg0 gg0Var) {
        this.q.a(gg0Var);
        Object[] objArr = {this.q.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        A(Collections.unmodifiableList(arrayList));
        qc0 qc0VarA = this.g.a();
        qc0VarA.V = gg0Var;
        return qc0VarA.c();
    }

    @Override // defpackage.uv4
    public final nm v(nm nmVar, nm nmVar2) {
        D((z93) this.f, nmVar);
        return nmVar;
    }

    @Override // defpackage.uv4
    public final void w() {
        B();
    }

    @Override // defpackage.uv4
    public final void y(Rect rect) {
        this.i = rect;
        x20 x20VarB = b();
        k54 k54Var = this.s;
        if (x20VarB == null || k54Var == null) {
            return;
        }
        a96.d(new vv(k54Var, g(x20VarB, k(x20VarB)), ((Integer) ((us1) this.f).b(us1.p, -1)).intValue(), 1));
    }
}
