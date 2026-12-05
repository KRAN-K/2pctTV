package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jk1 implements Iterator {
    public int R;
    public int S;
    public int T;
    public int U;
    public final /* synthetic */ kk1 V;

    public jk1(kk1 kk1Var) {
        this.V = kk1Var;
        lk1 lk1Var = kk1Var.R;
        this.R = lk1Var.Z;
        this.S = -1;
        this.T = lk1Var.U;
        this.U = lk1Var.T;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.V.R.U == this.T) {
            return this.R != -2 && this.U > 0;
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.R;
        kk1 kk1Var = this.V;
        Object objD = kk1Var.d(i);
        int i2 = this.R;
        this.S = i2;
        this.R = kk1Var.R.c0[i2];
        this.U--;
        return objD;
    }

    @Override // java.util.Iterator
    public final void remove() {
        kk1 kk1Var = this.V;
        lk1 lk1Var = kk1Var.R;
        if (lk1Var.U != this.T) {
            throw new ConcurrentModificationException();
        }
        int i = this.S;
        if (!(i != -1)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        lk1Var.p(i, xc6.e(lk1Var.R[i]));
        int i2 = this.R;
        lk1 lk1Var2 = kk1Var.R;
        if (i2 == lk1Var2.T) {
            this.R = this.S;
        }
        this.S = -1;
        this.T = lk1Var2.U;
    }
}
