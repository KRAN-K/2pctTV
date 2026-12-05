package defpackage;

import android.util.ArrayMap;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class m40 implements zs1 {
    public int R;
    public boolean S;
    public final Object T;
    public Object U;
    public final Object V;
    public Object W;
    public Object X;

    public m40(zs1 zs1Var) {
        this.T = new Object();
        this.R = 0;
        this.S = false;
        this.X = new es1(this, 1);
        this.U = zs1Var;
        this.V = zs1Var.getSurface();
    }

    @Override // defpackage.zs1
    public void E(ys1 ys1Var, Executor executor) {
        synchronized (this.T) {
            ((zs1) this.U).E(new p00(this, ys1Var, 25), executor);
        }
    }

    @Override // defpackage.zs1
    public int M() {
        int iM;
        synchronized (this.T) {
            iM = ((zs1) this.U).M();
        }
        return iM;
    }

    @Override // defpackage.zs1
    public ws1 P() {
        fs1 fs1Var;
        synchronized (this.T) {
            ws1 ws1VarP = ((zs1) this.U).P();
            if (ws1VarP != null) {
                this.R++;
                fs1Var = new fs1(ws1VarP);
                fs1Var.a((es1) this.X);
            } else {
                fs1Var = null;
            }
        }
        return fs1Var;
    }

    public void a(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            b((m10) it.next());
        }
    }

    public void b(m10 m10Var) {
        ArrayList arrayList = (ArrayList) this.V;
        if (arrayList.contains(m10Var)) {
            return;
        }
        arrayList.add(m10Var);
    }

    public void c(gg0 gg0Var) {
        for (pl plVar : gg0Var.c()) {
            co2 co2Var = (co2) this.U;
            co2Var.getClass();
            try {
                co2Var.e(plVar);
            } catch (IllegalArgumentException unused) {
            }
            ((co2) this.U).l(plVar, gg0Var.i(plVar), gg0Var.e(plVar));
        }
    }

    @Override // defpackage.zs1
    public void close() {
        synchronized (this.T) {
            try {
                Surface surface = (Surface) this.V;
                if (surface != null) {
                    surface.release();
                }
                ((zs1) this.U).close();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public n40 d() {
        ArrayList arrayList = new ArrayList((HashSet) this.T);
        mv2 mv2VarD = mv2.d((co2) this.U);
        int i = this.R;
        ArrayList arrayList2 = new ArrayList((ArrayList) this.V);
        boolean z = this.S;
        fo2 fo2Var = (fo2) this.W;
        x84 x84Var = x84.b;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : fo2Var.a.keySet()) {
            arrayMap.put(str, fo2Var.a.get(str));
        }
        return new n40(arrayList, mv2VarD, i, arrayList2, z, new x84(arrayMap), (s10) this.X);
    }

    public void e() {
        synchronized (this.T) {
            try {
                this.S = true;
                ((zs1) this.U).n();
                if (this.R == 0) {
                    close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.zs1
    public int getHeight() {
        int height;
        synchronized (this.T) {
            height = ((zs1) this.U).getHeight();
        }
        return height;
    }

    @Override // defpackage.zs1
    public Surface getSurface() {
        Surface surface;
        synchronized (this.T) {
            surface = ((zs1) this.U).getSurface();
        }
        return surface;
    }

    @Override // defpackage.zs1
    public int getWidth() {
        int width;
        synchronized (this.T) {
            width = ((zs1) this.U).getWidth();
        }
        return width;
    }

    @Override // defpackage.zs1
    public ws1 h() {
        fs1 fs1Var;
        synchronized (this.T) {
            ws1 ws1VarH = ((zs1) this.U).h();
            if (ws1VarH != null) {
                this.R++;
                fs1Var = new fs1(ws1VarH);
                fs1Var.a((es1) this.X);
            } else {
                fs1Var = null;
            }
        }
        return fs1Var;
    }

    @Override // defpackage.zs1
    public int i() {
        int i;
        synchronized (this.T) {
            i = ((zs1) this.U).i();
        }
        return i;
    }

    @Override // defpackage.zs1
    public void n() {
        synchronized (this.T) {
            ((zs1) this.U).n();
        }
    }

    public m40() {
        this.T = new HashSet();
        this.U = co2.j();
        this.R = -1;
        this.V = new ArrayList();
        this.S = false;
        this.W = fo2.a();
    }

    public m40(n40 n40Var) {
        HashSet hashSet = new HashSet();
        this.T = hashSet;
        this.U = co2.j();
        this.R = -1;
        ArrayList arrayList = new ArrayList();
        this.V = arrayList;
        this.S = false;
        this.W = fo2.a();
        hashSet.addAll(n40Var.a);
        this.U = co2.k(n40Var.b);
        this.R = n40Var.c;
        arrayList.addAll(n40Var.d);
        this.S = n40Var.e;
        x84 x84Var = n40Var.f;
        ArrayMap arrayMap = new ArrayMap();
        for (String str : x84Var.a.keySet()) {
            arrayMap.put(str, x84Var.a.get(str));
        }
        this.W = new fo2(arrayMap);
    }
}
