package defpackage;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class u24 implements vr3, gz0 {
    public final vr3 a;
    public final int b;
    public final int c;

    public u24(vr3 vr3Var, int i, int i2) {
        xv1.f(vr3Var, "sequence");
        this.a = vr3Var;
        this.b = i;
        this.c = i2;
        if (i < 0) {
            throw new IllegalArgumentException(cd2.l(i, "startIndex should be non-negative, but is ").toString());
        }
        if (i2 < 0) {
            throw new IllegalArgumentException(cd2.l(i2, "endIndex should be non-negative, but is ").toString());
        }
        if (i2 < i) {
            throw new IllegalArgumentException(t00.k(i2, i, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // defpackage.gz0
    public final vr3 a(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? this : new u24(this.a, i3, i + i3);
    }

    @Override // defpackage.gz0
    public final vr3 b(int i) {
        int i2 = this.c;
        int i3 = this.b;
        return i >= i2 - i3 ? m21.a : new u24(this.a, i3 + i, i2);
    }

    @Override // defpackage.vr3
    public final Iterator iterator() {
        return new xg1(this);
    }
}
