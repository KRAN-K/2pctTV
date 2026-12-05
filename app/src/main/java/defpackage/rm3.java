package defpackage;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rm3 implements ListIterator, a02 {
    public final /* synthetic */ int R = 0;
    public final ListIterator S;
    public final /* synthetic */ Object T;

    public rm3(z82 z82Var, int i) {
        this.T = z82Var;
        this.S = ((List) z82Var.S).listIterator(ic0.K(i, z82Var));
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.R) {
            case 0:
                ListIterator listIterator = this.S;
                listIterator.add(obj);
                listIterator.previous();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.hasPrevious();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.hasNext();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.previous();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        int iPreviousIndex;
        int iU;
        switch (this.R) {
            case 0:
                sm3 sm3Var = (sm3) this.T;
                iPreviousIndex = this.S.previousIndex();
                iU = jc0.u(sm3Var);
                break;
            default:
                z82 z82Var = (z82) this.T;
                iPreviousIndex = this.S.previousIndex();
                iU = jc0.u(z82Var);
                break;
        }
        return iU - iPreviousIndex;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.R) {
            case 0:
                break;
        }
        return this.S.next();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int iNextIndex;
        int iU;
        switch (this.R) {
            case 0:
                sm3 sm3Var = (sm3) this.T;
                iNextIndex = this.S.nextIndex();
                iU = jc0.u(sm3Var);
                break;
            default:
                z82 z82Var = (z82) this.T;
                iNextIndex = this.S.nextIndex();
                iU = jc0.u(z82Var);
                break;
        }
        return iU - iNextIndex;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                this.S.remove();
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.R) {
            case 0:
                this.S.set(obj);
                return;
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public rm3(sm3 sm3Var, int i) {
        this.T = sm3Var;
        this.S = sm3Var.R.listIterator(ic0.K(i, sm3Var));
    }
}
