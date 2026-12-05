package defpackage;

import android.net.Uri;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ak3 extends bk3 {
    public final sf3 Y;
    public final b11 Z;

    public ak3(mc1 mc1Var, st1 st1Var, ir3 ir3Var, ArrayList arrayList, List list, List list2) {
        super(mc1Var, st1Var, ir3Var, arrayList, list, list2);
        Uri.parse(((et) st1Var.get(0)).a);
        long j = ir3Var.e;
        sf3 sf3Var = j <= 0 ? null : new sf3(ir3Var.d, j, null);
        this.Y = sf3Var;
        this.Z = sf3Var == null ? new b11(new sf3(0L, -1L, null), 27) : null;
    }

    @Override // defpackage.bk3
    public final String b() {
        return null;
    }

    @Override // defpackage.bk3
    public final km0 d() {
        return this.Z;
    }

    @Override // defpackage.bk3
    public final sf3 e() {
        return this.Y;
    }
}
