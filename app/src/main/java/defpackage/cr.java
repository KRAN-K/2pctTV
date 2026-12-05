package defpackage;

import android.os.SystemClock;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class cr {
    public static final cr a = new cr();
    public static final List b;
    public static volatile Boolean c;
    public static volatile long d;
    public static volatile String e;
    public static final ut2 f;
    public static final tj2 g;
    public static volatile String h;
    public static volatile String i;
    public static volatile String j;
    public static volatile nb0 k;
    public static volatile Object l;
    public static volatile int m;
    public static volatile bc3 n;

    static {
        List listV = jc0.v("https://clipbox.mov", "https://api.clipbox.mov");
        b = listV;
        e = (String) listV.get(0);
        tt2 tt2Var = new tt2();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2Var.b(10L, timeUnit);
        tt2Var.e(15L, timeUnit);
        tt2Var.c.add(new mg0(1));
        f = new ut2(tt2Var);
        Pattern pattern = tj2.d;
        g = ok5.a("application/json; charset=utf-8");
        i = "";
        j = "phone";
        l = j21.R;
    }

    public static ArrayList C(rw1 rw1Var) {
        xn xnVar;
        mv1 mv1VarH = q46.h(0, rw1Var != null ? rw1Var.R.size() : 0);
        ArrayList arrayList = new ArrayList();
        Iterator it = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it;
            if (!lv1Var.T) {
                return arrayList;
            }
            int iNextInt = lv1Var.nextInt();
            xv1.c(rw1Var);
            tw1 tw1VarJ = rw1Var.j(iNextInt);
            if (tw1VarJ == null) {
                xnVar = null;
            } else {
                int iR = tw1VarJ.r(0, TranslateLanguage.INDONESIAN);
                String strW = tw1VarJ.w("name", "");
                xv1.e(strW, "optString(...)");
                String strW2 = tw1VarJ.w("platform", "");
                xv1.e(strW2, "optString(...)");
                xnVar = new xn(iR, strW, strW2, tw1VarJ.u(0L, "createdAt"), tw1VarJ.u(0L, "lastSeen"), tw1VarJ.p("current", false));
            }
            if (xnVar != null) {
                arrayList.add(xnVar);
            }
        }
    }

    public static Object D(String str, tw1 tw1Var, df1 df1Var) {
        return h0(new fp(str, tw1Var, df1Var));
    }

    public static /* synthetic */ Object W(String str, Map map, Set set, sj0 sj0Var, int i2) {
        int i3 = i2 & 4;
        n21 n21Var = n21.R;
        return a.V(str, map, i3 != 0 ? n21Var : set, n21Var, sj0Var);
    }

    public static void Z(tw1 tw1Var, Integer num) {
        String str = h;
        if (str != null) {
            if (c24.J(str)) {
                str = null;
            }
            if (str != null && !tw1Var.a.containsKey("deviceId")) {
                tw1Var.y(str, "deviceId");
            }
        }
        if (!c24.J(i)) {
            tw1Var.y(i, "deviceName");
        }
        tw1Var.y(j, "platform");
        if (num != null) {
            tw1Var.y(num, "evict");
        }
    }

    public static final Object a(String str, String str2, df1 df1Var) {
        return h0(new fp(str, str2, df1Var, 0));
    }

    public static final pn b(int i2, String str) {
        Object objA;
        Object objA2;
        try {
            objA = new tw1(str).k("error");
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (em3.a(objA) != null) {
            if (i2 == 401) {
                objA = "Incorrect username or password";
            } else if (i2 == 403) {
                objA = "Access denied";
            } else if (i2 == 404) {
                objA = "Service temporarily unavailable. Please try again.";
            } else if (i2 == 429) {
                objA = "Too many requests. Please wait a moment.";
            } else {
                objA = (500 > i2 || i2 >= 600) ? "Something went wrong. Please try again." : "Server error. Please try again later.";
            }
        }
        String str2 = (String) objA;
        try {
            objA2 = Boolean.valueOf(new tw1(str).a.containsKey("error"));
        } catch (Throwable th2) {
            objA2 = o56.a(th2);
        }
        Object obj = Boolean.FALSE;
        if (objA2 instanceof dm3) {
            objA2 = obj;
        }
        return new pn(str2, i2, c24.m0(65536, str), ((Boolean) objA2).booleanValue());
    }

    public static final tw1 c(qw2... qw2VarArr) {
        tw1 tw1Var = new tw1();
        for (qw2 qw2Var : qw2VarArr) {
            String str = (String) qw2Var.R;
            String str2 = (String) qw2Var.S;
            if (!c24.J(str2)) {
                tw1Var.y(str2, str);
            }
        }
        return tw1Var;
    }

    public static final void d(int i2, String str) {
        bc3 bc3Var;
        if (i2 != 410 || !k24.u(str, "/api/sync/", false) || m <= 0 || (bc3Var = n) == null) {
            return;
        }
        bc3Var.invoke();
    }

    public static final io e(tw1 tw1Var) {
        int iR;
        int iR2 = tw1Var.r(0, TranslateLanguage.INDONESIAN);
        String strW = tw1Var.w("name", "");
        xv1.e(strW, "optString(...)");
        String strW2 = tw1Var.w("avatar", "");
        xv1.e(strW2, "optString(...)");
        if (tw1Var.a.containsKey("ageLimit")) {
            iR = tw1Var.r(-1, "ageLimit");
        } else {
            iR = tw1Var.p("kids", false) ? 9 : -1;
        }
        return new io(iR2, strW, strW2, iR, tw1Var.p("main", false), tw1Var.u(0L, "libVer"), tw1Var.r(-1, "lock"));
    }

    public static final Object f(String str, String str2, tw1 tw1Var, df1 df1Var) {
        return h0(new vo(str, str2, tw1Var, df1Var, 1));
    }

    public static final Object g(String str, String str2, tw1 tw1Var, df1 df1Var) {
        return h0(new tp(str, str2, tw1Var, df1Var, 0));
    }

    public static final void h(ck3 ck3Var, String str) {
        int i2 = m;
        if (i2 <= 0 || !k24.u(str, "/api/sync/", false)) {
            return;
        }
        ck3Var.d("X-Profile-Id", String.valueOf(i2));
    }

    /* JADX WARN: Code duplicated, block: B:27:0x008b  */
    public static Object h0(df1 df1Var) {
        Object objA;
        Throwable thA;
        Object objA2;
        Object objA3;
        Object objA4;
        Object objC = kn1.a.c();
        long j2 = 0;
        if (objC != null) {
            try {
                objA = df1Var.invoke(objC);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (!(objA instanceof dm3)) {
                kn1 kn1Var = kn1.a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                if (kn1.h == 0 || jElapsedRealtime - kn1.h >= 900000) {
                    kn1.h = jElapsedRealtime;
                    c96.d(l3.W);
                }
                return objA;
            }
            thA = em3.a(objA);
            if (thA == null) {
                thA = null;
            } else if (thA instanceof pn) {
                pn pnVar = (pn) thA;
                if (pnVar.S && jc0.v(400, 401, 403, 409, 422, 429).contains(Integer.valueOf(pnVar.R))) {
                    return o56.a(thA);
                }
            }
        } else {
            thA = null;
        }
        Throwable exc = thA;
        for (String str : b) {
            try {
                objA4 = df1Var.invoke(str);
            } catch (Throwable th2) {
                objA4 = o56.a(th2);
            }
            long j3 = j2;
            if (!(objA4 instanceof dm3)) {
                e = str;
                kn1.a.e();
                if (objC != null) {
                    kn1.b();
                }
                return objA4;
            }
            Throwable thA2 = em3.a(objA4);
            if (thA2 != null) {
                boolean z = thA2 instanceof pn;
                if (z) {
                    pn pnVar2 = (pn) thA2;
                    if (!pnVar2.S && jc0.v(403, 451).contains(Integer.valueOf(pnVar2.R))) {
                        kn1 kn1Var2 = kn1.a;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        if (kn1.g == j3 || jElapsedRealtime2 - kn1.g >= 600000) {
                            c96.d(l3.b0);
                        }
                    }
                }
                if (z && ((pn) thA2).S) {
                    kn1.a.e();
                }
                if (z && jc0.v(400, 401, 403, 409, 422, 429).contains(Integer.valueOf(((pn) thA2).R))) {
                    return o56.a(thA2);
                }
                exc = thA2;
            }
            j2 = j3;
        }
        Boolean bool = c;
        if (bool == null || bool.booleanValue() || SystemClock.elapsedRealtime() - d > 1800000) {
            try {
                objA2 = df1Var.invoke("https://superbox.mov");
            } catch (Throwable th3) {
                objA2 = o56.a(th3);
            }
            if (!(objA2 instanceof dm3)) {
                kn1.a.e();
                e = "https://superbox.mov";
                c = Boolean.TRUE;
                return objA2;
            }
            Throwable thA3 = em3.a(objA2);
            if (thA3 != null) {
                c = Boolean.FALSE;
                d = SystemClock.elapsedRealtime();
                if (exc == null) {
                    exc = thA3;
                }
            }
        }
        Object objD = kn1.a.d();
        if (objD != null) {
            Object obj = objD.equals(objC) ? null : objD;
            if (obj != null) {
                try {
                    objA3 = df1Var.invoke(obj);
                } catch (Throwable th4) {
                    objA3 = o56.a(th4);
                }
                if (!(objA3 instanceof dm3)) {
                    kn1 kn1Var3 = kn1.a;
                    return objA3;
                }
                Throwable thA4 = em3.a(objA3);
                if (thA4 != null && exc == null) {
                    exc = thA4;
                }
            }
        }
        if (exc == null) {
            exc = new Exception("All hosts failed");
        }
        return o56.a(exc);
    }

    public static wn n(Throwable th) {
        String str;
        Object objA;
        pn pnVar = th instanceof pn ? (pn) th : null;
        if (pnVar == null || (str = pnVar.T) == null || pnVar.R != 403) {
            return null;
        }
        try {
            tw1 tw1Var = new tw1(str);
            objA = !xv1.a(tw1Var.w("reason", ""), "device_limit") ? null : new wn(tw1Var.r(3, "max"), C(tw1Var.s("devices")));
        } catch (Throwable th2) {
            objA = o56.a(th2);
        }
        return (wn) (objA instanceof dm3 ? null : objA);
    }

    public static String p(Throwable th) {
        String str;
        Object objA;
        pn pnVar = th instanceof pn ? (pn) th : null;
        if (pnVar == null || (str = pnVar.T) == null) {
            return null;
        }
        try {
            objA = new tw1(str).w("code", "");
        } catch (Throwable th2) {
            objA = o56.a(th2);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str2 = (String) objA;
        if (str2 == null || c24.J(str2)) {
            return null;
        }
        return str2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(sj0 sj0Var) {
        rp rpVar;
        if (sj0Var instanceof rp) {
            rpVar = (rp) sj0Var;
            int i2 = rpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                rpVar = new rp(this, sj0Var);
            }
        } else {
            rpVar = new rp(this, sj0Var);
        }
        Object objG = rpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = rpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            ki kiVar = new ki(2, 1, null);
            rpVar.T = 1;
            objG = l46.g(zq0Var, kiVar, rpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(String str, sj0 sj0Var) {
        sp spVar;
        if (sj0Var instanceof sp) {
            spVar = (sp) sj0Var;
            int i2 = spVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                spVar.T = i2 - Integer.MIN_VALUE;
            } else {
                spVar = new sp(this, sj0Var);
            }
        } else {
            spVar = new sp(this, sj0Var);
        }
        Object objG = spVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = spVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 4);
            spVar.T = 1;
            objG = l46.g(zq0Var, xbVar, spVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object E(String str, String str2, sj0 sj0Var) {
        up upVar;
        if (sj0Var instanceof up) {
            upVar = (up) sj0Var;
            int i2 = upVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                upVar.T = i2 - Integer.MIN_VALUE;
            } else {
                upVar = new up(this, sj0Var);
            }
        } else {
            upVar = new up(this, sj0Var);
        }
        Object objG = upVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = upVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(4, str, str2, null);
            upVar.T = 1;
            objG = l46.g(zq0Var, soVar, upVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(String str, sj0 sj0Var) {
        vp vpVar;
        if (sj0Var instanceof vp) {
            vpVar = (vp) sj0Var;
            int i2 = vpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                vpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                vpVar = new vp(this, sj0Var);
            }
        } else {
            vpVar = new vp(this, sj0Var);
        }
        Object objG = vpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = vpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 5);
            vpVar.T = 1;
            objG = l46.g(zq0Var, xbVar, vpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G(String str, String str2, sj0 sj0Var) {
        wp wpVar;
        if (sj0Var instanceof wp) {
            wpVar = (wp) sj0Var;
            int i2 = wpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                wpVar = new wp(this, sj0Var);
            }
        } else {
            wpVar = new wp(this, sj0Var);
        }
        Object objG = wpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = wpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(5, str2, str, null);
            wpVar.T = 1;
            objG = l46.g(zq0Var, soVar, wpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(String str, String str2, sj0 sj0Var) {
        xp xpVar;
        if (sj0Var instanceof xp) {
            xpVar = (xp) sj0Var;
            int i2 = xpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                xpVar = new xp(this, sj0Var);
            }
        } else {
            xpVar = new xp(this, sj0Var);
        }
        Object objG = xpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = xpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(6, str2, str, null);
            xpVar.T = 1;
            objG = l46.g(zq0Var, soVar, xpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I(String str, String str2, sj0 sj0Var) {
        yp ypVar;
        if (sj0Var instanceof yp) {
            ypVar = (yp) sj0Var;
            int i2 = ypVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ypVar.T = i2 - Integer.MIN_VALUE;
            } else {
                ypVar = new yp(this, sj0Var);
            }
        } else {
            ypVar = new yp(this, sj0Var);
        }
        Object objG = ypVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = ypVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(7, str2, str, null);
            ypVar.T = 1;
            objG = l46.g(zq0Var, soVar, ypVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object J(String str, String str2, String str3, String str4, sj0 sj0Var) {
        zp zpVar;
        if (sj0Var instanceof zp) {
            zpVar = (zp) sj0Var;
            int i2 = zpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                zpVar = new zp(this, sj0Var);
            }
        } else {
            zpVar = new zp(this, sj0Var);
        }
        Object objG = zpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = zpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            mp mpVar = new mp(str2, str3, str4, str, null, 1);
            zpVar.T = 1;
            objG = l46.g(zq0Var, mpVar, zpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K(String str, sj0 sj0Var) {
        aq aqVar;
        if (sj0Var instanceof aq) {
            aqVar = (aq) sj0Var;
            int i2 = aqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                aqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                aqVar = new aq(this, sj0Var);
            }
        } else {
            aqVar = new aq(this, sj0Var);
        }
        Object obj = aqVar.R;
        Object obj2 = tk0.R;
        int i3 = aqVar.T;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return ((em3) obj).R;
        }
        o56.d(obj);
        aqVar.T = 1;
        Object objM = M("/api/sync/favourites", str, aqVar);
        return objM == obj2 ? obj2 : objM;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object L(String str, sj0 sj0Var) {
        bq bqVar;
        if (sj0Var instanceof bq) {
            bqVar = (bq) sj0Var;
            int i2 = bqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                bqVar = new bq(this, sj0Var);
            }
        } else {
            bqVar = new bq(this, sj0Var);
        }
        Object objG = bqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = bqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 6);
            bqVar.T = 1;
            objG = l46.g(zq0Var, xbVar, bqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object M(String str, String str2, sj0 sj0Var) {
        cq cqVar;
        if (sj0Var instanceof cq) {
            cqVar = (cq) sj0Var;
            int i2 = cqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                cqVar = new cq(this, sj0Var);
            }
        } else {
            cqVar = new cq(this, sj0Var);
        }
        Object objG = cqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = cqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(8, str, str2, null);
            cqVar.T = 1;
            objG = l46.g(zq0Var, soVar, cqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object N(String str, sj0 sj0Var) {
        dq dqVar;
        if (sj0Var instanceof dq) {
            dqVar = (dq) sj0Var;
            int i2 = dqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                dqVar = new dq(this, sj0Var);
            }
        } else {
            dqVar = new dq(this, sj0Var);
        }
        Object objG = dqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = dqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 7);
            dqVar.T = 1;
            objG = l46.g(zq0Var, xbVar, dqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object O(String str, sj0 sj0Var) {
        eq eqVar;
        if (sj0Var instanceof eq) {
            eqVar = (eq) sj0Var;
            int i2 = eqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                eqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                eqVar = new eq(this, sj0Var);
            }
        } else {
            eqVar = new eq(this, sj0Var);
        }
        Object objG = eqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = eqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 8);
            eqVar.T = 1;
            objG = l46.g(zq0Var, xbVar, eqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P(String str, sj0 sj0Var) {
        gq gqVar;
        if (sj0Var instanceof gq) {
            gqVar = (gq) sj0Var;
            int i2 = gqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                gqVar = new gq(this, sj0Var);
            }
        } else {
            gqVar = new gq(this, sj0Var);
        }
        Object obj = gqVar.R;
        Object obj2 = tk0.R;
        int i3 = gqVar.T;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return ((em3) obj).R;
        }
        o56.d(obj);
        gqVar.T = 1;
        Object objM = M("/api/sync/watchlist", str, gqVar);
        return objM == obj2 ? obj2 : objM;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object Q(String str, List list, List list2, sj0 sj0Var) {
        hq hqVar;
        if (sj0Var instanceof hq) {
            hqVar = (hq) sj0Var;
            int i2 = hqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                hqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                hqVar = new hq(this, sj0Var);
            }
        } else {
            hqVar = new hq(this, sj0Var);
        }
        hq hqVar2 = hqVar;
        Object obj = hqVar2.R;
        Object obj2 = tk0.R;
        int i3 = hqVar2.T;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return ((em3) obj).R;
        }
        o56.d(obj);
        hqVar2.T = 1;
        Object objU = U("/api/sync/favourites", str, list, list2, hqVar2);
        return objU == obj2 ? obj2 : objU;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object R(String str, List list, sj0 sj0Var) {
        iq iqVar;
        if (sj0Var instanceof iq) {
            iqVar = (iq) sj0Var;
            int i2 = iqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                iqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                iqVar = new iq(this, sj0Var);
            }
        } else {
            iqVar = new iq(this, sj0Var);
        }
        Object objG = iqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = iqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            zm zmVar = new zm(str, list, null, 1);
            iqVar.T = 1;
            objG = l46.g(zq0Var, zmVar, iqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object S(String str, b35 b35Var, boolean z, sj0 sj0Var) {
        jq jqVar;
        if (sj0Var instanceof jq) {
            jqVar = (jq) sj0Var;
            int i2 = jqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                jqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                jqVar = new jq(this, sj0Var);
            }
        } else {
            jqVar = new jq(this, sj0Var);
        }
        Object objG = jqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = jqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            kq kqVar = new kq(b35Var, z, str, null);
            jqVar.T = 1;
            objG = l46.g(zq0Var, kqVar, jqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object T(String str, Set set, sj0 sj0Var) {
        lq lqVar;
        if (sj0Var instanceof lq) {
            lqVar = (lq) sj0Var;
            int i2 = lqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                lqVar = new lq(this, sj0Var);
            }
        } else {
            lqVar = new lq(this, sj0Var);
        }
        Object objG = lqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = lqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            zm zmVar = new zm(set, str, null, 2);
            lqVar.T = 1;
            objG = l46.g(zq0Var, zmVar, lqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object U(String str, String str2, List list, List list2, sj0 sj0Var) {
        mq mqVar;
        if (sj0Var instanceof mq) {
            mqVar = (mq) sj0Var;
            int i2 = mqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                mqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                mqVar = new mq(this, sj0Var);
            }
        } else {
            mqVar = new mq(this, sj0Var);
        }
        Object objG = mqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = mqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            mp mpVar = new mp(str, str2, list, list2, null, 2);
            mqVar.T = 1;
            objG = l46.g(zq0Var, mpVar, mqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object V(String str, Map map, Set set, Set set2, sj0 sj0Var) {
        nq nqVar;
        if (sj0Var instanceof nq) {
            nqVar = (nq) sj0Var;
            int i2 = nqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                nqVar = new nq(this, sj0Var);
            }
        } else {
            nqVar = new nq(this, sj0Var);
        }
        Object objG = nqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = nqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            mp mpVar = new mp(str, map, set2, set, null, 3);
            nqVar.T = 1;
            objG = l46.g(zq0Var, mpVar, nqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object X(String str, tw1 tw1Var, sj0 sj0Var) {
        oq oqVar;
        if (sj0Var instanceof oq) {
            oqVar = (oq) sj0Var;
            int i2 = oqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                oqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                oqVar = new oq(this, sj0Var);
            }
        } else {
            oqVar = new oq(this, sj0Var);
        }
        Object objG = oqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = oqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            zm zmVar = new zm(str, tw1Var, null, 3);
            oqVar.T = 1;
            objG = l46.g(zq0Var, zmVar, oqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object Y(String str, List list, List list2, sj0 sj0Var) {
        pq pqVar;
        if (sj0Var instanceof pq) {
            pqVar = (pq) sj0Var;
            int i2 = pqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                pqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                pqVar = new pq(this, sj0Var);
            }
        } else {
            pqVar = new pq(this, sj0Var);
        }
        pq pqVar2 = pqVar;
        Object obj = pqVar2.R;
        Object obj2 = tk0.R;
        int i3 = pqVar2.T;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return ((em3) obj).R;
        }
        o56.d(obj);
        pqVar2.T = 1;
        Object objU = U("/api/sync/watchlist", str, list, list2, pqVar2);
        return objU == obj2 ? obj2 : objU;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a0(int i2, sj0 sj0Var, String str, String str2) {
        qq qqVar;
        if (sj0Var instanceof qq) {
            qqVar = (qq) sj0Var;
            int i3 = qqVar.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                qqVar.T = i3 - Integer.MIN_VALUE;
            } else {
                qqVar = new qq(this, sj0Var);
            }
        } else {
            qqVar = new qq(this, sj0Var);
        }
        Object objG = qqVar.R;
        tk0 tk0Var = tk0.R;
        int i4 = qqVar.T;
        if (i4 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            rq rqVar = new rq(i2, str, str2, (qj0) null);
            qqVar.T = 1;
            objG = l46.g(zq0Var, rqVar, qqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b0(String str, String str2, String str3, sj0 sj0Var) {
        sq sqVar;
        if (sj0Var instanceof sq) {
            sqVar = (sq) sj0Var;
            int i2 = sqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                sqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                sqVar = new sq(this, sj0Var);
            }
        } else {
            sqVar = new sq(this, sj0Var);
        }
        Object objG = sqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = sqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            qo qoVar = new qo(1, str, str2, str3, null);
            sqVar.T = 1;
            objG = l46.g(zq0Var, qoVar, sqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c0(String str, String str2, sj0 sj0Var) {
        tq tqVar;
        if (sj0Var instanceof tq) {
            tqVar = (tq) sj0Var;
            int i2 = tqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                tqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                tqVar = new tq(this, sj0Var);
            }
        } else {
            tqVar = new tq(this, sj0Var);
        }
        Object objG = tqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = tqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(9, str, str2, null);
            tqVar.T = 1;
            objG = l46.g(zq0Var, soVar, tqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d0(String str, String str2, boolean z, String str3, sj0 sj0Var) {
        uq uqVar;
        if (sj0Var instanceof uq) {
            uqVar = (uq) sj0Var;
            int i2 = uqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                uqVar = new uq(this, sj0Var);
            }
        } else {
            uqVar = new uq(this, sj0Var);
        }
        Object objG = uqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = uqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            vq vqVar = new vq(str, str2, z, str3, null);
            uqVar.T = 1;
            objG = l46.g(zq0Var, vqVar, uqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e0(int i2, sj0 sj0Var, String str) {
        wq wqVar;
        if (sj0Var instanceof wq) {
            wqVar = (wq) sj0Var;
            int i3 = wqVar.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                wqVar.T = i3 - Integer.MIN_VALUE;
            } else {
                wqVar = new wq(this, sj0Var);
            }
        } else {
            wqVar = new wq(this, sj0Var);
        }
        Object objG = wqVar.R;
        tk0 tk0Var = tk0.R;
        int i4 = wqVar.T;
        if (i4 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xo xoVar = new xo(i2, str, (qj0) null, 2);
            wqVar.T = 1;
            objG = l46.g(zq0Var, xoVar, wqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f0(String str, String str2, sj0 sj0Var) {
        yq yqVar;
        if (sj0Var instanceof yq) {
            yqVar = (yq) sj0Var;
            int i2 = yqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                yqVar = new yq(this, sj0Var);
            }
        } else {
            yqVar = new yq(this, sj0Var);
        }
        Object objG = yqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = yqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(10, str, str2, null);
            yqVar.T = 1;
            objG = l46.g(zq0Var, soVar, yqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g0(String str, String str2, sj0 sj0Var) {
        zq zqVar;
        if (sj0Var instanceof zq) {
            zqVar = (zq) sj0Var;
            int i2 = zqVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zqVar.T = i2 - Integer.MIN_VALUE;
            } else {
                zqVar = new zq(this, sj0Var);
            }
        } else {
            zqVar = new zq(this, sj0Var);
        }
        Object objG = zqVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = zqVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(11, str, str2, null);
            zqVar.T = 1;
            objG = l46.g(zq0Var, soVar, zqVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object i(String str, String str2, String str3, sj0 sj0Var) {
        po poVar;
        if (sj0Var instanceof po) {
            poVar = (po) sj0Var;
            int i2 = poVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                poVar.T = i2 - Integer.MIN_VALUE;
            } else {
                poVar = new po(this, sj0Var);
            }
        } else {
            poVar = new po(this, sj0Var);
        }
        Object objG = poVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = poVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            qo qoVar = new qo(0, str, str2, str3, null);
            poVar.T = 1;
            objG = l46.g(zq0Var, qoVar, poVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object i0(String str, int i2, String str2, String str3, Integer num, Integer num2, sj0 sj0Var) {
        ar arVar;
        if (sj0Var instanceof ar) {
            arVar = (ar) sj0Var;
            int i3 = arVar.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                arVar.T = i3 - Integer.MIN_VALUE;
            } else {
                arVar = new ar(this, sj0Var);
            }
        } else {
            arVar = new ar(this, sj0Var);
        }
        Object objG = arVar.R;
        tk0 tk0Var = tk0.R;
        int i4 = arVar.T;
        if (i4 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            n3 n3Var = new n3(str2, num2, str3, num, i2, str, (qj0) null);
            arVar.T = 1;
            objG = l46.g(zq0Var, n3Var, arVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(String str, String str2, sj0 sj0Var) {
        ro roVar;
        if (sj0Var instanceof ro) {
            roVar = (ro) sj0Var;
            int i2 = roVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                roVar.T = i2 - Integer.MIN_VALUE;
            } else {
                roVar = new ro(this, sj0Var);
            }
        } else {
            roVar = new ro(this, sj0Var);
        }
        Object objG = roVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = roVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(0, str, str2, null);
            roVar.T = 1;
            objG = l46.g(zq0Var, soVar, roVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j0(String str, String str2, sj0 sj0Var) {
        br brVar;
        if (sj0Var instanceof br) {
            brVar = (br) sj0Var;
            int i2 = brVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                brVar.T = i2 - Integer.MIN_VALUE;
            } else {
                brVar = new br(this, sj0Var);
            }
        } else {
            brVar = new br(this, sj0Var);
        }
        Object objG = brVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = brVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(12, str, str2, null);
            brVar.T = 1;
            objG = l46.g(zq0Var, soVar, brVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object k(String str, String str2, String str3, int i2, sj0 sj0Var) {
        to toVar;
        if (sj0Var instanceof to) {
            toVar = (to) sj0Var;
            int i3 = toVar.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                toVar.T = i3 - Integer.MIN_VALUE;
            } else {
                toVar = new to(this, sj0Var);
            }
        } else {
            toVar = new to(this, sj0Var);
        }
        Object objG = toVar.R;
        tk0 tk0Var = tk0.R;
        int i4 = toVar.T;
        if (i4 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            j3 j3Var = new j3(str, str2, str3, i2, null, 2);
            toVar.T = 1;
            objG = l46.g(zq0Var, j3Var, toVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, String str2, sj0 sj0Var) {
        uo uoVar;
        if (sj0Var instanceof uo) {
            uoVar = (uo) sj0Var;
            int i2 = uoVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                uoVar.T = i2 - Integer.MIN_VALUE;
            } else {
                uoVar = new uo(this, sj0Var);
            }
        } else {
            uoVar = new uo(this, sj0Var);
        }
        Object objG = uoVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = uoVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(1, str, str2, null);
            uoVar.T = 1;
            objG = l46.g(zq0Var, soVar, uoVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(int i2, sj0 sj0Var, String str) {
        wo woVar;
        if (sj0Var instanceof wo) {
            woVar = (wo) sj0Var;
            int i3 = woVar.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                woVar.T = i3 - Integer.MIN_VALUE;
            } else {
                woVar = new wo(this, sj0Var);
            }
        } else {
            woVar = new wo(this, sj0Var);
        }
        Object objG = woVar.R;
        tk0 tk0Var = tk0.R;
        int i4 = woVar.T;
        if (i4 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xo xoVar = new xo(i2, str, (qj0) null, 0);
            woVar.T = 1;
            objG = l46.g(zq0Var, xoVar, woVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object o(String str, sj0 sj0Var) {
        yo yoVar;
        if (sj0Var instanceof yo) {
            yoVar = (yo) sj0Var;
            int i2 = yoVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                yoVar.T = i2 - Integer.MIN_VALUE;
            } else {
                yoVar = new yo(this, sj0Var);
            }
        } else {
            yoVar = new yo(this, sj0Var);
        }
        Object objG = yoVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = yoVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 1);
            yoVar.T = 1;
            objG = l46.g(zq0Var, xbVar, yoVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(sj0 sj0Var) {
        zo zoVar;
        if (sj0Var instanceof zo) {
            zoVar = (zo) sj0Var;
            int i2 = zoVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                zoVar.T = i2 - Integer.MIN_VALUE;
            } else {
                zoVar = new zo(this, sj0Var);
            }
        } else {
            zoVar = new zo(this, sj0Var);
        }
        Object objG = zoVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = zoVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            ap apVar = new ap(2, 0, null);
            zoVar.T = 1;
            objG = l46.g(zq0Var, apVar, zoVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object r(long j2, String str, boolean z, String str2, String str3, sj0 sj0Var) {
        bp bpVar;
        if (sj0Var instanceof bp) {
            bpVar = (bp) sj0Var;
            int i2 = bpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                bpVar = new bp(this, sj0Var);
            }
        } else {
            bpVar = new bp(this, sj0Var);
        }
        Object objG = bpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = bpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            dp dpVar = new dp(str2, str3, str, j2, z, null);
            bpVar.T = 1;
            objG = l46.g(zq0Var, dpVar, bpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(String str, String str2, sj0 sj0Var) {
        ep epVar;
        if (sj0Var instanceof ep) {
            epVar = (ep) sj0Var;
            int i2 = epVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                epVar.T = i2 - Integer.MIN_VALUE;
            } else {
                epVar = new ep(this, sj0Var);
            }
        } else {
            epVar = new ep(this, sj0Var);
        }
        Object objG = epVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = epVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(2, str, str2, null);
            epVar.T = 1;
            objG = l46.g(zq0Var, soVar, epVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object t(String str, sj0 sj0Var) {
        gp gpVar;
        if (sj0Var instanceof gp) {
            gpVar = (gp) sj0Var;
            int i2 = gpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                gpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                gpVar = new gp(this, sj0Var);
            }
        } else {
            gpVar = new gp(this, sj0Var);
        }
        Object objG = gpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = gpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            ip ipVar = new ip(str, null, 0);
            gpVar.T = 1;
            objG = l46.g(zq0Var, ipVar, gpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u(int i2, sj0 sj0Var, String str) {
        jp jpVar;
        if (sj0Var instanceof jp) {
            jpVar = (jp) sj0Var;
            int i3 = jpVar.T;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                jpVar.T = i3 - Integer.MIN_VALUE;
            } else {
                jpVar = new jp(this, sj0Var);
            }
        } else {
            jpVar = new jp(this, sj0Var);
        }
        Object objG = jpVar.R;
        tk0 tk0Var = tk0.R;
        int i4 = jpVar.T;
        if (i4 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xo xoVar = new xo(i2, str, (qj0) null, 1);
            jpVar.T = 1;
            objG = l46.g(zq0Var, xoVar, jpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(String str, sj0 sj0Var) {
        kp kpVar;
        if (sj0Var instanceof kp) {
            kpVar = (kp) sj0Var;
            int i2 = kpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                kpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                kpVar = new kp(this, sj0Var);
            }
        } else {
            kpVar = new kp(this, sj0Var);
        }
        Object objG = kpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = kpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 2);
            kpVar.T = 1;
            objG = l46.g(zq0Var, xbVar, kpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object w(String str, String str2, String str3, Integer num, sj0 sj0Var) {
        lp lpVar;
        if (sj0Var instanceof lp) {
            lpVar = (lp) sj0Var;
            int i2 = lpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                lpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                lpVar = new lp(this, sj0Var);
            }
        } else {
            lpVar = new lp(this, sj0Var);
        }
        Object objG = lpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = lpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            mp mpVar = new mp(str, str2, str3, num, null, 0);
            lpVar.T = 1;
            objG = l46.g(zq0Var, mpVar, lpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(String str, sj0 sj0Var) {
        np npVar;
        if (sj0Var instanceof np) {
            npVar = (np) sj0Var;
            int i2 = npVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                npVar.T = i2 - Integer.MIN_VALUE;
            } else {
                npVar = new np(this, sj0Var);
            }
        } else {
            npVar = new np(this, sj0Var);
        }
        Object objG = npVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = npVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            xb xbVar = new xb(str, null, 3);
            npVar.T = 1;
            objG = l46.g(zq0Var, xbVar, npVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(String str, String str2, Integer num, sj0 sj0Var) {
        op opVar;
        if (sj0Var instanceof op) {
            opVar = (op) sj0Var;
            int i2 = opVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                opVar.T = i2 - Integer.MIN_VALUE;
            } else {
                opVar = new op(this, sj0Var);
            }
        } else {
            opVar = new op(this, sj0Var);
        }
        Object objG = opVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = opVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            pp ppVar = new pp(str, str2, num, null, 0);
            opVar.T = 1;
            objG = l46.g(zq0Var, ppVar, opVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object z(String str, String str2, sj0 sj0Var) {
        qp qpVar;
        if (sj0Var instanceof qp) {
            qpVar = (qp) sj0Var;
            int i2 = qpVar.T;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                qpVar.T = i2 - Integer.MIN_VALUE;
            } else {
                qpVar = new qp(this, sj0Var);
            }
        } else {
            qpVar = new qp(this, sj0Var);
        }
        Object objG = qpVar.R;
        tk0 tk0Var = tk0.R;
        int i3 = qpVar.T;
        if (i3 == 0) {
            o56.d(objG);
            zq0 zq0Var = jw0.b;
            so soVar = new so(3, str, str2, null);
            qpVar.T = 1;
            objG = l46.g(zq0Var, soVar, qpVar);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objG);
        }
        return ((em3) objG).R;
    }
}
