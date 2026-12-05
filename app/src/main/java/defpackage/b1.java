package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b1 implements Iterator, a02 {
    public int R;
    public Object S;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.R;
        if (i == 0) {
            this.R = 3;
            a();
            return this.R == 1;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.R;
        if (i == 1) {
            this.R = 0;
            return this.S;
        }
        if (i != 2) {
            this.R = 3;
            a();
            if (this.R == 1) {
                this.R = 0;
                return this.S;
            }
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
