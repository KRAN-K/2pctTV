package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pi implements Iterator {
    public final /* synthetic */ int R;
    public int S;
    public int T;
    public final /* synthetic */ Iterable U;

    public pi(va5 va5Var) {
        this.R = 1;
        this.U = va5Var;
        this.S = 0;
        this.T = va5Var.f();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                qi qiVar = (qi) this.U;
                if (qiVar.R != this.S) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
                while (true) {
                    int i = this.T;
                    if (i < qiVar.R && qi.q(qiVar.S[i])) {
                        this.T++;
                    }
                }
                return this.T < qiVar.R;
            case 1:
                return this.S < this.T;
            case 2:
                return this.S < this.T;
            default:
                return this.S < this.T;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                qi qiVar = (qi) this.U;
                int i = qiVar.R;
                if (i != this.S) {
                    throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
                }
                int i2 = this.T;
                if (i2 >= i) {
                    throw new NoSuchElementException();
                }
                oi oiVar = new oi(qiVar.S[i2], (String) qiVar.T[this.T], qiVar);
                this.T++;
                return oiVar;
            case 1:
                int i3 = this.S;
                if (i3 >= this.T) {
                    throw new NoSuchElementException();
                }
                this.S = i3 + 1;
                return Byte.valueOf(((va5) this.U).e(i3));
            case 2:
                int i4 = this.S;
                if (i4 >= this.T) {
                    throw new NoSuchElementException();
                }
                this.S = i4 + 1;
                return Byte.valueOf(((rj5) this.U).e(i4));
            default:
                int i5 = this.S;
                if (i5 >= this.T) {
                    throw new NoSuchElementException();
                }
                this.S = i5 + 1;
                return Byte.valueOf(((we6) this.U).e(i5));
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                qi qiVar = (qi) this.U;
                int i = this.T - 1;
                this.T = i;
                qiVar.s(i);
                this.S--;
                return;
            case 1:
                throw new UnsupportedOperationException();
            case 2:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public pi(rj5 rj5Var) {
        this.R = 2;
        this.U = rj5Var;
        this.S = 0;
        this.T = rj5Var.f();
    }

    public pi(we6 we6Var) {
        this.R = 3;
        this.U = we6Var;
        this.S = 0;
        this.T = we6Var.f();
    }

    public pi(qi qiVar) {
        this.R = 0;
        this.U = qiVar;
        this.S = qiVar.R;
        this.T = 0;
    }
}
