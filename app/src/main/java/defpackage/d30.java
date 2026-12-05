package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraManager;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class d30 extends c30 {
    @Override // defpackage.v06
    public final Set m() throws l10 {
        try {
            return ((CameraManager) this.S).getConcurrentCameraIds();
        } catch (CameraAccessException e) {
            throw new l10(e);
        }
    }
}
