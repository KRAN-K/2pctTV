package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class bi implements ot2 {
    public long R;
    public long S;
    public Object T;
    public Object U;

    public bi(int i, long j) {
        r26.g(((o9) this.T) == null);
        this.R = j;
        this.S = j + ((long) i);
    }

    @Override // defpackage.ot2
    public long b(v71 v71Var) {
        long j = this.S;
        if (j < 0) {
            return -1L;
        }
        long j2 = -(j + 2);
        this.S = -1L;
        return j2;
    }

    @Override // defpackage.ot2
    public vq3 m() {
        r26.g(this.R != -1);
        return new cn((bb1) this.T, this.R, 1);
    }

    @Override // defpackage.ot2
    public void u(long j) {
        long[] jArr = (long[]) ((sp5) this.U).R;
        this.S = jArr[lw4.e(jArr, j, true)];
    }

    public bi(String str, byte[] bArr, long j, long j2) {
        this.T = str;
        this.U = bArr;
        this.R = j;
        this.S = j2;
    }
}
