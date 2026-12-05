package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import org.clipbox.player.subtitle.WhisperNative;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class d76 {
    public static ae0 a(df1... df1VarArr) {
        if (df1VarArr.length > 0) {
            return new ae0(df1VarArr, 0);
        }
        throw new IllegalArgumentException("Failed requirement.");
    }

    public static int b(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public static boolean c(Context context) {
        WhisperNative whisperNative = WhisperNative.a;
        if (((Boolean) WhisperNative.b.getValue()).booleanValue()) {
            String[] strArr = Build.SUPPORTED_64_BIT_ABIS;
            xv1.e(strArr, "SUPPORTED_64_BIT_ABIS");
            if (strArr.length != 0) {
                j93 j93Var = j93.a;
                if (!j93.v(context).getBoolean("speech_sync_too_slow", false)) {
                    Object systemService = context.getSystemService("activity");
                    ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
                    if ((activityManager == null || !activityManager.isLowRamDevice()) && Runtime.getRuntime().availableProcessors() >= 4) {
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
