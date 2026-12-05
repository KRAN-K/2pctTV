package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mu implements kw3 {
    @Override // defpackage.kw3
    public final void M(hx hxVar, long j) throws EOFException {
        hxVar.skip(j);
    }

    @Override // defpackage.kw3
    public final sb4 c() {
        return sb4.d;
    }

    @Override // defpackage.kw3, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
    }

    @Override // defpackage.kw3, java.io.Flushable
    public final void flush() {
    }
}
