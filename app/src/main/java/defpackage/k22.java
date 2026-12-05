package defpackage;

import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class k22 extends OutputStream {
    public final /* synthetic */ int R;
    public long S;

    @Override // java.io.OutputStream
    public final void write(int i) {
        switch (this.R) {
            case 0:
                this.S++;
                break;
            default:
                this.S++;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) {
        switch (this.R) {
            case 0:
                this.S += (long) bArr.length;
                break;
            default:
                this.S += (long) bArr.length;
                break;
        }
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) {
        int i3;
        int length;
        int i4;
        switch (this.R) {
            case 0:
                if (i >= 0 && i <= bArr.length && i2 >= 0 && (i3 = i + i2) <= bArr.length && i3 >= 0) {
                    this.S += (long) i2;
                    return;
                }
                throw new IndexOutOfBoundsException();
            default:
                if (i >= 0 && i <= (length = bArr.length) && i2 >= 0 && (i4 = i + i2) <= length && i4 >= 0) {
                    this.S += (long) i2;
                    return;
                }
                throw new IndexOutOfBoundsException();
        }
    }
}
