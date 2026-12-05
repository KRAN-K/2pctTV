package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h61 extends d61 {
    public h61(byte[] bArr) {
        super(bArr);
        this.R.mark(Integer.MAX_VALUE);
    }

    public final void d(long j) throws IOException {
        int i = this.T;
        if (i > j) {
            this.T = 0;
            this.R.reset();
        } else {
            j -= (long) i;
        }
        a((int) j);
    }

    public h61(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.R.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
