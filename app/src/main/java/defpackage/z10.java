package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CaptureRequest;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class z10 extends sp5 {
    @Override // defpackage.sp5
    public final int a(ArrayList arrayList, ds3 ds3Var, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.R).captureBurstRequests(arrayList, ds3Var, captureCallback);
    }

    @Override // defpackage.sp5
    public final int m(CaptureRequest captureRequest, ds3 ds3Var, CameraCaptureSession.CaptureCallback captureCallback) {
        return ((CameraCaptureSession) this.R).setSingleRepeatingRequest(captureRequest, ds3Var, captureCallback);
    }
}
