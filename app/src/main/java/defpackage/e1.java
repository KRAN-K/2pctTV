package defpackage;

import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class e1 extends f1 implements RandomAccess {
    public final f1 R;
    public final int S;
    public final int T;

    public e1(f1 f1Var, int i, int i2) {
        this.R = f1Var;
        this.S = i;
        x16.b(i, i2, f1Var.d());
        this.T = i2 - i;
    }

    @Override // defpackage.z
    public final int d() {
        return this.T;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.T;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException(t00.k(i, i2, "index: ", ", size: "));
        }
        return this.R.get(this.S + i);
    }
}
