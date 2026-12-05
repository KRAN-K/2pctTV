package defpackage;

import android.content.Context;
import android.webkit.CookieManager;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class mg0 implements qv1 {
    public static final mg0 b = new mg0(0);
    public final /* synthetic */ int a;

    public /* synthetic */ mg0(int i) {
        this.a = i;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x019f  */
    /* JADX WARN: Code duplicated, block: B:105:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:175:0x02f2 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:247:0x0434 A[Catch: IOException -> 0x03a3, TryCatch #10 {IOException -> 0x03a3, blocks: (B:221:0x039b, B:224:0x03a6, B:232:0x03c9, B:233:0x03e4, B:240:0x0413, B:242:0x0425, B:245:0x042e, B:252:0x0443, B:254:0x0447, B:258:0x0452, B:260:0x0465, B:262:0x046f, B:263:0x0479, B:247:0x0434, B:266:0x047c, B:267:0x047f, B:234:0x03e8, B:238:0x03f7), top: B:372:0x039b, inners: #14 }] */
    /* JADX WARN: Code duplicated, block: B:375:0x018d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:392:0x01d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:? A[LOOP:1: B:111:0x01bf->B:393:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:401:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x017a  */
    /* JADX WARN: Code duplicated, block: B:91:0x017e  */
    /* JADX WARN: Code duplicated, block: B:92:0x0183  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [sl3] */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Object, sl3] */
    /* JADX WARN: Type inference failed for: r9v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.lang.Throwable] */
    @Override // defpackage.qv1
    public final ul3 intercept(pv1 pv1Var) throws Throwable {
        String strA;
        String strD;
        ?? r6;
        IOException iOException;
        ?? D;
        String cookie;
        Object objA;
        Object objA2;
        Object objA3;
        wl3 wl3Var;
        long jF;
        Object objA4;
        boolean z;
        Object obj;
        String str;
        String lowerCase;
        List list;
        Iterator it;
        int i = 1;
        ?? r9 = 0;
        String str2 = null;
        switch (this.a) {
            case 0:
                kg3 kg3Var = (kg3) pv1Var;
                gg3 gg3Var = kg3Var.a;
                synchronized (gg3Var) {
                    try {
                        if (!gg3Var.c0) {
                            throw new IllegalStateException("released");
                        }
                        if (gg3Var.b0) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (gg3Var.a0) {
                            throw new IllegalStateException("Check failed.");
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                v51 v51Var = gg3Var.X;
                xv1.c(v51Var);
                ut2 ut2Var = gg3Var.R;
                try {
                    dy dyVar = new dy(gg3Var, v51Var, v51Var.a(kg3Var.f, kg3Var.g, kg3Var.h, ut2Var.W, !xv1.a(kg3Var.e.b, "GET")).j(ut2Var, kg3Var));
                    gg3Var.Z = dyVar;
                    gg3Var.e0 = dyVar;
                    synchronized (gg3Var) {
                        gg3Var.a0 = true;
                        gg3Var.b0 = true;
                    }
                    if (gg3Var.d0) {
                        throw new IOException("Canceled");
                    }
                    return kg3.a(kg3Var, 0, dyVar, null, 0, 61).b(kg3Var.e);
                } catch (IOException e) {
                    v51Var.c(e);
                    throw new on3(e);
                } catch (on3 e2) {
                    v51Var.c(e2.S);
                    throw e2;
                }
            case 1:
                kg3 kg3Var2 = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var2.e.b();
                ck3VarB.d("User-Agent", "SuperBoxMobileApp/1.0");
                ck3VarB.d("X-App-Version", "1632");
                String str3 = c24.J("gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI") ? null : "gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI";
                if (str3 != null) {
                    ck3VarB.d("X-App-Key", str3);
                }
                String strB = wf.b();
                if (strB != null) {
                    ck3VarB.d("X-App-Integrity", strB);
                }
                if (!k24.u(kg3Var2.e.a.b(), "/api/attest", false) && (strD = ni.a.d()) != null) {
                    ck3VarB.d("X-App-Attest", strD);
                }
                cr crVar = cr.a;
                String str4 = cr.h;
                if (str4 != null) {
                    if (c24.J(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        ck3VarB.d("X-Device-Id", str4);
                    }
                }
                dk3 dk3VarB = ck3VarB.b();
                ul3 ul3VarB = kg3Var2.b(dk3VarB);
                String strD2 = ul3VarB.W.d("X-Attest-Renew");
                if (strD2 == null) {
                    strD2 = null;
                }
                if (xv1.a(strD2, "1") && (strA = dk3VarB.a("X-App-Attest")) != null) {
                    ni niVar = ni.a;
                    if (strA.equals(ni.b)) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (jCurrentTimeMillis - ni.i >= 300000) {
                            ni.i = jCurrentTimeMillis;
                            ni.b = null;
                            ni.c = 0L;
                            Context context = ni.d;
                            if (context != null) {
                                try {
                                    context.getSharedPreferences("clipbox_attest", 0).edit().remove("t").remove("e").apply();
                                } catch (Throwable th2) {
                                    o56.a(th2);
                                }
                            }
                            l46.c(ni.g, null, new li(2, i, null), 3);
                        }
                    }
                    break;
                }
                return ul3VarB;
            case 2:
                kg3 kg3Var3 = (kg3) pv1Var;
                dy dyVar2 = kg3Var3.d;
                xv1.c(dyVar2);
                gg3 gg3Var2 = (gg3) dyVar2.b;
                u51 u51Var = (u51) dyVar2.d;
                ig3 ig3Var = (ig3) dyVar2.e;
                dk3 dk3Var = kg3Var3.e;
                hk3 hk3Var = dk3Var.d;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                try {
                    try {
                        u51Var.b(dk3Var);
                        ?? C = ah.c(dk3Var.b);
                        try {
                            if (C == 0 || hk3Var == null) {
                                gg3Var2.j(dyVar2, true, false, null);
                                C = 0;
                            } else {
                                if ("100-continue".equalsIgnoreCase(dk3Var.a("Expect"))) {
                                    try {
                                        try {
                                            u51Var.h();
                                            C = dyVar2.d(true);
                                        } catch (IOException e3) {
                                            dyVar2.e(e3);
                                            throw e3;
                                        }
                                    } catch (IOException e4) {
                                        e = e4;
                                        r6 = 0;
                                        if (e instanceof zg0) {
                                            throw e;
                                        }
                                        throw e;
                                    }
                                } else {
                                    C = 0;
                                }
                                if (C == 0) {
                                    hk3 hk3Var2 = dk3Var.d;
                                    xv1.c(hk3Var2);
                                    long jA = hk3Var2.a();
                                    bg3 bg3VarA = d16.a(new s51(dyVar2, u51Var.e(dk3Var, jA), jA));
                                    hk3Var.c(bg3VarA);
                                    bg3VarA.close();
                                } else {
                                    gg3Var2.j(dyVar2, true, false, null);
                                    if (ig3Var.g == null) {
                                        i = 0;
                                    }
                                    if (i == 0) {
                                        u51Var.g().k();
                                    }
                                }
                            }
                            try {
                                u51Var.c();
                                iOException = null;
                                D = C;
                            } catch (IOException e5) {
                                dyVar2.e(e5);
                                throw e5;
                            }
                        } catch (IOException e6) {
                            e = e6;
                            r6 = C;
                            if ((e instanceof zg0) || !dyVar2.a) {
                                throw e;
                            }
                            iOException = e;
                            D = r6;
                        }
                    } catch (IOException e7) {
                        e = e7;
                        r6 = 0;
                    }
                    if (D == 0) {
                        try {
                            D = dyVar2.d(false);
                            xv1.c(D);
                        } catch (IOException e8) {
                            if (iOException == null) {
                                throw e8;
                            }
                            pa6.a(iOException, e8);
                            throw iOException;
                        }
                    }
                    D.a = dk3Var;
                    D.e = ig3Var.e;
                    D.k = jCurrentTimeMillis2;
                    D.l = System.currentTimeMillis();
                    ul3 ul3VarA = D.a();
                    int i2 = ul3VarA.U;
                    if (i2 == 100 || (102 <= i2 && i2 < 200)) {
                        sl3 sl3VarD = dyVar2.d(false);
                        xv1.c(sl3VarD);
                        sl3VarD.a = dk3Var;
                        sl3VarD.e = ig3Var.e;
                        sl3VarD.k = jCurrentTimeMillis2;
                        sl3VarD.l = System.currentTimeMillis();
                        ul3VarA = sl3VarD.a();
                        i2 = ul3VarA.U;
                    }
                    sl3 sl3VarK = ul3VarA.k();
                    try {
                        String strD3 = ul3VarA.W.d("Content-Type");
                        String str5 = strD3 == null ? null : strD3;
                        long jD = u51Var.d(ul3VarA);
                        sl3VarK.g = new lg3(str5, jD, d16.b(new t51(dyVar2, u51Var.a(ul3VarA), jD)), 0);
                        ul3 ul3VarA2 = sl3VarK.a();
                        if ("close".equalsIgnoreCase(ul3VarA2.R.a("Connection"))) {
                            u51Var.g().k();
                        } else {
                            String strD4 = ul3VarA2.W.d("Connection");
                            if (strD4 == null) {
                                strD4 = null;
                            }
                            if ("close".equalsIgnoreCase(strD4)) {
                                u51Var.g().k();
                            }
                        }
                        if (i2 == 204 || i2 == 205) {
                            wl3 wl3Var2 = ul3VarA2.X;
                            if ((wl3Var2 != null ? wl3Var2.f() : -1L) > 0) {
                                StringBuilder sb = new StringBuilder("HTTP ");
                                sb.append(i2);
                                sb.append(" had non-zero Content-Length: ");
                                wl3 wl3Var3 = ul3VarA2.X;
                                sb.append(wl3Var3 != null ? Long.valueOf(wl3Var3.f()) : null);
                                throw new ProtocolException(sb.toString());
                            }
                        }
                        return ul3VarA2;
                    } catch (IOException e9) {
                        dyVar2.e(e9);
                        throw e9;
                    }
                } catch (IOException e10) {
                    dyVar2.e(e10);
                    throw e10;
                }
            case 3:
                dk3 dk3Var2 = ((kg3) pv1Var).e;
                ck3 ck3VarB2 = dk3Var2.b();
                cq1 cq1Var = dk3Var2.a;
                String strA2 = dk3Var2.a("User-Agent");
                if (strA2 == null || c24.J(strA2)) {
                    ck3VarB2.d("User-Agent", (String) ae3.a.getValue());
                }
                for (qw2 qw2Var : ae3.c) {
                    String str6 = (String) qw2Var.R;
                    String str7 = (String) qw2Var.S;
                    String strA3 = dk3Var2.a(str6);
                    if (strA3 == null || c24.J(strA3)) {
                        ck3VarB2.d(str6, str7);
                    }
                }
                String strA4 = dk3Var2.a("Cookie");
                if ((strA4 == null || c24.J(strA4)) && (cookie = CookieManager.getInstance().getCookie(cq1Var.i)) != null) {
                    if (c24.J(cookie)) {
                        cookie = null;
                    }
                    if (cookie != null) {
                        ck3VarB2.d("Cookie", cookie);
                    }
                }
                f74 f74Var = ae3.a;
                try {
                    objA = ((kg3) pv1Var).b(ck3VarB2.b());
                    break;
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                Object obj2 = objA;
                ul3 ul3Var = (ul3) (obj2 instanceof dm3 ? null : obj2);
                if (ul3Var != null) {
                    sk1 sk1Var = ul3Var.W;
                    int i3 = ul3Var.U;
                    f74 f74Var2 = ae3.a;
                    if (i3 != 403 && i3 != 503) {
                        if (i3 != 200) {
                            return ul3Var;
                        }
                        wl3Var = ul3Var.X;
                        if (wl3Var != null) {
                            jF = wl3Var.f();
                        } else {
                            jF = -1;
                        }
                        if (jF > 4096) {
                            return ul3Var;
                        }
                        objA4 = ul3Var.n(4096L).q();
                        z = objA4 instanceof dm3;
                        obj = objA4;
                        if (z) {
                            obj = null;
                        }
                        str = (String) obj;
                        if (str != null) {
                            return ul3Var;
                        }
                        lowerCase = str.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                        list = ae3.d;
                        if (list == null) {
                        }
                        it = list.iterator();
                        while (it.hasNext()) {
                            if (c24.w(lowerCase, (String) it.next(), false)) {
                            }
                        }
                        return ul3Var;
                    }
                    String strD5 = sk1Var.d("cf-mitigated");
                    if (strD5 == null) {
                        strD5 = null;
                    }
                    if (strD5 == null) {
                        String strD6 = sk1Var.d("cf-ray");
                        if (strD6 == null) {
                            strD6 = null;
                        }
                        if (strD6 == null) {
                            if (i3 != 200) {
                                return ul3Var;
                            }
                            wl3Var = ul3Var.X;
                            if (wl3Var != null) {
                                jF = wl3Var.f();
                            } else {
                                jF = -1;
                            }
                            if (jF > 4096) {
                                return ul3Var;
                            }
                            try {
                                objA4 = ul3Var.n(4096L).q();
                                break;
                            } catch (Throwable th4) {
                                objA4 = o56.a(th4);
                            }
                            z = objA4 instanceof dm3;
                            obj = objA4;
                            if (z) {
                                obj = null;
                            }
                            str = (String) obj;
                            if (str != null) {
                                return ul3Var;
                            }
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            xv1.e(lowerCase, "toLowerCase(...)");
                            list = ae3.d;
                            if (list == null && list.isEmpty()) {
                                return ul3Var;
                            }
                            it = list.iterator();
                            while (it.hasNext()) {
                                if (c24.w(lowerCase, (String) it.next(), false)) {
                                }
                            }
                            return ul3Var;
                        }
                    }
                }
                if (!k24.n(dk3Var2.b, "GET")) {
                    if (ul3Var != null) {
                        return ul3Var;
                    }
                    Throwable thA = em3.a(obj2);
                    IOException iOException2 = thA instanceof IOException ? (IOException) thA : null;
                    if (iOException2 != null) {
                        throw iOException2;
                    }
                    throw new IOException("request failed");
                }
                if (ul3Var != null) {
                    ul3Var.close();
                }
                f74 f74Var3 = ae3.a;
                try {
                    objA2 = (String) l46.f(new xo(cq1Var.i, r9, 4));
                    break;
                } catch (Throwable th5) {
                    objA2 = o56.a(th5);
                }
                boolean z2 = objA2 instanceof dm3;
                Object obj3 = objA2;
                if (z2) {
                    obj3 = null;
                }
                String str8 = (String) obj3;
                String str9 = (str8 == null || j35.a(str8)) ? null : str8;
                if (str9 != null) {
                    k24.r(c24.m0(120, str9), '\n', ' ');
                }
                if (str9 == null || c24.J(str9)) {
                    if (ul3Var != null) {
                        return ul3Var;
                    }
                    Throwable thA2 = em3.a(obj2);
                    r9 = thA2 instanceof IOException ? (IOException) thA2 : 0;
                    if (r9 != 0) {
                        throw r9;
                    }
                    throw new IOException("request failed and browser fallback returned nothing");
                }
                f74 f74Var4 = ae3.a;
                String string = c24.p0(k24.q(k24.q(k24.q(k24.q(cd2.r("<[^>]+>", "compile(...)", str9, "", "replaceAll(...)"), "&quot;", "\"", false), "&amp;", "&", false), "&lt;", "<", false), "&gt;", ">", false)).toString();
                if (k24.u(string, "{", false) || k24.u(string, "[", false)) {
                    try {
                        new ww1(string).e();
                        objA3 = string;
                    } catch (Throwable th6) {
                        objA3 = o56.a(th6);
                    }
                    str2 = (String) (objA3 instanceof dm3 ? null : objA3);
                    break;
                }
                if (str2 == null) {
                    str2 = str9;
                }
                String str10 = str2 != str9 ? "application/json; charset=utf-8" : "text/html; charset=utf-8";
                ArrayList arrayList = new ArrayList(20);
                ed3 ed3Var = ed3.HTTP_1_1;
                Pattern pattern = tj2.d;
                return new ul3(dk3Var2, ed3Var, "OK (browser)", 200, null, new sk1((String[]) arrayList.toArray(new String[0])), l56.a(str2, ok5.c(str10)), null, null, null, 0L, 0L, null);
            case 4:
                kg3 kg3Var4 = (kg3) pv1Var;
                ck3 ck3VarB3 = kg3Var4.e.b();
                ck3VarB3.d("User-Agent", "SuperBoxMobileApp/1.0");
                ck3VarB3.d("X-App-Version", "1632");
                String strD7 = ni.a.d();
                if (strD7 != null) {
                    ck3VarB3.d("X-App-Attest", strD7);
                }
                cr crVar2 = cr.a;
                String str11 = cr.h;
                if (str11 != null) {
                    if (c24.J(str11)) {
                        str11 = null;
                    }
                    if (str11 != null) {
                        ck3VarB3.d("X-Device-Id", str11);
                    }
                }
                String str12 = c24.J("gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI") ? null : "gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI";
                if (str12 != null) {
                    ck3VarB3.d("X-App-Key", str12);
                }
                String strB2 = wf.b();
                if (strB2 != null) {
                    ck3VarB3.d("X-App-Integrity", strB2);
                }
                return kg3Var4.b(ck3VarB3.b());
            default:
                kg3 kg3Var5 = (kg3) pv1Var;
                dk3 dk3Var3 = kg3Var5.e;
                if (!k24.u(dk3Var3.a.b(), "/api/", false)) {
                    return kg3Var5.b(dk3Var3);
                }
                ck3 ck3VarB4 = dk3Var3.b();
                ck3VarB4.d("User-Agent", "SuperBoxMobileApp/1.0");
                ck3VarB4.d("X-App-Version", "1632");
                String str13 = c24.J("gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI") ? null : "gxGzrUvydXW4ztgeq3EwrE8FgfwQH1o8LTTxtbXI";
                if (str13 != null) {
                    ck3VarB4.d("X-App-Key", str13);
                }
                String strB3 = wf.b();
                if (strB3 != null) {
                    ck3VarB4.d("X-App-Integrity", strB3);
                }
                return kg3Var5.b(ck3VarB4.b());
        }
    }
}
