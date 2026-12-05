package com.streamflixreborn.streamflix.utils;

import android.webkit.CookieManager;
import defpackage.ae3;
import defpackage.ah0;
import defpackage.bh0;
import defpackage.c24;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.df1;
import defpackage.di5;
import defpackage.dk3;
import defpackage.j21;
import defpackage.jc0;
import defpackage.kc4;
import defpackage.kg3;
import defpackage.kw4;
import defpackage.pv1;
import defpackage.qv1;
import defpackage.t76;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wp1;
import defpackage.x12;
import defpackage.xv1;
import defpackage.xw0;
import defpackage.yj0;
import defpackage.zj0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class NetworkClient {
    private static final String TAG = "Cine24hBypass";
    public static final String USER_AGENT = "Mozilla/5.0 (Linux; Android 13; Pixel 7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/116.0.0.0 Mobile Safari/537.36";
    public static final NetworkClient INSTANCE = new NetworkClient();
    private static final x12 cookieManager$delegate = di5.e(NetworkClient$cookieManager$2.INSTANCE);
    private static final zj0 cookieJar = new zj0() { // from class: com.streamflixreborn.streamflix.utils.NetworkClient$cookieJar$1
        @Override // defpackage.zj0
        public List<yj0> loadForRequest(cq1 cq1Var) {
            xv1.f(cq1Var, "url");
            String cookie = NetworkClient.INSTANCE.getCookieManager().getCookie(cq1Var.i);
            if (cookie == null) {
                return j21.R;
            }
            List<String> listA0 = c24.a0(cookie, new String[]{";"}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (String str : listA0) {
                Pattern pattern = yj0.j;
                yj0 yj0VarE = t76.e(cq1Var, c24.p0(str).toString());
                if (yj0VarE != null) {
                    arrayList.add(yj0VarE);
                }
            }
            return arrayList;
        }

        @Override // defpackage.zj0
        public void saveFromResponse(cq1 cq1Var, List<yj0> list) {
            xv1.f(cq1Var, "url");
            xv1.f(list, "cookies");
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                NetworkClient.INSTANCE.getCookieManager().setCookie(cq1Var.i, ((yj0) it.next()).toString());
            }
            NetworkClient.INSTANCE.getCookieManager().flush();
        }
    };
    private static final x12 loggingInterceptor$delegate = di5.e(NetworkClient$loggingInterceptor$2.INSTANCE);
    private static final x12 default$delegate = di5.e(NetworkClient$default$2.INSTANCE);
    private static final x12 systemDns$delegate = di5.e(NetworkClient$systemDns$2.INSTANCE);
    private static final x12 noRedirects$delegate = di5.e(NetworkClient$noRedirects$2.INSTANCE);
    private static final x12 trustAll$delegate = di5.e(NetworkClient$trustAll$2.INSTANCE);

    private NetworkClient() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ut2 buildClient(xw0 xw0Var, df1 df1Var) {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.utils.NetworkClient$buildClient$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                dk3 dk3Var = kg3Var.e;
                ck3 ck3VarB = dk3Var.b();
                boolean z = xv1.a(dk3Var.a("Sec-Fetch-Mode"), "cors") || xv1.a(dk3Var.a("Sec-Fetch-Dest"), "empty");
                if (dk3Var.a("User-Agent") == null) {
                    ck3VarB.d("User-Agent", NetworkClient.USER_AGENT);
                }
                if (dk3Var.a("Accept") == null) {
                    ck3VarB.d("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8");
                }
                if (dk3Var.a("Accept-Language") == null) {
                    ck3VarB.d("Accept-Language", "it-IT,it;q=0.9,en-US;q=0.8,en;q=0.7");
                }
                if (!z && dk3Var.a("Sec-Fetch-Dest") == null) {
                    ck3VarB.d("Sec-Fetch-Dest", "document");
                }
                if (!z && dk3Var.a("Sec-Fetch-Mode") == null) {
                    ck3VarB.d("Sec-Fetch-Mode", "navigate");
                }
                if (!z && dk3Var.a("Sec-Fetch-Site") == null) {
                    ck3VarB.d("Sec-Fetch-Site", "none");
                }
                if (!z && dk3Var.a("Upgrade-Insecure-Requests") == null) {
                    ck3VarB.d("Upgrade-Insecure-Requests", "1");
                }
                return kg3Var.b(ck3VarB.b());
            }
        });
        zj0 zj0Var = cookieJar;
        xv1.f(zj0Var, "cookieJar");
        tt2VarA.j = zj0Var;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(30L, timeUnit);
        tt2VarA.e(30L, timeUnit);
        tt2VarA.c(xw0Var);
        ah0 ah0Var = new ah0(bh0.e);
        ah0Var.d(kc4.TLS_1_3, kc4.TLS_1_2, kc4.TLS_1_1, kc4.TLS_1_0);
        List listV = jc0.v(ah0Var.a(), bh0.f, bh0.g);
        if (!listV.equals(tt2VarA.r)) {
            tt2VarA.B = null;
        }
        tt2VarA.r = kw4.w(listV);
        if (df1Var != null) {
            df1Var.invoke(tt2VarA);
        }
        return new ut2(tt2VarA);
    }

    public static /* synthetic */ ut2 buildClient$default(NetworkClient networkClient, xw0 xw0Var, df1 df1Var, int i, Object obj) {
        if ((i & 2) != 0) {
            df1Var = null;
        }
        return networkClient.buildClient(xw0Var, df1Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CookieManager getCookieManager() {
        return (CookieManager) cookieManager$delegate.getValue();
    }

    private final wp1 getLoggingInterceptor() {
        return (wp1) loggingInterceptor$delegate.getValue();
    }

    public final zj0 getCookieJar() {
        return cookieJar;
    }

    public final ut2 getDefault() {
        return (ut2) default$delegate.getValue();
    }

    public final ut2 getNoRedirects() {
        return (ut2) noRedirects$delegate.getValue();
    }

    public final ut2 getSystemDns() {
        return (ut2) systemDns$delegate.getValue();
    }

    public final ut2 getTrustAll() {
        return (ut2) trustAll$delegate.getValue();
    }
}
