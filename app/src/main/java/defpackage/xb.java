package defpackage;

import android.graphics.Bitmap;
import android.webkit.WebView;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class xb extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xb(String str, qj0 qj0Var, int i) {
        super(2, qj0Var);
        this.R = i;
        this.S = str;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new xb(this.S, qj0Var, 0);
            case 1:
                return new xb(this.S, qj0Var, 1);
            case 2:
                return new xb(this.S, qj0Var, 2);
            case 3:
                return new xb(this.S, qj0Var, 3);
            case 4:
                return new xb(this.S, qj0Var, 4);
            case 5:
                return new xb(this.S, qj0Var, 5);
            case 6:
                return new xb(this.S, qj0Var, 6);
            case 7:
                return new xb(this.S, qj0Var, 7);
            case 8:
                return new xb(this.S, qj0Var, 8);
            case 9:
                return new xb(this.S, qj0Var, 9);
            default:
                return new xb(this.S, qj0Var, 10);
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
            case 9:
                break;
        }
        return ((xb) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        switch (this.R) {
            case 0:
                sb sbVar = sb.a;
                Object tbVar = ub.a;
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                try {
                    ck3 ck3Var = new ck3();
                    ck3Var.h("https://" + ez3.a("anizip") + "/mappings?themoviedb_id=" + this.S);
                    ck3Var.d("Accept", "application/json");
                    dk3 dk3VarB = ck3Var.b();
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    ul3 ul3VarG = v04.c().b(dk3VarB).g();
                    try {
                        if (ul3VarG.U != 404) {
                            if (!ul3VarG.f()) {
                                ul3VarG.close();
                                return sbVar;
                            }
                            wl3 wl3Var = ul3VarG.X;
                            String strQ = wl3Var != null ? wl3Var.q() : null;
                            if (strQ == null) {
                                strQ = "";
                            }
                            if (c24.J(strQ)) {
                                ul3VarG.close();
                                return sbVar;
                            }
                            tw1 tw1VarT = new tw1(strQ).t("mappings");
                            if (tw1VarT == null) {
                                ul3VarG.close();
                            } else {
                                Integer num = new Integer(tw1VarT.r(0, "mal_id"));
                                if (num.intValue() <= 0) {
                                    num = null;
                                }
                                Integer num2 = new Integer(tw1VarT.r(0, "anilist_id"));
                                Integer num3 = num2.intValue() > 0 ? num2 : null;
                                qb qbVar = new qb(num, num3);
                                if ((num == null && num3 == null) ? false : true) {
                                    tbVar = new tb(qbVar);
                                }
                                ul3VarG.close();
                            }
                            break;
                            e.getMessage();
                            return sbVar;
                        }
                        ul3VarG.close();
                        return tbVar;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    e.getMessage();
                    return sbVar;
                }
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                return new em3(cr.a("/api/auth/devices", this.S, o.d0));
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                cr crVar2 = cr.a;
                return new em3(cr.a("/api/profiles", this.S, o.g0));
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                cr crVar3 = cr.a;
                return new em3(cr.g("/api/auth/logout", this.S, new tw1(), o.i0));
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                cr crVar4 = cr.a;
                return new em3(cr.h0(new z5(t00.z("/api/auth/pair/status?poll=", URLEncoder.encode(this.S, "UTF-8")), o.m0)));
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                cr crVar5 = cr.a;
                return new em3(cr.h0(new fp("/api/premium/info", this.S, o.o0)));
            case 6:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                cr crVar6 = cr.a;
                return new em3(cr.a("/api/sync/history", this.S, o.t0));
            case 7:
                tk0 tk0Var8 = tk0.R;
                o56.d(obj);
                cr crVar7 = cr.a;
                return new em3(cr.a("/api/sync/resume", this.S, o.v0));
            case 8:
                tk0 tk0Var9 = tk0.R;
                o56.d(obj);
                cr crVar8 = cr.a;
                return new em3(cr.a("/api/sync/settings", this.S, fq.S));
            case 9:
                tk0 tk0Var10 = tk0.R;
                o56.d(obj);
                WebView webView = y73.d;
                if (webView == null) {
                    return null;
                }
                webView.evaluateJavascript(this.S, null);
                return pu4.a;
            default:
                tk0 tk0Var11 = tk0.R;
                o56.d(obj);
                try {
                    ConcurrentHashMap concurrentHashMap2 = v04.a;
                    InputStream inputStreamE = v04.e(this.S);
                    if (inputStreamE == null) {
                        return null;
                    }
                    try {
                        x83 x83Var = x83.a;
                        Bitmap bitmapA = x83.a(0, v46.b(inputStreamE));
                        inputStreamE.close();
                        return bitmapA;
                    } catch (Throwable th3) {
                        try {
                            throw th3;
                        } catch (Throwable th4) {
                            s66.a(inputStreamE, th3);
                            throw th4;
                        }
                    }
                } catch (Throwable unused) {
                    return null;
                }
        }
    }
}
