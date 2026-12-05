package defpackage;

import android.content.Context;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.File;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class c83 {
    public static final f74 a = di5.e(l3.p0);

    public static ArrayList a(Context context) {
        List<a83> listG = g(context);
        ArrayList arrayList = new ArrayList();
        for (a83 a83Var : listG) {
            List list = a83Var.d;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((b83) obj).h) {
                    arrayList2.add(obj);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            int size = arrayList2.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList2.get(i);
                i++;
                b83 b83Var = (b83) obj2;
                File file = new File(c(context, a83Var.a), b83Var.f);
                if (!file.isFile()) {
                    file = null;
                }
                z73 z73Var = file != null ? new z73(a83Var, b83Var, file) : null;
                if (z73Var != null) {
                    arrayList3.add(z73Var);
                }
            }
            oc0.F(arrayList3, arrayList);
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:87:0x0199  */
    public static Object b(Context context, String str) {
        Object next;
        rw1 rw1Var;
        int i;
        String str2;
        cq1 cq1VarJ;
        String str3;
        Object objA;
        Boolean boolValueOf;
        Object next2;
        String str4;
        try {
            String string = c24.p0(str).toString();
            if (!k24.u(string, "http://", false) && !k24.u(string, "https://", false)) {
                string = "https://".concat(string);
            }
            xv1.f(string, "<this>");
            bq1 bq1Var = new bq1();
            bq1Var.f(null, string);
            cq1 cq1VarC = bq1Var.c();
            if (!xv1.a(cq1VarC.a, "https")) {
                throw new IllegalArgumentException("only https addresses");
            }
            tw1 tw1Var = new tw1(d(1048576L, string));
            rw1 rw1VarS = tw1Var.s("scrapers");
            if (rw1VarS == null) {
                rw1VarS = tw1Var.s("providers");
            }
            rw1 rw1Var2 = rw1VarS;
            if (rw1Var2 == null) {
                throw new IllegalStateException("no scrapers in this manifest");
            }
            Iterator it = g(context).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!((a83) next).a.equals(string));
            a83 a83Var = (a83) next;
            File fileC = c(context, string);
            ka1.e(fileC);
            fileC.mkdirs();
            ArrayList arrayList = new ArrayList();
            int iMin = Math.min(rw1Var2.R.size(), 60);
            int i2 = 0;
            while (i2 < iMin) {
                int i3 = iMin;
                tw1 tw1VarJ = rw1Var2.j(i2);
                if (tw1VarJ == null) {
                    str2 = string;
                    rw1Var = rw1Var2;
                    i = i2;
                } else {
                    String strW = tw1VarJ.w(TranslateLanguage.INDONESIAN, "");
                    xv1.e(strW, "optString(...)");
                    rw1Var = rw1Var2;
                    StringBuilder sb = new StringBuilder();
                    i = i2;
                    int length = strW.length();
                    str2 = string;
                    int i4 = 0;
                    while (i4 < length) {
                        int i5 = length;
                        char cCharAt = strW.charAt(i4);
                        if (Character.isLetterOrDigit(cCharAt)) {
                            str4 = strW;
                        } else {
                            str4 = strW;
                            if (cCharAt == '-' || cCharAt == '_') {
                            }
                            i4++;
                            length = i5;
                            strW = str4;
                        }
                        sb.append(cCharAt);
                        i4++;
                        length = i5;
                        strW = str4;
                    }
                    String string2 = sb.toString();
                    xv1.e(string2, "toString(...)");
                    String strM0 = c24.m0(60, string2);
                    String strW2 = tw1VarJ.w("filename", "");
                    if (c24.J(strW2)) {
                        strW2 = tw1VarJ.w("file", "");
                    }
                    if (strM0.length() != 0) {
                        xv1.c(strW2);
                        if (!c24.J(strW2) && (cq1VarJ = cq1VarC.j(strW2)) != null) {
                            if (!xv1.a(cq1VarJ.a, "https")) {
                                cq1VarJ = null;
                            }
                            if (cq1VarJ != null) {
                                try {
                                    str3 = "name";
                                    try {
                                        objA = d(3145728L, cq1VarJ.i);
                                    } catch (Throwable th) {
                                        th = th;
                                        objA = o56.a(th);
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    str3 = "name";
                                }
                                if (objA instanceof dm3) {
                                    objA = null;
                                }
                                String str5 = (String) objA;
                                if (str5 != null) {
                                    ka1.h(new File(fileC, strM0 + ".js"), str5, u80.a);
                                    if (a83Var != null) {
                                        Iterator it2 = a83Var.d.iterator();
                                        do {
                                            if (!it2.hasNext()) {
                                                next2 = null;
                                                break;
                                            }
                                            next2 = it2.next();
                                        } while (!((b83) next2).a.equals(strM0));
                                        b83 b83Var = (b83) next2;
                                        if (b83Var != null) {
                                            boolValueOf = Boolean.valueOf(b83Var.h);
                                        } else {
                                            boolValueOf = null;
                                        }
                                    } else {
                                        boolValueOf = null;
                                    }
                                    String strW3 = tw1VarJ.w(str3, strM0);
                                    xv1.e(strW3, "optString(...)");
                                    String strM1 = c24.m0(80, strW3);
                                    String strW4 = tw1VarJ.w("description", "");
                                    xv1.e(strW4, "optString(...)");
                                    String strM2 = c24.m0(200, strW4);
                                    String strW5 = tw1VarJ.w("version", "");
                                    xv1.e(strW5, "optString(...)");
                                    String strM3 = c24.m0(20, strW5);
                                    Set setB0 = ic0.B0(j(tw1VarJ.s("supportedTypes")));
                                    if (setB0.isEmpty()) {
                                        setB0 = cu3.i("movie", "tv");
                                    }
                                    arrayList.add(new b83(strM0, strM1, strM2, strM3, setB0, strM0 + ".js", j(tw1VarJ.s("contentLanguage")), boolValueOf != null ? boolValueOf.booleanValue() : tw1VarJ.p("enabled", true)));
                                }
                            }
                        }
                    }
                }
                i2 = i + 1;
                iMin = i3;
                rw1Var2 = rw1Var;
                string = str2;
            }
            String str6 = string;
            if (arrayList.isEmpty()) {
                throw new IllegalArgumentException("no scraper could be downloaded");
            }
            String strW6 = tw1Var.w("name", cq1VarC.d);
            xv1.e(strW6, "optString(...)");
            String strM4 = c24.m0(80, strW6);
            String strW7 = tw1Var.w("version", "");
            xv1.e(strW7, "optString(...)");
            a83 a83Var2 = new a83(str6, strM4, c24.m0(20, strW7), arrayList);
            List listG = g(context);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listG) {
                if (!((a83) obj).a.equals(str6)) {
                    arrayList2.add(obj);
                }
            }
            h(context, ic0.j0(arrayList2, a83Var2));
            y73 y73Var = y73.a;
            y73.b.post(new z8(7));
            return a83Var2;
        } catch (Throwable th3) {
            return o56.a(th3);
        }
    }

    public static File c(Context context, String str) {
        return new File(context.getFilesDir(), "plugins/".concat(e(str)));
    }

    public static String d(long j, String str) {
        ut2 ut2Var = (ut2) a.getValue();
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("User-Agent", "Mozilla/5.0");
        ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
        try {
            if (!ul3VarG.f()) {
                throw new IllegalStateException(("HTTP " + ul3VarG.U).toString());
            }
            wl3 wl3Var = ul3VarG.X;
            if (wl3Var == null) {
                throw new IllegalStateException("empty");
            }
            if (wl3Var.f() > j) {
                throw new IllegalStateException("too large");
            }
            rx rxVarN = wl3Var.n();
            rxVarN.F(1 + j);
            if (rxVarN.b().S > j) {
                throw new IllegalStateException("too large");
            }
            String strL = rxVarN.b().L();
            ul3VarG.close();
            return strL;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                s66.a(ul3VarG, th);
                throw th2;
            }
        }
    }

    public static String e(String str) {
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        xv1.e(bArrDigest, "digest(...)");
        return c24.m0(16, yg.x(bArrDigest, jn1.v0));
    }

    public static void f(Context context, String str) {
        List listG = g(context);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (!((a83) obj).a.equals(str)) {
                arrayList.add(obj);
            }
        }
        h(context, arrayList);
        ka1.e(c(context, str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [dm3] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public static List g(Context context) {
        ?? A;
        String str = "version";
        String str2 = "name";
        try {
            int i = 0;
            rw1 rw1Var = new rw1(context.getSharedPreferences("clipbox_plugins", 0).getString("repos", "[]"));
            mv1 mv1VarH = q46.h(0, rw1Var.R.size());
            int i2 = 10;
            A = new ArrayList(kc0.B(mv1VarH, 10));
            Iterator it = mv1VarH.iterator();
            while (((lv1) it).T) {
                tw1 tw1VarF = rw1Var.f(((lv1) it).nextInt());
                rw1 rw1VarS = tw1VarF.s("scrapers");
                if (rw1VarS == null) {
                    rw1VarS = new rw1();
                }
                String strK = tw1VarF.k("url");
                String strW = tw1VarF.w(str2, "");
                xv1.e(strW, "optString(...)");
                String strW2 = tw1VarF.w(str, "");
                xv1.e(strW2, "optString(...)");
                mv1 mv1VarH2 = q46.h(i, rw1VarS.R.size());
                ArrayList arrayList = new ArrayList(kc0.B(mv1VarH2, i2));
                Iterator it2 = mv1VarH2.iterator();
                while (((lv1) it2).T) {
                    tw1 tw1VarF2 = rw1VarS.f(((lv1) it2).nextInt());
                    String strK2 = tw1VarF2.k(TranslateLanguage.INDONESIAN);
                    String strW3 = tw1VarF2.w(str2, "");
                    xv1.e(strW3, "optString(...)");
                    String strW4 = tw1VarF2.w("description", "");
                    xv1.e(strW4, "optString(...)");
                    String str3 = str2;
                    String strW5 = tw1VarF2.w(str, "");
                    xv1.e(strW5, "optString(...)");
                    arrayList.add(new b83(strK2, strW3, strW4, strW5, ic0.B0(j(tw1VarF2.s("types"))), tw1VarF2.k("file"), j(tw1VarF2.s("languages")), tw1VarF2.p("on", true)));
                    str2 = str3;
                    str = str;
                }
                String str4 = str;
                String str5 = str2;
                A.add(new a83(strK, strW, strW2, arrayList));
                str2 = str5;
                str = str4;
                i = 0;
                i2 = 10;
            }
        } catch (Throwable th) {
            A = o56.a(th);
        }
        boolean z = A instanceof dm3;
        ?? r7 = A;
        if (z) {
            r7 = j21.R;
        }
        return (List) r7;
    }

    public static void h(Context context, ArrayList arrayList) {
        rw1 rw1Var = new rw1();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            a83 a83Var = (a83) obj;
            tw1 tw1Var = new tw1();
            tw1Var.y(a83Var.a, "url");
            tw1Var.y(a83Var.b, "name");
            tw1Var.y(a83Var.c, "version");
            rw1 rw1Var2 = new rw1();
            for (b83 b83Var : a83Var.d) {
                tw1 tw1Var2 = new tw1();
                tw1Var2.y(b83Var.a, TranslateLanguage.INDONESIAN);
                tw1Var2.y(b83Var.b, "name");
                tw1Var2.y(b83Var.c, "description");
                tw1Var2.y(b83Var.d, "version");
                tw1Var2.y(new rw1((Collection) ic0.w0(b83Var.e)), "types");
                tw1Var2.y(b83Var.f, "file");
                tw1Var2.y(new rw1((Collection) b83Var.g), "languages");
                tw1Var2.z("on", b83Var.h);
                rw1Var2.put(tw1Var2);
            }
            tw1Var.y(rw1Var2, "scrapers");
            rw1Var.put(tw1Var);
        }
        context.getSharedPreferences("clipbox_plugins", 0).edit().putString("repos", rw1Var.toString()).apply();
    }

    public static void i(Context context, String str, String str2, boolean z) {
        List<a83> listG = g(context);
        ArrayList arrayList = new ArrayList(kc0.B(listG, 10));
        for (a83 a83Var : listG) {
            if (a83Var.a.equals(str)) {
                List<b83> list = a83Var.d;
                ArrayList arrayList2 = new ArrayList(kc0.B(list, 10));
                for (b83 b83Var : list) {
                    if (b83Var.a.equals(str2)) {
                        String str3 = b83Var.a;
                        String str4 = b83Var.b;
                        String str5 = b83Var.c;
                        String str6 = b83Var.d;
                        Set set = b83Var.e;
                        String str7 = b83Var.f;
                        List list2 = b83Var.g;
                        xv1.f(str7, "file");
                        b83Var = new b83(str3, str4, str5, str6, set, str7, list2, z);
                    }
                    arrayList2.add(b83Var);
                }
                a83Var = new a83(a83Var.a, a83Var.b, a83Var.c, arrayList2);
            }
            arrayList.add(a83Var);
        }
        h(context, arrayList);
    }

    public static List j(rw1 rw1Var) {
        if (rw1Var == null) {
            return j21.R;
        }
        mv1 mv1VarH = q46.h(0, rw1Var.R.size());
        ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
        Iterator it = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                return arrayList;
            }
            arrayList.add(rw1Var.k(lv1Var.nextInt(), ""));
        }
    }
}
