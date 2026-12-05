package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.LruCache;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ic3 {
    public static volatile boolean c;
    public static final ic3 a = new ic3();
    public static final nj0 b = e86.a(y76.c(new l44(), jw0.b));
    public static final AtomicBoolean d = new AtomicBoolean(false);

    public static xb3 a(Context context) {
        Object next;
        Iterator it = e(context).iterator();
        while (it.hasNext()) {
            next = it.next();
            if (((xb3) next).a == c(context)) {
                return (xb3) next;
            }
        }
        next = null;
        return (xb3) next;
    }

    public static int b(Context context) {
        Object objA;
        int i;
        xv1.f(context, "ctx");
        try {
            j93 j93Var = j93.a;
            SharedPreferences sharedPreferencesV = j93.v(context);
            if (sharedPreferencesV.contains("profile_active_limit")) {
                i = sharedPreferencesV.getInt("profile_active_limit", -1);
            } else {
                i = sharedPreferencesV.getBoolean("profile_active_kids", false) ? 9 : -1;
            }
            objA = Integer.valueOf(i);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = -1;
        }
        return ((Number) objA).intValue();
    }

    public static int c(Context context) {
        xv1.f(context, "ctx");
        j93 j93Var = j93.a;
        return j93.v(context).getInt("profile_active_id", 0);
    }

    public static boolean d(Context context) {
        xv1.f(context, "ctx");
        List listE = e(context);
        if (listE.isEmpty()) {
            return false;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            if (((xb3) it.next()).a()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r7v0, types: [dm3] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v8, types: [tw1] */
    public static List e(Context context) {
        ?? A;
        int iR;
        xv1.f(context, "ctx");
        j93 j93Var = j93.a;
        String string = j93.v(context).getString("profiles_cache", null);
        j21 j21Var = j21.R;
        List list = j21Var;
        if (string != null) {
            try {
                rw1 rw1Var = new rw1(string);
                ?? r6 = 0;
                mv1 mv1VarH = q46.h(0, rw1Var.R.size());
                A = new ArrayList(kc0.B(mv1VarH, 10));
                Iterator it = mv1VarH.iterator();
                while (((lv1) it).T) {
                    ?? F = rw1Var.f(((lv1) it).nextInt());
                    int iR2 = F.r(r6, TranslateLanguage.INDONESIAN);
                    String strW = F.w("name", "");
                    xv1.e(strW, "optString(...)");
                    String strW2 = F.w("avatar", "");
                    xv1.e(strW2, "optString(...)");
                    if (F.a.containsKey("ageLimit")) {
                        iR = F.r(-1, "ageLimit");
                        if (ix2.a.contains(Integer.valueOf(iR))) {
                        }
                    } else {
                        iR = F.p("kids", r6) ? 9 : -1;
                    }
                    A.add(new xb3(iR2, iR, F.r(-1, "lock"), strW, strW2, F.p("main", r6)));
                    r6 = 0;
                }
            } catch (Throwable th) {
                A = o56.a(th);
            }
            ?? r3 = j21Var;
            if (!(A instanceof dm3)) {
                r3 = A;
            }
            list = (List) r3;
        }
        if (list.isEmpty()) {
            j93 j93Var2 = j93.a;
            if (j93Var2.d(context) != null) {
                String strI0 = j93Var2.i0(context);
                return v66.p(new xb3(0, -1, -1, strI0 == null ? "" : strI0, "", true));
            }
        }
        return list;
    }

    public static void f(Context context) {
        List listE = e(context);
        ArrayList arrayList = new ArrayList(kc0.B(listE, 10));
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((xb3) it.next()).a));
        }
        List list = ub3.a;
        Set setB0 = ic0.B0(arrayList);
        Iterator it2 = cu3.f(0, setB0).iterator();
        while (it2.hasNext()) {
            ub3.a(context, ((Number) it2.next()).intValue());
        }
        j93 j93Var = j93.a;
        j93.v(context).edit().remove("profile_active_id").remove("profile_active_kids").remove("profile_active_limit").remove("profiles_cache").remove("profile_switch_journal").remove("profiles_fetched_at").apply();
        cr crVar = cr.a;
        cr.m = 0;
        c = false;
        List list2 = ix2.a;
        j93.v(context).edit().remove("parental_pin_account").apply();
        ob3.a.evictAll();
        try {
            File[] fileArrListFiles = new File(context.getApplicationContext().getFilesDir(), "profile_photos").listFiles();
            if (fileArrListFiles != null) {
                for (File file : fileArrListFiles) {
                    file.delete();
                }
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        j93 j93Var2 = j93.a;
        j93.v(context).edit().remove("profiles_max").apply();
    }

    public static boolean i(Context context) {
        j93 j93Var = j93.a;
        return j93.v(context).getString("profiles_cache", null) != null;
    }

    public static boolean j(Context context, xb3 xb3Var) {
        int i;
        xv1.f(context, "ctx");
        xv1.f(xb3Var, "p");
        if (xb3Var.a()) {
            return false;
        }
        List list = ix2.a;
        if (!ix2.f(context) || (i = xb3Var.f) == 0) {
            return false;
        }
        if (i != 1) {
            return d(context);
        }
        return true;
    }

    public static int k(Context context) {
        j93 j93Var = j93.a;
        return j93.v(context).getInt("profiles_max", 5);
    }

    public static boolean l(Context context) {
        xv1.f(context, "ctx");
        return (c || j93.a.d(context) == null || e(context).size() <= 1) ? false : true;
    }

    public static xb3 q(io ioVar) {
        int i = ioVar.a;
        String str = ioVar.b;
        String str2 = ioVar.c;
        boolean z = ioVar.e;
        return new xb3(i, z ? -1 : ioVar.d, ioVar.g, str, str2, z);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object g(Context context, String str, String str2, int i, sj0 sj0Var) {
        yb3 yb3Var;
        Object objK;
        ic3 ic3Var;
        if (sj0Var instanceof yb3) {
            yb3Var = (yb3) sj0Var;
            int i2 = yb3Var.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yb3Var.V = i2 - Integer.MIN_VALUE;
            } else {
                yb3Var = new yb3(this, sj0Var);
            }
        } else {
            yb3Var = new yb3(this, sj0Var);
        }
        yb3 yb3Var2 = yb3Var;
        Object obj = yb3Var2.T;
        tk0 tk0Var = tk0.R;
        int i3 = yb3Var2.V;
        if (i3 == 0) {
            o56.d(obj);
            String strD = j93.a.d(context);
            if (strD == null) {
                return o56.a(new IllegalStateException("signed out"));
            }
            cr crVar = cr.a;
            yb3Var2.R = this;
            yb3Var2.S = context;
            yb3Var2.V = 1;
            objK = crVar.k(strD, str, str2, i, yb3Var2);
            if (objK != tk0Var) {
                ic3Var = this;
            }
            return tk0Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = yb3Var2.R;
            o56.d(obj);
            ((em3) obj).getClass();
            return obj2;
        }
        context = yb3Var2.S;
        ic3Var = (ic3) yb3Var2.R;
        o56.d(obj);
        objK = ((em3) obj).R;
        if (!(objK instanceof dm3)) {
            ic3Var.getClass();
            objK = q((io) objK);
        }
        if (!(objK instanceof dm3)) {
            yb3Var2.R = objK;
            yb3Var2.S = null;
            yb3Var2.V = 2;
            if (a.n(context, yb3Var2) == tk0Var) {
                return tk0Var;
            }
        }
        return objK;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(Context context, int i, sj0 sj0Var) {
        zb3 zb3Var;
        String strD;
        Object objM;
        Context context2;
        int i2;
        if (sj0Var instanceof zb3) {
            zb3Var = (zb3) sj0Var;
            int i3 = zb3Var.W;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                zb3Var.W = i3 - Integer.MIN_VALUE;
            } else {
                zb3Var = new zb3(this, sj0Var);
            }
        } else {
            zb3Var = new zb3(this, sj0Var);
        }
        Object obj = zb3Var.U;
        tk0 tk0Var = tk0.R;
        int i4 = zb3Var.W;
        if (i4 == 0) {
            o56.d(obj);
            strD = j93.a.d(context);
            if (strD == null) {
                return o56.a(new IllegalStateException("signed out"));
            }
            if (i == 0) {
                return o56.a(new IllegalArgumentException("main profile"));
            }
            if (c(context) == i) {
                zb3Var.R = context;
                zb3Var.S = strD;
                zb3Var.T = i;
                zb3Var.W = 1;
                if (l46.g(jw0.b, new o41(0, (qj0) null, context, false), zb3Var) != tk0Var) {
                }
            }
            return tk0Var;
        }
        if (i4 == 1) {
            i = zb3Var.T;
            String str = zb3Var.S;
            Context context3 = (Context) zb3Var.R;
            o56.d(obj);
            strD = str;
            context = context3;
        } else {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = zb3Var.R;
                o56.d(obj);
                ((em3) obj).getClass();
                return obj2;
            }
            i2 = zb3Var.T;
            context2 = (Context) zb3Var.R;
            o56.d(obj);
            objM = ((em3) obj).R;
        }
        if (!(objM instanceof dm3)) {
            ub3.a(context2, i2);
            zb3Var.R = objM;
            zb3Var.W = 3;
            if (a.n(context2, zb3Var) == tk0Var) {
                return tk0Var;
            }
        }
        return objM;
        cr crVar = cr.a;
        zb3Var.R = context;
        zb3Var.S = null;
        zb3Var.T = i;
        zb3Var.W = 2;
        objM = crVar.m(i, zb3Var, strD);
        if (objM != tk0Var) {
            int i5 = i;
            context2 = context;
            i2 = i5;
            if (!(objM instanceof dm3)) {
                ub3.a(context2, i2);
                zb3Var.R = objM;
                zb3Var.W = 3;
                if (a.n(context2, zb3Var) == tk0Var) {
                }
            }
            return objM;
        }
        return tk0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
    
        if (defpackage.l46.g(r11, r2, r0) == r1) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m(android.content.Context r10, defpackage.sj0 r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof defpackage.cc3
            if (r0 == 0) goto L13
            r0 = r11
            cc3 r0 = (defpackage.cc3) r0
            int r1 = r0.V
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.V = r1
            goto L18
        L13:
            cc3 r0 = new cc3
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.T
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.V
            r3 = 0
            r4 = 2
            pu4 r5 = defpackage.pu4.a
            java.util.concurrent.atomic.AtomicBoolean r6 = defpackage.ic3.d
            r7 = 1
            r8 = 0
            if (r2 == 0) goto L44
            if (r2 == r7) goto L3a
            if (r2 != r4) goto L32
            defpackage.o56.d(r11)     // Catch: java.lang.Throwable -> L30
            goto L83
        L30:
            r10 = move-exception
            goto L87
        L32:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L3a:
            int r10 = r0.S
            android.content.Context r2 = r0.R
            defpackage.o56.d(r11)     // Catch: java.lang.Throwable -> L30
            r11 = r10
            r10 = r2
            goto L6c
        L44:
            defpackage.o56.d(r11)
            boolean r11 = r6.compareAndSet(r8, r7)
            if (r11 != 0) goto L4e
            return r5
        L4e:
            int r11 = c(r10)     // Catch: java.lang.Throwable -> L30
            if (r11 != 0) goto L58
            r6.set(r8)
            return r5
        L58:
            r0.R = r10     // Catch: java.lang.Throwable -> L30
            r0.S = r11     // Catch: java.lang.Throwable -> L30
            r0.V = r7     // Catch: java.lang.Throwable -> L30
            zq0 r2 = defpackage.jw0.b     // Catch: java.lang.Throwable -> L30
            o41 r7 = new o41     // Catch: java.lang.Throwable -> L30
            r7.<init>(r8, r3, r10, r8)     // Catch: java.lang.Throwable -> L30
            java.lang.Object r2 = defpackage.l46.g(r2, r7, r0)     // Catch: java.lang.Throwable -> L30
            if (r2 != r1) goto L6c
            goto L82
        L6c:
            defpackage.ub3.a(r10, r11)     // Catch: java.lang.Throwable -> L30
            yr0 r11 = defpackage.jw0.a     // Catch: java.lang.Throwable -> L30
            vj1 r11 = defpackage.r72.a     // Catch: java.lang.Throwable -> L30
            zm r2 = new zm     // Catch: java.lang.Throwable -> L30
            r2.<init>(r10, r3)     // Catch: java.lang.Throwable -> L30
            r0.R = r3     // Catch: java.lang.Throwable -> L30
            r0.V = r4     // Catch: java.lang.Throwable -> L30
            java.lang.Object r10 = defpackage.l46.g(r11, r2, r0)     // Catch: java.lang.Throwable -> L30
            if (r10 != r1) goto L83
        L82:
            return r1
        L83:
            r6.set(r8)
            return r5
        L87:
            r6.set(r8)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ic3.m(android.content.Context, sj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:102:0x029b  */
    /* JADX WARN: Code duplicated, block: B:103:0x029c A[Catch: all -> 0x02a6, TRY_LEAVE, TryCatch #0 {all -> 0x02a6, blocks: (B:100:0x0280, B:103:0x029c), top: B:113:0x0280 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:112:0x02ac A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:113:0x0280 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:96:0x0278  */
    /* JADX WARN: Code duplicated, block: B:97:0x027a  */
    public final Object n(Context context, sj0 sj0Var) {
        dc3 dc3Var;
        String str;
        Object obj;
        Context context2;
        Context context3;
        String str2;
        ArrayList arrayList;
        Object obj2;
        int i;
        Context context4;
        String str3;
        ArrayList arrayList2;
        Object obj3;
        List list;
        Object obj4;
        Object objG;
        if (sj0Var instanceof dc3) {
            dc3Var = (dc3) sj0Var;
            int i2 = dc3Var.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dc3Var.W = i2 - Integer.MIN_VALUE;
            } else {
                dc3Var = new dc3(this, sj0Var);
            }
        } else {
            dc3Var = new dc3(this, sj0Var);
        }
        Object obj5 = dc3Var.U;
        Object obj6 = tk0.R;
        int i3 = dc3Var.W;
        qj0 qj0Var = null;
        if (i3 == 0) {
            o56.d(obj5);
            String strD = j93.a.d(context);
            if (strD == null) {
                return o56.a(new IllegalStateException("signed out"));
            }
            cr crVar = cr.a;
            dc3Var.R = context;
            dc3Var.S = strD;
            dc3Var.W = 1;
            Object objV = crVar.v(strD, dc3Var);
            if (objV != obj6) {
                str = strD;
                obj = objV;
                context2 = context;
            }
            return obj6;
        }
        if (i3 == 1) {
            String str4 = dc3Var.S;
            context2 = (Context) dc3Var.R;
            o56.d(obj5);
            obj = ((em3) obj5).R;
            str = str4;
        } else if (i3 == 2) {
            arrayList2 = dc3Var.T;
            str3 = dc3Var.S;
            context4 = (Context) dc3Var.R;
            o56.d(obj5);
            arrayList = arrayList2;
            str = str3;
            context2 = context4;
            obj = arrayList;
            str2 = str;
            context3 = context2;
            if (obj instanceof dm3) {
                obj3 = null;
            } else {
                obj3 = obj;
            }
            list = (List) obj3;
            if (list == null) {
                return obj;
            }
            try {
                LruCache lruCache = ob3.a;
                dc3Var.R = obj;
                dc3Var.S = null;
                dc3Var.T = null;
                dc3Var.W = 3;
                objG = l46.g(jw0.b, new h3(list, context3, str2, qj0Var, 5), dc3Var);
                if (objG != tk0.R) {
                    objG = pu4.a;
                }
                if (objG != obj6) {
                    obj4 = obj;
                }
                return obj6;
            } catch (Throwable th) {
                th = th;
                obj4 = obj;
                o56.a(th);
            }
        } else {
            if (i3 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            obj4 = dc3Var.R;
            try {
                o56.d(obj5);
            } catch (Throwable th2) {
                th = th2;
                o56.a(th);
            }
        }
        return obj4;
        if (obj instanceof dm3) {
            context3 = context2;
            str2 = str;
            if (obj instanceof dm3) {
                obj3 = null;
            } else {
                obj3 = obj;
            }
            list = (List) obj3;
            if (list == null) {
                return obj;
            }
            LruCache lruCache2 = ob3.a;
            dc3Var.R = obj;
            dc3Var.S = null;
            dc3Var.T = null;
            dc3Var.W = 3;
            objG = l46.g(jw0.b, new h3(list, context3, str2, qj0Var, 5), dc3Var);
            if (objG != tk0.R) {
                objG = pu4.a;
            }
            if (objG != obj6) {
                obj4 = obj;
                return obj4;
            }
        } else {
            jo joVar = (jo) obj;
            ArrayList arrayList3 = joVar.b;
            int i4 = joVar.a;
            arrayList = new ArrayList(kc0.B(arrayList3, 10));
            int size = arrayList3.size();
            int i5 = 0;
            while (i5 < size) {
                Object obj7 = arrayList3.get(i5);
                i5++;
                arrayList.add(q((io) obj7));
            }
            if (xv1.a(j93.a.d(context2), str)) {
                rw1 rw1Var = new rw1();
                int size2 = arrayList.size();
                int i6 = 0;
                while (i6 < size2) {
                    Object obj8 = arrayList.get(i6);
                    i6++;
                    xb3 xb3Var = (xb3) obj8;
                    tw1 tw1Var = new tw1();
                    tw1Var.y(Integer.valueOf(xb3Var.a), TranslateLanguage.INDONESIAN);
                    tw1Var.y(xb3Var.b, "name");
                    tw1Var.y(xb3Var.c, "avatar");
                    tw1Var.z("kids", xb3Var.a());
                    tw1Var.y(Integer.valueOf(xb3Var.d), "ageLimit");
                    tw1Var.z("main", xb3Var.e);
                    tw1Var.y(Integer.valueOf(xb3Var.f), "lock");
                    rw1Var.put(tw1Var);
                }
                j93 j93Var = j93.a;
                j93.v(context2).edit().putString("profiles_cache", rw1Var.toString()).putLong("profiles_fetched_at", System.currentTimeMillis()).apply();
                if (i4 > 0) {
                    j93.v(context2).edit().putInt("profiles_max", i4).apply();
                }
                String str5 = joVar.c;
                if (str5 != null) {
                    List list2 = ix2.a;
                    SharedPreferences sharedPreferencesV = j93.v(context2);
                    String strN = ix2.n(context2);
                    String string = sharedPreferencesV.getString("parental_pin_account", null);
                    if (!c24.J(str5)) {
                        if (!str5.equals(strN)) {
                            List listZ = c24.Z(str5, new char[]{':'}, 2);
                            String str6 = (String) listZ.get(0);
                            String str7 = (String) (1 < listZ.size() ? listZ.get(1) : "");
                            if (!c24.J(str6) && !c24.J(str7)) {
                                sharedPreferencesV.edit().putString("parental_salt", str6).putString("parental_pin", str7).apply();
                            }
                        }
                        sharedPreferencesV.edit().putString("parental_pin_account", str5).apply();
                    } else if (c24.J(strN)) {
                        sharedPreferencesV.edit().putString("parental_pin_account", "").apply();
                    } else if (string == null || c24.J(string) || d(context2)) {
                        ix2.k(context2);
                    } else {
                        sharedPreferencesV.edit().remove("parental_pin").remove("parental_salt").putString("parental_pin_account", "").apply();
                    }
                }
                int iC = c(context2);
                int size3 = arrayList.size();
                int i7 = 0;
                do {
                    if (i7 >= size3) {
                        obj2 = null;
                        break;
                    }
                    obj2 = arrayList.get(i7);
                    i7++;
                } while (((xb3) obj2).a != iC);
                xb3 xb3Var2 = (xb3) obj2;
                if (xb3Var2 == null && iC != 0) {
                    dc3Var.R = context2;
                    dc3Var.S = str;
                    dc3Var.T = arrayList;
                    dc3Var.W = 2;
                    if (a.m(context2, dc3Var) != obj6) {
                        context4 = context2;
                        str3 = str;
                        arrayList2 = arrayList;
                        arrayList = arrayList2;
                        str = str3;
                        context2 = context4;
                    }
                } else if (xb3Var2 != null && (i = xb3Var2.d) != b(context2)) {
                    j93 j93Var2 = j93.a;
                    SharedPreferences.Editor editorEdit = j93.v(context2).edit();
                    xv1.e(editorEdit, "edit(...)");
                    editorEdit.putInt("profile_active_limit", i).remove("profile_active_kids").apply();
                    try {
                        j93.j(context2);
                    } catch (Throwable th3) {
                        o56.a(th3);
                    }
                }
            }
            obj = arrayList;
            str2 = str;
            context3 = context2;
            if (obj instanceof dm3) {
                obj3 = null;
            } else {
                obj3 = obj;
            }
            list = (List) obj3;
            if (list == null) {
                return obj;
            }
            LruCache lruCache3 = ob3.a;
            dc3Var.R = obj;
            dc3Var.S = null;
            dc3Var.T = null;
            dc3Var.W = 3;
            objG = l46.g(jw0.b, new h3(list, context3, str2, qj0Var, 5), dc3Var);
            if (objG != tk0.R) {
                objG = pu4.a;
            }
            if (objG != obj6) {
                obj4 = obj;
                return obj4;
            }
        }
        return obj6;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(Context context, sj0 sj0Var) {
        ec3 ec3Var;
        if (sj0Var instanceof ec3) {
            ec3Var = (ec3) sj0Var;
            int i = ec3Var.T;
            if ((i & Integer.MIN_VALUE) != 0) {
                ec3Var.T = i - Integer.MIN_VALUE;
            } else {
                ec3Var = new ec3(this, sj0Var);
            }
        } else {
            ec3Var = new ec3(this, sj0Var);
        }
        Object obj = ec3Var.R;
        Object obj2 = tk0.R;
        int i2 = ec3Var.T;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return ((em3) obj).R;
        }
        o56.d(obj);
        j93 j93Var = j93.a;
        long j = j93.v(context).getLong("profiles_fetched_at", 0L);
        if (!e(context).isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            if (0 <= jCurrentTimeMillis && jCurrentTimeMillis < 21600000) {
                return e(context);
            }
        }
        ec3Var.T = 1;
        Object objN = n(context, ec3Var);
        return objN == obj2 ? obj2 : objN;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object p(int i, sj0 sj0Var, Context context, String str) {
        fc3 fc3Var;
        Object objA0;
        ic3 ic3Var;
        if (sj0Var instanceof fc3) {
            fc3Var = (fc3) sj0Var;
            int i2 = fc3Var.W;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fc3Var.W = i2 - Integer.MIN_VALUE;
            } else {
                fc3Var = new fc3(this, sj0Var);
            }
        } else {
            fc3Var = new fc3(this, sj0Var);
        }
        Object obj = fc3Var.U;
        tk0 tk0Var = tk0.R;
        int i3 = fc3Var.W;
        if (i3 == 0) {
            o56.d(obj);
            String strD = j93.a.d(context);
            if (strD == null) {
                return o56.a(new IllegalStateException("signed out"));
            }
            cr crVar = cr.a;
            fc3Var.R = this;
            fc3Var.S = context;
            fc3Var.T = str;
            fc3Var.W = 1;
            objA0 = crVar.a0(i, fc3Var, strD, str);
            if (objA0 != tk0Var) {
                ic3Var = this;
            }
            return tk0Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = fc3Var.R;
            o56.d(obj);
            Object obj3 = ((em3) obj).R;
            return obj2;
        }
        str = fc3Var.T;
        context = fc3Var.S;
        ic3Var = (ic3) fc3Var.R;
        o56.d(obj);
        objA0 = ((em3) obj).R;
        if (!(objA0 instanceof dm3)) {
            ic3Var.getClass();
            objA0 = q((io) objA0);
        }
        xb3 xb3Var = (xb3) (objA0 instanceof dm3 ? null : objA0);
        if (xb3Var != null) {
            LruCache lruCache = ob3.a;
            int i4 = xb3Var.a;
            String str2 = xb3Var.c;
            xv1.f(context, "ctx");
            xv1.f(str, "base64");
            try {
                byte[] bArrDecode = Base64.decode(str, 0);
                xv1.c(bArrDecode);
                ob3.e(context, i4, str2, bArrDecode);
            } catch (Throwable th) {
                o56.a(th);
            }
            fc3Var.R = objA0;
            fc3Var.S = null;
            fc3Var.T = null;
            fc3Var.W = 2;
            if (a.n(context, fc3Var) == tk0Var) {
                return tk0Var;
            }
        }
        return objA0;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public final Object r(Context context, int i, String str, String str2, Integer num, Integer num2, sj0 sj0Var) {
        hc3 hc3Var;
        Object objI0;
        ic3 ic3Var;
        if (sj0Var instanceof hc3) {
            hc3Var = (hc3) sj0Var;
            int i2 = hc3Var.V;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hc3Var.V = i2 - Integer.MIN_VALUE;
            } else {
                hc3Var = new hc3(this, sj0Var);
            }
        } else {
            hc3Var = new hc3(this, sj0Var);
        }
        hc3 hc3Var2 = hc3Var;
        Object obj = hc3Var2.T;
        tk0 tk0Var = tk0.R;
        int i3 = hc3Var2.V;
        if (i3 == 0) {
            o56.d(obj);
            String strD = j93.a.d(context);
            if (strD == null) {
                return o56.a(new IllegalStateException("signed out"));
            }
            cr crVar = cr.a;
            hc3Var2.R = this;
            hc3Var2.S = context;
            hc3Var2.V = 1;
            objI0 = crVar.i0(strD, i, str, str2, num, num2, hc3Var2);
            if (objI0 != tk0Var) {
                ic3Var = this;
            }
            return tk0Var;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = hc3Var2.R;
            o56.d(obj);
            ((em3) obj).getClass();
            return obj2;
        }
        context = hc3Var2.S;
        ic3Var = (ic3) hc3Var2.R;
        o56.d(obj);
        objI0 = ((em3) obj).R;
        if (!(objI0 instanceof dm3)) {
            ic3Var.getClass();
            objI0 = q((io) objI0);
        }
        if (!(objI0 instanceof dm3)) {
            hc3Var2.R = objI0;
            hc3Var2.S = null;
            hc3Var2.V = 2;
            if (a.n(context, hc3Var2) == tk0Var) {
                return tk0Var;
            }
        }
        return objI0;
    }
}
