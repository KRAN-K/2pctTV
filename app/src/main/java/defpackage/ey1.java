package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ey1 extends n16 {
    public final kj4 a;
    public final hl0 b;

    public ey1(kj4 kj4Var, qx1 qx1Var) {
        xv1.f(qx1Var, "json");
        this.a = kj4Var;
        this.b = qx1Var.b;
    }

    @Override // defpackage.hf0
    public final int e(es3 es3Var) {
        xv1.f(es3Var, "descriptor");
        throw new IllegalStateException("unsupported");
    }

    @Override // defpackage.n16, defpackage.zn0
    public final int k() {
        kj4 kj4Var = this.a;
        String strO = kj4Var.o();
        try {
            xv1.f(strO, "<this>");
            vt4 vt4VarA = jb6.a(strO);
            if (vt4VarA != null) {
                return vt4VarA.R;
            }
            j24.i(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            kj4.s(kj4Var, "Failed to parse type 'UInt' for input '" + strO + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.hf0
    public final hl0 n() {
        return this.b;
    }

    @Override // defpackage.n16, defpackage.zn0
    public final long t() {
        kj4 kj4Var = this.a;
        String strO = kj4Var.o();
        try {
            return jb6.b(strO);
        } catch (IllegalArgumentException unused) {
            kj4.s(kj4Var, "Failed to parse type 'ULong' for input '" + strO + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.n16, defpackage.zn0
    public final byte y() {
        qt4 qt4Var;
        kj4 kj4Var = this.a;
        String strO = kj4Var.o();
        try {
            xv1.f(strO, "<this>");
            vt4 vt4VarA = jb6.a(strO);
            if (vt4VarA != null) {
                int i = vt4VarA.R;
                qt4Var = Integer.compare(Integer.MIN_VALUE ^ i, -2147483393) > 0 ? null : new qt4((byte) i);
            }
            if (qt4Var != null) {
                return qt4Var.R;
            }
            j24.i(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            kj4.s(kj4Var, "Failed to parse type 'UByte' for input '" + strO + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.n16, defpackage.zn0
    public final short z() {
        fu4 fu4Var;
        kj4 kj4Var = this.a;
        String strO = kj4Var.o();
        try {
            xv1.f(strO, "<this>");
            vt4 vt4VarA = jb6.a(strO);
            if (vt4VarA != null) {
                int i = vt4VarA.R;
                fu4Var = Integer.compare(Integer.MIN_VALUE ^ i, -2147418113) > 0 ? null : new fu4((short) i);
            }
            if (fu4Var != null) {
                return fu4Var.R;
            }
            j24.i(strO);
            throw null;
        } catch (IllegalArgumentException unused) {
            kj4.s(kj4Var, "Failed to parse type 'UShort' for input '" + strO + '\'', 0, null, 6);
            throw null;
        }
    }
}
