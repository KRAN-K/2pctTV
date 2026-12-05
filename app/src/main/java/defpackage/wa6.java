package defpackage;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class wa6 {
    public static volatile Boolean a;

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0069 A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #1 {all -> 0x006c, blocks: (B:23:0x005f, B:25:0x0069), top: B:62:0x005f }] */
    /* JADX WARN: Code duplicated, block: B:29:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x0078  */
    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:60:0x007d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:22:0x005e, please report this as an issue */
    public static boolean a(Context context) {
        Object objA;
        UiModeManager uiModeManager;
        Object objA2;
        Integer num;
        boolean z;
        Object systemService;
        xv1.f(context, "ctx");
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        if (!applicationContext.getSharedPreferences("clipbox_prefs", 0).getBoolean("debug_force_tv", false)) {
            PackageManager packageManager = context.getPackageManager();
            if (!packageManager.hasSystemFeature("android.software.leanback") && !packageManager.hasSystemFeature("android.hardware.type.television")) {
                if (!k24.n(Build.MANUFACTURER, "Amazon")) {
                    systemService = context.getSystemService("uimode");
                    if (systemService instanceof UiModeManager) {
                        objA = (UiModeManager) systemService;
                    } else {
                        objA = null;
                    }
                    if (objA instanceof dm3) {
                        objA = null;
                    }
                    uiModeManager = (UiModeManager) objA;
                    if (uiModeManager != null) {
                        objA2 = Integer.valueOf(uiModeManager.getCurrentModeType());
                    } else {
                        objA2 = null;
                    }
                    num = (Integer) (objA2 instanceof dm3 ? null : objA2);
                    if (num != null) {
                    }
                    boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.touchscreen");
                    if (context.getResources().getConfiguration().smallestScreenWidthDp >= 600) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zHasSystemFeature) {
                        return false;
                    }
                }
                if (!context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv")) {
                    String str = Build.MODEL;
                    xv1.e(str, "MODEL");
                    if (!k24.u(str, "AFT", true)) {
                        try {
                            systemService = context.getSystemService("uimode");
                            if (systemService instanceof UiModeManager) {
                                objA = (UiModeManager) systemService;
                            } else {
                                objA = null;
                            }
                        } catch (Throwable th) {
                            objA = o56.a(th);
                        }
                        if (objA instanceof dm3) {
                            objA = null;
                        }
                        uiModeManager = (UiModeManager) objA;
                        if (uiModeManager != null) {
                            try {
                                objA2 = Integer.valueOf(uiModeManager.getCurrentModeType());
                            } catch (Throwable th2) {
                                objA2 = o56.a(th2);
                            }
                        } else {
                            objA2 = null;
                        }
                        num = (Integer) (objA2 instanceof dm3 ? null : objA2);
                        if (num != null || num.intValue() != 4) {
                            boolean zHasSystemFeature2 = packageManager.hasSystemFeature("android.hardware.touchscreen");
                            if (context.getResources().getConfiguration().smallestScreenWidthDp >= 600) {
                                z = true;
                            } else {
                                z = false;
                            }
                            return !zHasSystemFeature2 && z;
                        }
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0031  */
    public static boolean b(Context context) {
        xv1.f(context, "ctx");
        Boolean bool = a;
        if (bool != null) {
            return bool.booleanValue();
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            applicationContext = context;
        }
        boolean zA = false;
        String string = applicationContext.getSharedPreferences("clipbox_prefs", 0).getString("tv_ui_mode", "auto");
        String str = string != null ? string : "auto";
        if (str.equals("on")) {
            zA = true;
        } else if (!str.equals("off")) {
            zA = a(context);
        } else if (c96.c(context) || a(context)) {
            zA = true;
        }
        a = Boolean.valueOf(zA);
        return zA;
    }

    public static Class c(Context context) {
        xv1.f(context, "ctx");
        return b(context) ? TvHomeActivity.class : BrowseActivity.class;
    }

    public static int d(String str) {
        if (str == null) {
            return -1;
        }
        String strN = nl2.n(str);
        strN.getClass();
        switch (strN) {
            case "audio/eac3-joc":
            case "audio/ac3":
            case "audio/eac3":
                return 0;
            case "video/mp2p":
                return 10;
            case "video/mp2t":
                return 11;
            case "video/webm":
            case "audio/x-matroska":
            case "application/webm":
            case "audio/webm":
            case "video/x-matroska":
                return 6;
            case "audio/amr-wb":
            case "audio/amr":
            case "audio/3gpp":
                return 3;
            case "image/avif":
                return 21;
            case "image/heic":
            case "image/heif":
                return 20;
            case "image/jpeg":
                return 14;
            case "image/webp":
                return 18;
            case "application/mp4":
            case "audio/mp4":
            case "video/mp4":
                return 8;
            case "video/x-msvideo":
                return 16;
            case "text/vtt":
                return 13;
            case "image/bmp":
                return 19;
            case "image/png":
                return 17;
            case "video/x-flv":
                return 5;
            case "audio/ac4":
                return 1;
            case "audio/ogg":
                return 9;
            case "audio/wav":
                return 12;
            case "audio/flac":
                return 4;
            case "audio/midi":
                return 15;
            case "audio/mpeg":
                return 7;
            default:
                return -1;
        }
    }

    public static int e(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            return -1;
        }
        if (lastPathSegment.endsWith(".ac3") || lastPathSegment.endsWith(".ec3")) {
            return 0;
        }
        if (lastPathSegment.endsWith(".ac4")) {
            return 1;
        }
        if (lastPathSegment.endsWith(".adts") || lastPathSegment.endsWith(".aac")) {
            return 2;
        }
        if (lastPathSegment.endsWith(".amr")) {
            return 3;
        }
        if (lastPathSegment.endsWith(".flac")) {
            return 4;
        }
        if (lastPathSegment.endsWith(".flv")) {
            return 5;
        }
        if (lastPathSegment.endsWith(".mid") || lastPathSegment.endsWith(".midi") || lastPathSegment.endsWith(".smf")) {
            return 15;
        }
        if (lastPathSegment.startsWith(".mk", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".webm")) {
            return 6;
        }
        if (lastPathSegment.endsWith(".mp3")) {
            return 7;
        }
        if (lastPathSegment.endsWith(".mp4") || lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) || lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) || lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
            return 8;
        }
        if (lastPathSegment.startsWith(".og", lastPathSegment.length() - 4) || lastPathSegment.endsWith(".opus")) {
            return 9;
        }
        if (lastPathSegment.endsWith(".ps") || lastPathSegment.endsWith(".mpeg") || lastPathSegment.endsWith(".mpg") || lastPathSegment.endsWith(".m2p")) {
            return 10;
        }
        if (lastPathSegment.endsWith(".ts") || lastPathSegment.startsWith(".ts", lastPathSegment.length() - 4)) {
            return 11;
        }
        if (lastPathSegment.endsWith(".wav") || lastPathSegment.endsWith(".wave")) {
            return 12;
        }
        if (lastPathSegment.endsWith(".vtt") || lastPathSegment.endsWith(".webvtt")) {
            return 13;
        }
        if (lastPathSegment.endsWith(".jpg") || lastPathSegment.endsWith(".jpeg")) {
            return 14;
        }
        if (lastPathSegment.endsWith(".avi")) {
            return 16;
        }
        if (lastPathSegment.endsWith(".png")) {
            return 17;
        }
        if (lastPathSegment.endsWith(".webp")) {
            return 18;
        }
        if (lastPathSegment.endsWith(".bmp") || lastPathSegment.endsWith(".dib")) {
            return 19;
        }
        if (lastPathSegment.endsWith(".heic") || lastPathSegment.endsWith(".heif")) {
            return 20;
        }
        return lastPathSegment.endsWith(".avif") ? 21 : -1;
    }

    public static ws4 f(Context context) {
        xv1.f(context, "ctx");
        return b(context) ? ws4.R : ws4.S;
    }

    public static String g(Context context, ws4 ws4Var) {
        int i;
        int iOrdinal = ws4Var.ordinal();
        if (iOrdinal == 0) {
            i = R.string.tv_modern_layout;
        } else {
            if (iOrdinal != 1) {
                throw new ke0();
            }
            i = R.string.tv_phone_layout;
        }
        String string = context.getString(i);
        xv1.e(string, "getString(...)");
        return string;
    }

    public static void h(Context context, ws4 ws4Var) {
        String str;
        xv1.f(ws4Var, "layout");
        if (!c96.b(context)) {
            context.getApplicationContext().getSharedPreferences("clipbox_prefs", 0).edit().putBoolean("debug_force_tv", ws4Var != ws4.S).apply();
            c96.a = null;
        }
        int iOrdinal = ws4Var.ordinal();
        if (iOrdinal == 0) {
            str = "on";
        } else {
            if (iOrdinal != 1) {
                throw new ke0();
            }
            str = "off";
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        context.getSharedPreferences("clipbox_prefs", 0).edit().putString("tv_ui_mode", str).apply();
        a = null;
        c96.a = null;
        a = null;
    }
}
