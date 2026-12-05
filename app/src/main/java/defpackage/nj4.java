package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nj4 {
    public static final List a = jc0.v("org.smarttube.stable", "org.smarttube.beta", "app.smarttube.fdroid", "com.teamsmart.videomanager.tv", "com.liskovsoft.smarttubetv.beta", "com.liskovsoft.smarttubetv");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r1v0, types: [j21] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static boolean a(Context context, String str, String str2, String str3) {
        ?? V;
        Object objA;
        ?? arrayList = j21.R;
        List<String> list = a;
        if (str != null) {
            Uri uri = Uri.parse("vnd.youtube:".concat(str));
            Uri uri2 = Uri.parse("https://www.youtube.com/watch?v=".concat(str));
            boolean zC = c96.c(context);
            String str4 = zC ? "com.google.android.youtube.tv" : "com.google.android.youtube";
            if (zC) {
                ArrayList arrayList2 = new ArrayList(kc0.B(list, 10));
                for (String str5 : list) {
                    xv1.c(uri2);
                    arrayList2.add(b(uri2, str5));
                }
                xv1.c(uri2);
                Intent intentB = b(uri2, str4);
                Intent intentB2 = b(uri2, "com.amazon.firetv.youtube");
                xv1.c(uri);
                V = ic0.i0(jc0.v(intentB, intentB2, b(uri, str4), b(uri, "com.amazon.firetv.youtube"), b(uri, null), b(uri2, null)), arrayList2);
            } else {
                xv1.c(uri2);
                Intent intentB3 = b(uri2, null);
                xv1.c(uri);
                V = jc0.v(intentB3, b(uri, str4), b(uri, null));
            }
        } else {
            V = arrayList;
        }
        String strA0 = ic0.a0(yg.v(new String[]{(str2 == null || c24.J(str2)) ? null : str2, (str3 == null || c24.J(str3)) ? null : str3, "trailer"}), " ", null, null, null, 62);
        ?? I0 = arrayList;
        if (str2 != null) {
            I0 = arrayList;
            if (!c24.J(str2)) {
                Uri uri3 = Uri.parse("https://www.youtube.com/results?search_query=" + Uri.encode(strA0));
                String str6 = c96.c(context) ? "com.google.android.youtube.tv" : "com.google.android.youtube";
                if (c96.c(context)) {
                    arrayList = new ArrayList(kc0.B(list, 10));
                    for (String str7 : list) {
                        xv1.c(uri3);
                        arrayList.add(b(uri3, str7));
                    }
                }
                xv1.c(uri3);
                I0 = ic0.i0(jc0.v(b(uri3, str6), b(uri3, "com.amazon.firetv.youtube"), b(uri3, null)), arrayList);
            }
        }
        ArrayList arrayListI0 = ic0.i0(I0, V);
        int size = arrayListI0.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            Intent intent = (Intent) arrayListI0.get(i);
            try {
                context.startActivity(intent);
                objA = Boolean.TRUE;
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            Object obj = Boolean.FALSE;
            if (objA instanceof dm3) {
                objA = obj;
            }
            if (((Boolean) objA).booleanValue()) {
                return true;
            }
            intent.getPackage();
            Objects.toString(intent.getData());
            i = i2;
        }
        return false;
    }

    public static Intent b(Uri uri, String str) {
        Intent intent = new Intent("android.intent.action.VIEW", uri);
        if (str != null) {
            intent.setPackage(str);
        }
        intent.addFlags(268435456);
        return intent;
    }
}
