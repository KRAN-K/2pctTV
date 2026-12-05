package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fw3 implements x52 {
    public final long R = r52.f.getAndIncrement();
    public final in0 S;
    public final k04 T;
    public byte[] U;

    public fw3(bn0 bn0Var, in0 in0Var) {
        this.S = in0Var;
        this.T = new k04(bn0Var);
    }

    @Override // defpackage.x52
    public final void load() {
        k04 k04Var = this.T;
        k04Var.S = 0L;
        try {
            k04Var.e(this.S);
            int i = 0;
            while (i != -1) {
                int i2 = (int) k04Var.S;
                byte[] bArr = this.U;
                if (bArr == null) {
                    this.U = new byte[1024];
                } else if (i2 == bArr.length) {
                    this.U = Arrays.copyOf(bArr, bArr.length * 2);
                }
                byte[] bArr2 = this.U;
                i = k04Var.read(bArr2, i2, bArr2.length - i2);
            }
        } finally {
            q86.c(k04Var);
        }
    }

    @Override // defpackage.x52
    public final void cancelLoad() {
    }
}
