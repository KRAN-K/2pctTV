package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class nv2 extends h14 {
    public static final byte[] o = {79, 112, 117, 115, 72, 101, 97, 100};
    public static final byte[] p = {79, 112, 117, 115, 84, 97, 103, 115};
    public boolean n;

    public static boolean e(jx2 jx2Var, byte[] bArr) {
        if (jx2Var.a() < bArr.length) {
            return false;
        }
        int i = jx2Var.b;
        byte[] bArr2 = new byte[bArr.length];
        jx2Var.e(0, bArr2, bArr.length);
        jx2Var.G(i);
        return Arrays.equals(bArr2, bArr);
    }

    @Override // defpackage.h14
    public final long b(jx2 jx2Var) {
        byte[] bArr = jx2Var.a;
        return (((long) this.i) * i16.b(bArr[0], bArr.length > 1 ? bArr[1] : (byte) 0)) / 1000000;
    }

    @Override // defpackage.h14
    public final boolean c(jx2 jx2Var, long j, v06 v06Var) {
        if (e(jx2Var, o)) {
            byte[] bArrCopyOf = Arrays.copyOf(jx2Var.a, jx2Var.c);
            int i = bArrCopyOf[9] & 255;
            ArrayList arrayListA = i16.a(bArrCopyOf);
            if (((mc1) v06Var.S) == null) {
                lc1 lc1Var = new lc1();
                lc1Var.l = nl2.n("audio/opus");
                lc1Var.z = i;
                lc1Var.A = 48000;
                lc1Var.o = arrayListA;
                v06Var.S = new mc1(lc1Var);
                return true;
            }
        } else {
            if (!e(jx2Var, p)) {
                r26.h((mc1) v06Var.S);
                return false;
            }
            r26.h((mc1) v06Var.S);
            if (!this.n) {
                this.n = true;
                jx2Var.H(8);
                zk2 zk2VarB = xc6.b(st1.n(xc6.c(jx2Var, false, false).R));
                if (zk2VarB != null) {
                    lc1 lc1VarA = ((mc1) v06Var.S).a();
                    lc1VarA.j = zk2VarB.e(((mc1) v06Var.S).k);
                    v06Var.S = new mc1(lc1VarA);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // defpackage.h14
    public final void d(boolean z) {
        super.d(z);
        if (z) {
            this.n = false;
        }
    }
}
