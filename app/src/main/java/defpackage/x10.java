package defpackage;

import android.hardware.camera2.CameraCaptureSession;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x10 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ y10 S;
    public final /* synthetic */ CameraCaptureSession T;

    public /* synthetic */ x10(y10 y10Var, CameraCaptureSession cameraCaptureSession, int i) {
        this.R = i;
        this.S = y10Var;
        this.T = cameraCaptureSession;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                this.S.a.onActive(this.T);
                break;
            case 1:
                this.S.a.onClosed(this.T);
                break;
            case 2:
                this.S.a.onCaptureQueueEmpty(this.T);
                break;
            case 3:
                this.S.a.onConfigured(this.T);
                break;
            case 4:
                this.S.a.onReady(this.T);
                break;
            default:
                this.S.a.onConfigureFailed(this.T);
                break;
        }
    }
}
