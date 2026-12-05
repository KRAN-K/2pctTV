package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ow1 extends uu4 {
    public static final Object T = new Object();
    public Object S;

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.S != T;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object obj = this.S;
        Object obj2 = T;
        if (obj == obj2) {
            throw new NoSuchElementException();
        }
        this.S = obj2;
        return obj;
    }
}
