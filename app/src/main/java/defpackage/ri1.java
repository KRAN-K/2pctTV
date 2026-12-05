package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ri1 {
    public qd1 b;
    public boolean c;
    public int d;
    public int e;
    public oa0[] h;
    public final Object[] a = new Object[1];
    public int f = -1;
    public int g = -1;
    public int i = -1;

    public final boolean a() {
        return b(this.c ? Integer.MAX_VALUE : Integer.MIN_VALUE, true);
    }

    public abstract boolean b(int i, boolean z);

    public final boolean c(int i) {
        return this.g >= 0 && (!this.c ? f(false, null) < i - this.d : h(true, null) > i + this.d);
    }

    public final boolean d(int i) {
        return this.g >= 0 && (!this.c ? h(true, null) > i + this.d : f(false, null) < i - this.d);
    }

    public final int f(boolean z, int[] iArr) {
        return g(iArr, this.c ? this.f : this.g, z);
    }

    public abstract int g(int[] iArr, int i, boolean z);

    public final int h(boolean z, int[] iArr) {
        return i(iArr, this.c ? this.g : this.f, z);
    }

    public abstract int i(int[] iArr, int i, boolean z);

    public abstract oa0[] j(int i, int i2);

    public abstract z62 k(int i);

    public void l(int i) {
        int i2;
        if (i >= 0 && (i2 = this.g) >= 0) {
            if (i2 >= i) {
                this.g = i - 1;
            }
            if (this.g < this.f) {
                this.g = -1;
                this.f = -1;
            }
            if (this.f < 0) {
                this.i = i;
            }
        }
    }

    public abstract boolean m(int i, boolean z);

    public final void n(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException();
        }
        if (this.e == i) {
            return;
        }
        this.e = i;
        this.h = new oa0[i];
        for (int i2 = 0; i2 < this.e; i2++) {
            this.h[i2] = new oa0();
        }
    }

    public void e(int i, int i2, oa0 oa0Var) {
    }
}
