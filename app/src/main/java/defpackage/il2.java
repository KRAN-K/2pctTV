package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class il2 implements xv4 {
    public final co2 R;

    public il2() {
        co2 co2VarJ = co2.j();
        co2VarJ.m(xv4.H, new i10());
        co2VarJ.m(ss1.l, 34);
        co2VarJ.m(c94.D, jl2.class);
        co2VarJ.m(c94.C, jl2.class.getCanonicalName() + "-" + UUID.randomUUID());
        this.R = co2VarJ;
    }

    @Override // defpackage.zf3
    public final gg0 n() {
        return this.R;
    }

    @Override // defpackage.xv4
    public final zv4 x() {
        return zv4.W;
    }
}
