package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class kt0 implements Iterator, a02 {
    public int R = -1;
    public int S;
    public int T;
    public mv1 U;
    public int V;
    public final /* synthetic */ lt0 W;

    public kt0(lt0 lt0Var) {
        this.W = lt0Var;
        int iD = q46.d(0, 0, lt0Var.a.length());
        this.S = iD;
        this.T = iD;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001c  */
    /* JADX WARN: Code duplicated, block: B:12:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:18:0x006f  */
    /* JADX WARN: Type inference failed for: r0v1, types: [rf1, u02] */
    public final void a() {
        qw2 qw2Var;
        lt0 lt0Var = this.W;
        CharSequence charSequence = lt0Var.a;
        int i = this.T;
        if (i < 0) {
            this.R = 0;
            this.U = null;
            return;
        }
        int i2 = lt0Var.b;
        if (i2 > 0) {
            int i3 = this.V + 1;
            this.V = i3;
            if (i3 >= i2) {
                this.U = new mv1(this.S, c24.D(charSequence), 1);
                this.T = -1;
            } else if (i > charSequence.length() && (qw2Var = (qw2) lt0Var.c.invoke(charSequence, Integer.valueOf(this.T))) != null) {
                int iIntValue = ((Number) qw2Var.R).intValue();
                int iIntValue2 = ((Number) qw2Var.S).intValue();
                this.U = q46.h(this.S, iIntValue);
                int i4 = iIntValue + iIntValue2;
                this.S = i4;
                this.T = i4 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.U = new mv1(this.S, c24.D(charSequence), 1);
                this.T = -1;
            }
        } else if (i > charSequence.length()) {
            this.U = new mv1(this.S, c24.D(charSequence), 1);
            this.T = -1;
        } else {
            int iIntValue3 = ((Number) qw2Var.R).intValue();
            int iIntValue4 = ((Number) qw2Var.S).intValue();
            this.U = q46.h(this.S, iIntValue3);
            int i5 = iIntValue3 + iIntValue4;
            this.S = i5;
            this.T = i5 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.R = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.R == -1) {
            a();
        }
        return this.R == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.R == -1) {
            a();
        }
        if (this.R == 0) {
            throw new NoSuchElementException();
        }
        mv1 mv1Var = this.U;
        xv1.d(mv1Var, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.U = null;
        this.R = -1;
        return mv1Var;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
