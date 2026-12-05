package defpackage;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class px extends OutputStream {
    public final FileOutputStream R;
    public byte[] S;
    public final b96 T;
    public int U;

    public px(FileOutputStream fileOutputStream, b96 b96Var) {
        this.R = fileOutputStream;
        this.T = b96Var;
        this.S = (byte[]) b96Var.e(65536, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.R;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.S;
            if (bArr != null) {
                this.T.i(bArr);
                this.S = null;
            }
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i = this.U;
        FileOutputStream fileOutputStream = this.R;
        if (i > 0) {
            fileOutputStream.write(this.S, 0, i);
            this.U = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i) throws IOException {
        byte[] bArr = this.S;
        int i2 = this.U;
        int i3 = i2 + 1;
        this.U = i3;
        bArr[i2] = (byte) i;
        if (i3 != bArr.length || i3 <= 0) {
            return;
        }
        this.R.write(bArr, 0, i3);
        this.U = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        do {
            int i4 = i2 - i3;
            int i5 = i + i3;
            int i6 = this.U;
            FileOutputStream fileOutputStream = this.R;
            if (i6 == 0 && i4 >= this.S.length) {
                fileOutputStream.write(bArr, i5, i4);
                return;
            }
            int iMin = Math.min(i4, this.S.length - i6);
            System.arraycopy(bArr, i5, this.S, this.U, iMin);
            int i7 = this.U + iMin;
            this.U = i7;
            i3 += iMin;
            byte[] bArr2 = this.S;
            if (i7 == bArr2.length && i7 > 0) {
                fileOutputStream.write(bArr2, 0, i7);
                this.U = 0;
            }
        } while (i3 < i2);
    }
}
