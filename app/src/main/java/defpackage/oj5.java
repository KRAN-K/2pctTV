package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class oj5 extends rj5 {
    public final int U;

    public oj5(byte[] bArr) {
        super(bArr);
        rj5.g(bArr.length);
        this.U = 47;
    }

    @Override // defpackage.rj5
    public final byte d(int i) {
        int i2 = this.U;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.S[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(cd2.l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(t00.k(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.rj5
    public final byte e(int i) {
        return this.S[i];
    }

    @Override // defpackage.rj5
    public final int f() {
        return this.U;
    }
}
