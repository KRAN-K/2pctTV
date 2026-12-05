package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lv1 implements Iterator, a02 {
    public final int R;
    public final int S;
    public boolean T;
    public int U;

    public lv1(int i, int i2, int i3) {
        this.R = i3;
        this.S = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.T = z;
        this.U = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.T;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.U;
        if (i != this.S) {
            this.U = this.R + i;
            return i;
        }
        if (!this.T) {
            throw new NoSuchElementException();
        }
        this.T = false;
        return i;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
