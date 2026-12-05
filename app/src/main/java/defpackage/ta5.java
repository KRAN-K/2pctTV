package defpackage;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ta5 extends ua5 {
    public final int U;

    public ta5(byte[] bArr, int i) {
        super(bArr);
        va5.h(0, i, bArr.length);
        this.U = i;
    }

    @Override // defpackage.ua5, defpackage.va5
    public final byte d(int i) {
        int i2 = this.U;
        if (((i2 - (i + 1)) | i) >= 0) {
            return this.T[i];
        }
        if (i < 0) {
            throw new ArrayIndexOutOfBoundsException(cd2.l(i, "Index < 0: "));
        }
        throw new ArrayIndexOutOfBoundsException(t00.k(i, i2, "Index > length: ", ", "));
    }

    @Override // defpackage.ua5, defpackage.va5
    public final byte e(int i) {
        return this.T[i];
    }

    @Override // defpackage.ua5, defpackage.va5
    public final int f() {
        return this.U;
    }

    @Override // defpackage.ua5, defpackage.va5
    public final void g(int i, byte[] bArr) {
        System.arraycopy(this.T, 0, bArr, 0, i);
    }
}
