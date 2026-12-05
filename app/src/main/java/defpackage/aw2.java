package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class aw2 extends zv2 {
    @Override // defpackage.zv2, defpackage.xv2, defpackage.vv2
    public final Object c() {
        Object obj = this.a;
        n26.b(obj instanceof OutputConfiguration);
        return obj;
    }

    @Override // defpackage.zv2, defpackage.xv2, defpackage.vv2
    public final void g(long j) {
        ((OutputConfiguration) c()).setDynamicRangeProfile(j);
    }

    @Override // defpackage.vv2
    public final void h(int i) {
        ((OutputConfiguration) c()).setMirrorMode(i);
    }

    @Override // defpackage.vv2
    public final void j(long j) {
        if (j == -1) {
            return;
        }
        ((OutputConfiguration) c()).setStreamUseCase(j);
    }
}
