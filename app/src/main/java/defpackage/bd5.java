package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bd5 implements Iterator {
    public final /* synthetic */ int R = 0;
    public final Iterator S;

    public bd5(cd5 cd5Var) {
        this.S = cd5Var.R.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.S.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
        }
        return (String) this.S.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException();
            case 1:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public bd5(mr5 mr5Var) {
        this.S = mr5Var.R.iterator();
    }

    public bd5(wi6 wi6Var) {
        this.S = wi6Var.R.iterator();
    }
}
