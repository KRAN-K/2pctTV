package defpackage;

import android.os.SystemClock;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ol1 extends us {
    public int g;

    @Override // defpackage.p71
    public final void b(long j, long j2, long j3, List list, na2[] na2VarArr) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (a(this.g, jElapsedRealtime)) {
            for (int i = this.b - 1; i >= 0; i--) {
                if (!a(i, jElapsedRealtime)) {
                    this.g = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }
    }

    @Override // defpackage.p71
    public final int d() {
        return this.g;
    }

    @Override // defpackage.p71
    public final int o() {
        return 0;
    }

    @Override // defpackage.p71
    public final Object r() {
        return null;
    }
}
