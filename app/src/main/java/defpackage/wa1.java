package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wa1 implements bu {
    public final bb1 R;
    public final int S;
    public final za1 T = new za1();

    public wa1(bb1 bb1Var, int i) {
        this.R = bb1Var;
        this.S = i;
    }

    @Override // defpackage.bu
    public final au a(v71 v71Var, long j) {
        long position = v71Var.getPosition();
        long jB = b(v71Var);
        long jK = v71Var.k();
        v71Var.l(Math.max(6, this.R.c));
        long jB2 = b(v71Var);
        long jK2 = v71Var.k();
        if (jB > j || jB2 <= j) {
            return jB2 <= j ? new au(-2, jB2, jK2) : new au(-1, jB, position);
        }
        return new au(0, -9223372036854775807L, jK);
    }

    public final long b(v71 v71Var) {
        za1 za1Var;
        bb1 bb1Var;
        int iM;
        while (true) {
            long jK = v71Var.k();
            long length = v71Var.getLength() - 6;
            za1Var = this.T;
            bb1Var = this.R;
            if (jK >= length) {
                break;
            }
            long jK2 = v71Var.k();
            byte[] bArr = new byte[2];
            int i = 0;
            boolean zA = false;
            v71Var.d(0, bArr, 2);
            int i2 = ((bArr[0] & 255) << 8) | (bArr[1] & 255);
            int i3 = this.S;
            if (i2 != i3) {
                v71Var.q();
                v71Var.l((int) (jK2 - v71Var.getPosition()));
            } else {
                jx2 jx2Var = new jx2(16);
                System.arraycopy(bArr, 0, jx2Var.a, 0, 2);
                byte[] bArr2 = jx2Var.a;
                while (i < 14 && (iM = v71Var.m(2 + i, bArr2, 14 - i)) != -1) {
                    i += iM;
                }
                jx2Var.F(i);
                v71Var.q();
                v71Var.l((int) (jK2 - v71Var.getPosition()));
                zA = za6.a(jx2Var, bb1Var, i3, za1Var);
            }
            if (zA) {
                break;
            }
            v71Var.l(1);
        }
        if (v71Var.k() < v71Var.getLength() - 6) {
            return za1Var.a;
        }
        v71Var.l((int) (v71Var.getLength() - v71Var.k()));
        return bb1Var.j;
    }
}
