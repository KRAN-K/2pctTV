package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class uv4 {
    public xv4 d;
    public final Object e;
    public xv4 f;
    public nm g;
    public xv4 h;
    public Rect i;
    public x20 k;
    public x20 l;
    public final HashSet a = new HashSet();
    public final Object b = new Object();
    public int c = 2;
    public Matrix j = new Matrix();
    public it3 m = it3.a();
    public it3 n = it3.a();

    public uv4(xv4 xv4Var) {
        this.e = xv4Var;
        this.f = xv4Var;
    }

    public final void A(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.m = (it3) list.get(0);
        if (list.size() > 1) {
            this.n = (it3) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (zs0 zs0Var : ((it3) it.next()).b()) {
                if (zs0Var.j == null) {
                    zs0Var.j = getClass();
                }
            }
        }
    }

    public final void a(x20 x20Var, x20 x20Var2, xv4 xv4Var, xv4 xv4Var2) {
        synchronized (this.b) {
            this.k = x20Var;
            this.l = x20Var2;
            this.a.add(x20Var);
            if (x20Var2 != null) {
                this.a.add(x20Var2);
            }
        }
        this.d = xv4Var;
        this.h = xv4Var2;
        this.f = l(x20Var.n(), this.d, this.h);
        p();
    }

    public final x20 b() {
        x20 x20Var;
        synchronized (this.b) {
            x20Var = this.k;
        }
        return x20Var;
    }

    public final k20 c() {
        synchronized (this.b) {
            try {
                x20 x20Var = this.k;
                if (x20Var == null) {
                    return k20.a;
                }
                return x20Var.f();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final String d() {
        x20 x20VarB = b();
        n26.e(x20VarB, "No camera attached to use case: " + this);
        return x20VarB.n().b();
    }

    public abstract xv4 e(boolean z, aw4 aw4Var);

    public final String f() {
        String str = (String) this.f.b(c94.C, "<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(str);
        return str;
    }

    public final int g(x20 x20Var, boolean z) {
        int iG = x20Var.n().g(((us1) this.f).w());
        return (x20Var.l() || !z) ? iG : qj4.f(-iG);
    }

    public final x20 h() {
        x20 x20Var;
        synchronized (this.b) {
            x20Var = this.l;
        }
        return x20Var;
    }

    public Set i() {
        return Collections.EMPTY_SET;
    }

    public abstract wv4 j(gg0 gg0Var);

    public final boolean k(x20 x20Var) {
        int iIntValue = ((Integer) ((us1) this.f).b(us1.q, -1)).intValue();
        if (iIntValue == -1 || iIntValue == 0) {
            return false;
        }
        if (iIntValue == 1) {
            return true;
        }
        if (iIntValue == 2) {
            return x20Var.n().e() == 0;
        }
        throw new AssertionError(cd2.l(iIntValue, "Unknown mirrorMode: "));
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [gg0, java.lang.Object, zf3] */
    public final xv4 l(v20 v20Var, xv4 xv4Var, xv4 xv4Var2) {
        co2 co2VarJ;
        if (xv4Var2 != null) {
            co2VarJ = co2.k(xv4Var2);
            co2VarJ.R.remove(c94.C);
        } else {
            co2VarJ = co2.j();
        }
        TreeMap treeMap = co2VarJ.R;
        pl plVar = us1.n;
        ?? r2 = this.e;
        if (r2.h(plVar) || r2.h(us1.r)) {
            pl plVar2 = us1.v;
            if (treeMap.containsKey(plVar2)) {
                treeMap.remove(plVar2);
            }
        }
        pl plVar3 = us1.v;
        if (r2.h(plVar3)) {
            pl plVar4 = us1.t;
            if (treeMap.containsKey(plVar4) && ((vk3) r2.e(plVar3)).b != null) {
                treeMap.remove(plVar4);
            }
        }
        Iterator it = r2.c().iterator();
        while (it.hasNext()) {
            gg0.r(co2VarJ, co2VarJ, r2, (pl) it.next());
        }
        if (xv4Var != null) {
            for (pl plVar5 : xv4Var.c()) {
                if (!plVar5.a.equals(c94.C.a)) {
                    gg0.r(co2VarJ, co2VarJ, xv4Var, plVar5);
                }
            }
        }
        if (treeMap.containsKey(us1.r)) {
            pl plVar6 = us1.n;
            if (treeMap.containsKey(plVar6)) {
                treeMap.remove(plVar6);
            }
        }
        pl plVar7 = us1.v;
        if (treeMap.containsKey(plVar7)) {
            ((vk3) co2VarJ.e(plVar7)).getClass();
        }
        return r(v20Var, j(co2VarJ));
    }

    public final void m() {
        this.c = 1;
        o();
    }

    public final void n() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((tv4) it.next()).b(this);
        }
    }

    public final void o() {
        int iB = t00.B(this.c);
        HashSet hashSet = this.a;
        if (iB == 0) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                ((tv4) it.next()).d(this);
            }
        } else {
            if (iB != 1) {
                return;
            }
            Iterator it2 = hashSet.iterator();
            while (it2.hasNext()) {
                ((tv4) it2.next()).o(this);
            }
        }
    }

    public abstract xv4 r(v20 v20Var, wv4 wv4Var);

    public abstract nm u(gg0 gg0Var);

    public abstract nm v(nm nmVar, nm nmVar2);

    public abstract void w();

    public void x(Matrix matrix) {
        this.j = new Matrix(matrix);
    }

    public void y(Rect rect) {
        this.i = rect;
    }

    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Object, xv4] */
    public final void z(x20 x20Var) {
        w();
        synchronized (this.b) {
            try {
                x20 x20Var2 = this.k;
                if (x20Var == x20Var2) {
                    this.a.remove(x20Var2);
                    this.k = null;
                }
                x20 x20Var3 = this.l;
                if (x20Var == x20Var3) {
                    this.a.remove(x20Var3);
                    this.l = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = null;
        this.i = null;
        this.f = this.e;
        this.d = null;
        this.h = null;
    }

    public void p() {
    }

    public void q() {
    }

    public void s() {
    }

    public void t() {
    }
}
