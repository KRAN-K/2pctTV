package org.clipbox.player.subtitle;

import defpackage.di5;
import defpackage.dm3;
import defpackage.f74;
import defpackage.ic4;
import defpackage.o56;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class WebRtcVad implements AutoCloseable {
    public static final f74 S = di5.e(ic4.o0);
    public long R;

    public WebRtcVad() {
        Object objA;
        long jLongValue = 0;
        if (((Boolean) S.getValue()).booleanValue()) {
            try {
                objA = Long.valueOf(nativeCreate(3));
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            jLongValue = ((Number) (objA instanceof dm3 ? 0L : objA)).longValue();
        }
        this.R = jLongValue;
    }

    private static final native long nativeCreate(int i);

    private static final native void nativeFree(long j);

    private static final native int nativeProcess(long j, int i, short[] sArr, int i2, int i3, byte[] bArr);

    public final int a(short[] sArr, int i, byte[] bArr) {
        long j = this.R;
        if (j == 0) {
            return -1;
        }
        try {
            return nativeProcess(j, 16000, sArr, i, 160, bArr);
        } catch (Throwable unused) {
            return -1;
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        long j = this.R;
        this.R = 0L;
        if (j != 0) {
            try {
                nativeFree(j);
            } catch (Throwable th) {
                o56.a(th);
            }
        }
    }
}
