package defpackage;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y32 implements ListIterator, a02 {
    public int S;
    public int U;
    public final w1 V;
    public final /* synthetic */ int R = 1;
    public int T = -1;

    public y32(a42 a42Var, int i) {
        this.V = a42Var;
        this.S = i;
        this.U = ((AbstractList) a42Var).modCount;
    }

    public void a() {
        if (((AbstractList) ((z32) this.V).V).modCount != this.U) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.R) {
            case 0:
                a();
                z32 z32Var = (z32) this.V;
                int i = this.S;
                this.S = i + 1;
                z32Var.add(i, obj);
                this.T = -1;
                this.U = ((AbstractList) z32Var).modCount;
                break;
            default:
                b();
                a42 a42Var = (a42) this.V;
                int i2 = this.S;
                this.S = i2 + 1;
                a42Var.add(i2, obj);
                this.T = -1;
                this.U = ((AbstractList) a42Var).modCount;
                break;
        }
    }

    public void b() {
        if (((AbstractList) ((a42) this.V)).modCount != this.U) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                return this.S < ((z32) this.V).T;
            default:
                return this.S < ((a42) this.V).S;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.R) {
            case 0:
                return this.S > 0;
            default:
                return this.S > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                a();
                int i = this.S;
                z32 z32Var = (z32) this.V;
                if (i >= z32Var.T) {
                    throw new NoSuchElementException();
                }
                this.S = i + 1;
                this.T = i;
                return z32Var.R[z32Var.S + i];
            default:
                b();
                int i2 = this.S;
                a42 a42Var = (a42) this.V;
                if (i2 >= a42Var.S) {
                    throw new NoSuchElementException();
                }
                this.S = i2 + 1;
                this.T = i2;
                return a42Var.R[i2];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.R) {
            case 0:
                a();
                int i = this.S;
                if (i <= 0) {
                    throw new NoSuchElementException();
                }
                int i2 = i - 1;
                this.S = i2;
                this.T = i2;
                z32 z32Var = (z32) this.V;
                return z32Var.R[z32Var.S + i2];
            default:
                b();
                int i3 = this.S;
                if (i3 <= 0) {
                    throw new NoSuchElementException();
                }
                int i4 = i3 - 1;
                this.S = i4;
                this.T = i4;
                return ((a42) this.V).R[i4];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.R) {
            case 0:
                i = this.S;
                break;
            default:
                i = this.S;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                z32 z32Var = (z32) this.V;
                a();
                int i = this.T;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                z32Var.e(i);
                this.S = this.T;
                this.T = -1;
                this.U = ((AbstractList) z32Var).modCount;
                return;
            default:
                a42 a42Var = (a42) this.V;
                b();
                int i2 = this.T;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                a42Var.e(i2);
                this.S = this.T;
                this.T = -1;
                this.U = ((AbstractList) a42Var).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.R) {
            case 0:
                a();
                int i = this.T;
                if (i == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((z32) this.V).set(i, obj);
                return;
            default:
                b();
                int i2 = this.T;
                if (i2 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((a42) this.V).set(i2, obj);
                return;
        }
    }

    public y32(z32 z32Var, int i) {
        this.V = z32Var;
        this.S = i;
        this.U = ((AbstractList) z32Var).modCount;
    }
}
