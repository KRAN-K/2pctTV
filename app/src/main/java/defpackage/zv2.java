package defpackage;

import android.hardware.camera2.params.OutputConfiguration;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zv2 extends xv2 {
    @Override // defpackage.xv2, defpackage.vv2
    public Object c() {
        Object obj = this.a;
        n26.b(obj instanceof yv2);
        return ((yv2) obj).a;
    }

    @Override // defpackage.xv2, defpackage.vv2
    public final String d() {
        return null;
    }

    @Override // defpackage.xv2, defpackage.vv2
    public void g(long j) {
        ((yv2) this.a).b = j;
    }

    @Override // defpackage.xv2, defpackage.vv2
    public final void i(String str) {
        ((OutputConfiguration) c()).setPhysicalCameraId(str);
    }
}
