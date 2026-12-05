package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q24 extends w41 {
    @Override // defpackage.e51
    public final int a() {
        return ((e51) this.b).a() * 3;
    }

    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        if (c11Var == c11Var2) {
            return false;
        }
        c11 c11Var3 = (c11) c11Var2.R;
        for (c11 c11VarT = c11Var3 != null ? c11Var3.T() : c11Var2; c11VarT != null && c11VarT != c11Var2; c11VarT = c11VarT.W()) {
            if (d(c11Var, c11VarT)) {
                return true;
            }
        }
        return false;
    }

    public final String toString() {
        return String.format("%s ~ ", (e51) this.b);
    }
}
