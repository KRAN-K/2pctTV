package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sv0 implements dj4 {
    public final byte[] a = new byte[4096];

    @Override // defpackage.dj4
    public final void b(jx2 jx2Var, int i, int i2) {
        jx2Var.H(i);
    }

    @Override // defpackage.dj4
    public final int c(um0 um0Var, int i, boolean z) throws EOFException {
        byte[] bArr = this.a;
        int i2 = um0Var.read(bArr, 0, Math.min(bArr.length, i));
        if (i2 != -1) {
            return i2;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.dj4
    public final void d(mc1 mc1Var) {
    }

    @Override // defpackage.dj4
    public final void a(long j, int i, int i2, int i3, cj4 cj4Var) {
    }
}
