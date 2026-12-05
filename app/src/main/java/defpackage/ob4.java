package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ob4 extends qb4 {
    public final st1 a;
    public final st1 b;
    public final int[] c;
    public final int[] d;

    public ob4(dj3 dj3Var, dj3 dj3Var2, int[] iArr) {
        r26.c(dj3Var.U == iArr.length);
        this.a = dj3Var;
        this.b = dj3Var2;
        this.c = iArr;
        this.d = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            this.d[iArr[i]] = i;
        }
    }

    @Override // defpackage.qb4
    public final int getFirstWindowIndex(boolean z) {
        if (isEmpty()) {
            return -1;
        }
        if (z) {
            return this.c[0];
        }
        return 0;
    }

    @Override // defpackage.qb4
    public final int getIndexOfPeriod(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.qb4
    public final int getLastWindowIndex(boolean z) {
        if (isEmpty()) {
            return -1;
        }
        st1 st1Var = this.a;
        if (!z) {
            return st1Var.size() - 1;
        }
        return this.c[st1Var.size() - 1];
    }

    @Override // defpackage.qb4
    public final int getNextWindowIndex(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == getLastWindowIndex(z)) {
            if (i2 == 2) {
                return getFirstWindowIndex(z);
            }
            return -1;
        }
        if (!z) {
            return i + 1;
        }
        return this.c[this.d[i] + 1];
    }

    @Override // defpackage.qb4
    public final nb4 getPeriod(int i, nb4 nb4Var, boolean z) {
        nb4 nb4Var2 = (nb4) this.b.get(i);
        nb4Var.g(nb4Var2.a, nb4Var2.b, nb4Var2.c, nb4Var2.d, nb4Var2.e, nb4Var2.g, nb4Var2.f);
        return nb4Var;
    }

    @Override // defpackage.qb4
    public final int getPeriodCount() {
        return this.b.size();
    }

    @Override // defpackage.qb4
    public final int getPreviousWindowIndex(int i, int i2, boolean z) {
        if (i2 == 1) {
            return i;
        }
        if (i == getFirstWindowIndex(z)) {
            if (i2 == 2) {
                return getLastWindowIndex(z);
            }
            return -1;
        }
        if (!z) {
            return i - 1;
        }
        return this.c[this.d[i] - 1];
    }

    @Override // defpackage.qb4
    public final Object getUidOfPeriod(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.qb4
    public final pb4 getWindow(int i, pb4 pb4Var, long j) {
        pb4 pb4Var2 = (pb4) this.a.get(i);
        pb4Var.b(pb4Var2.a, pb4Var2.c, pb4Var2.d, pb4Var2.e, pb4Var2.f, pb4Var2.g, pb4Var2.h, pb4Var2.i, pb4Var2.j, pb4Var2.l, pb4Var2.m, pb4Var2.n, pb4Var2.o, pb4Var2.p);
        pb4Var.k = pb4Var2.k;
        return pb4Var;
    }

    @Override // defpackage.qb4
    public final int getWindowCount() {
        return this.a.size();
    }
}
