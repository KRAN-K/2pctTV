package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class o80 implements Iterator, a02 {
    public final int R;
    public final int S;
    public boolean T;
    public int U;

    public o80(char c, char c2, int i) {
        this.R = i;
        this.S = c2;
        boolean z = false;
        if (i <= 0 ? xv1.g(c, c2) >= 0 : xv1.g(c, c2) <= 0) {
            z = true;
        }
        this.T = z;
        this.U = z ? c : c2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.T;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.U;
        if (i != this.S) {
            this.U = this.R + i;
        } else {
            if (!this.T) {
                throw new NoSuchElementException();
            }
            this.T = false;
        }
        return Character.valueOf((char) i);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
