package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sd0 implements Iterator {
    public int R;
    public int S;
    public int T;
    public final /* synthetic */ ud0 U;
    public final /* synthetic */ int V;
    public final /* synthetic */ ud0 W;

    public sd0(ud0 ud0Var, int i) {
        this.V = i;
        this.W = ud0Var;
        this.U = ud0Var;
        this.R = ud0Var.V;
        this.S = ud0Var.isEmpty() ? -1 : 0;
        this.T = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.S >= 0;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object fk1Var;
        ud0 ud0Var = this.U;
        if (ud0Var.V != this.R) {
            throw new ConcurrentModificationException();
        }
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.S;
        this.T = i;
        switch (this.V) {
            case 0:
                fk1Var = this.W.k()[i];
                break;
            case 1:
                fk1Var = new fk1(this.W, i);
                break;
            default:
                fk1Var = this.W.l()[i];
                break;
        }
        int i2 = this.S + 1;
        if (i2 >= ud0Var.W) {
            i2 = -1;
        }
        this.S = i2;
        return fk1Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        ud0 ud0Var = this.U;
        int i = ud0Var.V;
        int i2 = this.R;
        if (i != i2) {
            throw new ConcurrentModificationException();
        }
        int i3 = this.T;
        if (!(i3 >= 0)) {
            throw new IllegalStateException("no calls to next() since the last call to remove()");
        }
        this.R = i2 + 32;
        ud0Var.remove(ud0Var.k()[i3]);
        this.S--;
        this.T = -1;
    }
}
