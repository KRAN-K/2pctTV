package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.SessionConfiguration;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class o20 extends n20 {
    @Override // defpackage.n20
    public final void l(mt3 mt3Var) throws l10 {
        SessionConfiguration sessionConfiguration = (SessionConfiguration) mt3Var.a.a();
        sessionConfiguration.getClass();
        try {
            ((CameraDevice) this.R).createCaptureSession(sessionConfiguration);
        } catch (CameraAccessException e) {
            throw new l10(e);
        }
    }
}
