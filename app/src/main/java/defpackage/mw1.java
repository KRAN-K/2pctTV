package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mw1 extends uu4 {
    public int S;
    public Object T;
    public final /* synthetic */ int U;
    public final Iterator V;
    public final /* synthetic */ Object W;

    public mw1() {
        super(0);
        this.S = 2;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        Object next;
        int i = this.S;
        if (i == 4) {
            throw new IllegalStateException();
        }
        int iB = t00.B(i);
        if (iB == 0) {
            return true;
        }
        if (iB == 2) {
            return false;
        }
        this.S = 4;
        switch (this.U) {
            case 0:
                do {
                    Iterator it = this.V;
                    if (!it.hasNext()) {
                        this.S = 3;
                        next = null;
                    } else {
                        next = it.next();
                    }
                    break;
                } while (!((d93) this.W).apply(next));
                break;
            default:
                do {
                    Iterator it2 = this.V;
                    if (!it2.hasNext()) {
                        this.S = 3;
                        next = null;
                    } else {
                        next = it2.next();
                    }
                    break;
                } while (!((yt3) this.W).S.contains(next));
                break;
        }
        this.T = next;
        if (this.S == 3) {
            return false;
        }
        this.S = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.S = 2;
        Object obj = this.T;
        this.T = null;
        return obj;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mw1(Iterator it, d93 d93Var) {
        this();
        this.U = 0;
        this.V = it;
        this.W = d93Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public mw1(yt3 yt3Var) {
        this();
        this.U = 1;
        this.W = yt3Var;
        this.V = yt3Var.R.iterator();
    }
}
