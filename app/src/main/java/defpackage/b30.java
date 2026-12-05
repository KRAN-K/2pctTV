package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class b30 extends v06 {
    public static boolean E(RuntimeException runtimeException) {
        StackTraceElement[] stackTrace;
        if (Build.VERSION.SDK_INT == 28) {
            if ((!runtimeException.getClass().equals(RuntimeException.class) || (stackTrace = runtimeException.getStackTrace()) == null || stackTrace.length < 0) ? false : "_enableShutterSound".equals(stackTrace[0].getMethodName())) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.v06
    public final void A(CameraManager.AvailabilityCallback availabilityCallback) {
        ((CameraManager) this.S).unregisterAvailabilityCallback(availabilityCallback);
    }

    @Override // defpackage.v06
    public CameraCharacteristics l(String str) throws l10 {
        try {
            return super.l(str);
        } catch (RuntimeException e) {
            if (E(e)) {
                throw new l10(e);
            }
            throw e;
        }
    }

    @Override // defpackage.v06
    public void w(String str, Executor executor, CameraDevice.StateCallback stateCallback) throws l10 {
        try {
            ((CameraManager) this.S).openCamera(str, executor, stateCallback);
        } catch (CameraAccessException e) {
            throw new l10(e);
        } catch (IllegalArgumentException e2) {
        } catch (SecurityException e3) {
            throw e3;
        } catch (RuntimeException e4) {
            if (!E(e4)) {
                throw e4;
            }
            throw new l10(e4);
        }
    }

    @Override // defpackage.v06
    public final void z(ds3 ds3Var, r00 r00Var) {
        ((CameraManager) this.S).registerAvailabilityCallback(ds3Var, r00Var);
    }
}
