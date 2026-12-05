package defpackage;

import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ad5 implements ListIterator {
    public final /* synthetic */ int R = 0;
    public final ListIterator S;

    public ad5(cd5 cd5Var, int i) {
        this.S = cd5Var.R.listIterator(i);
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void add(Object obj) {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.S.hasNext();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.S.hasPrevious();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return (String) this.S.next();
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.S.nextIndex();
    }

    @Override // java.util.ListIterator
    public final /* bridge */ /* synthetic */ Object previous() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return (String) this.S.previous();
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.S.previousIndex();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.ListIterator
    public final /* synthetic */ void set(Object obj) {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public ad5(mr5 mr5Var, int i) {
        this.S = mr5Var.R.listIterator(i);
    }

    public ad5(wi6 wi6Var, int i) {
        this.S = wi6Var.R.listIterator(i);
    }
}
