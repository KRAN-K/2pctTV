package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Build;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class l56 {
    public static lg3 a(String str, tj2 tj2Var) {
        tj2 tj2Var2;
        xv1.f(str, "<this>");
        Charset charset = u80.a;
        if (tj2Var != null) {
            Pattern pattern = tj2.d;
            Charset charsetA = tj2Var.a(null);
            if (charsetA == null) {
                tj2Var = ok5.c(tj2Var + "; charset=utf-8");
                tj2Var2 = tj2Var;
            } else {
                tj2Var2 = tj2Var;
                charset = charsetA;
            }
        } else {
            tj2Var2 = tj2Var;
        }
        hx hxVar = new hx();
        xv1.f(charset, "charset");
        int length = str.length();
        xv1.f(str, "string");
        if (length < 0) {
            throw new IllegalArgumentException(t00.k(length, 0, "endIndex < beginIndex: ", " < ").toString());
        }
        if (length > str.length()) {
            StringBuilder sbL = sc0.l(length, "endIndex > string.length: ", " > ");
            sbL.append(str.length());
            throw new IllegalArgumentException(sbL.toString().toString());
        }
        if (charset.equals(u80.a)) {
            hxVar.d0(0, length, str);
        } else {
            String strSubstring = str.substring(0, length);
            xv1.e(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            byte[] bytes = strSubstring.getBytes(charset);
            xv1.e(bytes, "this as java.lang.String).getBytes(charset)");
            hxVar.write(bytes, 0, bytes.length);
        }
        return new lg3(tj2Var2, hxVar.S, hxVar, 1);
    }

    public static boolean b(a30 a30Var, String str) throws lu1 {
        if ("robolectric".equals(Build.FINGERPRINT)) {
            return true;
        }
        try {
            int[] iArr = (int[]) a30Var.b(str).a(CameraCharacteristics.REQUEST_AVAILABLE_CAPABILITIES);
            if (iArr != null) {
                for (int i : iArr) {
                    if (i == 0) {
                        return true;
                    }
                }
            }
            return false;
        } catch (l10 e) {
            throw new lu1(new n30(e));
        }
    }
}
