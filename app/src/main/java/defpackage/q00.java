package defpackage;

import android.graphics.SurfaceTexture;
import android.hardware.camera2.CameraDevice;
import android.os.Handler;
import android.util.ArrayMap;
import android.view.Surface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class q00 extends CameraDevice.StateCallback {
    public final /* synthetic */ int a = 1;
    public final Object b;
    public final Object c;

    public q00(Executor executor, CameraDevice.StateCallback stateCallback) {
        this.c = executor;
        this.b = stateCallback;
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onClosed(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                ((x00) this.c).t("openCameraConfigAndClose camera closed");
                ((wz) this.b).a(null);
                break;
            default:
                ((Executor) this.c).execute(new m20(this, cameraDevice, 0));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onDisconnected(CameraDevice cameraDevice) {
        switch (this.a) {
            case 0:
                ((x00) this.c).t("openCameraConfigAndClose camera disconnected");
                ((wz) this.b).a(null);
                break;
            default:
                ((Executor) this.c).execute(new m20(this, cameraDevice, 1));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onError(CameraDevice cameraDevice, int i) {
        switch (this.a) {
            case 0:
                ((x00) this.c).t("openCameraConfigAndClose camera error " + i);
                ((wz) this.b).a(null);
                break;
            default:
                ((Executor) this.c).execute(new k7(this, cameraDevice, i, 4));
                break;
        }
    }

    @Override // android.hardware.camera2.CameraDevice.StateCallback
    public final void onOpened(CameraDevice cameraDevice) {
        int i = this.a;
        Object obj = this.c;
        switch (i) {
            case 0:
                x00 x00Var = (x00) obj;
                ds3 ds3Var = x00Var.T;
                x00Var.t("openCameraConfigAndClose camera opened");
                y40 y40Var = new y40(x00Var.v0, new rk1(Collections.EMPTY_LIST), false);
                SurfaceTexture surfaceTexture = new SurfaceTexture(0);
                surfaceTexture.setDefaultBufferSize(640, 480);
                Surface surface = new Surface(surfaceTexture);
                it1 it1Var = new it1(surface);
                di5.f(it1Var.e).a(new g(surface, surfaceTexture, 12), a66.a());
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                HashSet hashSet = new HashSet();
                co2 co2VarJ = co2.j();
                ArrayList arrayList = new ArrayList();
                fo2 fo2VarA = fo2.a();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                qc0 qc0VarA = lm.a(it1Var);
                qc0VarA.W = e01.d;
                linkedHashSet.add(qc0VarA.b());
                x00Var.t("Start configAndClose.");
                ArrayList arrayList5 = new ArrayList(linkedHashSet);
                ArrayList arrayList6 = new ArrayList(arrayList2);
                ArrayList arrayList7 = new ArrayList(arrayList3);
                ArrayList arrayList8 = new ArrayList(arrayList4);
                ArrayList arrayList9 = new ArrayList(hashSet);
                mv2 mv2VarD = mv2.d(co2VarJ);
                ArrayList arrayList10 = new ArrayList(arrayList);
                x84 x84Var = x84.b;
                ArrayMap arrayMap = new ArrayMap();
                ArrayMap arrayMap2 = fo2VarA.a;
                for (String str : arrayMap2.keySet()) {
                    arrayMap.put(str, arrayMap2.get(str));
                }
                it3 it3Var = new it3(arrayList5, arrayList6, arrayList7, arrayList8, new n40(arrayList9, mv2VarD, 1, arrayList10, false, new x84(arrayMap), null), null, null, null);
                jl2 jl2Var = x00Var.p0;
                int i2 = 0;
                s70 s70VarH = di5.h(gg1.b(f56.a(new ig1(y40Var.k(it3Var, cameraDevice, new e74((rk1) jl2Var.e, (rk1) jl2Var.f, (jl2) jl2Var.d, (ds3) jl2Var.a, (zj1) jl2Var.b, (Handler) jl2Var.c)), i2))), new p00(y40Var, it1Var, i2), ds3Var);
                Objects.requireNonNull(cameraDevice);
                s70VarH.a(new d3(cameraDevice, 10), ds3Var);
                break;
            default:
                ((Executor) obj).execute(new m20(this, cameraDevice, 2));
                break;
        }
    }

    public q00(x00 x00Var, wz wzVar) {
        this.c = x00Var;
        this.b = wzVar;
    }
}
