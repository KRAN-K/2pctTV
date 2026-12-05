package defpackage;

import android.hardware.camera2.CaptureRequest;
import androidx.camera.camera2.internal.compat.quirk.ImageCapturePixelHDRPlusQuirk;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ms1 extends c10 {
    public static final ms1 b;

    static {
        new gl0(16);
        b = new ms1();
    }

    @Override // defpackage.c10
    public final void a(xv4 xv4Var, m40 m40Var) {
        super.a(xv4Var, m40Var);
        if (!(xv4Var instanceof ls1)) {
            throw new IllegalArgumentException("config is not ImageCaptureConfig");
        }
        ls1 ls1Var = (ls1) xv4Var;
        co2 co2VarJ = co2.j();
        pl plVar = ls1.S;
        if (ls1Var.h(plVar)) {
            int iIntValue = ((Integer) ls1Var.e(plVar)).intValue();
            if (((ImageCapturePixelHDRPlusQuirk) vu0.a.h(ImageCapturePixelHDRPlusQuirk.class)) != null) {
                if (iIntValue == 0) {
                    CaptureRequest.Key key = CaptureRequest.CONTROL_ENABLE_ZSL;
                    co2VarJ.m(h10.L(key), Boolean.TRUE);
                } else if (iIntValue == 1) {
                    CaptureRequest.Key key2 = CaptureRequest.CONTROL_ENABLE_ZSL;
                    co2VarJ.m(h10.L(key2), Boolean.FALSE);
                }
            }
        }
        m40Var.c(new h10(mv2.d(co2VarJ), 15));
    }
}
