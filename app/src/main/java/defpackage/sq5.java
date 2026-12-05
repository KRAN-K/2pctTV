package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sq5 extends uu4 implements ListIterator {
    public final int S;
    public int T;
    public final yq5 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq5(yq5 yq5Var, int i) {
        super(3);
        int size = yq5Var.size();
        qi5.j(i, size);
        this.S = size;
        this.T = i;
        this.U = yq5Var;
    }

    public final Object a(int i) {
        return this.U.get(i);
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final boolean hasNext() {
        return this.T < this.S;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.T > 0;
    }

    @Override // java.util.Iterator, java.util.ListIterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.T;
        this.T = i + 1;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.T;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.T - 1;
        this.T = i;
        return a(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.T - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException();
    }
}
