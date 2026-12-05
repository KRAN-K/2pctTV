package defpackage;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ih5 extends uu4 {
    public boolean S;
    public final /* synthetic */ Object T;

    public ih5(Object obj) {
        super(2);
        this.T = obj;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return !this.S;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.S) {
            throw new NoSuchElementException();
        }
        this.S = true;
        return this.T;
    }
}
