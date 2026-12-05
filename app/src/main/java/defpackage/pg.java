package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class pg implements Iterator {
    public int R;
    public int S;
    public boolean T;
    public final /* synthetic */ int U;
    public final /* synthetic */ Object V;

    public pg(int i) {
        this.R = i;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.S < this.R;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objJ;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i = this.S;
        switch (this.U) {
            case 0:
                objJ = ((tg) this.V).j(i);
                break;
            case 1:
                objJ = ((tg) this.V).n(i);
                break;
            default:
                objJ = ((vg) this.V).S[i];
                break;
        }
        this.S++;
        this.T = true;
        return objJ;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.T) {
            throw new IllegalStateException();
        }
        int i = this.S - 1;
        this.S = i;
        switch (this.U) {
            case 0:
                ((tg) this.V).l(i);
                break;
            case 1:
                ((tg) this.V).l(i);
                break;
            default:
                ((vg) this.V).h(i);
                break;
        }
        this.R--;
        this.T = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pg(tg tgVar, int i) {
        this(tgVar.T);
        this.U = i;
        switch (i) {
            case 1:
                this.V = tgVar;
                this(tgVar.T);
                break;
            default:
                this.V = tgVar;
                break;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public pg(vg vgVar) {
        this(vgVar.T);
        this.U = 2;
        this.V = vgVar;
    }
}
