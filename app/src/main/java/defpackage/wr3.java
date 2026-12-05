package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class wr3 extends xr3 implements Iterator, qj0, a02 {
    public int R;
    public Object S;
    public Iterator T;
    public qj0 U;

    @Override // defpackage.xr3
    public final void b(Object obj, cm3 cm3Var) {
        this.S = obj;
        this.R = 3;
        this.U = cm3Var;
        tk0 tk0Var = tk0.R;
    }

    public final RuntimeException d() {
        int i = this.R;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.R);
    }

    @Override // defpackage.qj0
    public final kk0 getContext() {
        return h21.R;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.R;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw d();
                }
                Iterator it = this.T;
                xv1.c(it);
                if (it.hasNext()) {
                    this.R = 2;
                    return true;
                }
                this.T = null;
            }
            this.R = 5;
            qj0 qj0Var = this.U;
            xv1.c(qj0Var);
            this.U = null;
            qj0Var.resumeWith(pu4.a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.R;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i == 2) {
            this.R = 1;
            Iterator it = this.T;
            xv1.c(it);
            return it.next();
        }
        if (i != 3) {
            throw d();
        }
        this.R = 0;
        Object obj = this.S;
        this.S = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.qj0
    public final void resumeWith(Object obj) {
        o56.d(obj);
        this.R = 4;
    }
}
