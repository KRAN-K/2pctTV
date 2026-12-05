package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class c96 {
    public static Boolean a;

    public static boolean a(Context context) {
        xv1.f(context, "ctx");
        if (!k24.n(Build.MANUFACTURER, "Amazon")) {
            return false;
        }
        if (!context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
            String str = Build.MODEL;
            xv1.e(str, "MODEL");
            if (!k24.u(str, "AFT", true)) {
                return false;
            }
        }
        return true;
    }

    public static boolean b(Context context) {
        Object objA;
        Object objA2;
        xv1.f(context, "ctx");
        PackageManager packageManager = context.getPackageManager();
        if (!packageManager.hasSystemFeature("android.software.leanback") && !packageManager.hasSystemFeature("android.hardware.type.television") && !a(context)) {
            try {
                Object systemService = context.getSystemService("uimode");
                objA = systemService instanceof UiModeManager ? (UiModeManager) systemService : null;
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            UiModeManager uiModeManager = (UiModeManager) objA;
            if (uiModeManager != null) {
                try {
                    objA2 = Integer.valueOf(uiModeManager.getCurrentModeType());
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
            } else {
                objA2 = null;
            }
            Integer num = (Integer) (objA2 instanceof dm3 ? null : objA2);
            if (num == null || num.intValue() != 4) {
                return !packageManager.hasSystemFeature("android.hardware.touchscreen");
            }
        }
        return true;
    }

    public static boolean c(Context context) {
        xv1.f(context, "ctx");
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        boolean zB = applicationContext.getSharedPreferences("clipbox_prefs", 0).getBoolean("debug_force_tv", false) ? true : b(context);
        a = Boolean.valueOf(zB);
        return zB;
    }

    public static th1 d(bf1 bf1Var) {
        th1 th1Var = new th1(bf1Var);
        th1Var.setDaemon(true);
        th1Var.start();
        return th1Var;
    }
}
