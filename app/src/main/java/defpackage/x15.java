package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class x15 extends qc1 {
    public final String b;
    public int c;

    public x15(v20 v20Var) {
        super(v20Var);
        this.b = "virtual-" + v20Var.b() + "-" + UUID.randomUUID().toString();
    }

    @Override // defpackage.qc1, defpackage.v20
    public final int a() {
        return g(0);
    }

    @Override // defpackage.qc1, defpackage.v20
    public final String b() {
        return this.b;
    }

    @Override // defpackage.qc1, defpackage.v20
    public final int g(int i) {
        return qj4.f(this.a.g(i) - this.c);
    }
}
