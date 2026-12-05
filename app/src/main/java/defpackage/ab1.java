package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ab1 extends h14 {
    public bb1 n;
    public bi o;

    @Override // defpackage.h14
    public final long b(jx2 jx2Var) {
        byte[] bArr = jx2Var.a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            jx2Var.H(4);
            jx2Var.B();
        }
        int iG = za6.g(i, jx2Var);
        jx2Var.G(0);
        return iG;
    }

    @Override // defpackage.h14
    public final boolean c(jx2 jx2Var, long j, v06 v06Var) {
        byte[] bArr = jx2Var.a;
        bb1 bb1Var = this.n;
        if (bb1Var == null) {
            bb1 bb1Var2 = new bb1(bArr, 17);
            this.n = bb1Var2;
            v06Var.S = bb1Var2.c(Arrays.copyOfRange(bArr, 9, jx2Var.c), null);
            return true;
        }
        byte b = bArr[0];
        if ((b & 127) != 3) {
            if (b != -1) {
                return true;
            }
            bi biVar = this.o;
            if (biVar != null) {
                biVar.R = j;
                v06Var.T = biVar;
            }
            ((mc1) v06Var.S).getClass();
            return false;
        }
        sp5 sp5VarG = bb6.g(jx2Var);
        bb1 bb1Var3 = new bb1(bb1Var.a, bb1Var.b, bb1Var.c, bb1Var.d, bb1Var.e, bb1Var.g, bb1Var.h, bb1Var.j, sp5VarG, bb1Var.l);
        this.n = bb1Var3;
        bi biVar2 = new bi();
        biVar2.T = bb1Var3;
        biVar2.U = sp5VarG;
        biVar2.R = -1L;
        biVar2.S = -1L;
        this.o = biVar2;
        return true;
    }

    @Override // defpackage.h14
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }
}
