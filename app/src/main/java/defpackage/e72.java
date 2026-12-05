package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e72 implements Iterator, a02 {
    public final long R;
    public final long S;
    public boolean T;
    public long U;

    public e72(long j, long j2, long j3) {
        this.R = j3;
        this.S = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.T = z;
        this.U = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.T;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.U;
        if (j != this.S) {
            this.U = this.R + j;
        } else {
            if (!this.T) {
                throw new NoSuchElementException();
            }
            this.T = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
