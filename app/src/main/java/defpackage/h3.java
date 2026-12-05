package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.widget.EditText;
import android.widget.TextView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.ui.AccountActivity;
import org.clipbox.player.ui.BrowseActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.PremiumActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class h3 extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public int S;
    public String T;
    public /* synthetic */ Object U;
    public Object V;
    public Object W;
    public Object X;
    public final /* synthetic */ Object Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(qj0 qj0Var, bf1 bf1Var, Context context, String str) {
        super(2, qj0Var);
        this.R = 6;
        this.X = context;
        this.Y = bf1Var;
        this.U = str;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(2:30|24) */
    /* JADX WARN: Code duplicated, block: B:11:0x0040  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0090, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0091, code lost:
    
        defpackage.o56.a(r9);
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0070 -> B:19:0x0073). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.Object d(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.Y
            android.content.Context r0 = (android.content.Context) r0
            tk0 r1 = defpackage.tk0.R
            int r2 = r8.S
            r3 = 1
            if (r2 == 0) goto L29
            if (r2 != r3) goto L21
            java.lang.Object r2 = r8.W
            xb3 r2 = (defpackage.xb3) r2
            java.lang.Object r4 = r8.V
            java.util.Iterator r4 = (java.util.Iterator) r4
            java.lang.Object r5 = r8.X
            sk0 r5 = (defpackage.sk0) r5
            defpackage.o56.d(r9)
            em3 r9 = (defpackage.em3) r9
            java.lang.Object r9 = r9.R
            goto L73
        L21:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L29:
            defpackage.o56.d(r9)
            java.lang.Object r9 = r8.X
            sk0 r9 = (defpackage.sk0) r9
            java.lang.Object r2 = r8.U
            java.util.List r2 = (java.util.List) r2
            java.util.Iterator r2 = r2.iterator()
            r5 = r9
            r4 = r2
        L3a:
            boolean r9 = r4.hasNext()
            if (r9 == 0) goto L95
            java.lang.Object r9 = r4.next()
            r2 = r9
            xb3 r2 = (defpackage.xb3) r2
            android.util.LruCache r9 = defpackage.ob3.a
            java.lang.String r9 = r2.c
            int r6 = r2.a
            boolean r9 = defpackage.ob3.c(r9)
            if (r9 == 0) goto L3a
            java.lang.String r9 = r2.c
            java.io.File r9 = defpackage.ob3.b(r0, r6, r9)
            boolean r9 = r9.exists()
            if (r9 == 0) goto L60
            goto L3a
        L60:
            cr r9 = defpackage.cr.a
            java.lang.String r7 = r8.T
            r8.X = r5
            r8.V = r4
            r8.W = r2
            r8.S = r3
            java.lang.Object r9 = r9.u(r6, r8, r7)
            if (r9 != r1) goto L73
            return r1
        L73:
            boolean r6 = r9 instanceof defpackage.dm3
            if (r6 == 0) goto L78
            r9 = 0
        L78:
            java.lang.String r9 = (java.lang.String) r9
            if (r9 == 0) goto L3a
            android.util.LruCache r6 = defpackage.ob3.a     // Catch: java.lang.Throwable -> L90
            int r6 = r2.a     // Catch: java.lang.Throwable -> L90
            java.lang.String r2 = r2.c     // Catch: java.lang.Throwable -> L90
            r7 = 0
            byte[] r9 = android.util.Base64.decode(r9, r7)     // Catch: java.lang.Throwable -> L90
            java.lang.String r7 = "decode(...)"
            defpackage.xv1.e(r9, r7)     // Catch: java.lang.Throwable -> L90
            defpackage.ob3.e(r0, r6, r2, r9)     // Catch: java.lang.Throwable -> L90
            goto L3a
        L90:
            r9 = move-exception
            defpackage.o56.a(r9)
            goto L3a
        L95:
            pu4 r9 = defpackage.pu4.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3.d(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d  */
    private final Object f(Object obj) throws Throwable {
        Context context;
        String str;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        boolean zBooleanValue;
        bf1 bf1Var;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        try {
            if (i == 0) {
                o56.d(obj);
                jo2 jo2Var = x64.i;
                Context context2 = (Context) this.X;
                String str2 = (String) this.U;
                this.V = jo2Var;
                this.W = context2;
                this.T = str2;
                this.S = 1;
                if (jo2Var.d(this) != tk0Var) {
                    context = context2;
                    str = str2;
                    go2Var = jo2Var;
                }
                return tk0Var;
            }
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                go2Var2 = (go2) this.V;
                try {
                    o56.d(obj);
                    go2Var2 = go2Var2;
                    zBooleanValue = ((Boolean) obj).booleanValue();
                    ((jo2) go2Var2).e(null);
                    if (zBooleanValue) {
                        x64 x64Var = x64.a;
                        x64.r((Context) this.X);
                    }
                    if (x64.o && (bf1Var = (bf1) this.Y) != null) {
                        bf1Var.invoke();
                    }
                    return pu4.a;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            str = this.T;
            context = (Context) this.W;
            go2 go2Var3 = (go2) this.V;
            o56.d(obj);
            go2Var = go2Var3;
            x64 x64Var2 = x64.a;
            this.V = go2Var;
            this.W = null;
            this.T = null;
            this.S = 2;
            Object objQ = x64Var2.q(context, str, this);
            if (objQ != tk0Var) {
                go2Var2 = go2Var;
                obj = objQ;
                zBooleanValue = ((Boolean) obj).booleanValue();
                ((jo2) go2Var2).e(null);
                if (zBooleanValue) {
                    x64 x64Var3 = x64.a;
                    x64.r((Context) this.X);
                }
                if (x64.o) {
                    bf1Var.invoke();
                }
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

    /* JADX WARN: Code duplicated, block: B:21:0x0097  */
    /* JADX WARN: Code duplicated, block: B:24:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:26:0x00db  */
    /* JADX WARN: Code duplicated, block: B:28:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:35:0x0104  */
    /* JADX WARN: Code duplicated, block: B:36:0x0108  */
    /* JADX WARN: Code duplicated, block: B:38:0x010e  */
    private final Object g(Object obj) {
        Object objB0;
        un unVar;
        Object obj2;
        TvAccountActivity tvAccountActivity;
        String str;
        EditText editText;
        EditText editText2;
        String str2;
        String str3 = this.T;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        if (i == 0) {
            o56.d(obj);
            cr crVar = cr.a;
            String str4 = (String) this.U;
            String str5 = (String) this.W;
            this.S = 1;
            objB0 = crVar.b0(str3, str4, str5, this);
            if (objB0 != tk0Var) {
            }
            return tk0Var;
        }
        if (i == 1) {
            o56.d(obj);
            objB0 = ((em3) obj).R;
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            unVar = (un) this.X;
            tvAccountActivity = (TvAccountActivity) this.V;
            o56.d(obj);
            obj2 = ((em3) obj).R;
        }
        if (!(obj2 instanceof dm3)) {
            oo ooVar = (oo) obj2;
            j93 j93Var = j93.a;
            j93Var.P(tvAccountActivity, ooVar.c);
            j93Var.W(tvAccountActivity, ooVar.i);
            j93Var.V(tvAccountActivity, ooVar.j);
            j93Var.O(tvAccountActivity, unVar.a, ooVar.b, unVar.b);
            j93Var.T(tvAccountActivity, ooVar.e);
            j93Var.U(tvAccountActivity, ooVar.d);
        }
        x64 x64Var = x64.a;
        str = null;
        x64.o(tvAccountActivity, unVar.a, null);
        List list = tb3.a;
        tb3.a(tvAccountActivity);
        tvAccountActivity.N0 = false;
        WeakHashMap weakHashMap = cm4.a;
        cm4.b(tvAccountActivity);
        if (!tvAccountActivity.isFinishing()) {
            editText = tvAccountActivity.w0;
            if (editText != null) {
                xv1.q("passField");
                throw null;
            }
            editText.setText("");
            editText2 = tvAccountActivity.A0;
            if (editText2 != null) {
                xv1.q("codeField");
                throw null;
            }
            editText2.setText("");
            tvAccountActivity.O0 = tl4.R;
            tvAccountActivity.E();
            str2 = unVar.c;
            if (str2 != null && !c24.J(str2)) {
                str = str2;
            }
            if (str != null) {
                TvAccountActivity.y(tvAccountActivity, str, new zl4(tvAccountActivity, 0));
            } else {
                tvAccountActivity.F();
            }
        }
        return pu4.a;
        TvAccountActivity tvAccountActivity2 = (TvAccountActivity) this.Y;
        Throwable thA = em3.a(objB0);
        if (thA == null) {
            un unVar2 = (un) objB0;
            tvAccountActivity2.getSharedPreferences("rate_limiter", 0).edit().remove("login_attempts".concat("_n")).remove("login_attempts".concat("_t")).apply();
            j93.a.O(tvAccountActivity2, unVar2.a, str3, unVar2.b);
            cr crVar2 = cr.a;
            String str6 = unVar2.a;
            this.V = tvAccountActivity2;
            this.X = unVar2;
            this.S = 2;
            Object objT = crVar2.t(str6, this);
            if (objT != tk0Var) {
                unVar = unVar2;
                obj2 = objT;
                tvAccountActivity = tvAccountActivity2;
                if (!(obj2 instanceof dm3)) {
                    oo ooVar2 = (oo) obj2;
                    j93 j93Var2 = j93.a;
                    j93Var2.P(tvAccountActivity, ooVar2.c);
                    j93Var2.W(tvAccountActivity, ooVar2.i);
                    j93Var2.V(tvAccountActivity, ooVar2.j);
                    j93Var2.O(tvAccountActivity, unVar.a, ooVar2.b, unVar.b);
                    j93Var2.T(tvAccountActivity, ooVar2.e);
                    j93Var2.U(tvAccountActivity, ooVar2.d);
                }
                x64 x64Var2 = x64.a;
                str = null;
                x64.o(tvAccountActivity, unVar.a, null);
                List list2 = tb3.a;
                tb3.a(tvAccountActivity);
                tvAccountActivity.N0 = false;
                WeakHashMap weakHashMap2 = cm4.a;
                cm4.b(tvAccountActivity);
                if (!tvAccountActivity.isFinishing()) {
                    editText = tvAccountActivity.w0;
                    if (editText != null) {
                        xv1.q("passField");
                        throw null;
                    }
                    editText.setText("");
                    editText2 = tvAccountActivity.A0;
                    if (editText2 != null) {
                        xv1.q("codeField");
                        throw null;
                    }
                    editText2.setText("");
                    tvAccountActivity.O0 = tl4.R;
                    tvAccountActivity.E();
                    str2 = unVar.c;
                    if (str2 != null) {
                        str = str2;
                    }
                    if (str != null) {
                        TvAccountActivity.y(tvAccountActivity, str, new zl4(tvAccountActivity, 0));
                    } else {
                        tvAccountActivity.F();
                    }
                }
            }
            return tk0Var;
        }
        tvAccountActivity2.N0 = false;
        WeakHashMap weakHashMap3 = cm4.a;
        cm4.b(tvAccountActivity2);
        t46.c(tvAccountActivity2, "login_attempts");
        int iA = t46.a(tvAccountActivity2, "login_attempts");
        String string = iA > 0 ? tvAccountActivity2.getString(R.string.msg_too_many_attempts_fmt, new Integer(iA)) : TvAccountActivity.x(tvAccountActivity2, thA.getMessage(), R.string.msg_sign_in_failed);
        xv1.c(string);
        tvAccountActivity2.H(string);
        return pu4.a;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x029d  */
    /* JADX WARN: Code duplicated, block: B:107:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:117:0x0159 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0137 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x013d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0164  */
    /* JADX WARN: Code duplicated, block: B:80:0x0182 A[LOOP:1: B:78:0x017c->B:80:0x0182, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:85:0x01a5 A[Catch: all -> 0x0249, TRY_LEAVE, TryCatch #1 {all -> 0x0249, blocks: (B:82:0x0196, B:83:0x019f, B:85:0x01a5, B:89:0x01d1, B:92:0x01dd, B:96:0x0241, B:99:0x024b), top: B:112:0x0196 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x01d0  */
    /* JADX WARN: Code duplicated, block: B:91:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:94:0x023f  */
    /* JADX WARN: Code duplicated, block: B:95:0x0240  */
    private final Object h(Object obj) {
        sk0 sk0Var;
        Object objL;
        Object objA;
        List list;
        ConcurrentHashMap concurrentHashMap;
        sk0 sk0Var2;
        ArrayList arrayList;
        List<TmdbMovie> listP0;
        Iterator it;
        rw1 rw1Var;
        String posterPath;
        String str;
        String backdropPath;
        String strC;
        List list2 = (List) this.Y;
        String str2 = this.T;
        TvHomeActivity tvHomeActivity = (TvHomeActivity) this.U;
        tk0 tk0Var = tk0.R;
        int i = this.S;
        int i2 = 2;
        qj0 qj0Var = null;
        if (i == 0) {
            o56.d(obj);
            sk0 sk0Var3 = (sk0) this.X;
            try {
                jm4 jm4Var = jm4.a;
                this.X = sk0Var3;
                this.S = 1;
                me4 me4Var = me4.a;
                String str3 = "movies";
                if (!xv1.a(str2, "movies")) {
                    str3 = xv1.a(str2, "shows") ? "tv" : "trending";
                }
                objL = me4.L(str3, 20, 0, this, 12);
                if (objL != tk0Var) {
                    sk0Var = sk0Var3;
                }
            } catch (Throwable th) {
                th = th;
                sk0Var = sk0Var3;
                objA = o56.a(th);
            }
            return tk0Var;
        }
        if (i == 1) {
            sk0Var = (sk0) this.X;
            try {
                o56.d(obj);
                objL = obj;
            } catch (Throwable th2) {
                th = th2;
                objA = o56.a(th);
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            concurrentHashMap = (ConcurrentHashMap) this.W;
            list = (List) this.V;
            sk0Var2 = (sk0) this.X;
            o56.d(obj);
        }
        arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (xv1.a(concurrentHashMap.get(new Integer(((TmdbMovie) obj2).getId())), Boolean.TRUE)) {
                arrayList.add(obj2);
            }
        }
        if (arrayList.size() >= 4) {
            list = arrayList;
        }
        listP0 = ic0.p0(list, 7);
        if (!tvHomeActivity.isFinishing() && !tvHomeActivity.isDestroyed()) {
            it = listP0.iterator();
            while (it.hasNext()) {
                l46.c(sk0Var2, null, new ro4(tvHomeActivity, (TmdbMovie) it.next(), qj0Var, i2), 3);
            }
            xv1.f(str2, "tab");
            try {
                rw1Var = new rw1();
                for (TmdbMovie tmdbMovie : listP0) {
                    tw1 tw1Var = new tw1();
                    tw1Var.y(Integer.valueOf(tmdbMovie.getId()), TranslateLanguage.INDONESIAN);
                    tw1Var.y(tmdbMovie.getTitle(), "title");
                    posterPath = tmdbMovie.getPosterPath();
                    str = "";
                    if (posterPath == null) {
                        posterPath = "";
                    }
                    tw1Var.y(posterPath, "poster");
                    backdropPath = tmdbMovie.getBackdropPath();
                    if (backdropPath == null) {
                        backdropPath = "";
                    }
                    tw1Var.y(backdropPath, "backdrop");
                    tw1Var.y(tmdbMovie.getOverview(), "overview");
                    tw1Var.y(tmdbMovie.getReleaseDate(), "date");
                    tw1Var.y(Double.valueOf(tmdbMovie.getVoteAverage()), "vote");
                    tw1Var.y(tmdbMovie.getMediaType(), "type");
                    tw1Var.y(new rw1((Collection) tmdbMovie.getGenreIds()), "genres");
                    tw1Var.y(Integer.valueOf(tmdbMovie.getVoteCount()), "votes");
                    tw1Var.y(tmdbMovie.getOriginalLanguage(), "lang");
                    tw1Var.y(tmdbMovie.getOriginalTitle(), "otitle");
                    gp4 gp4Var = gp4.a;
                    strC = gp4.c(tmdbMovie);
                    if (strC == null) {
                        str = strC;
                    }
                    tw1Var.y(str, "logo");
                    rw1Var.put(tw1Var);
                }
                tw1 tw1Var2 = new tw1();
                tw1Var2.y(ca6.c(tvHomeActivity), "stamp");
                tw1Var2.y(Long.valueOf(System.currentTimeMillis()), "at");
                tw1Var2.y(rw1Var, "items");
                tvHomeActivity.getSharedPreferences("clipbox_hero_cache", 0).edit().putString("list_" + str2, tw1Var2.toString()).apply();
            } catch (Throwable th3) {
                o56.a(th3);
            }
            if (list2.isEmpty()) {
                tvHomeActivity.E0.put(str2, listP0);
                tvHomeActivity.G0.put(str2, new Integer(0));
                if (xv1.a(tvHomeActivity.D0, str2)) {
                    tvHomeActivity.G(str2);
                }
            }
        }
        return pu4.a;
        objA = (List) objL;
        if (objA instanceof dm3) {
            objA = j21.R;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : (Iterable) objA) {
            String backdropPath2 = ((TmdbMovie) obj3).getBackdropPath();
            if (backdropPath2 != null && !c24.J(backdropPath2)) {
                arrayList2.add(obj3);
            }
        }
        List listP1 = ic0.p0(arrayList2, 20);
        if (!tvHomeActivity.isFinishing() && !tvHomeActivity.isDestroyed()) {
            if (list2.isEmpty()) {
                Iterator it2 = ic0.p0(listP1, 3).iterator();
                while (it2.hasNext()) {
                    l46.c(sk0Var, null, new ro4((TmdbMovie) it2.next(), tvHomeActivity, null), 3);
                }
            }
            ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
            ArrayList arrayList3 = new ArrayList(kc0.B(listP1, 10));
            Iterator it3 = listP1.iterator();
            while (it3.hasNext()) {
                arrayList3.add(l46.a(sk0Var, null, new le4(concurrentHashMap2, (TmdbMovie) it3.next(), qj0Var, 8), 3));
            }
            oc4 oc4Var = new oc4(arrayList3, null, 2);
            this.X = sk0Var;
            this.V = listP1;
            this.W = concurrentHashMap2;
            this.S = 2;
            if (d96.f(1500L, oc4Var, this) != tk0Var) {
                list = listP1;
                concurrentHashMap = concurrentHashMap2;
                sk0Var2 = sk0Var;
                arrayList = new ArrayList();
                while (r10.hasNext()) {
                    if (xv1.a(concurrentHashMap.get(new Integer(((TmdbMovie) obj2).getId())), Boolean.TRUE)) {
                        arrayList.add(obj2);
                    }
                }
                if (arrayList.size() >= 4) {
                    list = arrayList;
                }
                listP0 = ic0.p0(list, 7);
                if (!tvHomeActivity.isFinishing()) {
                    it = listP0.iterator();
                    while (it.hasNext()) {
                        l46.c(sk0Var2, null, new ro4(tvHomeActivity, (TmdbMovie) it.next(), qj0Var, i2), 3);
                    }
                    xv1.f(str2, "tab");
                    rw1Var = new rw1();
                    while (r6.hasNext()) {
                        tw1 tw1Var3 = new tw1();
                        tw1Var3.y(Integer.valueOf(tmdbMovie.getId()), TranslateLanguage.INDONESIAN);
                        tw1Var3.y(tmdbMovie.getTitle(), "title");
                        posterPath = tmdbMovie.getPosterPath();
                        str = "";
                        if (posterPath == null) {
                            posterPath = "";
                        }
                        tw1Var3.y(posterPath, "poster");
                        backdropPath = tmdbMovie.getBackdropPath();
                        if (backdropPath == null) {
                            backdropPath = "";
                        }
                        tw1Var3.y(backdropPath, "backdrop");
                        tw1Var3.y(tmdbMovie.getOverview(), "overview");
                        tw1Var3.y(tmdbMovie.getReleaseDate(), "date");
                        tw1Var3.y(Double.valueOf(tmdbMovie.getVoteAverage()), "vote");
                        tw1Var3.y(tmdbMovie.getMediaType(), "type");
                        tw1Var3.y(new rw1((Collection) tmdbMovie.getGenreIds()), "genres");
                        tw1Var3.y(Integer.valueOf(tmdbMovie.getVoteCount()), "votes");
                        tw1Var3.y(tmdbMovie.getOriginalLanguage(), "lang");
                        tw1Var3.y(tmdbMovie.getOriginalTitle(), "otitle");
                        gp4 gp4Var2 = gp4.a;
                        strC = gp4.c(tmdbMovie);
                        if (strC == null) {
                            str = strC;
                        }
                        tw1Var3.y(str, "logo");
                        rw1Var.put(tw1Var3);
                    }
                    tw1 tw1Var4 = new tw1();
                    tw1Var4.y(ca6.c(tvHomeActivity), "stamp");
                    tw1Var4.y(Long.valueOf(System.currentTimeMillis()), "at");
                    tw1Var4.y(rw1Var, "items");
                    tvHomeActivity.getSharedPreferences("clipbox_hero_cache", 0).edit().putString("list_" + str2, tw1Var4.toString()).apply();
                    if (list2.isEmpty()) {
                        tvHomeActivity.E0.put(str2, listP0);
                        tvHomeActivity.G0.put(str2, new Integer(0));
                        if (xv1.a(tvHomeActivity.D0, str2)) {
                            tvHomeActivity.G(str2);
                        }
                    }
                }
            }
            return tk0Var;
        }
        return pu4.a;
    }

    public static final List j(List list, List list2) {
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

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new h3((AccountActivity) this.W, this.T, (String) this.U, (Integer) this.Y, qj0Var);
            case 1:
                return new h3(this.T, (String) this.U, (String) this.W, (AccountActivity) this.V, (Dialog) this.X, (jl2) this.Y, qj0Var);
            case 2:
                h3 h3Var = new h3((BrowseActivity) this.Y, this.T, qj0Var);
                h3Var.U = obj;
                return h3Var;
            case 3:
                h3 h3Var2 = new h3((PlayerActivity) this.W, this.T, (th3) this.X, (TextView) this.U, (k9) this.Y, qj0Var);
                h3Var2.V = obj;
                return h3Var2;
            case 4:
                return new h3(this.T, (String) this.U, (PremiumActivity) this.V, (String) this.W, (String) this.X, (String) this.Y, qj0Var);
            case 5:
                h3 h3Var3 = new h3((List) this.U, (Context) this.Y, this.T, qj0Var, 5);
                h3Var3.X = obj;
                return h3Var3;
            case 6:
                return new h3(qj0Var, (bf1) this.Y, (Context) this.X, (String) this.U);
            case 7:
                return new h3(this.T, (String) this.U, (String) this.W, (TvAccountActivity) this.Y, qj0Var);
            case 8:
                h3 h3Var4 = new h3((TvHomeActivity) this.U, (List) this.Y, this.T, qj0Var, 8);
                h3Var4.X = obj;
                return h3Var4;
            default:
                return new h3(this.T, (String) this.U, (Integer) this.Y, (zc) this.V, (String) this.W, (bf1) this.X, qj0Var);
        }
    }

    @Override // defpackage.rf1
    public final Object invoke(Object obj, Object obj2) {
        sk0 sk0Var = (sk0) obj;
        qj0 qj0Var = (qj0) obj2;
        switch (this.R) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
        }
        return ((h3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    /* JADX WARN: Code duplicated, block: B:143:0x033a  */
    /* JADX WARN: Code duplicated, block: B:144:0x033c  */
    /* JADX WARN: Code duplicated, block: B:147:0x0352  */
    /* JADX WARN: Code duplicated, block: B:148:0x0354 A[Catch: all -> 0x0255, PHI: r0 r2 r3 r15 r20 r21 r22
  0x0354: PHI (r0v69 java.lang.Object) = (r0v67 java.lang.Object), (r0v79 java.lang.Object) binds: [B:146:0x0350, B:129:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r2v44 sk0) = (r2v40 sk0), (r2v47 sk0) binds: [B:146:0x0350, B:129:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r3v33 java.util.List) = (r3v29 java.util.List), (r3v43 java.util.List) binds: [B:146:0x0350, B:129:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r15v11 java.util.List) = (r15v7 java.util.List), (r15v17 java.util.List) binds: [B:146:0x0350, B:129:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r20v6 pu4) = (r20v3 pu4), (r20v7 pu4) binds: [B:146:0x0350, B:129:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r21v5 java.util.ArrayList) = (r21v3 java.util.ArrayList), (r21v6 java.util.ArrayList) binds: [B:146:0x0350, B:129:0x02a6] A[DONT_GENERATE, DONT_INLINE]
  0x0354: PHI (r22v5 java.util.LinkedHashMap) = (r22v3 java.util.LinkedHashMap), (r22v6 java.util.LinkedHashMap) binds: [B:146:0x0350, B:129:0x02a6] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0378 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x037f  */
    /* JADX WARN: Code duplicated, block: B:154:0x0388 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x038f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0398 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x039f  */
    /* JADX WARN: Code duplicated, block: B:162:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:163:0x03a8 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:166:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:168:0x03b3 A[Catch: all -> 0x0255, TRY_LEAVE, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:174:0x03ca A[Catch: all -> 0x0255, TRY_ENTER, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x03e9 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x03f7 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:181:0x0401 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:186:0x0420 A[Catch: all -> 0x0255, LOOP:3: B:184:0x041a->B:186:0x0420, LOOP_END, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0451  */
    /* JADX WARN: Code duplicated, block: B:190:0x0453  */
    /* JADX WARN: Code duplicated, block: B:193:0x045f  */
    /* JADX WARN: Code duplicated, block: B:196:0x0468  */
    /* JADX WARN: Code duplicated, block: B:198:0x046e A[Catch: all -> 0x0255, TRY_ENTER, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0472 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:202:0x047f A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:204:0x0491 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:206:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:207:0x04bc A[Catch: all -> 0x0255, PHI: r2 r3 r11 r15 r20 r21 r22 r24 r25
  0x04bc: PHI (r2v51 org.clipbox.player.api.TmdbMovie) = (r2v48 org.clipbox.player.api.TmdbMovie), (r2v57 org.clipbox.player.api.TmdbMovie) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r3v47 org.clipbox.player.api.TmdbMovie) = (r3v44 org.clipbox.player.api.TmdbMovie), (r3v51 org.clipbox.player.api.TmdbMovie) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r11v15 org.clipbox.player.api.TmdbMovie) = (r11v12 org.clipbox.player.api.TmdbMovie), (r11v17 org.clipbox.player.api.TmdbMovie) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r15v21 org.clipbox.player.api.TmdbMovie) = (r15v18 org.clipbox.player.api.TmdbMovie), (r15v23 org.clipbox.player.api.TmdbMovie) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r20v10 pu4) = (r20v8 pu4), (r20v11 pu4) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r21v9 java.util.ArrayList) = (r21v7 java.util.ArrayList), (r21v10 java.util.ArrayList) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r22v9 java.util.LinkedHashMap) = (r22v7 java.util.LinkedHashMap), (r22v10 java.util.LinkedHashMap) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r24v3 java.lang.String) = (r1v15 java.lang.String), (r24v4 java.lang.String) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE]
  0x04bc: PHI (r25v6 java.lang.String) = (r25v4 java.lang.String), (r25v7 java.lang.String) binds: [B:205:0x04b8, B:123:0x026c] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:209:0x04f5 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:214:0x0505  */
    /* JADX WARN: Code duplicated, block: B:219:0x0510  */
    /* JADX WARN: Code duplicated, block: B:222:0x0517 A[Catch: all -> 0x050d, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x050d, blocks: (B:215:0x0506, B:222:0x0517), top: B:351:0x0503 }] */
    /* JADX WARN: Code duplicated, block: B:224:0x051b A[Catch: all -> 0x0255, TRY_ENTER, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:228:0x0532 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:230:0x053c A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:238:0x055c A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:243:0x057a A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:245:0x0581 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x058b A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x059e A[Catch: all -> 0x0255, TRY_LEAVE, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:254:0x05c7  */
    /* JADX WARN: Code duplicated, block: B:256:0x05cd A[Catch: all -> 0x0255, TRY_ENTER, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:258:0x05d3 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:260:0x05d9 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:262:0x05df A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:264:0x05e5 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x05eb A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05f1 A[Catch: all -> 0x0255, TryCatch #1 {all -> 0x0255, blocks: (B:117:0x024e, B:236:0x0556, B:238:0x055c, B:241:0x0576, B:243:0x057a, B:245:0x0581, B:247:0x058b, B:249:0x059e, B:256:0x05cd, B:257:0x05d2, B:258:0x05d3, B:259:0x05d8, B:260:0x05d9, B:261:0x05de, B:262:0x05df, B:263:0x05e4, B:122:0x0269, B:207:0x04bc, B:209:0x04f5, B:211:0x04f9, B:212:0x04fc, B:225:0x051f, B:226:0x052c, B:228:0x0532, B:230:0x053c, B:232:0x0547, B:233:0x054b, B:234:0x0550, B:235:0x0551, B:220:0x0511, B:224:0x051b, B:125:0x0288, B:191:0x0457, B:198:0x046e, B:200:0x0472, B:202:0x047f, B:204:0x0491, B:264:0x05e5, B:265:0x05ea, B:266:0x05eb, B:267:0x05f0, B:268:0x05f1, B:269:0x05f6, B:128:0x02a3, B:148:0x0354, B:150:0x0378, B:152:0x0380, B:154:0x0388, B:156:0x0390, B:158:0x0398, B:160:0x03a0, B:168:0x03b3, B:174:0x03ca, B:176:0x03e9, B:178:0x03f7, B:181:0x0401, B:183:0x0407, B:184:0x041a, B:186:0x0420, B:187:0x043e, B:163:0x03a8, B:131:0x02bc, B:145:0x0341, B:134:0x02db, B:141:0x0329, B:137:0x02f0), top: B:348:0x0241 }] */
    /* JADX WARN: Code duplicated, block: B:322:0x076b  */
    /* JADX WARN: Code duplicated, block: B:325:0x07a8  */
    /* JADX WARN: Code duplicated, block: B:326:0x07aa  */
    /* JADX WARN: Code duplicated, block: B:328:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:329:0x07c7  */
    /* JADX WARN: Code duplicated, block: B:332:0x07cc  */
    /* JADX WARN: Code duplicated, block: B:356:0x0574 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:? A[LOOP:0: B:236:0x0556->B:358:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x054b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:361:0x0547 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x052c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x0404 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x010f, code lost:
    
        if (org.clipbox.player.ui.PremiumActivity.z(r7, r28) == r8) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0159, code lost:
    
        if (r0 == r8) goto L62;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v36, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v38 */
    /* JADX WARN: Type inference failed for: r1v41 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r2v29, types: [androidx.swiperefreshlayout.widget.SwipeRefreshLayout] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2138
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h3.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h3(Object obj, Object obj2, String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.U = obj;
        this.Y = obj2;
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(String str, String str2, Integer num, zc zcVar, String str3, bf1 bf1Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 9;
        this.T = str;
        this.U = str2;
        this.Y = num;
        this.V = zcVar;
        this.W = str3;
        this.X = bf1Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(String str, String str2, String str3, TvAccountActivity tvAccountActivity, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 7;
        this.T = str;
        this.U = str2;
        this.W = str3;
        this.Y = tvAccountActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(String str, String str2, String str3, AccountActivity accountActivity, Dialog dialog, jl2 jl2Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 1;
        this.T = str;
        this.U = str2;
        this.W = str3;
        this.V = accountActivity;
        this.X = dialog;
        this.Y = jl2Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(String str, String str2, PremiumActivity premiumActivity, String str3, String str4, String str5, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 4;
        this.T = str;
        this.U = str2;
        this.V = premiumActivity;
        this.W = str3;
        this.X = str4;
        this.Y = str5;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(AccountActivity accountActivity, String str, String str2, Integer num, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 0;
        this.W = accountActivity;
        this.T = str;
        this.U = str2;
        this.Y = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(BrowseActivity browseActivity, String str, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 2;
        this.Y = browseActivity;
        this.T = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h3(PlayerActivity playerActivity, String str, th3 th3Var, TextView textView, k9 k9Var, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = 3;
        this.W = playerActivity;
        this.T = str;
        this.X = th3Var;
        this.U = textView;
        this.Y = k9Var;
    }
}
