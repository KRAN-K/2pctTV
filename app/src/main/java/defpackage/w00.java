package defpackage;

import android.hardware.camera2.CameraDevice;
import android.os.SystemClock;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w00 extends CameraDevice.StateCallback {
    public final ds3 a;
    public final zj1 b;
    public v00 c;
    public ScheduledFuture d;
    public final u00 e;
    public final /* synthetic */ x00 f;

    public w00(x00 x00Var, ds3 ds3Var, zj1 zj1Var, long j) {
        this.f = x00Var;
        this.a = ds3Var;
        this.b = zj1Var;
        this.e = new u00(this, j);
    }

    public final boolean a() {
        if (this.d == null) {
            return false;
        }
        this.f.t("Cancelling scheduled re-open: " + this.c);
        this.c.S = true;
        this.c = null;
        this.d.cancel(false);
        this.d = null;
        return true;
    }

    public final void b() {
        n26.f(null, this.c == null);
        n26.f(null, this.d == null);
        u00 u00Var = this.e;
        u00Var.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (u00Var.b == -1) {
            u00Var.b = jUptimeMillis;
        }
        long j = jUptimeMillis - u00Var.b;
        long jC = u00Var.c();
        x00 x00Var = this.f;
        if (j >= jC) {
            u00Var.b = -1L;
            ej5.b("Camera2CameraImpl", "Camera reopening attempted for " + u00Var.c() + "ms without success.");
            x00Var.F(4, null, false);
            return;
        }
        this.c = new v00(this, this.a);
        x00Var.t("Attempting camera re-open in " + u00Var.b() + "ms: " + this.c + " activeResuming = " + x00Var.t0);
        this.d = this.b.schedule(this.c, (long) u00Var.b(), TimeUnit.MILLISECONDS);
    }

    public final boolean c() {
        x00 x00Var = this.f;
        if (!x00Var.t0) {
            return false;
        }
        int i = x00Var.b0;
        return i == 1 || i == 2;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        this.f.t("CameraDevice.onClosed()");
        n26.f("Unexpected onClose callback on camera device: " + cameraDevice, this.f.a0 == null);
        int iB = t00.B(this.f.y0);
        if (iB == 1 || iB == 4) {
            n26.f(null, this.f.d0.isEmpty());
            this.f.r();
        } else {
            if (iB != 5 && iB != 6) {
                throw new IllegalStateException("Camera closed while in state: ".concat(t00.C(this.f.y0)));
            }
            x00 x00Var = this.f;
            int i = x00Var.b0;
            if (i == 0) {
                x00Var.J(false);
            } else {
                x00Var.t("Camera closed due to error: ".concat(x00.v(i)));
                b();
            }
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        this.f.t("CameraDevice.onDisconnected()");
        onError(cameraDevice, 1);
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        x00 x00Var = this.f;
        x00Var.a0 = cameraDevice;
        x00Var.b0 = i;
        k65 k65Var = x00Var.x0;
        ((x00) k65Var.T).t("Camera receive onErrorCallback");
        k65Var.d();
        int iB = t00.B(this.f.y0);
        if (iB != 1) {
            switch (iB) {
                case 4:
                    break;
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                    cameraDevice.getId();
                    t00.A(this.f.y0);
                    ej5.a("Camera2CameraImpl");
                    n26.f("Attempt to handle open error from non open state: ".concat(t00.C(this.f.y0)), this.f.y0 == 8 || this.f.y0 == 9 || this.f.y0 == 10 || this.f.y0 == 7 || this.f.y0 == 6);
                    int i2 = 3;
                    if (i != 1 && i != 2 && i != 4) {
                        ej5.b("Camera2CameraImpl", "Error observed on open (or opening) camera device " + cameraDevice.getId() + ": " + x00.v(i) + " closing camera.");
                        this.f.F(5, new kl(i == 3 ? 5 : 6, null), true);
                        this.f.q();
                        return;
                    }
                    cameraDevice.getId();
                    ej5.a("Camera2CameraImpl");
                    x00 x00Var2 = this.f;
                    n26.f("Can only reopen camera device after error if the camera device is actually in an error state.", x00Var2.b0 != 0);
                    if (i == 1) {
                        i2 = 2;
                    } else if (i == 2) {
                        i2 = 1;
                    }
                    x00Var2.F(7, new kl(i2, null), true);
                    x00Var2.q();
                    return;
                default:
                    throw new IllegalStateException("onError() should not be possible from state: ".concat(t00.C(this.f.y0)));
            }
        }
        String id = cameraDevice.getId();
        String strV = x00.v(i);
        String strA = t00.A(this.f.y0);
        StringBuilder sbT = t00.t("CameraDevice.onError(): ", id, " failed with ", strV, " while in ");
        sbT.append(strA);
        sbT.append(" state. Will finish closing camera.");
        ej5.b("Camera2CameraImpl", sbT.toString());
        this.f.q();
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        this.f.t("CameraDevice.onOpened()");
        x00 x00Var = this.f;
        x00Var.a0 = cameraDevice;
        x00Var.b0 = 0;
        this.e.b = -1L;
        int iB = t00.B(x00Var.y0);
        if (iB == 1 || iB == 4) {
            n26.f(null, this.f.d0.isEmpty());
            this.f.a0.close();
            this.f.a0 = null;
        } else {
            if (iB != 5 && iB != 6 && iB != 7) {
                throw new IllegalStateException("onOpened() should not be possible from state: ".concat(t00.C(this.f.y0)));
            }
            this.f.E(9);
            m30 m30Var = this.f.h0;
            String id = cameraDevice.getId();
            x00 x00Var2 = this.f;
            if (m30Var.e(id, x00Var2.g0.z(x00Var2.a0.getId()))) {
                this.f.B();
            }
        }
    }
}
