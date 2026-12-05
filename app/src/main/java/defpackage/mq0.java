package defpackage;

import java.io.EOFException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class mq0 implements v71 {
    public final um0 S;
    public final long T;
    public long U;
    public int W;
    public int X;
    public byte[] V = new byte[65536];
    public final byte[] R = new byte[4096];

    static {
        uc2.a("media3.extractor");
    }

    public mq0(um0 um0Var, long j, long j2) {
        this.S = um0Var;
        this.U = j;
        this.T = j2;
    }

    public final boolean a(int i, boolean z) throws EOFException, InterruptedIOException {
        c(i);
        int iG = this.X - this.W;
        while (iG < i) {
            int i2 = i;
            boolean z2 = z;
            iG = g(this.V, this.W, i2, iG, z2);
            if (iG == -1) {
                return false;
            }
            this.X = this.W + iG;
            i = i2;
            z = z2;
        }
        this.W += i;
        return true;
    }

    @Override // defpackage.v71
    public final boolean b(byte[] bArr, int i, int i2, boolean z) throws EOFException, InterruptedIOException {
        int iMin;
        int i3 = this.X;
        if (i3 == 0) {
            iMin = 0;
        } else {
            iMin = Math.min(i3, i2);
            System.arraycopy(this.V, 0, bArr, i, iMin);
            h(iMin);
        }
        int iG = iMin;
        while (iG < i2 && iG != -1) {
            iG = g(bArr, i, i2, iG, z);
        }
        if (iG != -1) {
            this.U += (long) iG;
        }
        return iG != -1;
    }

    public final void c(int i) {
        int i2 = this.W + i;
        byte[] bArr = this.V;
        if (i2 > bArr.length) {
            this.V = Arrays.copyOf(this.V, lw4.h(bArr.length * 2, 65536 + i2, i2 + 524288));
        }
    }

    @Override // defpackage.v71
    public final void d(int i, byte[] bArr, int i2) {
        j(bArr, i, i2, false);
    }

    public final int g(byte[] bArr, int i, int i2, int i3, boolean z) throws EOFException, InterruptedIOException {
        if (Thread.interrupted()) {
            throw new InterruptedIOException();
        }
        int i4 = this.S.read(bArr, i + i3, i2 - i3);
        if (i4 != -1) {
            return i3 + i4;
        }
        if (i3 == 0 && z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // defpackage.v71
    public final long getLength() {
        return this.T;
    }

    @Override // defpackage.v71
    public final long getPosition() {
        return this.U;
    }

    public final void h(int i) {
        int i2 = this.X - i;
        this.X = i2;
        this.W = 0;
        byte[] bArr = this.V;
        byte[] bArr2 = i2 < bArr.length - 524288 ? new byte[65536 + i2] : bArr;
        System.arraycopy(bArr, i, bArr2, 0, i2);
        this.V = bArr2;
    }

    @Override // defpackage.v71
    public final boolean j(byte[] bArr, int i, int i2, boolean z) {
        if (!a(i2, z)) {
            return false;
        }
        System.arraycopy(this.V, this.W - i2, bArr, i, i2);
        return true;
    }

    @Override // defpackage.v71
    public final long k() {
        return this.U + ((long) this.W);
    }

    @Override // defpackage.v71
    public final void l(int i) throws EOFException, InterruptedIOException {
        a(i, false);
    }

    @Override // defpackage.v71
    public final int m(int i, byte[] bArr, int i2) throws EOFException, InterruptedIOException {
        mq0 mq0Var;
        int iMin;
        c(i2);
        int i3 = this.X;
        int i4 = this.W;
        int i5 = i3 - i4;
        if (i5 == 0) {
            mq0Var = this;
            iMin = mq0Var.g(this.V, i4, i2, 0, true);
            if (iMin == -1) {
                return -1;
            }
            mq0Var.X += iMin;
        } else {
            mq0Var = this;
            iMin = Math.min(i2, i5);
        }
        System.arraycopy(mq0Var.V, mq0Var.W, bArr, i, iMin);
        mq0Var.W += iMin;
        return iMin;
    }

    @Override // defpackage.v71
    public final int n(int i) throws EOFException, InterruptedIOException {
        mq0 mq0Var;
        int iMin = Math.min(this.X, i);
        h(iMin);
        if (iMin == 0) {
            byte[] bArr = this.R;
            mq0Var = this;
            iMin = mq0Var.g(bArr, 0, Math.min(i, bArr.length), 0, true);
        } else {
            mq0Var = this;
        }
        if (iMin != -1) {
            mq0Var.U += (long) iMin;
        }
        return iMin;
    }

    @Override // defpackage.v71
    public final void q() {
        this.W = 0;
    }

    @Override // defpackage.um0
    public final int read(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        mq0 mq0Var;
        int i3 = this.X;
        int iG = 0;
        if (i3 != 0) {
            int iMin = Math.min(i3, i2);
            System.arraycopy(this.V, 0, bArr, i, iMin);
            h(iMin);
            iG = iMin;
        }
        if (iG == 0) {
            mq0Var = this;
            iG = mq0Var.g(bArr, i, i2, 0, true);
        } else {
            mq0Var = this;
        }
        if (iG != -1) {
            mq0Var.U += (long) iG;
        }
        return iG;
    }

    @Override // defpackage.v71
    public final void readFully(byte[] bArr, int i, int i2) throws EOFException, InterruptedIOException {
        b(bArr, i, i2, false);
    }

    @Override // defpackage.v71
    public final void s(int i) throws EOFException, InterruptedIOException {
        int iMin = Math.min(this.X, i);
        h(iMin);
        int iG = iMin;
        while (iG < i && iG != -1) {
            byte[] bArr = this.R;
            iG = g(bArr, -iG, Math.min(i, bArr.length + iG), iG, false);
        }
        if (iG != -1) {
            this.U += (long) iG;
        }
    }
}
