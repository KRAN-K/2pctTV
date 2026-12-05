package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ez0 implements Iterator, a02 {
    public final /* synthetic */ int R = 0;
    public final Iterator S;
    public int T;

    public ez0(Iterator it) {
        xv1.f(it, "iterator");
        this.S = it;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        Iterator it;
        switch (this.R) {
            case 0:
                break;
            case 1:
                return this.S.hasNext();
            default:
                return this.T > 0 && this.S.hasNext();
        }
        while (true) {
            int i = this.T;
            it = this.S;
            if (i > 0 && it.hasNext()) {
                it.next();
                this.T--;
            }
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        Iterator it;
        switch (this.R) {
            case 0:
                break;
            case 1:
                int i = this.T;
                this.T = i + 1;
                if (i >= 0) {
                    return new du1(i, this.S.next());
                }
                jc0.A();
                throw null;
            default:
                int i2 = this.T;
                if (i2 == 0) {
                    throw new NoSuchElementException();
                }
                this.T = i2 - 1;
                return this.S.next();
        }
        while (true) {
            int i3 = this.T;
            it = this.S;
            if (i3 > 0 && it.hasNext()) {
                it.next();
                this.T--;
            }
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ez0(fz0 fz0Var, byte b) {
        this.T = fz0Var.c;
        this.S = fz0Var.b.iterator();
    }

    public ez0(fz0 fz0Var) {
        this.S = fz0Var.b.iterator();
        this.T = fz0Var.c;
    }
}
