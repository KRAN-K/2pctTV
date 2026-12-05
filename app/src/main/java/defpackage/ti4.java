package defpackage;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.TotalCaptureResult;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ti4 {
    public final k00 a;
    public final bo2 b = new bo2(0);
    public final boolean c;
    public final ds3 d;
    public boolean e;
    public wz f;
    public boolean g;

    public ti4(k00 k00Var, e20 e20Var, ds3 ds3Var) {
        this.a = k00Var;
        this.d = ds3Var;
        this.c = hb6.a(new l7(e20Var, 2));
        k00Var.i(new j00() { // from class: ri4
            @Override // defpackage.j00
            public final boolean a(TotalCaptureResult totalCaptureResult) {
                ti4 ti4Var = this.a;
                if (ti4Var.f != null) {
                    Integer num = (Integer) totalCaptureResult.getRequest().get(CaptureRequest.FLASH_MODE);
                    if ((num != null && num.intValue() == 2) == ti4Var.g) {
                        ti4Var.f.a(null);
                        ti4Var.f = null;
                    }
                }
                return false;
            }
        });
    }

    public static void a(bo2 bo2Var, Integer num) {
        if (a96.b()) {
            bo2Var.h(num);
        } else {
            bo2Var.i(num);
        }
    }
}
