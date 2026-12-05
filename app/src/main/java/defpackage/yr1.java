package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Range;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.OnePixelShiftQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class yr1 extends uv4 {
    public static final wr1 u = new wr1();
    public final bs1 o;
    public final Object p;
    public ap3 q;
    public et3 r;
    public it1 s;
    public ft3 t;

    public yr1(ds1 ds1Var) {
        super(ds1Var);
        this.p = new Object();
        if (((Integer) ((ds1) this.f).b(ds1.S, 0)).intValue() == 1) {
            this.o = new cs1();
        } else {
            this.o = new gs1((Executor) ds1Var.b(va4.E, a66.b()));
        }
        this.o.U = C();
        this.o.V = ((Boolean) ((ds1) this.f).b(ds1.X, Boolean.FALSE)).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x008b  */
    public final et3 B(ds1 ds1Var, nm nmVar) {
        boolean z;
        a96.a();
        Size size = nmVar.a;
        Executor executor = (Executor) ds1Var.b(va4.E, a66.b());
        executor.getClass();
        boolean z2 = true;
        int iIntValue = ((Integer) ((ds1) this.f).b(ds1.S, 0)).intValue() == 1 ? ((Integer) ((ds1) this.f).b(ds1.T, 6)).intValue() : 4;
        if (ds1Var.b(ds1.U, null) != null) {
            throw new ClassCastException();
        }
        m40 m40Var = new m40(xv1.h(size.getWidth(), size.getHeight(), this.f.p(), iIntValue));
        if (b() != null) {
            x20 x20VarB = b();
            if (!((Boolean) ((ds1) this.f).b(ds1.X, Boolean.FALSE)).booleanValue() || g(x20VarB, false) % 180 == 0) {
                z = false;
            } else {
                z = true;
            }
        } else {
            z = false;
        }
        int height = z ? size.getHeight() : size.getWidth();
        int width = z ? size.getWidth() : size.getHeight();
        int i = C() == 2 ? 1 : 35;
        boolean z3 = this.f.p() == 35 && C() == 2;
        if (this.f.p() != 35 || ((b() == null || g(b(), false) == 0) && !Boolean.TRUE.equals((Boolean) ((ds1) this.f).b(ds1.W, null)))) {
            z2 = false;
        }
        m40 m40Var2 = (z3 || z2) ? new m40(xv1.h(height, width, i, m40Var.M())) : null;
        if (m40Var2 != null) {
            bs1 bs1Var = this.o;
            synchronized (bs1Var.i0) {
                bs1Var.Y = m40Var2;
            }
        }
        x20 x20VarB2 = b();
        if (x20VarB2 != null) {
            this.o.S = g(x20VarB2, false);
        }
        m40Var.E(this.o, executor);
        et3 et3VarD = et3.d(ds1Var, nmVar.a);
        gg0 gg0Var = nmVar.d;
        if (gg0Var != null) {
            et3VarD.b.c(gg0Var);
        }
        it1 it1Var = this.s;
        if (it1Var != null) {
            it1Var.a();
        }
        it1 it1Var2 = new it1(m40Var.getSurface(), size, this.f.p());
        this.s = it1Var2;
        di5.f(it1Var2.e).a(new mz0(m40Var, m40Var2, 5), a66.d());
        Range range = nmVar.c;
        m40 m40Var3 = et3VarD.b;
        m40Var3.getClass();
        ((co2) m40Var3.U).m(n40.j, range);
        et3VarD.b(this.s, nmVar.b, -1);
        ft3 ft3Var = this.t;
        if (ft3Var != null) {
            ft3Var.b();
        }
        ft3 ft3Var2 = new ft3(new tr1(this, 0));
        this.t = ft3Var2;
        et3VarD.f = ft3Var2;
        return et3VarD;
    }

    public final int C() {
        return ((Integer) ((ds1) this.f).b(ds1.V, 1)).intValue();
    }

    @Override // defpackage.uv4
    public final xv4 e(boolean z, aw4 aw4Var) {
        u.getClass();
        ds1 ds1Var = wr1.a;
        gg0 gg0VarA = aw4Var.a(ds1Var.x(), 1);
        if (z) {
            gg0VarA = gg0.t(gg0VarA, ds1Var);
        }
        if (gg0VarA == null) {
            return null;
        }
        return new ds1(mv2.d(((g10) j(gg0VarA)).S));
    }

    @Override // defpackage.uv4
    public final wv4 j(gg0 gg0Var) {
        return new g10(co2.k(gg0Var), 1);
    }

    @Override // defpackage.uv4
    public final void p() {
        this.o.j0 = true;
    }

    @Override // defpackage.uv4
    public final xv4 r(v20 v20Var, wv4 wv4Var) {
        Boolean bool = (Boolean) ((ds1) this.f).b(ds1.W, null);
        boolean zG = v20Var.i().g(OnePixelShiftQuirk.class);
        bs1 bs1Var = this.o;
        if (bool != null) {
            zG = bool.booleanValue();
        }
        bs1Var.W = zG;
        synchronized (this.p) {
        }
        return wv4Var.e();
    }

    public final String toString() {
        return "ImageAnalysis:".concat(f());
    }

    @Override // defpackage.uv4
    public final nm u(gg0 gg0Var) {
        this.r.a(gg0Var);
        Object[] objArr = {this.r.c()};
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
        ds1 ds1Var = (ds1) this.f;
        d();
        et3 et3VarB = B(ds1Var, nmVar);
        this.r = et3VarB;
        Object[] objArr = {et3VarB.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        A(Collections.unmodifiableList(arrayList));
        return nmVar;
    }

    @Override // defpackage.uv4
    public final void w() {
        a96.a();
        ft3 ft3Var = this.t;
        if (ft3Var != null) {
            ft3Var.b();
            this.t = null;
        }
        it1 it1Var = this.s;
        if (it1Var != null) {
            it1Var.a();
            this.s = null;
        }
        bs1 bs1Var = this.o;
        bs1Var.j0 = false;
        bs1Var.c();
    }

    @Override // defpackage.uv4
    public final void x(Matrix matrix) {
        super.x(matrix);
        bs1 bs1Var = this.o;
        synchronized (bs1Var.i0) {
            bs1Var.c0 = matrix;
            bs1Var.d0 = new Matrix(bs1Var.c0);
        }
    }

    @Override // defpackage.uv4
    public final void y(Rect rect) {
        this.i = rect;
        bs1 bs1Var = this.o;
        synchronized (bs1Var.i0) {
            bs1Var.a0 = rect;
            bs1Var.b0 = new Rect(bs1Var.a0);
        }
    }
}
