package defpackage;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class md0 extends od0 {
    public md0(List list) {
        this.a.addAll(list);
        d();
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        for (int i = 0; i < this.c; i++) {
            if (!((e51) this.b.get(i)).b(c11Var, c11Var2)) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        return a24.g("", this.a);
    }

    public md0(e51... e51VarArr) {
        this(Arrays.asList(e51VarArr));
    }
}
