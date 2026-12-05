package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class fz5 extends ax5 {
    public final byte[] g;

    public fz5(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.g = bArr;
    }

    @Override // defpackage.ax5
    public final byte[] C0() {
        return this.g;
    }
}
