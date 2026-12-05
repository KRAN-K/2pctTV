package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xg1 implements Iterator, a02 {
    public final /* synthetic */ int R;
    public int S;
    public Object T;
    public final /* synthetic */ vr3 U;

    public xg1(u24 u24Var) {
        this.R = 1;
        this.U = u24Var;
        this.T = u24Var.a.iterator();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [bf1, u02] */
    public void a() {
        Object objInvoke;
        ia1 ia1Var = (ia1) this.U;
        if (this.S == -2) {
            objInvoke = ((u02) ia1Var.b).invoke();
        } else {
            df1 df1Var = (df1) ia1Var.c;
            Object obj = this.T;
            xv1.c(obj);
            objInvoke = df1Var.invoke(obj);
        }
        this.T = objInvoke;
        this.S = objInvoke == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.R) {
            case 0:
                if (this.S < 0) {
                    a();
                }
                return this.S == 1;
            default:
                u24 u24Var = (u24) this.U;
                Iterator it = (Iterator) this.T;
                while (this.S < u24Var.b && it.hasNext()) {
                    it.next();
                    this.S++;
                }
                return this.S < u24Var.c && it.hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.R) {
            case 0:
                if (this.S < 0) {
                    a();
                }
                if (this.S == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.T;
                xv1.d(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.S = -1;
                return obj;
            default:
                u24 u24Var = (u24) this.U;
                Iterator it = (Iterator) this.T;
                while (this.S < u24Var.b && it.hasNext()) {
                    it.next();
                    this.S++;
                }
                int i = this.S;
                if (i >= u24Var.c) {
                    throw new NoSuchElementException();
                }
                this.S = i + 1;
                return it.next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.R) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public xg1(ia1 ia1Var) {
        this.R = 0;
        this.U = ia1Var;
        this.S = -2;
    }
}
