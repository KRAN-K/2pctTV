package defpackage;

import android.media.MediaDataSource;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class c61 extends MediaDataSource {
    public long R;
    public final /* synthetic */ h61 S;

    public c61(h61 h61Var) {
        this.S = h61Var;
    }

    @Override // android.media.MediaDataSource
    public final long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public final int readAt(long j, byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.R;
            h61 h61Var = this.S;
            if (j2 != j) {
                if (j2 >= 0 && j >= j2 + ((long) h61Var.R.available())) {
                    return -1;
                }
                h61Var.d(j);
                this.R = j;
            }
            if (i2 > h61Var.R.available()) {
                i2 = h61Var.R.available();
            }
            int i3 = h61Var.read(bArr, i, i2);
            if (i3 >= 0) {
                this.R += (long) i3;
                return i3;
            }
        } catch (IOException unused) {
        }
        this.R = -1L;
        return -1;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }
}
