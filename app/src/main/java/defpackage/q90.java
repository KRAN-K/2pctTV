package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q90 implements vq3 {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    public final long f;

    public q90(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        int length = iArr.length;
        this.a = length;
        if (length > 0) {
            this.f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f = 0L;
        }
    }

    @Override // defpackage.vq3
    public final boolean e() {
        return true;
    }

    @Override // defpackage.vq3
    public final uq3 i(long j) {
        long[] jArr = this.e;
        int iE = lw4.e(jArr, j, true);
        long j2 = jArr[iE];
        long[] jArr2 = this.c;
        xq3 xq3Var = new xq3(j2, jArr2[iE]);
        if (j2 >= j || iE == this.a - 1) {
            return new uq3(xq3Var, xq3Var);
        }
        int i = iE + 1;
        return new uq3(xq3Var, new xq3(jArr[i], jArr2[i]));
    }

    @Override // defpackage.vq3
    public final long k() {
        return this.f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }
}
