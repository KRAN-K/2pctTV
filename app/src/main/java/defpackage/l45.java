package defpackage;

import org.clipbox.player.subtitle.WhisperNative;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class l45 implements AutoCloseable {
    public long R;

    @Override // java.lang.AutoCloseable
    public final void close() {
        long j = this.R;
        this.R = 0L;
        if (j != 0) {
            try {
                WhisperNative.a.nativeRelease(j);
            } catch (Throwable th) {
                o56.a(th);
            }
        }
    }
}
