package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.google.android.material.slider.Slider;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.regex.Pattern;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvDevicesActivity;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class q3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public Object T;
    public Object U;
    public Object V;
    public /* synthetic */ Object W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(int i, PlayerActivity playerActivity, hd3 hd3Var, String str, StreamSource streamSource, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 10;
        this.S = i;
        this.U = playerActivity;
        this.V = hd3Var;
        this.T = str;
        this.W = streamSource;
    }

    private final Object d(Object obj) {
        sk0 sk0Var;
        PlayerActivity playerActivity = (PlayerActivity) this.V;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            sk0 sk0Var2 = (sk0) this.U;
            MovieInfo movieInfo = (MovieInfo) this.W;
            String str = (String) this.T;
            try {
                y73 y73Var = y73.a;
                z5 z5Var = new z5(playerActivity, str, 14);
                this.U = sk0Var2;
                this.S = 1;
                Object objB = e86.b(new q3(movieInfo, playerActivity, z5Var, (qj0) null, 15), this);
                if (objB == tk0Var) {
                    return tk0Var;
                }
                sk0Var = sk0Var2;
                obj = objB;
            } catch (Throwable th) {
                th = th;
                sk0Var = sk0Var2;
                o56.a(th);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sk0Var = (sk0) this.U;
            try {
                o56.d(obj);
            } catch (Throwable th2) {
                th = th2;
                o56.a(th);
            }
        }
        if (e86.c(sk0Var)) {
            playerActivity.M0 = false;
            playerActivity.N0 = SystemClock.elapsedRealtime();
            a63 a63Var = playerActivity.G0;
            if (a63Var != null) {
                a63Var.invoke();
            }
            if (playerActivity.O0 && !playerActivity.p2 && ((playerActivity.D0 == null || playerActivity.U0) && !playerActivity.n3() && playerActivity.S0.isEmpty())) {
                String string = playerActivity.getString(R.string.no_streams_found);
                xv1.e(string, "getString(...)");
                playerActivity.M4(string);
            }
        }
        return pu4.a;
    }

    private final Object f(Object obj) {
        Context context = (Context) this.V;
        MovieInfo movieInfo = (MovieInfo) this.U;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            sk0 sk0Var = (sk0) this.T;
            String str = xv1.a(movieInfo.getType(), "tv") ? "tv" : "movie";
            String tmdbId = movieInfo.getTmdbId();
            if (tmdbId == null) {
                return j21.R;
            }
            f74 f74Var = c83.a;
            ArrayList arrayListA = c83.a(context);
            ArrayList arrayList = new ArrayList();
            int size = arrayListA.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = arrayListA.get(i2);
                i2++;
                if (((z73) obj2).b.e.contains(str)) {
                    arrayList.add(obj2);
                }
            }
            MovieInfo movieInfo2 = (MovieInfo) this.U;
            z5 z5Var = (z5) this.W;
            ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
            int size2 = arrayList.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList2.add(l46.a(sk0Var, null, new x73(context, (z73) arrayList.get(i3), tmdbId, str, movieInfo2, z5Var, null), 3));
            }
            this.S = 1;
            obj = x26.c(arrayList2, this);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        return kc0.C((Iterable) obj);
    }

    private final Object g(Object obj) {
        Context context;
        Activity activity;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        boolean z = true;
        try {
            if (i == 0) {
                o56.d(obj);
                context = (Context) this.V;
                Activity activity2 = (Activity) this.W;
                ic3 ic3Var = ic3.a;
                ic3.c = false;
                xv1.c(context);
                this.U = context;
                this.T = activity2;
                this.S = 1;
                if (ic3Var.n(context, this) == tk0Var) {
                    return tk0Var;
                }
                activity = activity2;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                activity = (Activity) this.T;
                context = (Context) this.U;
                o56.d(obj);
                ((em3) obj).getClass();
            }
            ic3 ic3Var2 = ic3.a;
            xv1.c(context);
            if (ic3.l(context)) {
                if (activity.isFinishing() || activity.isDestroyed()) {
                    z = false;
                }
                List list = tb3.a;
                Intent intentI = tb3.i(context, false, false);
                if (z) {
                    activity.startActivity(intentI);
                } else {
                    context.startActivity(intentI.addFlags(268435456));
                }
            } else {
                ic3.c = true;
            }
        } catch (Throwable th) {
            o56.a(th);
        }
        return pu4.a;
    }

    private final Object h(Object obj) throws Throwable {
        Object obj2;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        go2 go2Var3;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        qj0 qj0Var = null;
        try {
            if (i == 0) {
                o56.d(obj);
                jo2 jo2Var = (jo2) this.V;
                obj2 = (v54) this.W;
                this.T = jo2Var;
                this.U = obj2;
                this.S = 1;
                Object objD = jo2Var.d(this);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) this.T;
                try {
                    o56.d(obj);
                    go2Var3 = go2Var2;
                    ((jo2) go2Var3).e(null);
                    return pu4.a;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            obj2 = (rf1) ((v54) this.U);
            go2 go2Var4 = (go2) this.T;
            o56.d(obj);
            go2Var = go2Var4;
            rq rqVar = new rq(obj2, qj0Var, 26);
            this.T = go2Var;
            this.U = null;
            this.S = 2;
            if (e86.b(rqVar, this) != tk0Var) {
                go2Var3 = go2Var;
                ((jo2) go2Var3).e(null);
                return pu4.a;
            }
            return tk0Var;
        } catch (Throwable th3) {
            go2Var2 = go2Var;
            th = th3;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v3, types: [rf1, v54] */
    private final Object j(Object obj) {
        Object objA;
        pn3 pn3Var;
        rr3 rr3Var;
        or3 or3Var;
        Throwable th;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        try {
            try {
                if (i == 0) {
                    o56.d(obj);
                    rn3 rn3Var = (rn3) this.V;
                    pn3Var = (pn3) this.W;
                    rr3Var = rn3Var.e;
                    this.U = pn3Var;
                    this.T = rr3Var;
                    this.S = 1;
                    if (rr3Var.a(this) != tk0Var) {
                    }
                    return tk0Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    or3Var = (or3) this.U;
                    try {
                        o56.d(obj);
                        objA = (List) obj;
                        ((rr3) or3Var).c();
                        if (objA instanceof dm3) {
                            return j21.R;
                        }
                        return objA;
                    } catch (Throwable th2) {
                        th = th2;
                        ((rr3) or3Var).c();
                        throw th;
                    }
                }
                rr3 rr3Var2 = (rr3) this.T;
                pn3Var = (pn3) this.U;
                o56.d(obj);
                rr3Var = rr3Var2;
                ?? r1 = pn3Var.f;
                Integer num = new Integer(1);
                this.U = rr3Var;
                this.T = null;
                this.S = 2;
                Object objInvoke = r1.invoke(num, this);
                if (objInvoke != tk0Var) {
                    or3Var = rr3Var;
                    obj = objInvoke;
                    objA = (List) obj;
                    ((rr3) or3Var).c();
                    if (objA instanceof dm3) {
                        return j21.R;
                    }
                    return objA;
                }
                return tk0Var;
            } catch (Throwable th3) {
                or3Var = rr3Var;
                th = th3;
                ((rr3) or3Var).c();
                throw th;
            }
        } catch (Throwable th4) {
            objA = o56.a(th4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0087  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        if (r14 == r3) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object k(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r0 = r13.W
            org.clipbox.player.ui.SearchActivity r0 = (org.clipbox.player.ui.SearchActivity) r0
            java.lang.Object r1 = r13.V
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r2 = r13.T
            java.lang.String r2 = (java.lang.String) r2
            tk0 r3 = defpackage.tk0.R
            int r4 = r13.S
            r5 = 0
            r6 = 8
            j21 r7 = defpackage.j21.R
            r8 = 3
            r9 = 2
            r10 = 1
            if (r4 == 0) goto L42
            if (r4 == r10) goto L3a
            if (r4 == r9) goto L30
            if (r4 != r8) goto L28
            defpackage.o56.d(r14)     // Catch: java.lang.Throwable -> L25
            goto L98
        L25:
            r14 = move-exception
            goto L9b
        L28:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L30:
            java.lang.Object r1 = r13.U
            sk0 r1 = (defpackage.sk0) r1
            defpackage.o56.d(r14)     // Catch: java.lang.Throwable -> L38
            goto L73
        L38:
            r14 = move-exception
            goto L76
        L3a:
            java.lang.Object r4 = r13.U
            sk0 r4 = (defpackage.sk0) r4
            defpackage.o56.d(r14)
            goto L5c
        L42:
            defpackage.o56.d(r14)
            java.lang.Object r14 = r13.U
            r4 = r14
            sk0 r4 = (defpackage.sk0) r4
            if (r1 != 0) goto L4f
            r11 = 140(0x8c, double:6.9E-322)
            goto L51
        L4f:
            r11 = 90
        L51:
            r13.U = r4
            r13.S = r10
            java.lang.Object r14 = defpackage.x86.a(r11, r13)
            if (r14 != r3) goto L5c
            goto L97
        L5c:
            if (r1 != 0) goto L8a
            me4 r14 = defpackage.me4.a     // Catch: java.lang.Throwable -> L38
            r13.U = r4     // Catch: java.lang.Throwable -> L38
            r13.S = r9     // Catch: java.lang.Throwable -> L38
            yr0 r14 = defpackage.jw0.a     // Catch: java.lang.Throwable -> L38
            ae4 r1 = new ae4     // Catch: java.lang.Throwable -> L38
            r4 = 0
            r1.<init>(r6, r5, r2, r4)     // Catch: java.lang.Throwable -> L38
            java.lang.Object r14 = defpackage.l46.g(r14, r1, r13)     // Catch: java.lang.Throwable -> L38
            if (r14 != r3) goto L73
            goto L97
        L73:
            java.util.List r14 = (java.util.List) r14     // Catch: java.lang.Throwable -> L38
            goto L7a
        L76:
            dm3 r14 = defpackage.o56.a(r14)
        L7a:
            boolean r1 = r14 instanceof defpackage.dm3
            if (r1 == 0) goto L7f
            r14 = r7
        L7f:
            java.util.List r14 = (java.util.List) r14
            boolean r1 = r14.isEmpty()
            if (r1 != 0) goto L8a
            org.clipbox.player.ui.SearchActivity.w(r0, r2, r14)
        L8a:
            me4 r14 = defpackage.me4.a     // Catch: java.lang.Throwable -> L25
            r13.U = r5     // Catch: java.lang.Throwable -> L25
            r13.S = r8     // Catch: java.lang.Throwable -> L25
            r14 = 4
            java.lang.Object r14 = defpackage.me4.v0(r2, r6, r13, r14)     // Catch: java.lang.Throwable -> L25
            if (r14 != r3) goto L98
        L97:
            return r3
        L98:
            java.util.List r14 = (java.util.List) r14     // Catch: java.lang.Throwable -> L25
            goto L9f
        L9b:
            dm3 r14 = defpackage.o56.a(r14)
        L9f:
            boolean r1 = r14 instanceof defpackage.dm3
            if (r1 == 0) goto La4
            goto La5
        La4:
            r7 = r14
        La5:
            java.util.List r7 = (java.util.List) r7
            org.clipbox.player.ui.SearchActivity.w(r0, r2, r7)
            pu4 r14 = defpackage.pu4.a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3.k(java.lang.Object):java.lang.Object");
    }

    private final Object l(Object obj) throws UnsupportedEncodingException {
        List listO;
        wh3 wh3Var;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        int i2 = 0;
        Integer num = null;
        if (i == 0) {
            o56.d(obj);
            String string = c24.p0((String) this.T).toString();
            if (string.length() >= 3) {
                gc4 gc4Var = jc4.e;
                gc4Var.getClass();
                if (System.currentTimeMillis() >= gc4Var.b) {
                    String strEncode = URLEncoder.encode(string, "UTF-8");
                    xv1.e(strEncode, "encode(...)");
                    String strQ = k24.q(strEncode, "+", "%20", false);
                    String lowerCase = c24.j0((String) this.W, '-').toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                    Pattern patternCompile = Pattern.compile("[a-z]{2,3}");
                    xv1.e(patternCompile, "compile(...)");
                    if (!patternCompile.matcher(lowerCase).matches()) {
                        lowerCase = null;
                    }
                    listO = ic0.O(ic0.S(jc0.v(lowerCase, TranslateLanguage.ENGLISH)));
                    wh3 wh3Var2 = new wh3();
                    jc4 jc4Var = jc4.a;
                    q3 q3Var = new q3(listO, strQ, wh3Var2, (qj0) null);
                    this.U = listO;
                    this.V = wh3Var2;
                    this.S = 1;
                    obj = e86.b(q3Var, this);
                    if (obj == tk0Var) {
                        return tk0Var;
                    }
                    wh3Var = wh3Var2;
                }
            }
            return j21.R;
        }
        if (i != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        wh3Var = (wh3) this.V;
        listO = (List) this.U;
        o56.d(obj);
        List list = (List) obj;
        if (wh3Var.R == listO.size()) {
            gc4 gc4Var2 = jc4.e;
            gc4Var2.a++;
            if (gc4Var2.a >= 3) {
                gc4Var2.a = 0;
                gc4Var2.b = System.currentTimeMillis() + 3600000;
            }
        } else {
            jc4.e.a = 0;
        }
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Integer num2 = new Integer(((List) it.next()).size());
            loop0: while (true) {
                num = num2;
                do {
                    if (!it.hasNext()) {
                        break loop0;
                    }
                    num2 = new Integer(((List) it.next()).size());
                } while (num.compareTo(num2) >= 0);
            }
        }
        mv1 mv1VarH = q46.h(0, num != null ? num.intValue() : 0);
        ArrayList arrayList = new ArrayList();
        Iterator it2 = mv1VarH.iterator();
        while (true) {
            lv1 lv1Var = (lv1) it2;
            if (!lv1Var.T) {
                break;
            }
            int iNextInt = lv1Var.nextInt();
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                String str = (String) ic0.W(iNextInt, (List) it3.next());
                if (str != null) {
                    arrayList2.add(str);
                }
            }
            oc0.F(arrayList2, arrayList);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String lowerCase2 = ((String) obj2).toLowerCase(Locale.ROOT);
            xv1.e(lowerCase2, "toLowerCase(...)");
            if (hashSet.add(lowerCase2)) {
                arrayList3.add(obj2);
            }
        }
        return ic0.p0(arrayList3, 5);
    }

    private final Object n(Object obj) {
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            return obj;
        }
        o56.d(obj);
        sk0 sk0Var = (sk0) this.U;
        List list = (List) this.V;
        jc4 jc4Var = jc4.a;
        String str = (String) this.T;
        wh3 wh3Var = (wh3) this.W;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(l46.a(sk0Var, null, new mp((String) it.next(), str, wh3Var, (qj0) null), 3));
        }
        this.S = 1;
        Object objC = x26.c(arrayList, this);
        return objC == tk0Var ? tk0Var : objC;
    }

    private final Object o(Object obj) {
        Object objW;
        q3 q3Var;
        TvAccountActivity tvAccountActivity = (TvAccountActivity) this.U;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            j93 j93Var = j93.a;
            String strR = j93.r(tvAccountActivity);
            cr crVar = cr.a;
            String str = (String) this.T;
            String str2 = (String) this.V;
            Integer num = (Integer) this.W;
            this.S = 1;
            objW = crVar.w(str, str2, strR, num, this);
            q3Var = this;
            if (objW == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            objW = ((em3) obj).R;
            q3Var = this;
        }
        String str3 = (String) q3Var.T;
        Throwable thA = em3.a(objW);
        if (thA == null) {
            un unVar = (un) objW;
            tvAccountActivity.getSharedPreferences("rate_limiter", 0).edit().remove("login_attempts".concat("_n")).remove("login_attempts".concat("_t")).apply();
            tvAccountActivity.N0 = false;
            WeakHashMap weakHashMap = cm4.a;
            cm4.b(tvAccountActivity);
            TvAccountActivity.w(tvAccountActivity, unVar.a, unVar.b, str3, false);
        } else {
            tvAccountActivity.N0 = false;
            WeakHashMap weakHashMap2 = cm4.a;
            cm4.b(tvAccountActivity);
            cr crVar2 = cr.a;
            wn wnVarN = cr.n(thA);
            if (wnVarN != null) {
                int i2 = TvDevicesActivity.u0;
                yl4 yl4Var = new yl4(tvAccountActivity, 2);
                ArrayList arrayList = wnVarN.b;
                ArrayList arrayList2 = new ArrayList(kc0.B(arrayList, 10));
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    xn xnVar = (xn) obj2;
                    arrayList2.add(d96.a(tvAccountActivity, xnVar) + "  ·  " + d96.b(tvAccountActivity, xnVar));
                }
                View currentFocus = tvAccountActivity.getCurrentFocus();
                if (currentFocus != null) {
                    Object systemService = tvAccountActivity.getSystemService("input_method");
                    xv1.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    ((InputMethodManager) systemService).hideSoftInputFromWindow(currentFocus.getWindowToken(), 0);
                }
                String string = tvAccountActivity.getString(R.string.devices_limit_pick_fmt, Integer.valueOf(wnVarN.a));
                xv1.e(string, "getString(...)");
                v01.A(tvAccountActivity, string, arrayList2, -1, null, null, null, new z5(wnVarN, yl4Var, 15), 224);
            } else {
                t46.c(tvAccountActivity, "login_attempts");
                int iA = t46.a(tvAccountActivity, "login_attempts");
                String string2 = iA > 0 ? tvAccountActivity.getString(R.string.msg_too_many_attempts_fmt, new Integer(iA)) : TvAccountActivity.x(tvAccountActivity, thA.getMessage(), R.string.msg_sign_in_failed);
                xv1.c(string2);
                tvAccountActivity.H(string2);
            }
        }
        return pu4.a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0050 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:19:0x006e, B:21:0x0073, B:14:0x004a, B:16:0x0050, B:40:0x00bd, B:42:0x00c3, B:43:0x00da, B:45:0x00e0, B:25:0x007e, B:27:0x0087, B:39:0x00ba, B:30:0x008e, B:32:0x009f, B:38:0x00ac, B:13:0x0031), top: B:50:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x006d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:21:0x0073 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:19:0x006e, B:21:0x0073, B:14:0x004a, B:16:0x0050, B:40:0x00bd, B:42:0x00c3, B:43:0x00da, B:45:0x00e0, B:25:0x007e, B:27:0x0087, B:39:0x00ba, B:30:0x008e, B:32:0x009f, B:38:0x00ac, B:13:0x0031), top: B:50:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:22:0x007a  */
    /* JADX WARN: Code duplicated, block: B:24:0x007d  */
    /* JADX WARN: Code duplicated, block: B:25:0x007e A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:19:0x006e, B:21:0x0073, B:14:0x004a, B:16:0x0050, B:40:0x00bd, B:42:0x00c3, B:43:0x00da, B:45:0x00e0, B:25:0x007e, B:27:0x0087, B:39:0x00ba, B:30:0x008e, B:32:0x009f, B:38:0x00ac, B:13:0x0031), top: B:50:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0087 A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:19:0x006e, B:21:0x0073, B:14:0x004a, B:16:0x0050, B:40:0x00bd, B:42:0x00c3, B:43:0x00da, B:45:0x00e0, B:25:0x007e, B:27:0x0087, B:39:0x00ba, B:30:0x008e, B:32:0x009f, B:38:0x00ac, B:13:0x0031), top: B:50:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008d  */
    /* JADX WARN: Code duplicated, block: B:30:0x008e A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:19:0x006e, B:21:0x0073, B:14:0x004a, B:16:0x0050, B:40:0x00bd, B:42:0x00c3, B:43:0x00da, B:45:0x00e0, B:25:0x007e, B:27:0x0087, B:39:0x00ba, B:30:0x008e, B:32:0x009f, B:38:0x00ac, B:13:0x0031), top: B:50:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x009f A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:19:0x006e, B:21:0x0073, B:14:0x004a, B:16:0x0050, B:40:0x00bd, B:42:0x00c3, B:43:0x00da, B:45:0x00e0, B:25:0x007e, B:27:0x0087, B:39:0x00ba, B:30:0x008e, B:32:0x009f, B:38:0x00ac, B:13:0x0031), top: B:50:0x0006 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:37:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:38:0x00ac A[Catch: all -> 0x001a, TryCatch #0 {all -> 0x001a, blocks: (B:6:0x0016, B:19:0x006e, B:21:0x0073, B:14:0x004a, B:16:0x0050, B:40:0x00bd, B:42:0x00c3, B:43:0x00da, B:45:0x00e0, B:25:0x007e, B:27:0x0087, B:39:0x00ba, B:30:0x008e, B:32:0x009f, B:38:0x00ac, B:13:0x0031), top: B:50:0x0006 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x006b -> B:19:0x006e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:37:0x00ab
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object p(java.lang.Object r14) {
        /*
            Method dump skipped, instruction units count: 244
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3.p(java.lang.Object):java.lang.Object");
    }

    private final Object q(Object obj) {
        Object obj2;
        String str = (String) this.U;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            cr crVar = cr.a;
            String str2 = (String) this.T;
            this.S = 1;
            Object objZ = crVar.z(str2, str, this);
            if (objZ == tk0Var) {
                return tk0Var;
            }
            obj2 = objZ;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            obj2 = ((em3) obj).R;
        }
        zc zcVar = (zc) this.V;
        bf1 bf1Var = (bf1) this.W;
        String str3 = (String) this.T;
        if (em3.a(obj2) == null) {
            String str4 = (String) obj2;
            if (!zcVar.isFinishing() && !zcVar.isDestroyed()) {
                if (c24.J(str4)) {
                    str4 = "TV";
                }
                String str5 = str4;
                j93 j93Var = j93.a;
                String strI0 = j93Var.i0(zcVar);
                if (strI0 == null && (strI0 = j93Var.f(zcVar)) == null) {
                    strI0 = "";
                }
                String string = zcVar.getString(R.string.pair_phone_confirm_title);
                xv1.e(string, "getString(...)");
                String strF = sc0.f(zcVar.getString(R.string.pair_phone_confirm_body_fmt, str5, strI0), "\n\n", zcVar.getString(R.string.pair_phone_confirm_warning));
                String string2 = zcVar.getString(R.string.account_sign_in);
                xv1.e(string2, "getString(...)");
                Dialog dialogU = df6.u(zcVar, string, strF, null, string2, new s3(zcVar, str3, str, str5, bf1Var, 2), false, zcVar.getString(android.R.string.cancel), bf1Var, null, null, false, 3656);
                dialogU.setOnCancelListener(new um3(bf1Var, 4));
                dialogU.show();
            }
        } else {
            v01.c(zcVar, bf1Var);
        }
        return pu4.a;
    }

    private final Object r(Object obj) throws Throwable {
        Object objG;
        pu4 pu4Var;
        TvPremiumActivity tvPremiumActivity = (TvPremiumActivity) this.W;
        String str = (String) this.V;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            sk0 sk0Var = (sk0) this.U;
            cr crVar = cr.a;
            String str2 = (String) this.T;
            this.U = sk0Var;
            this.S = 1;
            objG = crVar.G(str2, str, this);
            if (objG == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            objG = ((em3) obj).R;
        }
        tvPremiumActivity.c1 = false;
        if (objG instanceof dm3) {
            objG = null;
        }
        String str3 = (String) objG;
        pu4 pu4Var2 = pu4.a;
        if (str3 != null) {
            tvPremiumActivity.Z0 = str3;
            tvPremiumActivity.a1 = str;
            pu4Var = pu4Var2;
        } else {
            pu4Var = null;
        }
        if (pu4Var == null) {
            tvPremiumActivity.b1 = str;
        }
        vn vnVar = tvPremiumActivity.K0;
        if (xv1.a(vnVar != null ? vnVar.a : null, str)) {
            tvPremiumActivity.B();
        }
        return pu4Var2;
    }

    public static final List s(List list, List list2) {
        if (list.isEmpty()) {
            list = list2;
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (hashSet.add(Integer.valueOf(((TmdbMovie) obj).getId()))) {
                arrayList.add(obj);
            }
        }
        List listZ0 = ic0.z0(arrayList);
        Collections.shuffle(listZ0);
        return ic0.p0(listZ0, 6);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [rf1, v54] */
    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new q3((String) this.T, (qi4) this.U, (AccountActivity) this.V, (Dialog) this.W, qj0Var, 0);
            case 1:
                return new q3((KeyEvent.Callback) this.U, (String) this.T, this.V, this.W, qj0Var, 1);
            case 2:
                q3 q3Var = new q3((BrowseActivity) this.W, qj0Var, 2);
                q3Var.V = obj;
                return q3Var;
            case 3:
                q3 q3Var2 = new q3((String) this.T, this.V, this.W, qj0Var, 3);
                q3Var2.U = obj;
                return q3Var2;
            case 4:
                return new q3((ot3) this.T, (m90) this.U, (vf2) this.V, (tf2) this.W, qj0Var, 4);
            case 5:
                q3 q3Var3 = new q3((Context) this.W, qj0Var, 5);
                q3Var3.V = obj;
                return q3Var3;
            case 6:
                return new q3((String) this.T, (List) this.U, (String) this.V, (uc4) this.W, this.S, qj0Var);
            case 7:
                return new q3((PlayerActivity) this.T, (Integer) this.U, (Integer) this.V, (Integer) this.W, qj0Var, 7);
            case 8:
                return new q3((KeyEvent.Callback) this.U, (String) this.T, this.V, this.W, qj0Var, 8);
            case 9:
                q3 q3Var4 = new q3((String) this.T, this.V, this.W, qj0Var, 9);
                q3Var4.U = obj;
                return q3Var4;
            case 10:
                return new q3(this.S, (PlayerActivity) this.U, (hd3) this.V, (String) this.T, (StreamSource) this.W, qj0Var);
            case 11:
                q3 q3Var5 = new q3((PlayerActivity) this.U, (b34) this.V, (f72) this.W, qj0Var, 11);
                q3Var5.T = obj;
                return q3Var5;
            case 12:
                q3 q3Var6 = new q3((vw0) this.U, (PlayerActivity) this.V, (Slider) this.W, qj0Var, 12);
                q3Var6.T = obj;
                return q3Var6;
            case 13:
                q3 q3Var7 = new q3((PlayerActivity) this.U, (rf1) this.V, (MovieInfo) this.W, qj0Var, 13);
                q3Var7.T = obj;
                return q3Var7;
            case 14:
                q3 q3Var8 = new q3(this.V, this.W, (String) this.T, qj0Var, 14);
                q3Var8.U = obj;
                return q3Var8;
            case 15:
                q3 q3Var9 = new q3((MovieInfo) this.U, (Context) this.V, (z5) this.W, qj0Var, 15);
                q3Var9.T = obj;
                return q3Var9;
            case 16:
                q3 q3Var10 = new q3((Context) this.V, (Activity) this.W, qj0Var, 16);
                q3Var10.U = obj;
                return q3Var10;
            case 17:
                return new q3((jo2) this.V, (rf1) this.W, qj0Var);
            case 18:
                q3 q3Var11 = new q3((rn3) this.V, (pn3) this.W, qj0Var, 18);
                q3Var11.U = obj;
                return q3Var11;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                q3 q3Var12 = new q3(this.V, this.W, (String) this.T, qj0Var, 19);
                q3Var12.U = obj;
                return q3Var12;
            case 20:
                List list = (List) this.V;
                jc4 jc4Var = jc4.a;
                q3 q3Var13 = new q3(list, (String) this.T, (wh3) this.W, qj0Var);
                q3Var13.U = obj;
                return q3Var13;
            case 21:
                String str = (String) this.T;
                String str2 = (String) this.W;
                jc4 jc4Var2 = jc4.a;
                return new q3(str, str2, qj0Var);
            case 22:
                return new q3((KeyEvent.Callback) this.U, (String) this.T, this.V, this.W, qj0Var, 22);
            case 23:
                q3 q3Var14 = new q3((String) this.T, qj0Var);
                q3Var14.W = obj;
                return q3Var14;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new q3((String) this.T, (String) this.U, (zc) this.V, (bf1) this.W, qj0Var, 24);
            case 25:
                q3 q3Var15 = new q3((String) this.T, this.V, this.W, qj0Var, 25);
                q3Var15.U = obj;
                return q3Var15;
            default:
                q3 q3Var16 = new q3(this.V, this.W, (String) this.T, qj0Var, 26);
                q3Var16.U = obj;
                return q3Var16;
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) throws Throwable {
        switch (this.R) {
            case 0:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 1:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 2:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 3:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 4:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 5:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 6:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 7:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 8:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 9:
                return ((q3) create((MovieInfo) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 10:
                q3 q3Var = (q3) create((sk0) obj, (qj0) obj2);
                pu4 pu4Var = pu4.a;
                q3Var.invokeSuspend(pu4Var);
                return pu4Var;
            case 11:
                return ((q3) create((String) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 12:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 13:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 14:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 15:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 16:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 17:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 18:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 20:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 21:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 22:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 23:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            case 25:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
            default:
                return ((q3) create((sk0) obj, (qj0) obj2)).invokeSuspend(pu4.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:377:0x065a  */
    /* JADX WARN: Code duplicated, block: B:380:0x0673 A[LOOP:3: B:378:0x066d->B:380:0x0673, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:383:0x0698  */
    /* JADX WARN: Code duplicated, block: B:482:0x08d3  */
    /* JADX WARN: Code duplicated, block: B:485:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:487:0x0932  */
    /* JADX WARN: Code duplicated, block: B:488:0x0939  */
    /* JADX WARN: Code duplicated, block: B:491:0x094d  */
    /* JADX WARN: Code duplicated, block: B:492:0x0954  */
    /* JADX WARN: Code duplicated, block: B:495:0x0968  */
    /* JADX WARN: Code duplicated, block: B:496:0x096f  */
    /* JADX WARN: Code duplicated, block: B:499:0x0989  */
    /* JADX WARN: Code duplicated, block: B:504:0x0998  */
    /* JADX WARN: Code duplicated, block: B:507:0x09af  */
    /* JADX WARN: Code duplicated, block: B:508:0x09c0  */
    /* JADX WARN: Code duplicated, block: B:511:0x09dc  */
    /* JADX WARN: Code duplicated, block: B:513:0x09ea  */
    /* JADX WARN: Code duplicated, block: B:519:0x0a11  */
    /* JADX WARN: Code duplicated, block: B:521:0x0a1f  */
    /* JADX WARN: Code duplicated, block: B:522:0x0a29  */
    /* JADX WARN: Code duplicated, block: B:529:0x0a4c  */
    /* JADX WARN: Code duplicated, block: B:596:0x09f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x09da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:645:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:646:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v27 */
    /* JADX WARN: Type inference failed for: r2v90, types: [java.lang.Iterable, java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:382:0x0696 -> B:384:0x069b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // defpackage.nr
    public final java.lang.Object invokeSuspend(java.lang.Object r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2964
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public q3(jo2 jo2Var, rf1 rf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 17;
        this.V = jo2Var;
        this.W = (v54) rf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(Context context, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.W = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(KeyEvent.Callback callback, String str, Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = callback;
        this.T = str;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(Object obj, Object obj2, Object obj3, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = obj;
        this.V = obj2;
        this.W = obj3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(Object obj, Object obj2, Object obj3, Object obj4, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = obj;
        this.U = obj2;
        this.V = obj3;
        this.W = obj4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(Object obj, Object obj2, String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.V = obj;
        this.W = obj2;
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 23;
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q3(String str, Object obj, Object obj2, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.T = str;
        this.V = obj;
        this.W = obj2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 21;
        jc4 jc4Var = jc4.a;
        this.T = str;
        this.W = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(String str, List list, String str2, uc4 uc4Var, int i, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 6;
        this.T = str;
        this.U = list;
        this.V = str2;
        this.W = uc4Var;
        this.S = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(List list, String str, wh3 wh3Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 20;
        jc4 jc4Var = jc4.a;
        this.V = list;
        this.T = str;
        this.W = wh3Var;
    }
}
