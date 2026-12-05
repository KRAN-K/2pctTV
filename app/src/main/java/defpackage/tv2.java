package defpackage;

import android.hardware.camera2.params.OutputConfiguration;
import android.os.Build;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class tv2 {
    public final vv2 a;

    public tv2(int i, Surface surface) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.a = new aw2(new OutputConfiguration(i, surface));
            return;
        }
        if (i2 >= 28) {
            this.a = new zv2(new yv2(new OutputConfiguration(i, surface)));
        } else if (i2 >= 26) {
            this.a = new xv2(new wv2(new OutputConfiguration(i, surface)));
        } else {
            this.a = new vv2(new uv2(new OutputConfiguration(i, surface)));
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tv2)) {
            return false;
        }
        return this.a.equals(((tv2) obj).a);
    }

    public final int hashCode() {
        return this.a.a.hashCode();
    }

    public tv2(vv2 vv2Var) {
        this.a = vv2Var;
    }
}
