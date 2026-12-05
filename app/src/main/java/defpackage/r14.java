package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class r14 implements Closeable {
    public final FileInputStream R;
    public final Charset S;
    public byte[] T;
    public int U;
    public int V;

    public r14(FileInputStream fileInputStream, Charset charset) {
        if (charset == null) {
            throw null;
        }
        if (!charset.equals(iw4.a)) {
            throw new IllegalArgumentException("Unsupported encoding");
        }
        this.R = fileInputStream;
        this.S = charset;
        this.T = new byte[8192];
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0040  */
    public final String a() {
        int i;
        synchronized (this.R) {
            try {
                byte[] bArr = this.T;
                if (bArr == null) {
                    throw new IOException("LineReader is closed");
                }
                if (this.U >= this.V) {
                    int i2 = this.R.read(bArr, 0, bArr.length);
                    if (i2 == -1) {
                        throw new EOFException();
                    }
                    this.U = 0;
                    this.V = i2;
                }
                for (int i3 = this.U; i3 != this.V; i3++) {
                    byte[] bArr2 = this.T;
                    if (bArr2[i3] == 10) {
                        int i4 = this.U;
                        if (i3 != i4) {
                            i = i3 - 1;
                            if (bArr2[i] != 13) {
                                i = i3;
                            }
                        } else {
                            i = i3;
                        }
                        String str = new String(bArr2, i4, i - i4, this.S.name());
                        this.U = i3 + 1;
                        return str;
                    }
                }
                q14 q14Var = new q14(this, (this.V - this.U) + 80);
                while (true) {
                    byte[] bArr3 = this.T;
                    int i5 = this.U;
                    q14Var.write(bArr3, i5, this.V - i5);
                    this.V = -1;
                    FileInputStream fileInputStream = this.R;
                    byte[] bArr4 = this.T;
                    int i6 = fileInputStream.read(bArr4, 0, bArr4.length);
                    if (i6 == -1) {
                        throw new EOFException();
                    }
                    this.U = 0;
                    this.V = i6;
                    for (int i7 = 0; i7 != this.V; i7++) {
                        byte[] bArr5 = this.T;
                        if (bArr5[i7] == 10) {
                            int i8 = this.U;
                            if (i7 != i8) {
                                q14Var.write(bArr5, i8, i7 - i8);
                            }
                            this.U = i7 + 1;
                            return q14Var.toString();
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.R) {
            try {
                if (this.T != null) {
                    this.T = null;
                    this.R.close();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
