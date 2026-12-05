package defpackage;

import android.content.Context;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cw4 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v3, types: [tw1] */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    public static List a(Context context) {
        Object objA;
        Iterator it;
        rw1 rw1Var;
        bw4 bw4Var;
        Object mo2Var;
        xv1.f(context, "ctx");
        j93 j93Var = j93.a;
        bw4 bw4Var2 = null;
        String string = j93.v(context).getString("user_lists", null);
        if (string != null) {
            try {
                objA = new rw1(string);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            boolean z = objA instanceof dm3;
            Object obj = objA;
            if (z) {
                obj = null;
            }
            rw1 rw1Var2 = (rw1) obj;
            if (rw1Var2 != null) {
                boolean z2 = false;
                mv1 mv1VarH = q46.h(0, rw1Var2.R.size());
                ArrayList arrayList = new ArrayList();
                Iterator it2 = mv1VarH.iterator();
                while (true) {
                    lv1 lv1Var = (lv1) it2;
                    if (!lv1Var.T) {
                        break;
                    }
                    tw1 tw1VarJ = rw1Var2.j(lv1Var.nextInt());
                    if (tw1VarJ == null) {
                        it = it2;
                        rw1Var = rw1Var2;
                        bw4Var = bw4Var2;
                    } else {
                        rw1 rw1VarS = tw1VarJ.s("i");
                        if (rw1VarS == null) {
                            rw1VarS = new rw1();
                        }
                        int iR = tw1VarJ.r(z2 ? 1 : 0, TranslateLanguage.INDONESIAN);
                        String strW = tw1VarJ.w("n", "");
                        xv1.e(strW, "optString(...)");
                        String strM0 = c24.m0(40, strW);
                        boolean zP = tw1VarJ.p("h", z2);
                        mv1 mv1VarH2 = q46.h(z2 ? 1 : 0, rw1VarS.R.size());
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it3 = mv1VarH2.iterator();
                        ?? r3 = z2;
                        while (true) {
                            lv1 lv1Var2 = (lv1) it3;
                            if (!lv1Var2.T) {
                                break;
                            }
                            ?? J = rw1VarS.j(lv1Var2.nextInt());
                            if (J == 0) {
                                mo2Var = bw4Var2;
                            } else {
                                int iR2 = J.r(r3, TranslateLanguage.INDONESIAN);
                                String strW2 = J.w("t", "movie");
                                xv1.e(strW2, "optString(...)");
                                String strW3 = J.w("ti", "");
                                xv1.e(strW3, "optString(...)");
                                String strW4 = J.w("p", "");
                                String str = c24.J(strW4) ? null : strW4;
                                String strW5 = J.w("b", "");
                                String str2 = c24.J(strW5) ? null : strW5;
                                String strW6 = J.w("y", "");
                                xv1.e(strW6, "optString(...)");
                                mo2Var = new mo2(J.q("v", 0.0d), iR2, J.u(0L, "a"), strW2, strW3, str, str2, strW6);
                            }
                            if (mo2Var != null) {
                                arrayList2.add(mo2Var);
                            }
                            it2 = it2;
                            rw1Var2 = rw1Var2;
                            bw4Var2 = null;
                            r3 = 0;
                        }
                        it = it2;
                        rw1Var = rw1Var2;
                        bw4Var = new bw4(iR, strM0, zP, arrayList2);
                    }
                    if (bw4Var != null) {
                        arrayList.add(bw4Var);
                    }
                    it2 = it;
                    rw1Var2 = rw1Var;
                    bw4Var2 = null;
                    z2 = false;
                }
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    bw4 bw4Var3 = (bw4) obj2;
                    if (bw4Var3.a > 0 && !c24.J(bw4Var3.b)) {
                        arrayList3.add(obj2);
                    }
                }
                return arrayList3;
            }
        }
        return j21.R;
    }

    public static boolean b(Context context, int i, int i2, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "type");
        bw4 bw4VarE = e(context, i);
        if (bw4VarE == null) {
            return false;
        }
        List list = bw4VarE.d;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (i((mo2) it.next(), i2, str)) {
                return true;
            }
        }
        return false;
    }

    public static bw4 c(Context context, String str) {
        xv1.f(context, "ctx");
        xv1.f(str, "name");
        String strM0 = c24.m0(40, c24.p0(str).toString());
        Integer numValueOf = null;
        if (!c24.J(strM0)) {
            List listA = a(context);
            if (listA.size() < 25) {
                Iterator it = listA.iterator();
                if (it.hasNext()) {
                    numValueOf = Integer.valueOf(((bw4) it.next()).a);
                    while (it.hasNext()) {
                        Integer numValueOf2 = Integer.valueOf(((bw4) it.next()).a);
                        if (numValueOf.compareTo(numValueOf2) < 0) {
                            numValueOf = numValueOf2;
                        }
                    }
                }
                bw4 bw4Var = new bw4((numValueOf != null ? numValueOf.intValue() : 0) + 1, strM0, false, j21.R);
                j(context, ic0.j0(listA, bw4Var));
                return bw4Var;
            }
        }
        return null;
    }

    public static void d(Context context, int i) {
        List listA = a(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((bw4) obj).a != i) {
                arrayList.add(obj);
            }
        }
        j(context, arrayList);
    }

    public static bw4 e(Context context, int i) {
        Object next;
        xv1.f(context, "ctx");
        Iterator it = a(context).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((bw4) next).a == i) {
                return (bw4) next;
            }
        }
        next = null;
        return (bw4) next;
    }

    public static ArrayList f(Context context, int i) {
        xv1.f(context, "ctx");
        bw4 bw4VarE = e(context, i);
        List<mo2> list = bw4VarE != null ? bw4VarE.d : null;
        if (list == null) {
            list = j21.R;
        }
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        for (mo2 mo2Var : list) {
            xv1.f(mo2Var, "<this>");
            int i2 = mo2Var.a;
            String str = mo2Var.c;
            String str2 = mo2Var.d;
            String str3 = mo2Var.e;
            String str4 = mo2Var.f;
            double d = mo2Var.g;
            String str5 = mo2Var.b;
            if (c24.J(str5)) {
                str5 = "movie";
            }
            arrayList.add(new TmdbMovie(i2, str, str2, str3, "", str4, d, str5, null, 0, false, null, null, 7936, null));
        }
        return arrayList;
    }

    public static void g(Context context, int i, Set set) {
        List<bw4> listA = a(context);
        ArrayList arrayList = new ArrayList(kc0.B(listA, 10));
        for (bw4 bw4VarA : listA) {
            if (bw4VarA.a == i) {
                List list = bw4VarA.d;
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : list) {
                    mo2 mo2Var = (mo2) obj;
                    if (!set.contains(mo2Var.a + "_" + mo2Var.b)) {
                        arrayList2.add(obj);
                    }
                }
                bw4VarA = bw4.a(bw4VarA, null, false, arrayList2, 7);
            }
            arrayList.add(bw4VarA);
        }
        j(context, arrayList);
    }

    public static void h(Context context, int i, String str) {
        xv1.f(str, "name");
        String strM0 = c24.m0(40, c24.p0(str).toString());
        if (c24.J(strM0)) {
            return;
        }
        List<bw4> listA = a(context);
        ArrayList arrayList = new ArrayList(kc0.B(listA, 10));
        for (bw4 bw4VarA : listA) {
            if (bw4VarA.a == i) {
                bw4VarA = bw4.a(bw4VarA, strM0, false, null, 13);
            }
            arrayList.add(bw4VarA);
        }
        j(context, arrayList);
    }

    public static boolean i(mo2 mo2Var, int i, String str) {
        int i2 = mo2Var.a;
        String str2 = mo2Var.b;
        if (i2 == i) {
            return xv1.a(str2, str) || c24.J(str2) || c24.J(str);
        }
        return false;
    }

    public static void j(Context context, ArrayList arrayList) {
        rw1 rw1Var = new rw1();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bw4 bw4Var = (bw4) obj;
            rw1 rw1Var2 = new rw1();
            for (mo2 mo2Var : bw4Var.d) {
                tw1 tw1Var = new tw1();
                int i2 = mo2Var.a;
                String str = mo2Var.f;
                tw1Var.y(Integer.valueOf(i2), TranslateLanguage.INDONESIAN);
                tw1Var.y(mo2Var.b, "t");
                tw1Var.y(mo2Var.c, "ti");
                String str2 = mo2Var.d;
                if (str2 != null) {
                    tw1Var.y(str2, "p");
                }
                String str3 = mo2Var.e;
                if (str3 != null) {
                    tw1Var.y(str3, "b");
                }
                if (!c24.J(str)) {
                    tw1Var.y(str, "y");
                }
                double d = mo2Var.g;
                if (d > 0.0d) {
                    tw1Var.y(Double.valueOf(Math.round(d * ((double) 10)) / 10.0d), "v");
                }
                tw1Var.y(Long.valueOf(mo2Var.h), "a");
                rw1Var2.put(tw1Var);
            }
            tw1 tw1Var2 = new tw1();
            tw1Var2.y(Integer.valueOf(bw4Var.a), TranslateLanguage.INDONESIAN);
            tw1Var2.y(bw4Var.b, "n");
            tw1Var2.z("h", bw4Var.c);
            tw1Var2.y(rw1Var2, "i");
            rw1Var.put(tw1Var2);
        }
        j93 j93Var = j93.a;
        j93.v(context).edit().putString("user_lists", rw1Var.toString()).apply();
        Iterator it = a.iterator();
        while (it.hasNext()) {
            try {
                ((bf1) it.next()).invoke();
            } catch (Throwable th) {
                o56.a(th);
            }
        }
    }

    public static void k(Context context, int i, boolean z) {
        List<bw4> listA = a(context);
        ArrayList arrayList = new ArrayList(kc0.B(listA, 10));
        for (bw4 bw4VarA : listA) {
            if (bw4VarA.a == i) {
                bw4VarA = bw4.a(bw4VarA, null, z, null, 11);
            }
            arrayList.add(bw4VarA);
        }
        j(context, arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0072, code lost:
    
        if (r6 >= 400) goto L28;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Boolean l(android.content.Context r17, int r18, defpackage.mo2 r19) {
        /*
            Method dump skipped, instruction units count: 229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cw4.l(android.content.Context, int, mo2):java.lang.Boolean");
    }
}
