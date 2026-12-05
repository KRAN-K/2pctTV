package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z02 {
    public static volatile r33 b;
    public static volatile r33 c;
    public static final z02 a = new z02();
    public static final List d = jc0.v(TranslateLanguage.ENGLISH, TranslateLanguage.RUSSIAN, TranslateLanguage.HINDI, TranslateLanguage.PORTUGUESE);

    public static String b(String str) {
        xv1.f(str, TMDb3.Params.Key.LANGUAGE);
        Locale locale = Locale.US;
        xv1.e(locale, "US");
        String upperCase = str.toUpperCase(locale);
        xv1.e(upperCase, "toUpperCase(...)");
        return cd2.p("[", upperCase, "] Lampac");
    }

    public static String c(String str) {
        xv1.f(str, TMDb3.Params.Key.LANGUAGE);
        Locale locale = Locale.US;
        xv1.e(locale, "US");
        String upperCase = str.toUpperCase(locale);
        xv1.e(upperCase, "toUpperCase(...)");
        return "Lampac-".concat(upperCase);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object a(int i, String str, boolean z, Integer num, Integer num2, String str2, String str3, Integer num3, df1 df1Var, sj0 sj0Var) {
        x02 x02Var;
        if (sj0Var instanceof x02) {
            x02Var = (x02) sj0Var;
            int i2 = x02Var.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                x02Var.T = i2 - Integer.MIN_VALUE;
            } else {
                x02Var = new x02(this, sj0Var);
            }
        } else {
            x02Var = new x02(this, sj0Var);
        }
        x02 x02Var2 = x02Var;
        Object objB = x02Var2.R;
        tk0 tk0Var = tk0.R;
        int i3 = x02Var2.T;
        if (i3 == 0) {
            o56.d(objB);
            b41 b41VarD = c41.d();
            v02 v02VarP = b41VarD != null ? b41VarD.p() : null;
            if (v02VarP != null) {
                x02Var2.T = 1;
                objB = v02VarP.b(i, str, z, num, num2, str2, str3, num3, df1Var, x02Var2);
                if (objB == tk0Var) {
                    return tk0Var;
                }
            }
            return j21.R;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(objB);
        List list = (List) objB;
        if (list != null) {
            return list;
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object d(int i, String str, String str2, String str3, boolean z, Integer num, String str4, Integer num2, Integer num3, String str5, ky2 ky2Var, String str6, sj0 sj0Var) {
        y02 y02Var;
        if (sj0Var instanceof y02) {
            y02Var = (y02) sj0Var;
            int i2 = y02Var.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                y02Var.T = i2 - Integer.MIN_VALUE;
            } else {
                y02Var = new y02(this, sj0Var);
            }
        } else {
            y02Var = new y02(this, sj0Var);
        }
        Object obj = y02Var.R;
        tk0 tk0Var = tk0.R;
        int i3 = y02Var.T;
        if (i3 == 0) {
            o56.d(obj);
            b41 b41VarD = c41.d();
            v02 v02VarP = b41VarD != null ? b41VarD.p() : null;
            if (v02VarP != null) {
                y02Var.T = 1;
                Object objA = v02VarP.a(i, str, str2, str3, z, num, str4, num2, num3, str5, ky2Var, str6, y02Var);
                if (objA == tk0Var) {
                    return tk0Var;
                }
                obj = objA;
            }
            return j21.R;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        o56.d(obj);
        List list = (List) obj;
        if (list != null) {
            return list;
        }
        return j21.R;
    }
}
