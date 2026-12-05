package defpackage;

import android.content.Context;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oo2 {
    public static final oo2 a = new oo2();
    public static final LinkedHashSet b = new LinkedHashSet();

    public static List a(Context context) {
        xv1.f(context, "ctx");
        String string = context.getSharedPreferences("clipbox_mylist", 0).getString("items", "[]");
        try {
            rw1 rw1Var = new rw1(string != null ? string : "[]");
            mv1 mv1VarH = q46.h(0, rw1Var.R.size());
            ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
            Iterator it = mv1VarH.iterator();
            while (((lv1) it).T) {
                tw1 tw1VarF = rw1Var.f(((lv1) it).nextInt());
                int iG = tw1VarF.g(TranslateLanguage.INDONESIAN);
                String strK = tw1VarF.k("type");
                String strK2 = tw1VarF.k("title");
                String strW = tw1VarF.w("posterPath", "");
                String str = (xv1.a(strW, "null") || strW == null || c24.J(strW)) ? null : strW;
                String strW2 = tw1VarF.w("backdropPath", "");
                String str2 = (xv1.a(strW2, "null") || strW2 == null || c24.J(strW2)) ? null : strW2;
                String strW3 = tw1VarF.w(TMDb3.Params.Key.YEAR, "");
                xv1.e(strW3, "optString(...)");
                arrayList.add(new mo2(tw1VarF.q("vote", 0.0d), iG, tw1VarF.u(0L, "addedAt"), strK, strK2, str, str2, strW3));
            }
            return ic0.o0(new p42(1), arrayList);
        } catch (Throwable unused) {
            return j21.R;
        }
    }

    public static boolean d(Context context, int i, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "type");
        List<mo2> listA = a(context);
        if (listA.isEmpty()) {
            return false;
        }
        for (mo2 mo2Var : listA) {
            if (e(mo2Var.a, i, mo2Var.b, str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean e(int i, int i2, String str, String str2) {
        if (i == i2) {
            return xv1.a(str, str2) || c24.J(str) || c24.J(str2);
        }
        return false;
    }

    public static void f() {
        Iterator it = ic0.w0(b).iterator();
        while (it.hasNext()) {
            ((bf1) it.next()).invoke();
        }
    }

    public static void g(Context context, Set set) {
        xv1.f(set, "items");
        ArrayList arrayListY0 = ic0.y0(a(context));
        Iterator it = set.iterator();
        boolean z = false;
        while (it.hasNext()) {
            List listA0 = c24.a0((String) it.next(), new String[]{"_"}, 2, 2);
            Integer numK = j24.k((String) listA0.get(0));
            if (numK != null) {
                int iIntValue = numK.intValue();
                String str = (String) (1 < listA0.size() ? listA0.get(1) : "");
                int size = arrayListY0.size();
                int i = 0;
                int i2 = 0;
                while (true) {
                    if (i2 >= size) {
                        i = -1;
                        break;
                    }
                    Object obj = arrayListY0.get(i2);
                    i2++;
                    mo2 mo2Var = (mo2) obj;
                    if (e(mo2Var.a, iIntValue, mo2Var.b, str)) {
                        break;
                    } else {
                        i++;
                    }
                }
                if (i >= 0) {
                    arrayListY0.remove(i);
                    z = true;
                }
            }
        }
        if (z) {
            h(context, arrayListY0);
            f();
        }
    }

    public static void h(Context context, List list) {
        xv1.f(context, "ctx");
        xv1.f(list, "list");
        if (list.size() > 5000) {
            list = ic0.p0(list, 5000);
        }
        rw1 rw1Var = new rw1();
        for (mo2 mo2Var : list) {
            tw1 tw1Var = new tw1();
            tw1Var.y(Integer.valueOf(mo2Var.a), TranslateLanguage.INDONESIAN);
            tw1Var.y(mo2Var.b, "type");
            tw1Var.y(mo2Var.c, "title");
            String str = mo2Var.d;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            tw1Var.y(str, "posterPath");
            String str3 = mo2Var.e;
            if (str3 != null) {
                str2 = str3;
            }
            tw1Var.y(str2, "backdropPath");
            tw1Var.y(mo2Var.f, TMDb3.Params.Key.YEAR);
            tw1Var.y(Double.valueOf(mo2Var.g), "vote");
            tw1Var.y(Long.valueOf(mo2Var.h), "addedAt");
            rw1Var.put(tw1Var);
        }
        context.getSharedPreferences("clipbox_mylist", 0).edit().putString("items", rw1Var.toString()).apply();
    }

    public static boolean i(Context context, mo2 mo2Var) {
        xv1.f(context, "ctx");
        ArrayList arrayListY0 = ic0.y0(a(context));
        int size = arrayListY0.size();
        boolean z = false;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayListY0.get(i2);
            i2++;
            mo2 mo2Var2 = (mo2) obj;
            if (e(mo2Var2.a, mo2Var.a, mo2Var2.b, mo2Var.b)) {
                break;
            }
            i++;
        }
        if (i >= 0) {
            arrayListY0.remove(i);
        } else {
            arrayListY0.add(0, mo2Var);
            z = true;
        }
        h(context, arrayListY0);
        f();
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:48:0x0100  */
    /* JADX WARN: Code duplicated, block: B:51:0x0105  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c9 -> B:72:0x00d7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00f7 -> B:38:0x00d9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object b(android.content.Context r29, defpackage.df1 r30, defpackage.rf1 r31, defpackage.tf1 r32, defpackage.sj0 r33) {
        /*
            Method dump skipped, instruction units count: 392
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.oo2.b(android.content.Context, df1, rf1, tf1, sj0):java.lang.Object");
    }
}
