package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ua6 {
    public static String a(String str) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        Pattern patternCompile = Pattern.compile("[^a-z0-9]+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(lowerCase).replaceAll("_");
        xv1.e(strReplaceAll, "replaceAll(...)");
        return t00.z("logo_", c24.s0(strReplaceAll, '_'));
    }

    public static void b(Context context, String str) {
        xv1.f(str, "provider");
        try {
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fastload_health", 0);
            long j = sharedPreferences.getLong(str.concat("_t"), 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            sharedPreferences.edit().putInt(str.concat("_n"), ((j > 0L ? 1 : (j == 0L ? 0 : -1)) <= 0 || (jCurrentTimeMillis > 0L ? 1 : (jCurrentTimeMillis == 0L ? 0 : -1)) < 0 || (jCurrentTimeMillis > 21600000L ? 1 : (jCurrentTimeMillis == 21600000L ? 0 : -1)) >= 0 ? 0 : sharedPreferences.getInt(str.concat("_n"), 0)) + 1).putLong(str.concat("_t"), System.currentTimeMillis()).apply();
        } catch (Throwable th) {
            o56.a(th);
        }
    }

    public static boolean c(Context context, String str) {
        Object objA;
        xv1.f(str, "provider");
        try {
            boolean z = false;
            SharedPreferences sharedPreferences = context.getApplicationContext().getSharedPreferences("fastload_health", 0);
            if (sharedPreferences.getInt(str.concat("_n"), 0) >= 3) {
                long j = sharedPreferences.getLong(str.concat("_t"), 0L);
                long jCurrentTimeMillis = System.currentTimeMillis() - j;
                if (!(j <= 0 || jCurrentTimeMillis < 0 || jCurrentTimeMillis >= 21600000)) {
                    z = true;
                }
            }
            objA = Boolean.valueOf(z);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.FALSE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        return ((Boolean) objA).booleanValue();
    }
}
