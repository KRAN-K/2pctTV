package defpackage;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class j35 {
    public static final List a = jc0.v("cf-browser-verification", "challenge-platform", "cf_chl_opt", "Just a moment", "Checking your browser");

    public static boolean a(String str) {
        xv1.f(str, "html");
        if (str.length() >= 40000) {
            return false;
        }
        List list = a;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (c24.w(str, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }
}
