package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class y00 extends bo2 {
    public go3 l = new go3();
    public k52 m;
    public final jl n;

    public y00(jl jlVar) {
        this.n = jlVar;
    }

    @Override // defpackage.k52
    public final Object c() {
        k52 k52Var = this.m;
        return k52Var == null ? this.n : k52Var.c();
    }

    @Override // defpackage.k52
    public final void e() {
        Iterator it = this.l.iterator();
        while (true) {
            co3 co3Var = (co3) it;
            if (!co3Var.hasNext()) {
                return;
            } else {
                ((uj2) ((Map.Entry) co3Var.next()).getValue()).a();
            }
        }
    }

    @Override // defpackage.k52
    public final void f() {
        Iterator it = this.l.iterator();
        while (true) {
            co3 co3Var = (co3) it;
            if (!co3Var.hasNext()) {
                return;
            }
            uj2 uj2Var = (uj2) ((Map.Entry) co3Var.next()).getValue();
            uj2Var.R.g(uj2Var);
        }
    }

    public final void j(bo2 bo2Var) {
        Object obj;
        uj2 uj2Var;
        go3 go3Var = this.l;
        k52 k52Var = this.m;
        if (k52Var != null && (uj2Var = (uj2) go3Var.e(k52Var)) != null) {
            uj2Var.R.g(uj2Var);
        }
        this.m = bo2Var;
        l7 l7Var = new l7(this, 3);
        if (bo2Var == null) {
            throw new NullPointerException("source cannot be null");
        }
        uj2 uj2Var2 = new uj2(bo2Var, l7Var);
        do3 do3VarD = go3Var.d(bo2Var);
        if (do3VarD != null) {
            obj = do3VarD.S;
        } else {
            do3 do3Var = new do3(bo2Var, uj2Var2);
            go3Var.U++;
            do3 do3Var2 = go3Var.S;
            if (do3Var2 == null) {
                go3Var.R = do3Var;
                go3Var.S = do3Var;
            } else {
                do3Var2.T = do3Var;
                do3Var.U = do3Var2;
                go3Var.S = do3Var;
            }
            obj = null;
        }
        uj2 uj2Var3 = (uj2) obj;
        if (uj2Var3 != null && uj2Var3.S != l7Var) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (uj2Var3 == null && this.c > 0) {
            uj2Var2.a();
        }
    }
}
