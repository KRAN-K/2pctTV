package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ma1 implements Iterator, a02 {
    public final /* synthetic */ int R;
    public final Iterator S;
    public int T;
    public Object U;
    public final /* synthetic */ vr3 V;

    public ma1(na1 na1Var) {
        this.R = 0;
        this.V = na1Var;
        this.S = na1Var.a.iterator();
        this.T = -1;
    }

    public void a() {
        Object next;
        na1 na1Var = (na1) this.V;
        do {
            Iterator it = this.S;
            if (!it.hasNext()) {
                this.T = 0;
                return;
            }
            next = it.next();
        } while (((Boolean) na1Var.c.invoke(next)).booleanValue() != na1Var.b);
        this.U = next;
        this.T = 1;
    }

    public void b() {
        Iterator it = this.S;
        if (it.hasNext()) {
            Object next = it.next();
            if (((Boolean) ((uw0) this.V).c.invoke(next)).booleanValue()) {
                this.T = 1;
                this.U = next;
                return;
            }
        }
        this.T = 0;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [df1, java.lang.Object] */
    public boolean c() {
        Iterator it;
        Iterator it2 = (Iterator) this.U;
        if (it2 != null && it2.hasNext()) {
            this.T = 1;
            return true;
        }
        do {
            Iterator it3 = this.S;
            if (!it3.hasNext()) {
                this.T = 2;
                this.U = null;
                return false;
            }
            Object next = it3.next();
            eb1 eb1Var = (eb1) this.V;
            it = (Iterator) eb1Var.c.invoke(eb1Var.b.invoke(next));
        } while (!it.hasNext());
        this.U = it;
        this.T = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                if (this.T == -1) {
                    a();
                }
                return this.T == 1;
            case 1:
                int i = this.T;
                if (i == 1) {
                    return true;
                }
                if (i == 2) {
                    return false;
                }
                return c();
            default:
                if (this.T == -1) {
                    b();
                }
                return this.T == 1;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                if (this.T == -1) {
                    a();
                }
                if (this.T == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.U;
                this.U = null;
                this.T = -1;
                return obj;
            case 1:
                int i = this.T;
                if (i == 2) {
                    throw new NoSuchElementException();
                }
                if (i == 0 && !c()) {
                    throw new NoSuchElementException();
                }
                this.T = 0;
                Iterator it = (Iterator) this.U;
                xv1.c(it);
                return it.next();
            default:
                if (this.T == -1) {
                    b();
                }
                if (this.T == 0) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.U;
                this.U = null;
                this.T = -1;
                return obj2;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ma1(eb1 eb1Var) {
        this.R = 1;
        this.V = eb1Var;
        this.S = eb1Var.a.iterator();
    }

    public ma1(uw0 uw0Var) {
        this.R = 2;
        this.V = uw0Var;
        this.S = uw0Var.b.iterator();
        this.T = -1;
    }
}
