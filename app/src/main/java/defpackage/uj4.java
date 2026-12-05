package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class uj4 implements Iterator {
    public final Iterator R;

    public uj4(Iterator it) {
        it.getClass();
        this.R = it;
    }

    public abstract Object a(Object obj);

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.R.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return a(this.R.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.R.remove();
    }
}
