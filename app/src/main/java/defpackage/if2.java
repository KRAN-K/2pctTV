package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class if2 {
    public final /* synthetic */ int a;
    public final boolean b;
    public final List c;

    public if2(ArrayList arrayList, boolean z) {
        this.a = 0;
        if (arrayList.isEmpty()) {
            this.c = Collections.EMPTY_LIST;
        } else {
            this.c = Collections.unmodifiableList(new ArrayList(arrayList));
        }
        this.b = z;
    }

    public static if2 b(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("routes");
        if (parcelableArrayList != null) {
            for (int i = 0; i < parcelableArrayList.size(); i++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i);
                arrayList.add(bundle2 != null ? new oe2(bundle2) : null);
            }
        }
        return new if2(arrayList, bundle.getBoolean("supportsDynamicGroupRoute", false));
    }

    public CameraCaptureSession.CaptureCallback a(CameraCaptureSession.CaptureCallback captureCallback) {
        if (!this.b) {
            return captureCallback;
        }
        i00 i00Var = new i00(3);
        s42 s42Var = (s42) i00Var.b;
        this.c.add(s42Var);
        s42Var.a(new rk3(this, i00Var, s42Var, 0), a66.a());
        return new a10(Arrays.asList(i00Var, captureCallback));
    }

    public s42 c() {
        List list = this.c;
        if (list.isEmpty()) {
            return gt1.T;
        }
        c42 c42Var = new c42(new ArrayList(new ArrayList(list)), false, a66.a());
        ki2 ki2Var = new ki2(26);
        return di5.f(di5.h(c42Var, new b11(ki2Var, 5), a66.a()));
    }

    public void d() {
        LinkedList linkedList = new LinkedList(this.c);
        while (!linkedList.isEmpty()) {
            s42 s42Var = (s42) linkedList.poll();
            Objects.requireNonNull(s42Var);
            s42Var.cancel(true);
        }
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("MediaRouteProviderDescriptor{ routes=");
                List list = this.c;
                sb.append(Arrays.toString(list.toArray()));
                sb.append(", isValid=");
                int size = list.size();
                boolean z = false;
                for (int i = 0; i < size; i++) {
                    oe2 oe2Var = (oe2) list.get(i);
                    if (oe2Var == null || !oe2Var.e()) {
                        return t00.q(" }", sb, z);
                    }
                }
                z = true;
                return t00.q(" }", sb, z);
            default:
                return super.toString();
        }
    }

    public if2(boolean z) {
        this.a = 1;
        this.c = Collections.synchronizedList(new ArrayList());
        this.b = z;
    }
}
