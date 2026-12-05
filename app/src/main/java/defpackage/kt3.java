package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kt3 implements lt3 {
    public final List a;
    public final b20 b;
    public final ds3 c;
    public ru1 d = null;

    public kt3(ArrayList arrayList, ds3 ds3Var, b20 b20Var) {
        this.a = Collections.unmodifiableList(new ArrayList(arrayList));
        this.b = b20Var;
        this.c = ds3Var;
    }

    @Override // defpackage.lt3
    public final Object a() {
        return null;
    }

    @Override // defpackage.lt3
    public final ru1 b() {
        return this.d;
    }

    @Override // defpackage.lt3
    public final Executor c() {
        return this.c;
    }

    @Override // defpackage.lt3
    public final int d() {
        return 0;
    }

    @Override // defpackage.lt3
    public final CameraCaptureSession.StateCallback e() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof kt3) {
            kt3 kt3Var = (kt3) obj;
            List list = kt3Var.a;
            if (Objects.equals(this.d, kt3Var.d)) {
                List list2 = this.a;
                if (list2.size() == list.size()) {
                    for (int i = 0; i < list2.size(); i++) {
                        if (((tv2) list2.get(i)).equals(list.get(i))) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.lt3
    public final List f() {
        return this.a;
    }

    @Override // defpackage.lt3
    public final void h(ru1 ru1Var) {
        this.d = ru1Var;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() ^ 31;
        int i = (iHashCode << 5) - iHashCode;
        ru1 ru1Var = this.d;
        int iHashCode2 = (ru1Var == null ? 0 : ru1Var.a.a.hashCode()) ^ i;
        return (iHashCode2 << 5) - iHashCode2;
    }

    @Override // defpackage.lt3
    public final void g(CaptureRequest captureRequest) {
    }
}
