package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class h66 {
    public static void a(Context context, String str) {
        xv1.f(str, "query");
        String string = c24.p0(str).toString();
        if (c24.J(string)) {
            return;
        }
        List listC = c(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!k24.n((String) obj, string)) {
                arrayList.add(obj);
            }
        }
        context.getSharedPreferences("clipbox_search_history", 0).edit().putString("queries", ic0.a0(ic0.p0(ic0.i0(arrayList, v66.p(string)), 12), "\u0001", null, null, null, 62)).apply();
    }

    public static String b(String str) {
        if (str == null) {
            throw new IllegalArgumentException("applicationId cannot be null");
        }
        return rt0.H(new rt0(str, null, 22));
    }

    public static List c(Context context) {
        xv1.f(context, "ctx");
        String string = context.getSharedPreferences("clipbox_search_history", 0).getString("queries", "");
        String str = string != null ? string : "";
        if (c24.J(str)) {
            return j21.R;
        }
        List listA0 = c24.a0(str, new String[]{"\u0001"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public static void d(Context context, String str) {
        xv1.f(str, "query");
        List listC = c(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listC) {
            if (!k24.n((String) obj, str)) {
                arrayList.add(obj);
            }
        }
        context.getSharedPreferences("clipbox_search_history", 0).edit().putString("queries", ic0.a0(arrayList, "\u0001", null, null, null, 62)).apply();
    }
}
