package defpackage;

import android.hardware.camera2.CameraDevice;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m20 implements Runnable {
    public final /* synthetic */ int R;
    public final /* synthetic */ q00 S;
    public final /* synthetic */ CameraDevice T;

    public /* synthetic */ m20(q00 q00Var, CameraDevice cameraDevice, int i) {
        this.R = i;
        this.S = q00Var;
        this.T = cameraDevice;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.R) {
            case 0:
                ((CameraDevice.StateCallback) this.S.b).onClosed(this.T);
                break;
            case 1:
                ((CameraDevice.StateCallback) this.S.b).onDisconnected(this.T);
                break;
            default:
                ((CameraDevice.StateCallback) this.S.b).onOpened(this.T);
                break;
        }
    }
}
