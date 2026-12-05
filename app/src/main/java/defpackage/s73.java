package defpackage;

import android.webkit.JavascriptInterface;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.Iterator;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class s73 {
    public static final void a(String str, String str2) {
        y73 y73Var = y73.a;
        String strC = tw1.C(str);
        tw1 tw1Var = new tw1();
        tw1Var.y(str2, "error");
        y73.b.post(new y7(cd2.B("__cbFetchDone(", strC, ",", tw1.C(tw1Var.toString()), ")"), 2));
    }

    @JavascriptInterface
    public final void done(String str, String str2) {
        xv1.f(str, "callId");
        xv1.f(str2, "json");
        be0 be0Var = (be0) y73.f.get(str);
        if (be0Var != null) {
            ((ce0) be0Var).c0(str2);
        }
    }

    @JavascriptInterface
    public final void fetch(String str, String str2, String str3) {
        cq1 cq1VarC;
        Object objA;
        String str4;
        Object objA2;
        ut2 ut2Var;
        Iterator itN;
        Iterator itN2;
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "url");
        xv1.f(str3, "optsJson");
        gk3 gk3Var = null;
        tj2 tj2VarC = null;
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str2);
            cq1VarC = bq1Var.c();
        } catch (IllegalArgumentException unused) {
            cq1VarC = null;
        }
        if (cq1VarC == null) {
            a(str, "bad url");
            return;
        }
        y73 y73Var = y73.a;
        if (y73.e(cq1VarC.d)) {
            a(str, "blocked address");
            return;
        }
        try {
            objA = new tw1(str3);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        tw1 tw1Var = new tw1();
        boolean z = objA instanceof dm3;
        Object obj = objA;
        if (z) {
            obj = tw1Var;
        }
        tw1 tw1Var2 = (tw1) obj;
        String strW = tw1Var2.w("method", "GET");
        xv1.e(strW, "optString(...)");
        String upperCase = strW.toUpperCase(Locale.ROOT);
        xv1.e(upperCase, "toUpperCase(...)");
        tw1 tw1VarT = tw1Var2.t("headers");
        ck3 ck3Var = new ck3();
        ck3Var.a = cq1VarC;
        if (tw1VarT == null || (itN2 = tw1VarT.n()) == null) {
            str4 = null;
        } else {
            str4 = null;
            while (itN2.hasNext()) {
                String str5 = (String) itN2.next();
                String strW2 = tw1VarT.w(str5, "");
                String str6 = k24.n(str5, "content-type") ? strW2 : str4;
                try {
                    xv1.c(str5);
                    xv1.c(strW2);
                    ck3Var.d(str5, strW2);
                } catch (Throwable th2) {
                    o56.a(th2);
                }
                str4 = str6;
            }
        }
        if (tw1VarT != null && (itN = tw1VarT.n()) != null) {
            Iterator it = ((nh0) as3.b(itN)).iterator();
            do {
                if (!it.hasNext()) {
                    ck3Var.d("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36");
                    break;
                }
            } while (!k24.n((String) it.next(), "user-agent"));
        } else {
            ck3Var.d("User-Agent", "Mozilla/5.0 (Linux; Android 14) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/130.0.0.0 Mobile Safari/537.36");
            break;
        }
        String strW3 = tw1Var2.m("body") ? null : tw1Var2.w("body", "");
        if (strW3 != null) {
            if (str4 != null) {
                Pattern pattern = tj2.d;
                tj2VarC = ok5.c(str4);
            }
            gk3Var = im0.n(strW3, tj2VarC);
        } else if (cu3.i("POST", "PUT", "PATCH").contains(upperCase)) {
            long j = 0;
            kw4.c(j, j, j);
            gk3Var = new gk3(null, 0, new byte[0]);
        }
        try {
            ck3Var.f(upperCase, gk3Var);
            objA2 = ck3Var;
        } catch (Throwable th3) {
            objA2 = o56.a(th3);
        }
        if (em3.a(objA2) != null) {
            a(str, "bad method");
            return;
        }
        if (xv1.a(tw1Var2.w("redirect", ""), "manual")) {
            tt2 tt2VarA = ((ut2) y73.l.getValue()).a();
            tt2VarA.h = false;
            tt2VarA.i = false;
            ut2Var = new ut2(tt2VarA);
        } else {
            ut2Var = (ut2) y73.l.getValue();
        }
        ut2Var.b(ck3Var.b()).e(new y11(str, 3));
    }
}
