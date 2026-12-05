package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class td1 implements sd1 {
    public final int a;
    public final /* synthetic */ ud1 b;

    public td1(ud1 ud1Var, int i) {
        this.b = ud1Var;
        this.a = i;
    }

    @Override // defpackage.sd1
    public final boolean a(ArrayList arrayList, ArrayList arrayList2) {
        ud1 ud1Var = this.b;
        ed1 ed1Var = ud1Var.x;
        int i = this.a;
        if (ed1Var == null || i >= 0 || !ed1Var.g().N(-1, 0)) {
            return ud1Var.O(arrayList, arrayList2, i, 1);
        }
        return false;
    }
}
