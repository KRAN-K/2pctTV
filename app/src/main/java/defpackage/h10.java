package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class h10 extends m35 {
    public static final pl U = new pl("camera2.captureRequest.templateType", Integer.TYPE, null);
    public static final pl V = new pl("camera2.cameraCaptureSession.streamUseCase", Long.TYPE, null);
    public static final pl W = new pl("camera2.cameraDevice.stateCallback", CameraDevice.StateCallback.class, null);
    public static final pl X = new pl("camera2.cameraCaptureSession.stateCallback", CameraCaptureSession.StateCallback.class, null);
    public static final pl Y = new pl("camera2.cameraCaptureSession.captureCallback", CameraCaptureSession.CaptureCallback.class, null);
    public static final pl Z = new pl("camera2.cameraCaptureSession.physicalCameraId", String.class, null);

    public static pl L(CaptureRequest.Key key) {
        return new pl("camera2.captureRequest.option." + key.getName(), Object.class, key);
    }
}
