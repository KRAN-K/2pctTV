package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class a80 extends mr {
    public int[] i;
    public int[] j;

    @Override // defpackage.wj
    public final void c(ByteBuffer byteBuffer) {
        int[] iArr = this.j;
        iArr.getClass();
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        ByteBuffer byteBufferK = k(((iLimit - iPosition) / this.b.d) * this.c.d);
        while (iPosition < iLimit) {
            for (int i : iArr) {
                byteBufferK.putShort(byteBuffer.getShort((i * 2) + iPosition));
            }
            iPosition += this.b.d;
        }
        byteBuffer.position(iLimit);
        byteBufferK.flip();
    }

    @Override // defpackage.mr
    public final uj g(uj ujVar) throws vj {
        int[] iArr = this.i;
        if (iArr == null) {
            return uj.e;
        }
        int i = ujVar.c;
        int i2 = ujVar.b;
        if (i != 2) {
            throw new vj(ujVar);
        }
        boolean z = i2 != iArr.length;
        int i3 = 0;
        while (i3 < iArr.length) {
            int i4 = iArr[i3];
            if (i4 >= i2) {
                throw new vj(ujVar);
            }
            z |= i4 != i3;
            i3++;
        }
        return z ? new uj(ujVar.a, iArr.length, 2) : uj.e;
    }

    @Override // defpackage.mr
    public final void h() {
        this.j = this.i;
    }

    @Override // defpackage.mr
    public final void j() {
        this.j = null;
        this.i = null;
    }
}
