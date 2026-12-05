package defpackage;

import android.util.Pair;
import android.util.Size;
import androidx.camera.core.internal.compat.quirk.SoftwareJpegEncodingPreferredQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ks1 extends uv4 {
    public static final hs1 x = new hs1();
    public final int o;
    public final AtomicReference p;
    public final int q;
    public final vp3 r;
    public et3 s;
    public r74 t;
    public z84 u;
    public ft3 v;
    public final im0 w;

    public ks1(ls1 ls1Var) {
        super(ls1Var);
        this.p = new AtomicReference(null);
        this.q = -1;
        this.w = new im0(this);
        ls1 ls1Var2 = (ls1) this.f;
        pl plVar = ls1.S;
        if (ls1Var2.h(plVar)) {
            this.o = ((Integer) ls1Var2.e(plVar)).intValue();
        } else {
            this.o = 1;
        }
        ((Integer) ls1Var2.b(ls1.Y, 0)).getClass();
        this.r = new vp3((is1) ls1Var2.b(ls1.Z, null));
    }

    public static boolean E(int i, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Integer) ((Pair) it.next()).first).equals(Integer.valueOf(i))) {
                return true;
            }
        }
        return false;
    }

    public final void B(boolean z) {
        z84 z84Var;
        a96.a();
        ft3 ft3Var = this.v;
        if (ft3Var != null) {
            ft3Var.b();
            this.v = null;
        }
        r74 r74Var = this.t;
        if (r74Var != null) {
            r74Var.E();
            this.t = null;
        }
        if (z || (z84Var = this.u) == null) {
            return;
        }
        z84Var.b();
        this.u = null;
    }

    public final et3 C(String str, ls1 ls1Var, nm nmVar) {
        a96.a();
        Objects.toString(nmVar);
        Size size = nmVar.a;
        x20 x20VarB = b();
        Objects.requireNonNull(x20VarB);
        boolean z = !x20VarB.l();
        if (this.t != null) {
            n26.f(null, z);
            this.t.E();
        }
        if (((Boolean) this.f.b(ls1.a0, Boolean.FALSE)).booleanValue()) {
            b().g().y();
        }
        this.t = new r74(ls1Var, size, z);
        if (this.u == null) {
            this.u = new z84(this.w);
        }
        z84 z84Var = this.u;
        r74 r74Var = this.t;
        z84Var.getClass();
        a96.a();
        z84Var.S = r74Var;
        r74Var.getClass();
        a96.a();
        k65 k65Var = (k65) r74Var.T;
        k65Var.getClass();
        a96.a();
        n26.f("The ImageReader is not initialized.", ((m40) k65Var.S) != null);
        m40 m40Var = (m40) k65Var.S;
        synchronized (m40Var.T) {
            m40Var.W = z84Var;
        }
        r74 r74Var2 = this.t;
        et3 et3VarD = et3.d((ls1) r74Var2.S, nmVar.a);
        nl nlVar = (nl) r74Var2.V;
        it1 it1Var = nlVar.a;
        Objects.requireNonNull(it1Var);
        e01 e01Var = e01.d;
        qc0 qc0VarA = lm.a(it1Var);
        qc0VarA.W = e01Var;
        et3VarD.a.add(qc0VarA.b());
        it1 it1Var2 = nlVar.b;
        if (it1Var2 != null) {
            et3VarD.h = lm.a(it1Var2).b();
        }
        if (this.o == 2 && !nmVar.e) {
            c().e(et3VarD);
        }
        gg0 gg0Var = nmVar.d;
        if (gg0Var != null) {
            et3VarD.b.c(gg0Var);
        }
        ft3 ft3Var = this.v;
        if (ft3Var != null) {
            ft3Var.b();
        }
        ft3 ft3Var2 = new ft3(new tr1(this, 1));
        this.v = ft3Var2;
        et3VarD.f = ft3Var2;
        return et3VarD;
    }

    public final int D() {
        int iIntValue;
        synchronized (this.p) {
            iIntValue = this.q;
            if (iIntValue == -1) {
                iIntValue = ((Integer) ((ls1) this.f).b(ls1.T, 2)).intValue();
            }
        }
        return iIntValue;
    }

    @Override // defpackage.uv4
    public final xv4 e(boolean z, aw4 aw4Var) {
        x.getClass();
        ls1 ls1Var = hs1.a;
        gg0 gg0VarA = aw4Var.a(ls1Var.x(), this.o);
        if (z) {
            gg0VarA = gg0.t(gg0VarA, ls1Var);
        }
        if (gg0VarA == null) {
            return null;
        }
        return new ls1(mv2.d(((g10) j(gg0VarA)).S));
    }

    @Override // defpackage.uv4
    public final Set i() {
        HashSet hashSet = new HashSet();
        hashSet.add(4);
        return hashSet;
    }

    @Override // defpackage.uv4
    public final wv4 j(gg0 gg0Var) {
        return new g10(co2.k(gg0Var), 2);
    }

    @Override // defpackage.uv4
    public final void p() {
        n26.e(b(), "Attached camera cannot be null");
        if (D() == 3) {
            x20 x20VarB = b();
            if ((x20VarB != null ? x20VarB.n().e() : -1) != 0) {
                throw new IllegalArgumentException("Not a front camera despite setting FLASH_MODE_SCREEN in ImageCapture");
            }
        }
    }

    @Override // defpackage.uv4
    public final void q() {
        ej5.a("ImageCapture");
        synchronized (this.p) {
            try {
                if (this.p.get() == null) {
                    c().c(D());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        c().d(this.r);
    }

    @Override // defpackage.uv4
    public final xv4 r(v20 v20Var, wv4 wv4Var) {
        Object objE;
        Object objE2;
        Object objE3;
        if (v20Var.i().g(SoftwareJpegEncodingPreferredQuirk.class)) {
            Boolean bool = Boolean.FALSE;
            gg0 gg0VarA = wv4Var.a();
            pl plVar = ls1.X;
            Object objE4 = Boolean.TRUE;
            mv2 mv2Var = (mv2) gg0VarA;
            mv2Var.getClass();
            try {
                objE4 = mv2Var.e(plVar);
            } catch (IllegalArgumentException unused) {
            }
            if (bool.equals(objE4)) {
                ej5.h("ImageCapture");
            } else {
                ej5.f(4, ej5.g("ImageCapture"));
                ((co2) wv4Var.a()).m(ls1.X, Boolean.TRUE);
            }
        }
        gg0 gg0VarA2 = wv4Var.a();
        Boolean bool2 = Boolean.TRUE;
        pl plVar2 = ls1.X;
        Object objE5 = Boolean.FALSE;
        mv2 mv2Var2 = (mv2) gg0VarA2;
        mv2Var2.getClass();
        try {
            objE5 = mv2Var2.e(plVar2);
        } catch (IllegalArgumentException unused2) {
        }
        boolean zEquals = bool2.equals(objE5);
        Object objE6 = null;
        boolean z = false;
        if (zEquals) {
            if (b() != null) {
                b().g().y();
            }
            try {
                objE3 = mv2Var2.e(ls1.U);
            } catch (IllegalArgumentException unused3) {
                objE3 = null;
            }
            Integer num = (Integer) objE3;
            if (num == null || num.intValue() == 256) {
                z = true;
            } else {
                ej5.h("ImageCapture");
            }
            if (!z) {
                ej5.h("ImageCapture");
                ((co2) gg0VarA2).m(ls1.X, Boolean.FALSE);
            }
        }
        gg0 gg0VarA3 = wv4Var.a();
        pl plVar3 = ls1.U;
        mv2 mv2Var3 = (mv2) gg0VarA3;
        mv2Var3.getClass();
        try {
            objE = mv2Var3.e(plVar3);
        } catch (IllegalArgumentException unused4) {
            objE = null;
        }
        Integer num2 = (Integer) objE;
        if (num2 != null) {
            if (b() != null) {
                b().g().y();
            }
            ((co2) wv4Var.a()).m(ss1.l, Integer.valueOf(z ? 35 : num2.intValue()));
        } else {
            gg0 gg0VarA4 = wv4Var.a();
            pl plVar4 = ls1.V;
            mv2 mv2Var4 = (mv2) gg0VarA4;
            mv2Var4.getClass();
            try {
                objE2 = mv2Var4.e(plVar4);
            } catch (IllegalArgumentException unused5) {
                objE2 = null;
            }
            if (Objects.equals(objE2, 1)) {
                ((co2) wv4Var.a()).m(ss1.l, 4101);
                ((co2) wv4Var.a()).m(ss1.m, e01.c);
            } else if (z) {
                ((co2) wv4Var.a()).m(ss1.l, 35);
            } else {
                gg0 gg0VarA5 = wv4Var.a();
                pl plVar5 = us1.u;
                mv2 mv2Var5 = (mv2) gg0VarA5;
                mv2Var5.getClass();
                try {
                    objE6 = mv2Var5.e(plVar5);
                } catch (IllegalArgumentException unused6) {
                }
                List list = (List) objE6;
                if (list == null) {
                    ((co2) wv4Var.a()).m(ss1.l, 256);
                } else if (E(256, list)) {
                    ((co2) wv4Var.a()).m(ss1.l, 256);
                } else if (E(35, list)) {
                    ((co2) wv4Var.a()).m(ss1.l, 35);
                }
            }
        }
        return wv4Var.e();
    }

    @Override // defpackage.uv4
    public final void t() {
        vp3 vp3Var = this.r;
        vp3Var.b();
        vp3Var.a();
        z84 z84Var = this.u;
        if (z84Var != null) {
            z84Var.b();
        }
    }

    public final String toString() {
        return "ImageCapture:".concat(f());
    }

    @Override // defpackage.uv4
    public final nm u(gg0 gg0Var) {
        this.s.a(gg0Var);
        Object[] objArr = {this.s.c()};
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
        et3 et3VarC = C(d(), (ls1) this.f, nmVar);
        this.s = et3VarC;
        Object[] objArr = {et3VarC.c()};
        ArrayList arrayList = new ArrayList(1);
        Object obj = objArr[0];
        Objects.requireNonNull(obj);
        arrayList.add(obj);
        A(Collections.unmodifiableList(arrayList));
        m();
        return nmVar;
    }

    @Override // defpackage.uv4
    public final void w() {
        vp3 vp3Var = this.r;
        vp3Var.b();
        vp3Var.a();
        z84 z84Var = this.u;
        if (z84Var != null) {
            z84Var.b();
        }
        B(false);
        c().d(null);
    }
}
