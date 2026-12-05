package defpackage;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class hr1 implements bn0 {
    public final bn0 R;
    public final int S;
    public final pc3 T;
    public final byte[] U;
    public int V;

    public hr1(bn0 bn0Var, int i, pc3 pc3Var) {
        r26.c(i > 0);
        this.R = bn0Var;
        this.S = i;
        this.T = pc3Var;
        this.U = new byte[1];
        this.V = i;
    }

    @Override // defpackage.bn0
    public final void close() {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.bn0
    public final long e(in0 in0Var) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.bn0
    public final void f(pj4 pj4Var) {
        pj4Var.getClass();
        this.R.f(pj4Var);
    }

    @Override // defpackage.bn0
    public final Uri getUri() {
        return this.R.getUri();
    }

    @Override // defpackage.bn0
    public final Map o() {
        return this.R.o();
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) {
        int i3 = this.V;
        bn0 bn0Var = this.R;
        if (i3 == 0) {
            byte[] bArr2 = this.U;
            if (bn0Var.read(bArr2, 0, 1) != -1) {
                int i4 = (bArr2[0] & 255) << 4;
                if (i4 != 0) {
                    byte[] bArr3 = new byte[i4];
                    int i5 = i4;
                    int i6 = 0;
                    while (i5 > 0) {
                        int i7 = bn0Var.read(bArr3, i6, i5);
                        if (i7 != -1) {
                            i6 += i7;
                            i5 -= i7;
                        }
                    }
                    while (i4 > 0 && bArr3[i4 - 1] == 0) {
                        i4--;
                    }
                    if (i4 > 0) {
                        jx2 jx2Var = new jx2(bArr3, i4);
                        pc3 pc3Var = this.T;
                        long jMax = !pc3Var.d0 ? pc3Var.a0 : Math.max(pc3Var.e0.l(true), pc3Var.a0);
                        int iA = jx2Var.a();
                        dj4 dj4Var = pc3Var.c0;
                        dj4Var.getClass();
                        dj4Var.b(jx2Var, iA, 0);
                        dj4Var.a(jMax, 1, iA, 0, null);
                        pc3Var.d0 = true;
                    }
                }
                this.V = this.S;
            }
            return -1;
        }
        int i8 = bn0Var.read(bArr, i, Math.min(this.V, i2));
        if (i8 != -1) {
            this.V -= i8;
        }
        return i8;
    }
}
