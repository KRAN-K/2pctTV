package defpackage;

import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.google.mlkit.nl.translate.Translation;
import com.google.mlkit.nl.translate.Translator;
import com.google.mlkit.nl.translate.TranslatorOptions;
import java.io.Serializable;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class i44 {
    public static final i44 a = new i44();
    public static final mi3 b = new mi3("\\d+");
    public static final mi3 c = new mi3("\\s+");
    public static final ut2 d;
    public static final nj0 e;
    public static final Set f;
    public static volatile boolean g;
    public static final mi3 h;
    public static final mi3 i;
    public static final mi3 j;

    static {
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2Var.b(8L, timeUnit);
        tt2Var.e(12L, timeUnit);
        d = new ut2(tt2Var);
        e = e86.a(y76.c(new l44(), jw0.b));
        f = Collections.synchronizedSet(new HashSet());
        h = new mi3("[.!?…:;\"\\u2019\\u201d)\\]]\\s*$");
        i = new mi3("^\\s*[-\\u2013\\u2014]");
        j = new mi3("</?[A-Za-z][^<>]*>|\\{\\\\[^}]*\\}");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.google.mlkit.nl.translate.Translator] */
    /* JADX WARN: Type inference failed for: r4v10, types: [com.google.mlkit.nl.translate.Translator] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    public static final Object a(String str, String str2, sj0 sj0Var) {
        b44 b44Var;
        if (sj0Var instanceof b44) {
            b44Var = (b44) sj0Var;
            int i2 = b44Var.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                b44Var.T = i2 - Integer.MIN_VALUE;
            } else {
                b44Var = new b44(sj0Var);
            }
        } else {
            b44Var = new b44(sj0Var);
        }
        Object obj = b44Var.S;
        tk0 tk0Var = tk0.R;
        int i3 = b44Var.T;
        boolean z = true;
        try {
            if (i3 == 0) {
                o56.d(obj);
                if (g) {
                    return Boolean.FALSE;
                }
                Translator client = Translation.getClient(new TranslatorOptions.Builder().setSourceLanguage(str).setTargetLanguage(str2).build());
                xv1.e(client, "getClient(...)");
                g94 g94VarDownloadModelIfNeeded = client.downloadModelIfNeeded(new DownloadConditions.Builder().build());
                xv1.e(g94VarDownloadModelIfNeeded, "downloadModelIfNeeded(...)");
                b44Var.R = client;
                b44Var.T = 1;
                str = client;
                if (d(g94VarDownloadModelIfNeeded, b44Var) == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Translator translator = b44Var.R;
                o56.d(obj);
                str = translator;
            }
            try {
                str.close();
            } catch (Throwable th) {
                o56.a(th);
            }
        } catch (Throwable th2) {
            try {
                th2.getMessage();
                try {
                    str.close();
                } catch (Throwable th3) {
                    o56.a(th3);
                }
                z = false;
            } catch (Throwable th4) {
                try {
                    str.close();
                } catch (Throwable th5) {
                    o56.a(th5);
                }
                throw th4;
            }
        }
        return Boolean.valueOf(z);
    }

    public static final List b(String str, String str2, List list) {
        List listF = f(str, str2, list);
        if (listF != null) {
            return listF;
        }
        try {
            Thread.sleep(400L);
            return f(str, str2, list);
        } catch (InterruptedException unused) {
            return null;
        }
    }

    public static final int c(int i2, int i3) {
        if (i3 <= 0) {
            return 100;
        }
        return q46.d((i2 * 100) / i3, 0, 100);
    }

    public static Object d(g94 g94Var, sj0 sj0Var) {
        int i2 = 1;
        f40 f40Var = new f40(1, bv2.d(sj0Var));
        f40Var.u();
        f34 f34Var = new f34(new gb3(f40Var, i2), i2);
        jw1 jw1Var = j94.a;
        ((pi6) g94Var).f(jw1Var, f34Var);
        g94Var.d(new p02(f40Var));
        ((pi6) g94Var).a(jw1Var, new o02(f40Var));
        Object objT = f40Var.t();
        tk0 tk0Var = tk0.R;
        return objT;
    }

    public static List e(String str, ArrayList arrayList) {
        if (arrayList.size() == 1) {
            return v66.p(str);
        }
        List listG = c.g(c24.p0(str).toString());
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listG) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        int size = arrayList.size();
        int i2 = 0;
        int length = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj2 = arrayList.get(i3);
            i3++;
            length += ((String) obj2).length();
        }
        if (length < 1) {
            length = 1;
        }
        if (arrayList2.size() >= arrayList.size()) {
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            Iterator it = arrayList.iterator();
            int i4 = 0;
            while (it.hasNext()) {
                int i5 = i2 + 1;
                String str2 = (String) it.next();
                if (i2 == arrayList.size() - 1) {
                    arrayList3.add(ic0.a0(ic0.P(arrayList2, i4), " ", null, null, null, 62));
                    return arrayList3;
                }
                int size2 = (arrayList.size() - i2) - 1;
                int iRound = (int) Math.round((((double) arrayList2.size()) * ((double) str2.length())) / ((double) length));
                if (iRound < 1) {
                    iRound = 1;
                }
                int size3 = (arrayList2.size() - i4) - size2;
                if (iRound > size3) {
                    iRound = size3;
                }
                int i6 = iRound + i4;
                arrayList3.add(ic0.a0(arrayList2.subList(i4, i6), " ", null, null, null, 62));
                i4 = i6;
                i2 = i5;
            }
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        int i7 = 0;
        int i8 = 0;
        while (it2.hasNext()) {
            int i9 = i7 + 1;
            String str3 = (String) it2.next();
            if (i7 == arrayList.size() - 1) {
                String strSubstring = str.substring(i8);
                xv1.e(strSubstring, "substring(...)");
                arrayList4.add(c24.p0(strSubstring).toString());
                break;
            }
            int length2 = (str3.length() * str.length()) / length;
            if (length2 < 1) {
                length2 = 1;
            }
            int i10 = length2 + i8;
            int length3 = str.length();
            if (i10 > length3) {
                i10 = length3;
            }
            String strSubstring2 = str.substring(i8, i10);
            xv1.e(strSubstring2, "substring(...)");
            arrayList4.add(c24.p0(strSubstring2).toString());
            i7 = i9;
            i8 = i10;
        }
        ArrayList arrayList5 = new ArrayList(kc0.B(arrayList4, 10));
        int size4 = arrayList4.size();
        while (i2 < size4) {
            Object obj3 = arrayList4.get(i2);
            i2++;
            String str4 = (String) obj3;
            if (c24.J(str4)) {
                str4 = str;
            }
            arrayList5.add(str4);
        }
        return arrayList5;
    }

    public static List f(String str, String str2, List list) {
        Object objA;
        Object obj = null;
        try {
            String str3 = "https://translate.googleapis.com/translate_a/t?client=gtx&format=text&sl=" + str + "&tl=" + str2;
            StringBuilder sb = new StringBuilder();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str4 = (String) it.next();
                if (sb.length() > 0) {
                    sb.append('&');
                }
                sb.append("q=");
                sb.append(URLEncoder.encode(str4, "UTF-8"));
            }
            ck3 ck3Var = new ck3();
            ck3Var.h(str3);
            String string = sb.toString();
            xv1.e(string, "toString(...)");
            Pattern pattern = tj2.d;
            ck3Var.f("POST", im0.n(string, ok5.a("application/x-www-form-urlencoded")));
            ck3Var.d("User-Agent", "Mozilla/5.0");
            ul3 ul3VarG = d.b(ck3Var.b()).g();
            try {
                wl3 wl3Var = ul3VarG.X;
                String strQ = wl3Var != null ? wl3Var.q() : null;
                if (!ul3VarG.f() || strQ == null || c24.J(strQ)) {
                    ul3VarG.close();
                    objA = null;
                } else {
                    objA = g(list.size(), strQ);
                    ul3VarG.close();
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(ul3VarG, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        Throwable thA = em3.a(objA);
        if (thA == null) {
            obj = objA;
        } else {
            thA.getMessage();
        }
        return (List) obj;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0080  */
    /* JADX WARN: Code duplicated, block: B:34:0x0081 A[Catch: all -> 0x0024, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:6:0x0013, B:8:0x001b, B:10:0x0021, B:17:0x004b, B:31:0x007a, B:34:0x0081, B:36:0x0087, B:13:0x0028, B:14:0x0041, B:16:0x0045, B:19:0x0051, B:21:0x0057, B:24:0x005e, B:26:0x0066, B:30:0x0077, B:27:0x006a, B:29:0x006e), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x0087 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #0 {all -> 0x0024, blocks: (B:3:0x0001, B:6:0x0013, B:8:0x001b, B:10:0x0021, B:17:0x004b, B:31:0x007a, B:34:0x0081, B:36:0x0087, B:13:0x0028, B:14:0x0041, B:16:0x0045, B:19:0x0051, B:21:0x0057, B:24:0x005e, B:26:0x0066, B:30:0x0077, B:27:0x006a, B:29:0x006e), top: B:46:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x009f  */
    /* JADX WARN: Code duplicated, block: B:48:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:? A[LOOP:0: B:35:0x0085->B:49:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r2v0, types: [dm3] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3 */
    public static List g(int i2, String str) {
        ?? A;
        int size;
        Object obj;
        String strK;
        try {
            rw1 rw1Var = new rw1(str);
            ArrayList arrayList = rw1Var.R;
            A = new ArrayList(i2);
            int i3 = 0;
            if (i2 == 1) {
                Object objH = rw1Var.h(0);
                if (!(objH instanceof String)) {
                    if (objH instanceof rw1) {
                        strK = ((rw1) objH).k(0, "");
                    }
                    return (List) (A instanceof dm3 ? 0 : A);
                }
                strK = arrayList.size() == 1 ? (String) objH : ic0.a0(q46.h(0, arrayList.size()), "", null, null, new c44(rw1Var, 0), 30);
                A.add(strK);
                if (A.isEmpty()) {
                    size = A.size();
                    while (i3 < size) {
                        obj = A.get(i3);
                        i3++;
                        if (c24.J((String) obj)) {
                        }
                    }
                }
                return (List) (A instanceof dm3 ? 0 : A);
            }
            if (arrayList.size() != i2) {
                arrayList.size();
            } else {
                int i4 = 0;
                while (true) {
                    if (i4 >= i2) {
                        if (A.isEmpty()) {
                            size = A.size();
                            while (i3 < size) {
                                obj = A.get(i3);
                                i3++;
                                if (c24.J((String) obj)) {
                                }
                            }
                        }
                        return (List) (A instanceof dm3 ? 0 : A);
                    }
                    Object objH2 = rw1Var.h(i4);
                    if (objH2 instanceof String) {
                        A.add(objH2);
                    } else if (objH2 instanceof rw1) {
                        A.add(((rw1) objH2).k(0, ""));
                    }
                    i4++;
                }
            }
            A = 0;
            break;
        } catch (Throwable th) {
            A = o56.a(th);
        }
        return (List) (A instanceof dm3 ? 0 : A);
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0408  */
    /* JADX WARN: Code duplicated, block: B:142:0x0419  */
    /* JADX WARN: Code duplicated, block: B:145:0x043c A[LOOP:1: B:143:0x0436->B:145:0x043c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:149:0x0462  */
    /* JADX WARN: Code duplicated, block: B:151:0x046a A[LOOP:2: B:147:0x045c->B:151:0x046a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:158:0x049a  */
    /* JADX WARN: Code duplicated, block: B:160:0x04a2 A[LOOP:3: B:156:0x0494->B:160:0x04a2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:166:0x047a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x04af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object h(String str, String str2, String str3, fp fpVar, o50 o50Var, float f2, sj0 sj0Var) {
        d44 d44Var;
        String strFromLanguageTag;
        long jCurrentTimeMillis;
        int i2;
        List list;
        int i3;
        String str4;
        String str5;
        df1 df1Var;
        a44 a44Var;
        List list2;
        List list3;
        ArrayList arrayList;
        i44 i44Var;
        ArrayList arrayList2;
        List list4;
        i44 i44Var2;
        List list5;
        a44 a44Var2;
        List list6;
        List<List> list7;
        String[] strArr;
        int i4;
        List listC;
        ArrayList arrayListY0;
        int i5;
        int i6;
        ArrayList arrayList3;
        Iterator it;
        int i7;
        int i8;
        List list8;
        if (sj0Var instanceof d44) {
            d44Var = (d44) sj0Var;
            int i9 = d44Var.d0;
            if ((i9 & Integer.MIN_VALUE) != 0) {
                d44Var.d0 = i9 - Integer.MIN_VALUE;
            } else {
                d44Var = new d44(this, sj0Var);
            }
        } else {
            d44Var = new d44(this, sj0Var);
        }
        Object objG = d44Var.b0;
        Object obj = tk0.R;
        int i10 = d44Var.d0;
        if (i10 != 0) {
            if (i10 == 1) {
                long j2 = d44Var.a0;
                arrayList = d44Var.Z;
                List list9 = (List) d44Var.Y;
                ArrayList arrayList4 = d44Var.X;
                ArrayList arrayList5 = d44Var.W;
                a44Var = (a44) d44Var.V;
                String str6 = (String) d44Var.U;
                String str7 = (String) d44Var.T;
                df1Var = (df1) d44Var.S;
                i44Var = d44Var.R;
                o56.d(objG);
                str4 = str7;
                arrayList2 = arrayList5;
                str5 = str6;
                i3 = 0;
                list2 = list9;
                jCurrentTimeMillis = j2;
                list3 = arrayList4;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list10 = (List) d44Var.V;
                list3 = (List) d44Var.U;
                List list11 = (List) d44Var.T;
                a44Var2 = (a44) d44Var.S;
                i44Var2 = d44Var.R;
                o56.d(objG);
                i3 = 0;
                list8 = list10;
                list5 = list11;
            }
            list4 = (List) objG;
            list6 = list5;
            a44Var = a44Var2;
            i44Var = i44Var2;
            list7 = list8;
            if (list4 == null) {
                return null;
            }
            strArr = new String[list3.size()];
            i4 = i3;
            for (List list12 : list7) {
                int i11 = i4 + 1;
                String str8 = (String) list4.get(i4);
                arrayList3 = new ArrayList(kc0.B(list12, 10));
                it = list12.iterator();
                while (it.hasNext()) {
                    arrayList3.add((String) list3.get(((Number) it.next()).intValue()));
                }
                i44Var.getClass();
                i7 = i3;
                for (Object obj2 : e(str8, arrayList3)) {
                    i8 = i7 + 1;
                    if (i7 >= 0) {
                        jc0.A();
                        throw null;
                    }
                    strArr[((Number) list12.get(i7)).intValue()] = (String) obj2;
                    i7 = i8;
                }
                i4 = i11;
            }
            listC = yg.C(strArr);
            System.currentTimeMillis();
            arrayListY0 = ic0.y0(a44Var.b);
            i5 = i3;
            for (Object obj3 : list6) {
                i6 = i5 + 1;
                if (i5 >= 0) {
                    jc0.A();
                    throw null;
                }
                arrayListY0.set(((du1) obj3).a, listC.get(i5));
                i5 = i6;
            }
            return a44Var.a(arrayListY0);
        }
        o56.d(objG);
        String strFromLanguageTag2 = TranslateLanguage.fromLanguageTag(str2);
        if (strFromLanguageTag2 == null || (strFromLanguageTag = TranslateLanguage.fromLanguageTag(str3)) == null) {
            return null;
        }
        if (strFromLanguageTag2.equals(strFromLanguageTag)) {
            return str;
        }
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        String str9 = "\n";
        List listA0 = c24.a0(k24.q(str, "\r\n", "\n", false), new String[]{"\n\n"}, 0, 6);
        StringBuilder sb = new StringBuilder();
        Iterator it2 = listA0.iterator();
        int i12 = 0;
        while (it2.hasNext()) {
            int i13 = i12 + 1;
            String str10 = (String) it2.next();
            ArrayList arrayList8 = new ArrayList();
            ArrayList arrayList9 = new ArrayList();
            List list13 = listA0;
            String str11 = str9;
            Iterator it3 = it2;
            boolean z = false;
            Iterator it4 = c24.a0(str10, new String[]{str9}, 0, 6).iterator();
            while (it4.hasNext()) {
                String str12 = (String) it4.next();
                String string = c24.p0(str12).toString();
                Iterator it5 = it4;
                if (!c24.w(str12, "-->", z) && string.length() != 0 && !b.d(string) && !string.equals("WEBVTT") && !k24.u(string, "NOTE", false)) {
                    arrayList8.add(str12);
                } else if (arrayList8.isEmpty()) {
                    sb.append(str12);
                    sb.append('\n');
                } else {
                    arrayList9.add(str12);
                }
                it4 = it5;
                z = false;
            }
            if (!arrayList8.isEmpty()) {
                arrayList6.add(sb.toString());
                sb.setLength(0);
                String strA0 = ic0.a0(arrayList8, " ", null, null, null, 62);
                if (c24.x(strA0, '<') || c24.x(strA0, '{')) {
                    strA0 = c24.p0(c.e(j.e(strA0, ""), " ")).toString();
                }
                arrayList7.add(strA0);
                int size = arrayList9.size();
                int i14 = 0;
                while (i14 < size) {
                    Object obj4 = arrayList9.get(i14);
                    i14++;
                    sb.append((String) obj4);
                    sb.append('\n');
                }
            }
            if (i12 < list13.size() - 1) {
                sb.append('\n');
            }
            it2 = it3;
            listA0 = list13;
            i12 = i13;
            str9 = str11;
        }
        if (sb.length() > 0) {
            arrayList6.add(sb.toString());
        }
        a44 a44Var3 = new a44(arrayList6, arrayList7);
        if (arrayList7.isEmpty()) {
            return str;
        }
        eu1 eu1VarD0 = ic0.D0(arrayList7);
        ArrayList arrayList10 = new ArrayList();
        Iterator it6 = eu1VarD0.iterator();
        while (true) {
            ez0 ez0Var = (ez0) it6;
            if (!ez0Var.S.hasNext()) {
                break;
            }
            Object next = ez0Var.next();
            CharSequence charSequence = (CharSequence) ((du1) next).b;
            for (int i15 = 0; i15 < charSequence.length(); i15++) {
                if (Character.isLetter(charSequence.charAt(i15))) {
                    arrayList10.add(next);
                    break;
                }
            }
        }
        ArrayList arrayList11 = new ArrayList(kc0.B(arrayList10, 10));
        int size2 = arrayList10.size();
        int i16 = 0;
        while (i16 < size2) {
            Object obj5 = arrayList10.get(i16);
            i16++;
            arrayList11.add((String) ((du1) obj5).b);
        }
        a44Var3.b.size();
        arrayList11.size();
        jCurrentTimeMillis = System.currentTimeMillis();
        fp fpVar2 = o50Var == null ? null : new fp(a44Var3, arrayList10, o50Var, 9);
        if (arrayList11.isEmpty()) {
            list = j21.R;
        } else {
            ArrayList arrayList12 = new ArrayList();
            ArrayList arrayListX = jc0.x(0);
            int size3 = arrayList11.size();
            int i17 = 1;
            while (i17 < size3) {
                int i18 = size3;
                if (arrayListX.size() < 3) {
                    String str13 = (String) arrayList11.get(i17 - 1);
                    String str14 = (String) arrayList11.get(i17);
                    i2 = i17;
                    if (!i.a(str14)) {
                        if (!h.a(k24.r(str13, '\n', ' '))) {
                            String string2 = c24.p0(str14).toString();
                            if (string2.length() != 0 && (!Character.isUpperCase(string2.charAt(0)) || k24.m(c24.r0(str13).toString(), ",", false) || k24.m(c24.r0(str13).toString(), "-", false) || k24.m(c24.r0(str13).toString(), "—", false))) {
                                arrayListX.add(Integer.valueOf(i2));
                            }
                        }
                    }
                    i17 = i2 + 1;
                    size3 = i18;
                } else {
                    i2 = i17;
                }
                arrayList12.add(arrayListX);
                arrayListX = jc0.x(Integer.valueOf(i2));
                i17 = i2 + 1;
                size3 = i18;
            }
            arrayList12.add(arrayListX);
            list = arrayList12;
        }
        ArrayList arrayList13 = new ArrayList(kc0.B(list, 10));
        Iterator it7 = list.iterator();
        while (it7.hasNext()) {
            arrayList13.add(ic0.a0((List) it7.next(), " ", null, null, new h53(1, arrayList11), 30));
        }
        arrayList11.size();
        arrayList13.size();
        fp fpVar3 = fpVar2 == null ? null : new fp(list, fpVar2, arrayList11, 8);
        i3 = 0;
        int iD = q46.d(((int) (q46.c(f2, 0.0f, 1.0f) * arrayList13.size())) / 180, 0, Math.max(0, (arrayList13.size() - 1) / 180));
        d44Var.R = this;
        d44Var.S = fpVar;
        d44Var.T = strFromLanguageTag2;
        d44Var.U = strFromLanguageTag;
        d44Var.V = a44Var3;
        d44Var.W = arrayList10;
        d44Var.X = arrayList11;
        d44Var.Y = list;
        d44Var.Z = arrayList13;
        d44Var.a0 = jCurrentTimeMillis;
        d44Var.d0 = 1;
        str4 = strFromLanguageTag2;
        str5 = strFromLanguageTag;
        objG = l46.g(jw0.b, new h44(arrayList13, iD, str4, str5, fpVar, fpVar3, null), d44Var);
        if (objG != obj) {
            df1Var = fpVar;
            a44Var = a44Var3;
            list2 = list;
            list3 = arrayList11;
            arrayList = arrayList13;
            i44Var = this;
            arrayList2 = arrayList10;
        }
        return obj;
        list4 = (List) objG;
        if (list4 == null) {
            d44Var.R = i44Var;
            d44Var.S = a44Var;
            d44Var.T = arrayList2;
            d44Var.U = list3;
            d44Var.V = list2;
            d44Var.W = null;
            d44Var.X = null;
            d44Var.Y = null;
            d44Var.Z = null;
            d44Var.a0 = jCurrentTimeMillis;
            d44Var.d0 = 2;
            i44 i44Var3 = i44Var;
            objG = i44Var3.i(arrayList, str4, str5, df1Var, d44Var);
            i44Var2 = i44Var3;
            if (objG != obj) {
                list5 = arrayList2;
                a44Var2 = a44Var;
                list8 = list2;
                list4 = (List) objG;
                list6 = list5;
                a44Var = a44Var2;
                i44Var = i44Var2;
                list7 = list8;
            }
            return obj;
        }
        list7 = list2;
        list6 = arrayList2;
        if (list4 == null) {
            return null;
        }
        strArr = new String[list3.size()];
        i4 = i3;
        while (r1.hasNext()) {
            int i19 = i4 + 1;
            String str15 = (String) list4.get(i4);
            arrayList3 = new ArrayList(kc0.B(list12, 10));
            it = list12.iterator();
            while (it.hasNext()) {
                arrayList3.add((String) list3.get(((Number) it.next()).intValue()));
            }
            i44Var.getClass();
            i7 = i3;
            while (r5.hasNext()) {
                i8 = i7 + 1;
                if (i7 >= 0) {
                    jc0.A();
                    throw null;
                }
                strArr[((Number) list12.get(i7)).intValue()] = (String) obj2;
                i7 = i8;
            }
            i4 = i19;
        }
        listC = yg.C(strArr);
        System.currentTimeMillis();
        arrayListY0 = ic0.y0(a44Var.b);
        i5 = i3;
        while (r3.hasNext()) {
            i6 = i5 + 1;
            if (i5 >= 0) {
                jc0.A();
                throw null;
            }
            arrayListY0.set(((du1) obj3).a, listC.get(i5));
            i5 = i6;
        }
        return a44Var.a(arrayListY0);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00dc A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:36:0x00d6, B:38:0x00dc, B:43:0x0103, B:45:0x010d, B:47:0x0113, B:48:0x011a), top: B:68:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x010d A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:36:0x00d6, B:38:0x00dc, B:43:0x0103, B:45:0x010d, B:47:0x0113, B:48:0x011a), top: B:68:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0113 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:36:0x00d6, B:38:0x00dc, B:43:0x0103, B:45:0x010d, B:47:0x0113, B:48:0x011a), top: B:68:0x00d6 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[LOOP:0: B:68:0x00d6->B:82:?, LOOP_END, SYNTHETIC] */
    public final Serializable i(List list, String str, String str2, df1 df1Var, sj0 sj0Var) {
        e44 e44Var;
        Translator client;
        List list2;
        df1 df1Var2;
        i44 i44Var;
        Translator translator;
        AtomicInteger atomicInteger;
        List list3;
        String[] strArr;
        Iterator it;
        df1 df1Var3;
        ArrayList arrayList;
        int length;
        int i2;
        String str3;
        g63 g63Var;
        if (sj0Var instanceof e44) {
            e44Var = (e44) sj0Var;
            int i3 = e44Var.a0;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                e44Var.a0 = i3 - Integer.MIN_VALUE;
            } else {
                e44Var = new e44(this, sj0Var);
            }
        } else {
            e44Var = new e44(this, sj0Var);
        }
        Object obj = e44Var.Y;
        tk0 tk0Var = tk0.R;
        int i4 = e44Var.a0;
        int i5 = 0;
        try {
            try {
                if (i4 == 0) {
                    o56.d(obj);
                    if (list.isEmpty()) {
                        return j21.R;
                    }
                    if (g) {
                        return null;
                    }
                    client = Translation.getClient(new TranslatorOptions.Builder().setSourceLanguage(str).setTargetLanguage(str2).build());
                    xv1.e(client, "getClient(...)");
                    g94 g94VarDownloadModelIfNeeded = client.downloadModelIfNeeded(new DownloadConditions.Builder().build());
                    xv1.e(g94VarDownloadModelIfNeeded, "downloadModelIfNeeded(...)");
                    e44Var.R = this;
                    list2 = list;
                    e44Var.S = list2;
                    df1Var2 = df1Var;
                    e44Var.T = df1Var2;
                    e44Var.U = client;
                    e44Var.a0 = 1;
                    if (d(g94VarDownloadModelIfNeeded, e44Var) != tk0Var) {
                        i44Var = this;
                    }
                    return tk0Var;
                }
                if (i4 == 1) {
                    client = e44Var.U;
                    df1 df1Var4 = e44Var.T;
                    List list4 = e44Var.S;
                    i44 i44Var2 = e44Var.R;
                    o56.d(obj);
                    i44Var = i44Var2;
                    df1Var2 = df1Var4;
                    list2 = list4;
                } else {
                    if (i4 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    it = e44Var.X;
                    AtomicInteger atomicInteger2 = e44Var.W;
                    String[] strArr2 = e44Var.V;
                    Translator translator2 = e44Var.U;
                    df1 df1Var5 = e44Var.T;
                    List list5 = e44Var.S;
                    i44 i44Var3 = e44Var.R;
                    o56.d(obj);
                    df1Var3 = df1Var5;
                    list3 = list5;
                    translator = translator2;
                    i44Var = i44Var3;
                    atomicInteger = atomicInteger2;
                    strArr = strArr2;
                }
                while (it.hasNext()) {
                    try {
                        g63Var = new g63((List) it.next(), strArr, list3, df1Var3, atomicInteger, translator, null);
                        e44Var.R = i44Var;
                        e44Var.S = list3;
                        e44Var.T = df1Var3;
                        e44Var.U = translator;
                        e44Var.V = strArr;
                        e44Var.W = atomicInteger;
                        e44Var.X = it;
                        e44Var.a0 = 2;
                        if (e86.b(g63Var, e44Var) == tk0Var) {
                            return tk0Var;
                        }
                    } catch (Throwable th) {
                        th = th;
                        Translator translator3 = translator;
                        try {
                            th.getMessage();
                            try {
                                return null;
                            } catch (Throwable th2) {
                                return null;
                            }
                        } finally {
                            try {
                                translator3.close();
                            } catch (Throwable th3) {
                                o56.a(th3);
                            }
                        }
                    }
                }
                arrayList = new ArrayList(strArr.length);
                length = strArr.length;
                i2 = 0;
                while (i5 < length) {
                    str3 = strArr[i5];
                    int i6 = i2 + 1;
                    if (str3 == null) {
                        str3 = (String) list3.get(i2);
                    }
                    arrayList.add(str3);
                    i5++;
                    i2 = i6;
                }
                translator.close();
                return arrayList;
                translator.close();
            } catch (Throwable th4) {
                o56.a(th4);
            }
            String[] strArr3 = new String[list2.size()];
            translator = client;
            atomicInteger = new AtomicInteger(0);
            list3 = list2;
            strArr = strArr3;
            it = ic0.M(jc0.t(list2), 8).iterator();
            df1Var3 = df1Var2;
            while (it.hasNext()) {
                g63Var = new g63((List) it.next(), strArr, list3, df1Var3, atomicInteger, translator, null);
                e44Var.R = i44Var;
                e44Var.S = list3;
                e44Var.T = df1Var3;
                e44Var.U = translator;
                e44Var.V = strArr;
                e44Var.W = atomicInteger;
                e44Var.X = it;
                e44Var.a0 = 2;
                if (e86.b(g63Var, e44Var) == tk0Var) {
                    return tk0Var;
                }
            }
            arrayList = new ArrayList(strArr.length);
            length = strArr.length;
            i2 = 0;
            while (i5 < length) {
                str3 = strArr[i5];
                int i7 = i2 + 1;
                if (str3 == null) {
                    str3 = (String) list3.get(i2);
                }
                arrayList.add(str3);
                i5++;
                i2 = i7;
            }
            return arrayList;
        } catch (Throwable th5) {
            th = th5;
        }
    }
}
