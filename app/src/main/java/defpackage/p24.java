package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p24 extends w41 {
    @Override // defpackage.e51
    public final int a() {
        return ((e51) this.b).a() + 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [c11, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v1, types: [rq2] */
    /* JADX WARN: Type inference failed for: r3v2, types: [rq2] */
    @Override // defpackage.e51
    public final boolean b(c11 c11Var, c11 c11Var2) {
        c11 c11Var3;
        if (c11Var == c11Var2) {
            return false;
        }
        c11Var2.getClass();
        while (true) {
            c11Var2 = c11Var2.F();
            if (c11Var2 == 0) {
                c11Var3 = null;
                break;
            }
            if (c11Var2 instanceof c11) {
                c11Var3 = (c11) c11Var2;
                break;
            }
        }
        return c11Var3 != null && d(c11Var, c11Var3);
    }

    public final String toString() {
        return String.format("%s + ", (e51) this.b);
    }
}
