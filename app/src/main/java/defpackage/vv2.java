package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.view.Surface;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class vv2 {
    public final Object a;

    public vv2(Object obj) {
        this.a = obj;
    }

    public void a(Surface surface) {
        if (e() == surface) {
            throw new IllegalStateException("Surface is already added!");
        }
        if (!f()) {
            throw new IllegalStateException("Cannot have 2 surfaces for a non-sharing configuration");
        }
        throw new IllegalArgumentException("Exceeds maximum number of surfaces");
    }

    public void b() {
        ((uv2) this.a).c = true;
    }

    public Object c() {
        Object obj = this.a;
        n26.b(obj instanceof uv2);
        return ((uv2) obj).a;
    }

    public String d() {
        return ((uv2) this.a).b;
    }

    public final Surface e() {
        return ((OutputConfiguration) c()).getSurface();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vv2)) {
            return false;
        }
        return Objects.equals(this.a, ((vv2) obj).a);
    }

    public boolean f() {
        return ((uv2) this.a).c;
    }

    public void g(long j) {
        ((uv2) this.a).d = j;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public void i(String str) {
        ((uv2) this.a).b = str;
    }

    public void h(int i) {
    }

    public void j(long j) {
    }
}
