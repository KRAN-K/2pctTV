package defpackage;

import java.util.HashMap;
import java.util.Iterator;
import org.clipbox.player.ClipBoxApplication;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ez3 {
    public static volatile String a;
    public static volatile Object b;

    static {
        new HashMap();
        b = k21.R;
    }

    public static String a(String str) {
        String strC = c(str);
        return strC != null ? strC : "";
    }

    public static boolean b(String str) {
        xv1.f(str, "name");
        return !c24.J(a(str));
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object, java.util.Map] */
    public static String c(String str) {
        Object objA;
        try {
            nj0 nj0Var = mj3.a;
            ClipBoxApplication clipBoxApplication = ClipBoxApplication.Z;
            String str2 = mj3.d(r66.c()).G;
            if (c24.J(str2)) {
                return null;
            }
            if (!str2.equals(a)) {
                tw1 tw1Var = new tw1(str2);
                HashMap map = new HashMap(tw1Var.a.size());
                Iterator itN = tw1Var.n();
                xv1.e(itN, "keys(...)");
                while (itN.hasNext()) {
                    String str3 = (String) itN.next();
                    String strW = tw1Var.w(str3, "");
                    xv1.e(strW, "optString(...)");
                    String strS0 = c24.s0(c24.S(c24.S(c24.p0(strW).toString(), "https://"), "http://"), '/');
                    xv1.c(str3);
                    map.put(str3, strS0);
                }
                b = map;
                a = str2;
            }
            objA = (String) b.get(str);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        return (String) (objA instanceof dm3 ? null : objA);
    }
}
