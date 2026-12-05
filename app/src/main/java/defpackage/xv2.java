package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class xv2 extends vv2 {
    @Override // defpackage.vv2
    public final void a(Surface surface) {
        ((OutputConfiguration) c()).addSurface(surface);
    }

    @Override // defpackage.vv2
    public final void b() {
        ((OutputConfiguration) c()).enableSurfaceSharing();
    }

    @Override // defpackage.vv2
    public Object c() {
        Object obj = this.a;
        n26.b(obj instanceof wv2);
        return ((wv2) obj).a;
    }

    @Override // defpackage.vv2
    public String d() {
        return ((wv2) this.a).b;
    }

    @Override // defpackage.vv2
    public final boolean f() {
        throw new AssertionError("isSurfaceSharingEnabled() should not be called on API >= 26");
    }

    @Override // defpackage.vv2
    public void g(long j) {
        ((wv2) this.a).c = j;
    }

    @Override // defpackage.vv2
    public void i(String str) {
        ((wv2) this.a).b = str;
    }
}
