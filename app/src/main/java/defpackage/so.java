package defpackage;

import android.os.Build;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class so extends v54 implements rf1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ String S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ so(int i, String str, String str2, qj0 qj0Var) {
        super(2, qj0Var);
        this.R = i;
        this.S = str;
        this.T = str2;
    }

    @Override // defpackage.nr
    public final qj0 create(Object obj, qj0 qj0Var) {
        switch (this.R) {
            case 0:
                return new so(0, this.S, this.T, qj0Var);
            case 1:
                return new so(1, this.S, this.T, qj0Var);
            case 2:
                return new so(2, this.S, this.T, qj0Var);
            case 3:
                return new so(3, this.S, this.T, qj0Var);
            case 4:
                return new so(4, this.S, this.T, qj0Var);
            case 5:
                return new so(5, this.S, this.T, qj0Var);
            case 6:
                return new so(6, this.S, this.T, qj0Var);
            case 7:
                return new so(7, this.S, this.T, qj0Var);
            case 8:
                return new so(8, this.S, this.T, qj0Var);
            case 9:
                return new so(9, this.S, this.T, qj0Var);
            case 10:
                return new so(10, this.S, this.T, qj0Var);
            case 11:
                return new so(11, this.S, this.T, qj0Var);
            case 12:
                return new so(12, this.S, this.T, qj0Var);
            case 13:
                return new so(13, this.S, this.T, qj0Var);
            default:
                return new so(14, this.S, this.T, qj0Var);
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
            case 10:
                break;
            case 11:
                break;
            case 12:
                break;
            case 13:
                break;
        }
        return ((so) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
    }

    @Override // defpackage.nr
    public final Object invokeSuspend(Object obj) {
        boolean zF = false;
        String strZ = "";
        switch (this.R) {
            case 0:
                tk0 tk0Var = tk0.R;
                o56.d(obj);
                cr crVar = cr.a;
                return new em3(cr.f("/api/auth/username", this.S, cr.c(new qw2("username", this.T)), o.Z));
            case 1:
                tk0 tk0Var2 = tk0.R;
                o56.d(obj);
                cr crVar2 = cr.a;
                return new em3(cr.h0(new vo("/api/auth/account", this.S, cr.c(new qw2("password", this.T)), o.b0, 0)));
            case 2:
                tk0 tk0Var3 = tk0.R;
                o56.d(obj);
                cr crVar3 = cr.a;
                String str = this.S;
                tw1 tw1Var = new tw1();
                tw1Var.y(this.T, "currentPassword");
                return new em3(cr.g("/api/auth/recovery-code", str, tw1Var, o.e0));
            case 3:
                tk0 tk0Var4 = tk0.R;
                o56.d(obj);
                cr crVar4 = cr.a;
                String str2 = this.S;
                tw1 tw1Var2 = new tw1();
                tw1Var2.y(this.T, "code");
                return new em3(cr.g("/api/auth/pair/lookup", str2, tw1Var2, o.k0));
            case 4:
                tk0 tk0Var5 = tk0.R;
                o56.d(obj);
                String languageTag = Locale.getDefault().toLanguageTag();
                cr crVar5 = cr.a;
                String str3 = this.S;
                tw1 tw1Var3 = new tw1();
                tw1Var3.y(this.T, "tier");
                tw1Var3.y(languageTag, "lang");
                return new em3(cr.g("/api/premium/checkout", str3, tw1Var3, o.n0));
            case 5:
                tk0 tk0Var6 = tk0.R;
                o56.d(obj);
                cr crVar6 = cr.a;
                return new em3(cr.a(t00.z("/api/premium/lightning-invoice?invoice=", URLEncoder.encode(this.S, "UTF-8")), this.T, o.p0));
            case 6:
                tk0 tk0Var7 = tk0.R;
                o56.d(obj);
                cr crVar7 = cr.a;
                return new em3(cr.a(t00.z("/api/premium/onchain-address?invoice=", URLEncoder.encode(this.S, "UTF-8")), this.T, o.q0));
            case 7:
                tk0 tk0Var8 = tk0.R;
                o56.d(obj);
                String str4 = this.S;
                if (str4 != null && !c24.J(str4)) {
                    strZ = t00.z("?invoice=", URLEncoder.encode(str4, "UTF-8"));
                }
                cr crVar8 = cr.a;
                return new em3(cr.a(t00.z("/api/premium/status", strZ), this.T, o.r0));
            case 8:
                tk0 tk0Var9 = tk0.R;
                o56.d(obj);
                cr crVar9 = cr.a;
                return new em3(cr.a(this.S, this.T, o.u0));
            case 9:
                tk0 tk0Var10 = tk0.R;
                o56.d(obj);
                cr crVar10 = cr.a;
                String str5 = this.S;
                tw1 tw1Var4 = new tw1();
                tw1Var4.y(this.T, "lnurl");
                return new em3(cr.g("/api/premium/lnurl", str5, tw1Var4, fq.b0));
            case 10:
                tk0 tk0Var11 = tk0.R;
                o56.d(obj);
                cr crVar11 = cr.a;
                String str6 = this.S;
                tw1 tw1Var5 = new tw1();
                tw1Var5.y(this.T, "pin");
                return new em3(cr.h0(new vo("/api/profiles/pin", str6, tw1Var5, fq.f0, 2)));
            case 11:
                tk0 tk0Var12 = tk0.R;
                o56.d(obj);
                cr crVar12 = cr.a;
                String str7 = this.S;
                tw1 tw1Var6 = new tw1();
                tw1Var6.y(this.T, "displayName");
                return new em3(cr.f("/api/auth/display-name", str7, tw1Var6, fq.g0));
            case 12:
                tk0 tk0Var13 = tk0.R;
                o56.d(obj);
                cr crVar13 = cr.a;
                String str8 = this.S;
                tw1 tw1Var7 = new tw1();
                String str9 = this.T;
                tw1Var7.y(str9 != null ? str9 : "", "avatar");
                return new em3(cr.f("/api/auth/avatar", str8, tw1Var7, fq.i0));
            case 13:
                tk0 tk0Var14 = tk0.R;
                o56.d(obj);
                try {
                    String str10 = Build.MANUFACTURER + " " + Build.MODEL + " (Android " + Build.VERSION.RELEASE + ")";
                    tw1 tw1Var8 = new tw1();
                    String str11 = this.S;
                    String str12 = this.T;
                    tw1Var8.y(c24.p0(str11).toString(), "report");
                    tw1Var8.y(str10, "device");
                    tw1Var8.y("v1.6.3.2", "version");
                    tw1Var8.y(c24.m0(120, str12), "contact");
                    ck3 ck3Var = new ck3();
                    cr crVar14 = cr.a;
                    String strC = kn1.a.c();
                    if (strC == null) {
                        strC = cr.e;
                    }
                    ck3Var.h(strC + "/api/bug-report");
                    String string = tw1Var8.toString();
                    xv1.e(string, "toString(...)");
                    Pattern pattern = tj2.d;
                    ck3Var.f("POST", im0.n(string, ok5.a("application/json; charset=utf-8")));
                    zF = tx.a.b(ck3Var.b()).g().f();
                    break;
                } catch (Throwable unused) {
                }
                return Boolean.valueOf(zF);
            default:
                tk0 tk0Var15 = tk0.R;
                o56.d(obj);
                String lowerCase = c24.j0(this.S, '-').toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                String str13 = this.T;
                if (c24.J(str13) || c24.J(lowerCase) || lowerCase.equals(TranslateLanguage.ENGLISH)) {
                    return str13;
                }
                String strConcat = "https://translate.googleapis.com/translate_a/t?client=gtx&format=text&sl=auto&tl=".concat(lowerCase);
                String strZ2 = t00.z("q=", URLEncoder.encode(str13, "UTF-8"));
                ck3 ck3Var2 = new ck3();
                ck3Var2.h(strConcat);
                Pattern pattern2 = tj2.d;
                ck3Var2.f("POST", im0.n(strZ2, ok5.a("application/x-www-form-urlencoded")));
                ck3Var2.d("User-Agent", "Mozilla/5.0");
                dk3 dk3VarB = ck3Var2.b();
                try {
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    ul3 ul3VarG = v04.c().b(dk3VarB).g();
                    try {
                        wl3 wl3Var = ul3VarG.X;
                        String strQ = wl3Var != null ? wl3Var.q() : null;
                        if (ul3VarG.f() && strQ != null && !c24.J(strQ)) {
                            rw1 rw1Var = new rw1(strQ);
                            ArrayList arrayList = rw1Var.R;
                            Object objH = rw1Var.h(0);
                            if (objH instanceof String) {
                                String strA0 = arrayList.size() == 1 ? (String) objH : ic0.a0(q46.h(0, arrayList.size()), "", null, null, new c44(rw1Var, 1), 30);
                                ul3VarG.close();
                                return strA0;
                            }
                            if (objH instanceof rw1) {
                                String strK = ((rw1) objH).k(0, "");
                                xv1.e(strK, "optString(...)");
                                ul3VarG.close();
                                return strK;
                            }
                        }
                        ul3VarG.close();
                        return str13;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused2) {
                    return str13;
                }
        }
    }
}
