package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ol2 {
    public final dm2 a;
    public final int b;
    public final int c;
    public final int d;
    public final ol2 e;
    public final int f;

    public ol2(qa1 qa1Var, dm2 dm2Var, int i, int i2, int i3, ol2 ol2Var, lx4 lx4Var) {
        this.a = dm2Var;
        this.b = i;
        dm2 dm2Var2 = dm2.BYTE;
        int i4 = (dm2Var == dm2Var2 || ol2Var == null) ? i2 : ol2Var.c;
        this.c = i4;
        this.d = i3;
        this.e = ol2Var;
        boolean z = false;
        int iA = ol2Var != null ? ol2Var.f : 0;
        if ((dm2Var == dm2Var2 && ol2Var == null && i4 != 0) || (ol2Var != null && i4 != ol2Var.c)) {
            z = true;
        }
        iA = (ol2Var == null || dm2Var != ol2Var.a || z) ? iA + dm2Var.a(lx4Var) + 4 : iA;
        int iOrdinal = dm2Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                iA += i3 != 1 ? 11 : 6;
            } else if (iOrdinal == 4) {
                iA += ((String) qa1Var.b).substring(i, i3 + i).getBytes(((o01) qa1Var.d).a[i2].charset()).length * 8;
                if (z) {
                    iA += 12;
                }
            } else if (iOrdinal == 6) {
                iA += 13;
            }
        } else {
            iA += i3 != 1 ? i3 == 2 ? 7 : 10 : 4;
        }
        this.f = iA;
    }
}
