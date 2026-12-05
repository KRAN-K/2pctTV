package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ck4 extends bk4 {
    public final /* synthetic */ tg a;
    public final /* synthetic */ dk4 b;

    public ck4(dk4 dk4Var, tg tgVar) {
        this.b = dk4Var;
        this.a = tgVar;
    }

    @Override // defpackage.zj4
    public final void c(ak4 ak4Var) {
        ((ArrayList) this.a.getOrDefault(this.b.S, null)).remove(ak4Var);
        ak4Var.z(this);
    }
}
