package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class c30 extends b30 {
    @Override // defpackage.b30, defpackage.v06
    public final CameraCharacteristics l(String str) throws l10 {
        try {
            return ((CameraManager) this.S).getCameraCharacteristics(str);
        } catch (CameraAccessException e) {
            throw new l10(e);
        }
    }

    @Override // defpackage.b30, defpackage.v06
    public final void w(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws l10 {
        try {
            ((CameraManager) this.S).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw new l10(e);
        }
    }
}
