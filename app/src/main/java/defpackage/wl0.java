package defpackage;

import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wl0 implements Closeable {
    public fd3 R;
    public le0 S;
    public fd3 T;
    public b11 U;
    public fd3 V;
    public fd3 W;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        ((bo3) ((p51) this.V.get())).close();
    }
}
