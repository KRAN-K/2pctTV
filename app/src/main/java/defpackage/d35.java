package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.utils.TMDb3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class d35 {
    public static final d35 a = new d35();
    public static final LinkedHashSet b = new LinkedHashSet();

    /* JADX WARN: Code duplicated, block: B:27:0x006b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:28:0x006d  */
    /* JADX WARN: Code duplicated, block: B:29:0x0070  */
    /* JADX WARN: Code duplicated, block: B:38:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0084  */
    /* JADX WARN: Code duplicated, block: B:40:0x0087  */
    public static void a(Context context, int i, String str, String str2, String str3, String str4, String str5, double d) {
        String str6;
        String str7;
        String str8;
        String str9;
        xv1.f(str, "type");
        xv1.f(str2, "title");
        xv1.f(str5, TMDb3.Params.Key.YEAR);
        ArrayList arrayListY0 = ic0.y0(b(context));
        int size = arrayListY0.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj = arrayListY0.get(i3);
            i3++;
            b35 b35Var = (b35) obj;
            int i4 = b35Var.a;
            String str10 = b35Var.b;
            if (i4 == i && (xv1.a(str10, str) || c24.J(str10) || c24.J(str))) {
                break;
            } else {
                i2++;
            }
        }
        int i5 = i2;
        b35 b35Var2 = i5 >= 0 ? (b35) arrayListY0.get(i5) : null;
        if (str3 != null) {
            str7 = !c24.J(str3) ? str3 : null;
            if (str7 != null) {
                str6 = str7;
            } else if (b35Var2 != null) {
                str7 = b35Var2.d;
                str6 = str7;
            } else {
                str6 = null;
            }
        } else if (b35Var2 != null) {
            str7 = b35Var2.d;
            str6 = str7;
        } else {
            str6 = null;
        }
        if (str4 != null) {
            str9 = !c24.J(str4) ? str4 : null;
            if (str9 != null) {
                str8 = str9;
            } else if (b35Var2 != null) {
                str9 = b35Var2.e;
                str8 = str9;
            } else {
                str8 = null;
            }
        } else if (b35Var2 != null) {
            str9 = b35Var2.e;
            str8 = str9;
        } else {
            str8 = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Double dValueOf = Double.valueOf(d);
        double dDoubleValue = 0.0d;
        if (d <= 0.0d) {
            dValueOf = null;
        }
        if (dValueOf != null) {
            dDoubleValue = dValueOf.doubleValue();
        } else {
            Double dValueOf2 = b35Var2 != null ? Double.valueOf(b35Var2.h) : null;
            if (dValueOf2 != null) {
                dDoubleValue = dValueOf2.doubleValue();
            }
        }
        b35 b35Var3 = new b35(dDoubleValue, i, jCurrentTimeMillis, str, str2, str6, str8, str5);
        if (i5 >= 0) {
            arrayListY0.remove(i5);
        }
        arrayListY0.add(0, b35Var3);
        j93 j93Var = j93.a;
        String str11 = i + "_" + str;
        xv1.f(str11, "key");
        SharedPreferences sharedPreferencesV = j93.v(context);
        Set<String> set = n21.R;
        Set<String> stringSet = sharedPreferencesV.getStringSet("sync_removed_history", set);
        if (stringSet != null) {
            set = stringSet;
        }
        if (set.contains(str11)) {
            sharedPreferencesV.edit().putStringSet("sync_removed_history", cu3.d(str11, set)).apply();
        }
        if (arrayListY0.size() > 5000) {
            arrayListY0.remove(jc0.u(arrayListY0));
        }
        j(context, arrayListY0);
        f();
    }

    public static List b(Context context) {
        xv1.f(context, "ctx");
        String string = context.getSharedPreferences("clipbox_history", 0).getString("items", "[]");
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
                String strW = tw1VarF.w("posterPath", null);
                String str = (xv1.a(strW, "null") || strW == null || c24.J(strW)) ? null : strW;
                String strW2 = tw1VarF.w("backdropPath", null);
                String str2 = (xv1.a(strW2, "null") || strW2 == null || c24.J(strW2)) ? null : strW2;
                String strW3 = tw1VarF.w(TMDb3.Params.Key.YEAR, "");
                xv1.e(strW3, "optString(...)");
                arrayList.add(new b35(tw1VarF.q("vote", 0.0d), iG, tw1VarF.u(0L, "timestamp"), strK, strK2, str, str2, strW3));
            }
            return ic0.o0(new nn4(3), arrayList);
        } catch (Throwable unused) {
            return j21.R;
        }
    }

    public static void d(Context context, boolean z) {
        if (z) {
            j93 j93Var = j93.a;
            List<b35> listB = b(context);
            ArrayList arrayList = new ArrayList(kc0.B(listB, 10));
            for (b35 b35Var : listB) {
                arrayList.add(b35Var.a + "_" + b35Var.b);
            }
            j93.F(context, arrayList);
        }
        j(context, j21.R);
        f();
    }

    public static boolean e(zc zcVar, int i, String str) {
        xv1.f(str, "type");
        List<b35> listB = b(zcVar);
        if (listB.isEmpty()) {
            return false;
        }
        for (b35 b35Var : listB) {
            int i2 = b35Var.a;
            String str2 = b35Var.b;
            if (i2 == i && (xv1.a(str2, str) || c24.J(str2) || c24.J(str))) {
                return true;
            }
        }
        return false;
    }

    public static void f() {
        Iterator it = ic0.w0(b).iterator();
        while (it.hasNext()) {
            ((bf1) it.next()).invoke();
        }
    }

    public static void g(Context context, int i, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "type");
        ArrayList arrayListY0 = ic0.y0(b(context));
        int size = arrayListY0.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj = arrayListY0.get(i3);
            i3++;
            b35 b35Var = (b35) obj;
            int i4 = b35Var.a;
            String str2 = b35Var.b;
            if (i4 == i && (xv1.a(str2, str) || c24.J(str2) || c24.J(str))) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            j93 j93Var = j93.a;
            j93.F(context, v66.p(((b35) arrayListY0.get(i2)).a + "_" + ((b35) arrayListY0.get(i2)).b));
            arrayListY0.remove(i2);
            j(context, arrayListY0);
            f();
        }
    }

    public static void h(Context context, Set set) {
        xv1.f(set, "items");
        ArrayList arrayListY0 = ic0.y0(b(context));
        j93 j93Var = j93.a;
        ArrayList arrayList = new ArrayList();
        int size = arrayListY0.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListY0.get(i);
            i++;
            b35 b35Var = (b35) obj;
            if (set.contains(b35Var.a + "_" + b35Var.b)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
        int size2 = arrayList.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList.get(i2);
            i2++;
            b35 b35Var2 = (b35) obj2;
            arrayList2.add(b35Var2.a + "_" + b35Var2.b);
        }
        j93.F(context, arrayList2);
        Iterator it = set.iterator();
        boolean z = false;
        while (it.hasNext()) {
            List listA0 = c24.a0((String) it.next(), new String[]{"_"}, 2, 2);
            Integer numK = j24.k((String) listA0.get(0));
            if (numK != null) {
                int iIntValue = numK.intValue();
                String str = (String) (1 < listA0.size() ? listA0.get(1) : "");
                int size3 = arrayListY0.size();
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i4 >= size3) {
                        i3 = -1;
                        break;
                    }
                    Object obj3 = arrayListY0.get(i4);
                    i4++;
                    b35 b35Var3 = (b35) obj3;
                    int i5 = b35Var3.a;
                    String str2 = b35Var3.b;
                    if (i5 == iIntValue && (xv1.a(str2, str) || c24.J(str2) || c24.J(str))) {
                        break;
                    } else {
                        i3++;
                    }
                }
                if (i3 >= 0) {
                    arrayListY0.remove(i3);
                    z = true;
                }
            }
        }
        if (z) {
            j(context, arrayListY0);
            f();
        }
    }

    public static void i(Context context, ArrayList arrayList) {
        xv1.f(context, "ctx");
        j(context, ic0.o0(new nn4(4), arrayList));
        f();
    }

    public static void j(Context context, List list) {
        xv1.f(context, "ctx");
        if (list.size() > 5000) {
            list = ic0.p0(list, 5000);
        }
        rw1 rw1Var = new rw1();
        for (b35 b35Var : list) {
            tw1 tw1Var = new tw1();
            tw1Var.y(Integer.valueOf(b35Var.a), TranslateLanguage.INDONESIAN);
            tw1Var.y(b35Var.b, "type");
            tw1Var.y(b35Var.c, "title");
            String str = b35Var.d;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            tw1Var.y(str, "posterPath");
            String str3 = b35Var.e;
            if (str3 != null) {
                str2 = str3;
            }
            tw1Var.y(str2, "backdropPath");
            tw1Var.y(b35Var.f, TMDb3.Params.Key.YEAR);
            tw1Var.y(Long.valueOf(b35Var.g), "timestamp");
            tw1Var.y(Double.valueOf(b35Var.h), "vote");
            rw1Var.put(tw1Var);
        }
        context.getSharedPreferences("clipbox_history", 0).edit().putString("items", rw1Var.toString()).apply();
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0095  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b9 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:42:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:45:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x00ba -> B:35:0x00c3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object c(android.content.Context r20, int r21, defpackage.tf1 r22, defpackage.sj0 r23) {
        /*
            Method dump skipped, instruction units count: 341
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d35.c(android.content.Context, int, tf1, sj0):java.lang.Object");
    }
}
