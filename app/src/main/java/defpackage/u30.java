package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class u30 {
    public static final k30 a;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(new l22(2));
        a = new k30(linkedHashSet);
    }

    public static void a(Context context, rt0 rt0Var, k30 k30Var) throws t30 {
        Integer numB;
        int i = 0;
        IllegalArgumentException illegalArgumentException = null;
        if (Build.VERSION.SDK_INT >= 34 && s30.b(context) != 0) {
            LinkedHashSet linkedHashSetS = rt0Var.s();
            if (linkedHashSetS.isEmpty()) {
                throw new t30("No cameras available", 0, null);
            }
            s30.b(context);
            linkedHashSetS.size();
            ej5.a("CameraValidator");
            return;
        }
        if (k30Var != null) {
            try {
                numB = k30Var.b();
                if (numB == null) {
                    ej5.h("CameraValidator");
                    return;
                }
            } catch (IllegalStateException e) {
                ej5.c("CameraValidator", "Cannot get lens facing from the availableCamerasSelector don't verify the camera lens facing.", e);
                return;
            }
        } else {
            numB = null;
        }
        String str = Build.DEVICE;
        ej5.a("CameraValidator");
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera") && (k30Var == null || numB.intValue() == 1)) {
                k30.c.c(rt0Var.s());
                i = 1;
            }
        } catch (IllegalArgumentException e2) {
            illegalArgumentException = e2;
            ej5.i("CameraValidator");
        }
        try {
            if (packageManager.hasSystemFeature("android.hardware.camera.front") && (k30Var == null || numB.intValue() == 0)) {
                k30.b.c(rt0Var.s());
                i++;
            }
        } catch (IllegalArgumentException e3) {
            illegalArgumentException = e3;
            ej5.i("CameraValidator");
        }
        try {
            a.c(rt0Var.s());
            ej5.a("CameraValidator");
            i++;
        } catch (IllegalArgumentException unused) {
        }
        if (illegalArgumentException == null) {
            return;
        }
        ej5.b("CameraValidator", "Camera LensFacing verification failed, existing cameras: " + rt0Var.s());
        throw new t30("Expected camera missing from device.", i, illegalArgumentException);
    }
}
