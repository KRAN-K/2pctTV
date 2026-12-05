package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sq2 implements Iterator {
    public rq2 R;
    public rq2 S;
    public rq2 T;
    public rq2 U;
    public rq2 V;
    public final Class W;

    public sq2(rq2 rq2Var, Class cls) {
        qw4.h(rq2Var);
        this.W = cls;
        if (cls.isInstance(rq2Var)) {
            this.S = rq2Var;
        }
        this.T = rq2Var;
        this.U = rq2Var;
        this.R = rq2Var;
        this.V = rq2Var.E();
    }

    public final void a() {
        rq2 rq2Var;
        if (this.S != null) {
            return;
        }
        if (this.V != null && this.T.R == null) {
            this.T = this.U;
        }
        rq2 rq2VarE = this.T;
        do {
            rq2Var = null;
            if (rq2VarE.n() > 0) {
                rq2VarE = rq2VarE.m(0);
            } else {
                rq2 rq2Var2 = this.R;
                rq2Var2.getClass();
                if (rq2Var2 == rq2VarE) {
                    rq2VarE = null;
                } else if (rq2VarE.y() != null) {
                    rq2VarE = rq2VarE.y();
                } else {
                    do {
                        rq2VarE = rq2VarE.E();
                        if (rq2VarE != null) {
                            rq2 rq2Var3 = this.R;
                            rq2Var3.getClass();
                            if (rq2Var3 == rq2VarE) {
                            }
                        }
                        this.S = rq2Var;
                    } while (rq2VarE.y() == null);
                    rq2VarE = rq2VarE.y();
                }
            }
            if (rq2VarE == null) {
            }
            this.S = rq2Var;
        } while (!this.W.isInstance(rq2VarE));
        rq2Var = rq2VarE;
        this.S = rq2Var;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        a();
        return this.S != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        a();
        rq2 rq2Var = this.S;
        if (rq2Var == null) {
            throw new NoSuchElementException();
        }
        this.U = this.T;
        this.T = rq2Var;
        this.V = rq2Var.E();
        this.S = null;
        return rq2Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.T.H();
    }
}
