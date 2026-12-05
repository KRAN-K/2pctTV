package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ix2 {
    public static final List a = jc0.v(-1, 6, 9, 12, 16, 18);
    public static final nj0 b = e86.a(y76.c(new l44(), jw0.b));

    public static int a(Context context) {
        xv1.f(context, "ctx");
        int iJ = (j(context) < 0 || !f(context)) ? -1 : j(context);
        ic3 ic3Var = ic3.a;
        int iB = ic3.b(context);
        return (iJ < 0 || iB < 0) ? Math.max(iJ, iB) : Math.min(iJ, iB);
    }

    public static boolean b(Context context, String str) {
        xv1.f(context, "ctx");
        if (!h(context)) {
            return false;
        }
        Integer numB = y8.b(str);
        return numB == null || numB.intValue() > a(context);
    }

    public static boolean c(Context context, String str, boolean z) {
        Integer numB;
        xv1.f(context, "ctx");
        if (h(context)) {
            return !z || (numB = y8.b(str)) == null || numB.intValue() > a(context);
        }
        return false;
    }

    public static boolean d(Context context, String str) throws NoSuchAlgorithmException {
        String string;
        xv1.f(context, "ctx");
        xv1.f(str, "pin");
        j93 j93Var = j93.a;
        String string2 = j93.v(context).getString("parental_pin", null);
        if (string2 != null && (string = j93.v(context).getString("parental_salt", null)) != null) {
            String strG = g(str, string);
            if (string2.length() == strG.length()) {
                int length = string2.length();
                int iCharAt = 0;
                for (int i = 0; i < length; i++) {
                    iCharAt |= string2.charAt(i) ^ strG.charAt(i);
                }
                if (iCharAt == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void e(Context context) {
        ic3 ic3Var = ic3.a;
        if (ic3.d(context)) {
            j93 j93Var = j93.a;
            j93.v(context).edit().remove("parental_limit").apply();
        } else {
            j93 j93Var2 = j93.a;
            j93.v(context).edit().remove("parental_pin").remove("parental_limit").remove("parental_salt").apply();
            k(context);
        }
    }

    public static boolean f(Context context) {
        xv1.f(context, "ctx");
        j93 j93Var = j93.a;
        String string = j93.v(context).getString("parental_pin", null);
        return !(string == null || c24.J(string));
    }

    public static String g(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = sc0.f(str2, ":", str).getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        xv1.e(bArrDigest, "digest(...)");
        return yg.x(bArrDigest, jn1.Z);
    }

    public static boolean h(Context context) {
        xv1.f(context, "ctx");
        return a(context) >= 0;
    }

    public static String i(Context context, int i) {
        xv1.f(context, "ctx");
        if (i < 0) {
            String string = context.getString(R.string.parental_age_off);
            xv1.e(string, "getString(...)");
            return string;
        }
        String string2 = context.getString(R.string.parental_age_fmt, Integer.valueOf(i));
        xv1.e(string2, "getString(...)");
        return string2;
    }

    public static int j(Context context) {
        xv1.f(context, "ctx");
        j93 j93Var = j93.a;
        return j93.v(context).getInt("parental_limit", -1);
    }

    public static void k(Context context) {
        Context applicationContext = context.getApplicationContext();
        j93 j93Var = j93.a;
        xv1.c(applicationContext);
        String strD = j93Var.d(applicationContext);
        if (strD == null) {
            return;
        }
        l46.c(b, null, new j3(strD, n(applicationContext), applicationContext, null, 13), 3);
    }

    public static void l(Context context, int i) {
        j93 j93Var = j93.a;
        SharedPreferences.Editor editorEdit = j93.v(context).edit();
        if (!a.contains(Integer.valueOf(i))) {
            i = -1;
        }
        editorEdit.putInt("parental_limit", i).apply();
    }

    public static void m(Context context, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "pin");
        j93 j93Var = j93.a;
        String string = j93.v(context).getString("parental_salt", null);
        if (string == null) {
            byte[] bArr = new byte[16];
            new SecureRandom().nextBytes(bArr);
            string = yg.x(bArr, jn1.a0);
            j93.v(context).edit().putString("parental_salt", string).apply();
        }
        j93.v(context).edit().putString("parental_pin", g(str, string)).apply();
        k(context);
    }

    public static String n(Context context) {
        j93 j93Var = j93.a;
        String string = j93.v(context).getString("parental_pin", null);
        if (string == null) {
            string = "";
        }
        String string2 = j93.v(context).getString("parental_salt", null);
        if (string2 == null) {
            string2 = "";
        }
        return (c24.J(string) || c24.J(string2)) ? "" : sc0.f(string2, ":", string);
    }
}
