package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class m34 extends jo0 implements x24 {
    public x24 W;
    public long X;

    @Override // defpackage.x24
    public final int j(long j) {
        x24 x24Var = this.W;
        x24Var.getClass();
        return x24Var.j(j - this.X);
    }

    @Override // defpackage.x24
    public final long m(int i) {
        x24 x24Var = this.W;
        x24Var.getClass();
        return x24Var.m(i) + this.X;
    }

    @Override // defpackage.x24
    public final List q(long j) {
        x24 x24Var = this.W;
        x24Var.getClass();
        return x24Var.q(j - this.X);
    }

    @Override // defpackage.x24
    public final int u() {
        x24 x24Var = this.W;
        x24Var.getClass();
        return x24Var.u();
    }

    @Override // defpackage.jo0
    public final void x() {
        super.x();
        this.W = null;
    }
}
