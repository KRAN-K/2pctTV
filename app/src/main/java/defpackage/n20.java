package defpackage;

import android.hardware.camera2.CameraAccessException;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.params.InputConfiguration;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class n20 extends ud {
    public void l(mt3 mt3Var) throws l10 {
        CameraDevice cameraDevice = (CameraDevice) this.R;
        cameraDevice.getClass();
        lt3 lt3Var = mt3Var.a;
        lt3Var.e().getClass();
        List listF = lt3Var.f();
        if (listF == null) {
            throw new IllegalArgumentException("Invalid output configurations");
        }
        if (lt3Var.c() == null) {
            throw new IllegalArgumentException("Invalid executor");
        }
        cameraDevice.getId();
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            String strD = ((tv2) it.next()).a.d();
            if (strD != null && !strD.isEmpty()) {
                ej5.h("CameraDeviceCompat");
            }
        }
        y10 y10Var = new y10(lt3Var.c(), lt3Var.e());
        List listF2 = lt3Var.f();
        p20 p20Var = (p20) this.S;
        p20Var.getClass();
        Handler handler = p20Var.a;
        ru1 ru1VarB = lt3Var.b();
        try {
            if (ru1VarB != null) {
                InputConfiguration inputConfiguration = ru1VarB.a.a;
                inputConfiguration.getClass();
                cameraDevice.createReprocessableCaptureSessionByConfigurations(inputConfiguration, mt3.a(listF2), y10Var, handler);
            } else {
                if (lt3Var.d() != 1) {
                    cameraDevice.createCaptureSessionByOutputConfigurations(mt3.a(listF2), y10Var, handler);
                    return;
                }
                ArrayList arrayList = new ArrayList(listF2.size());
                Iterator it2 = listF2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((tv2) it2.next()).a.e());
                }
                cameraDevice.createConstrainedHighSpeedCaptureSession(arrayList, y10Var, handler);
            }
        } catch (CameraAccessException e) {
            throw new l10(e);
        }
    }
}
