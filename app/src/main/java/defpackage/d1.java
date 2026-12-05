package defpackage;

import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d1 extends c1 implements ListIterator {
    public final /* synthetic */ f1 U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var, int i) {
        super(f1Var, 0);
        this.U = f1Var;
        int iD = f1Var.d();
        if (i < 0 || i > iD) {
            throw new IndexOutOfBoundsException(t00.k(i, iD, "index: ", ", size: "));
        }
        this.S = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.S > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.S;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i = this.S - 1;
        this.S = i;
        return this.U.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.S - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
