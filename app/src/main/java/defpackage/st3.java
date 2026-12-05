package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.Preview3AThreadCrashQuirk;
import androidx.camera.camera2.internal.compat.quirk.StillCaptureFlashStopRepeatingQuirk;
import androidx.camera.camera2.internal.compat.quirk.TorchIsClosedAfterImageCapturingQuirk;
import androidx.camera.core.internal.compat.quirk.SurfaceOrderQuirk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class st3 {
    public final boolean a;

    public st3(rk1 rk1Var) {
        this.a = rk1Var.g(Preview3AThreadCrashQuirk.class);
    }

    public static n40 a(n40 n40Var) {
        m40 m40Var = new m40();
        m40Var.R = n40Var.c;
        Iterator it = Collections.unmodifiableList(n40Var.a).iterator();
        while (it.hasNext()) {
            ((HashSet) m40Var.T).add((zs0) it.next());
        }
        m40Var.c(n40Var.b);
        co2 co2VarJ = co2.j();
        co2VarJ.m(h10.L(CaptureRequest.FLASH_MODE), 0);
        m40Var.c(new h10(mv2.d(co2VarJ), 15));
        return m40Var.d();
    }

    public boolean b(ArrayList arrayList, boolean z) {
        if (this.a && z) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Integer num = (Integer) ((CaptureRequest) obj).get(CaptureRequest.FLASH_MODE);
                if (num != null && num.intValue() == 2) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean c(ArrayList arrayList, boolean z) {
        if (this.a && z) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                int iIntValue = ((Integer) ((CaptureRequest) obj).get(CaptureRequest.CONTROL_AE_MODE)).intValue();
                if (iIntValue == 2 || iIntValue == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public st3(int i) {
        switch (i) {
            case 2:
                this.a = tu0.a.h(SurfaceOrderQuirk.class) != null;
                break;
            case 3:
                this.a = vu0.a.h(TorchIsClosedAfterImageCapturingQuirk.class) != null;
                break;
            default:
                this.a = ((StillCaptureFlashStopRepeatingQuirk) vu0.a.h(StillCaptureFlashStopRepeatingQuirk.class)) != null;
                break;
        }
    }

    public st3(boolean z) {
        this.a = z;
    }
}
