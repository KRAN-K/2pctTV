package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bl3 implements sm0, pm0 {
    public final wn0 R;
    public final un0 S;
    public int T;
    public int U = -1;
    public h02 V;
    public List W;
    public int X;
    public volatile gm2 Y;
    public File Z;
    public cl3 a0;

    public bl3(un0 un0Var, wn0 wn0Var) {
        this.S = un0Var;
        this.R = wn0Var;
    }

    @Override // defpackage.sm0
    public final boolean a() {
        List list;
        boolean z;
        List list2;
        boolean z2;
        ArrayList arrayListS;
        ArrayList arrayListA = this.S.a();
        if (arrayListA.isEmpty()) {
            return false;
        }
        un0 un0Var = this.S;
        m41 m41Var = un0Var.c.b;
        Class<?> cls = un0Var.d.getClass();
        Class cls2 = un0Var.g;
        Class cls3 = un0Var.k;
        v06 v06Var = (v06) m41Var.h;
        nn2 nn2Var = (nn2) ((AtomicReference) v06Var.S).getAndSet(null);
        if (nn2Var == null) {
            nn2Var = new nn2(cls, cls2, cls3);
        } else {
            nn2Var.a = cls;
            nn2Var.b = cls2;
            nn2Var.c = cls3;
        }
        synchronized (((tg) v06Var.T)) {
            list = (List) ((tg) v06Var.T).getOrDefault(nn2Var, null);
        }
        ((AtomicReference) v06Var.S).set(nn2Var);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            sp5 sp5Var = (sp5) m41Var.a;
            synchronized (sp5Var) {
                arrayListS = ((r74) sp5Var.R).S(cls);
            }
            int size = arrayListS.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListS.get(i);
                i++;
                ArrayList arrayListO = ((v06) m41Var.c).o((Class) obj, cls2);
                int size2 = arrayListO.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayListO.get(i2);
                    i2++;
                    Class cls4 = (Class) obj2;
                    if (!((m31) m41Var.f).h(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                        arrayList.add(cls4);
                    }
                }
            }
            z = false;
            v06 v06Var2 = (v06) m41Var.h;
            List listUnmodifiableList = Collections.unmodifiableList(arrayList);
            synchronized (((tg) v06Var2.T)) {
                ((tg) v06Var2.T).put(new nn2(cls, cls2, cls3), listUnmodifiableList);
            }
            list2 = arrayList;
        } else {
            z = false;
            list2 = list;
        }
        if (list2.isEmpty()) {
            if (File.class.equals(this.S.k)) {
                return z;
            }
            throw new IllegalStateException("Failed to find any load path from " + this.S.d.getClass() + " to " + this.S.k);
        }
        while (true) {
            List list3 = this.W;
            if (list3 != null && this.X < list3.size()) {
                this.Y = null;
                while (!z && this.X < this.W.size()) {
                    List list4 = this.W;
                    int i3 = this.X;
                    this.X = i3 + 1;
                    hm2 hm2Var = (hm2) list4.get(i3);
                    File file = this.Z;
                    un0 un0Var2 = this.S;
                    this.Y = hm2Var.b(file, un0Var2.e, un0Var2.f, un0Var2.i);
                    if (this.Y != null && this.S.c(this.Y.c.a()) != null) {
                        this.Y.c.d(this.S.o, this);
                        z = true;
                    }
                }
                return z;
            }
            int i4 = this.U + 1;
            this.U = i4;
            if (i4 >= list2.size()) {
                int i5 = this.T + 1;
                this.T = i5;
                if (i5 >= arrayListA.size()) {
                    return z;
                }
                this.U = z ? 1 : 0;
            }
            h02 h02Var = (h02) arrayListA.get(this.T);
            Class cls5 = (Class) list2.get(this.U);
            rj4 rj4VarE = this.S.e(cls5);
            un0 un0Var3 = this.S;
            this.a0 = new cl3(un0Var3.c.a, h02Var, un0Var3.n, un0Var3.e, un0Var3.f, rj4VarE, cls5, un0Var3.i);
            File fileI = un0Var3.h.b().i(this.a0);
            this.Z = fileI;
            if (fileI != null) {
                this.V = h02Var;
                this.W = this.S.c.b.f(fileI);
                z2 = false;
                this.X = 0;
            } else {
                z2 = false;
            }
            z = z2;
        }
    }

    @Override // defpackage.sm0
    public final void cancel() {
        gm2 gm2Var = this.Y;
        if (gm2Var != null) {
            gm2Var.c.cancel();
        }
    }

    @Override // defpackage.pm0
    public final void f(Exception exc) {
        this.R.c(this.a0, exc, this.Y.c, 4);
    }

    @Override // defpackage.pm0
    public final void g(Object obj) {
        this.R.b(this.V, obj, this.Y.c, 4, this.a0);
    }
}
