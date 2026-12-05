package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.util.Log;
import android.view.View;
import com.google.crypto.tink.subtle.Base64;
import java.util.ArrayList;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class kg1 implements Runnable {
    public final /* synthetic */ int R;
    public final Object S;
    public final Object T;

    public /* synthetic */ kg1(int i, Object obj, Object obj2, boolean z) {
        this.R = i;
        this.T = obj;
        this.S = obj2;
    }

    private final void a() {
        try {
            ((Runnable) this.T).run();
            synchronized (((id) this.S).U) {
                ((id) this.S).a();
            }
        } catch (Throwable th) {
            synchronized (((id) this.S).U) {
                ((id) this.S).a();
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        xj2 xj2Var;
        v01 v01Var;
        gq1 gq1Var;
        boolean z = true;
        Throwable th = null;
        switch (this.R) {
            case 0:
                eg1 eg1Var = (eg1) this.T;
                s42 s42Var = (s42) this.S;
                if (s42Var instanceof uv1) {
                    z0 z0Var = (z0) ((uv1) s42Var);
                    if (z0Var instanceof q0) {
                        Object obj = z0Var.R;
                        if (obj instanceof g0) {
                            th = ((g0) obj).a;
                        }
                    }
                    if (th != null) {
                        eg1Var.b(th);
                        return;
                    }
                }
                try {
                    eg1Var.onSuccess(dc6.c(s42Var));
                    return;
                } catch (ExecutionException e) {
                    eg1Var.b(e.getCause());
                    return;
                } catch (Throwable th2) {
                    eg1Var.b(th2);
                    return;
                }
            case 1:
                f4 f4Var = (f4) this.S;
                k4 k4Var = (k4) this.T;
                zj2 zj2Var = k4Var.T;
                if (zj2Var != null && (xj2Var = zj2Var.V) != null) {
                    xj2Var.K(zj2Var);
                }
                View view = (View) k4Var.Y;
                if (view != null && view.getWindowToken() != null) {
                    if (f4Var.b()) {
                        k4Var.k0 = f4Var;
                    } else if (f4Var.e != null) {
                        f4Var.d(0, 0, false, false);
                        k4Var.k0 = f4Var;
                    }
                }
                k4Var.m0 = null;
                return;
            case 2:
                ((Application) this.S).unregisterActivityLifecycleCallbacks((e5) this.T);
                return;
            case 3:
                ze1 ze1Var = (ze1) this.S;
                Typeface typeface = (Typeface) this.T;
                h56 h56Var = (h56) ze1Var.S;
                if (h56Var != null) {
                    h56Var.g(typeface);
                    return;
                }
                return;
            case 4:
                jv2 jv2Var = (jv2) this.S;
                gd3 gd3Var = (gd3) this.T;
                if (jv2Var.b != ff0.c) {
                    throw new IllegalStateException("provide() can be called only once.");
                }
                synchronized (jv2Var) {
                    v01Var = jv2Var.a;
                    jv2Var.a = null;
                    jv2Var.b = gd3Var;
                    break;
                }
                v01Var.getClass();
                return;
            case 5:
                z62 z62VarD = z62.d();
                int i = ht0.e;
                q65 q65Var = (q65) this.S;
                z62VarD.getClass();
                ((ht0) this.T).a.e(q65Var);
                return;
            case 6:
                aw3 aw3Var = (aw3) this.S;
                aw3Var.a.a();
                synchronized (aw3Var.b) {
                    synchronized (((w31) this.T)) {
                        try {
                            if (((w31) this.T).R.R.contains(new u31((aw3) this.S, b61.b))) {
                                ((w31) this.T).j0.a();
                                w31 w31Var = (w31) this.T;
                                aw3 aw3Var2 = (aw3) this.S;
                                w31Var.getClass();
                                try {
                                    aw3Var2.h(w31Var.j0, w31Var.f0);
                                    ((w31) this.T).h((aw3) this.S);
                                } catch (Throwable th3) {
                                    throw new tz(th3);
                                }
                            }
                            ((w31) this.T).d();
                        } catch (Throwable th4) {
                            throw th4;
                        }
                    }
                }
                return;
            case 7:
                bv2.d((q02) this.S).resumeWith(o56.a((Throwable) this.T));
                return;
            case 8:
                ((s01) this.S).accept(this.T);
                return;
            case 9:
                a();
                return;
            case 10:
                es0 es0Var = (es0) this.T;
                ArrayList arrayList = es0Var.b;
                yx3 yx3Var = (yx3) this.S;
                arrayList.remove(yx3Var);
                es0Var.c.remove(yx3Var);
                return;
            case 11:
                if (((a65) this.T).R.R instanceof e0) {
                    return;
                }
                try {
                    fc1 fc1Var = (fc1) ((eu3) this.S).get();
                    if (fc1Var == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((a65) this.T).T.c + ") but did not provide ForegroundInfo");
                    }
                    z62 z62VarD2 = z62.d();
                    int i2 = a65.X;
                    String str = ((a65) this.T).T.c;
                    z62VarD2.getClass();
                    a65 a65Var = (a65) this.T;
                    eu3 eu3Var = a65Var.R;
                    c65 c65Var = a65Var.V;
                    Context context = a65Var.S;
                    UUID uuid = a65Var.U.S.a;
                    c65Var.getClass();
                    eu3 eu3Var2 = new eu3();
                    c65Var.a.a(new b65(c65Var, eu3Var2, uuid, fc1Var, context));
                    eu3Var.k(eu3Var2);
                    return;
                } catch (Throwable th5) {
                    ((a65) this.T).R.j(th5);
                    return;
                }
            case 12:
                if (((y65) this.T).g0.R instanceof e0) {
                    return;
                }
                try {
                    ((s42) this.S).get();
                    z62 z62VarD3 = z62.d();
                    String str2 = y65.i0;
                    String str3 = ((y65) this.T).T.c;
                    z62VarD3.getClass();
                    y65 y65Var = (y65) this.T;
                    y65Var.g0.k(y65Var.U.d());
                    return;
                } catch (Throwable th6) {
                    ((y65) this.T).g0.j(th6);
                    return;
                }
            case 13:
                yg0 yg0Var = (yg0) this.S;
                pf0 pf0Var = (pf0) this.T;
                hc hcVar = (hc) pf0Var.S;
                k85 k85Var = (k85) ((ki1) pf0Var.W).a0.get((sc) pf0Var.T);
                if (k85Var == null) {
                    return;
                }
                if (yg0Var.S != 0) {
                    k85Var.n(yg0Var, null);
                    return;
                }
                pf0Var.R = true;
                if (hcVar.requiresSignIn()) {
                    if (!pf0Var.R || (gq1Var = (gq1) pf0Var.U) == null) {
                        return;
                    }
                    hcVar.getRemoteService(gq1Var, (Set) pf0Var.V);
                    return;
                }
                try {
                    hcVar.getRemoteService(null, hcVar.getScopesForConnectionlessNonSignIn());
                    return;
                } catch (SecurityException e2) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e2);
                    hcVar.disconnect("Failed to get service from broker.");
                    k85Var.n(new yg0(10), null);
                    return;
                }
            case 14:
                ((zg5) this.S).D0((jf2) this.T);
                return;
            case 15:
                mi5 mi5Var = ((ii5) this.S).f;
                y95 y95Var = (y95) this.T;
                a72 a72Var = mi5.w;
                String str4 = y95Var.R;
                if (z50.d(str4, mi5Var.k)) {
                    z = false;
                } else {
                    mi5Var.k = str4;
                }
                mi5.w.a("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(mi5Var.d));
                bk6 bk6Var = mi5Var.t;
                if (bk6Var != null && (z || mi5Var.d)) {
                    bk6Var.d();
                }
                mi5Var.d = false;
                return;
            case 16:
                uk5 uk5Var = (uk5) this.T;
                pi6 pi6Var = uk5Var.U;
                try {
                    g94 g94Var = (g94) uk5Var.T.then((g94) this.S);
                    if (g94Var == null) {
                        uk5Var.onFailure(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    rv0 rv0Var = j94.b;
                    g94Var.f(rv0Var, uk5Var);
                    g94Var.e(rv0Var, uk5Var);
                    g94Var.a(rv0Var, uk5Var);
                    return;
                } catch (xn3 e3) {
                    if (e3.getCause() instanceof Exception) {
                        pi6Var.m((Exception) e3.getCause());
                        return;
                    } else {
                        pi6Var.m(e3);
                        return;
                    }
                } catch (Exception e4) {
                    pi6Var.m(e4);
                    return;
                }
            case 17:
                v06 v06Var = (v06) this.S;
                i94 i94Var = (i94) this.T;
                Context context2 = (Context) v06Var.S;
                String string = v06.B(context2).getString("app_set_id", null);
                long j = v06.B(context2).getLong("app_set_id_last_used_time", -1L);
                long j2 = j != -1 ? j + 33696000000L : -1L;
                if (string != null && System.currentTimeMillis() <= j2) {
                    try {
                        v06.D(context2);
                    } catch (hz5 e5) {
                        i94Var.a(e5);
                        return;
                    }
                    break;
                } else {
                    string = UUID.randomUUID().toString();
                    try {
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putString("app_set_id", string).commit()) {
                            String strValueOf = String.valueOf(context2.getPackageName());
                            Log.e("AppSet", strValueOf.length() != 0 ? "Failed to store app set ID generated for App ".concat(strValueOf) : new String("Failed to store app set ID generated for App "));
                            throw new hz5("Failed to store the app set ID.");
                        }
                        v06.D(context2);
                        if (!context2.getSharedPreferences("app_set_id_storage", 0).edit().putLong("app_set_id_creation_time", System.currentTimeMillis()).commit()) {
                            String strValueOf2 = String.valueOf(context2.getPackageName());
                            Log.e("AppSet", strValueOf2.length() != 0 ? "Failed to store app set ID creation time for App ".concat(strValueOf2) : new String("Failed to store app set ID creation time for App "));
                            throw new hz5("Failed to store the app set ID creation time.");
                        }
                    } catch (hz5 e6) {
                        i94Var.a(e6);
                        return;
                    }
                }
                i94Var.b(new ag(string, 1));
                return;
            case 18:
                synchronized (((zt5) this.T).T) {
                    qu2 qu2Var = (qu2) ((zt5) this.T).U;
                    Exception excI = ((g94) this.S).i();
                    k26.h(excI);
                    qu2Var.onFailure(excI);
                    break;
                }
                return;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                zt5 zt5Var = (zt5) this.T;
                try {
                    g94 g94VarThen = ((j44) zt5Var.T).then(((g94) this.S).j());
                    if (g94VarThen == null) {
                        zt5Var.onFailure(new NullPointerException("Continuation returned null"));
                        return;
                    }
                    rv0 rv0Var2 = j94.b;
                    g94VarThen.f(rv0Var2, zt5Var);
                    g94VarThen.e(rv0Var2, zt5Var);
                    g94VarThen.a(rv0Var2, zt5Var);
                    return;
                } catch (CancellationException unused) {
                    zt5Var.b();
                    return;
                } catch (xn3 e7) {
                    if (e7.getCause() instanceof Exception) {
                        zt5Var.onFailure((Exception) e7.getCause());
                        return;
                    } else {
                        zt5Var.onFailure(e7);
                        return;
                    }
                } catch (Exception e8) {
                    zt5Var.onFailure(e8);
                    return;
                }
            default:
                ni6 ni6Var = (ni6) this.S;
                y95 y95Var2 = (y95) this.T;
                a72 a72Var2 = ni6.k0;
                String str5 = y95Var2.R;
                if (z50.d(str5, ni6Var.Y)) {
                    z = false;
                } else {
                    ni6Var.Y = str5;
                }
                ni6.k0.a("hasChanged=%b, mFirstApplicationStatusUpdate=%b", Boolean.valueOf(z), Boolean.valueOf(ni6Var.a0));
                bk6 bk6Var2 = ni6Var.T;
                if (bk6Var2 != null && (z || ni6Var.a0)) {
                    bk6Var2.d();
                }
                ni6Var.a0 = false;
                return;
        }
    }

    public String toString() {
        switch (this.R) {
            case 0:
                l65 l65Var = new l65(kg1.class.getSimpleName());
                eg1 eg1Var = (eg1) this.T;
                rt0 rt0Var = new rt0(12, false);
                ((rt0) l65Var.U).T = rt0Var;
                l65Var.U = rt0Var;
                rt0Var.S = eg1Var;
                return l65Var.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ kg1(Object obj, Object obj2, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
    }
}
