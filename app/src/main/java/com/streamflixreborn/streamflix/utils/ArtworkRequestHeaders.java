package com.streamflixreborn.streamflix.utils;

import android.util.Base64;
import defpackage.as3;
import defpackage.bq1;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cq1;
import defpackage.df1;
import defpackage.dm3;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.k21;
import defpackage.k24;
import defpackage.ma1;
import defpackage.na1;
import defpackage.o56;
import defpackage.q82;
import defpackage.qw2;
import defpackage.tw1;
import defpackage.u02;
import defpackage.u80;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ArtworkRequestHeaders {
    private static final String FRAGMENT_KEY = "sf_headers";
    public static final ArtworkRequestHeaders INSTANCE = new ArtworkRequestHeaders();

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.ArtworkRequestHeaders$headersFor$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass1 extends u02 implements df1 {
        final /* synthetic */ tw1 $json;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(tw1 tw1Var) {
            super(1);
            this.$json = tw1Var;
        }

        @Override // defpackage.df1
        public final qw2 invoke(String str) {
            String strW = this.$json.w(str, "");
            xv1.c(strW);
            if (c24.J(strW)) {
                strW = null;
            }
            if (strW != null) {
                return new qw2(str, strW);
            }
            return null;
        }
    }

    private ArtworkRequestHeaders() {
    }

    private final String headerPayload(cq1 cq1Var) {
        Object next;
        String str = cq1Var.h;
        if (str != null) {
            Iterator it = c24.a0(str, new String[]{"&"}, 0, 6).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!k24.u((String) next, "sf_headers=", false));
            String str2 = (String) next;
            if (str2 != null) {
                String strF0 = c24.f0(str2, "=", str2);
                if (!c24.J(strF0)) {
                    return strF0;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ String withHeaders$default(ArtworkRequestHeaders artworkRequestHeaders, String str, String str2, String str3, String str4, String str5, String str6, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 8) != 0) {
            str4 = null;
        }
        if ((i & 16) != 0) {
            str5 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        return artworkRequestHeaders.withHeaders(str, str2, str3, str4, str5, str6);
    }

    public final Map<String, String> headersFor(cq1 cq1Var) {
        Object objA;
        Object objA2;
        xv1.f(cq1Var, "url");
        String strHeaderPayload = headerPayload(cq1Var);
        if (strHeaderPayload != null) {
            try {
                byte[] bArrDecode = Base64.decode(strHeaderPayload, 10);
                xv1.e(bArrDecode, "decode(...)");
                objA = new String(bArrDecode, u80.a);
            } catch (Throwable th) {
                objA = o56.a(th);
            }
            if (objA instanceof dm3) {
                objA = null;
            }
            String str = (String) objA;
            if (str != null) {
                try {
                    objA2 = new tw1(str);
                } catch (Throwable th2) {
                    objA2 = o56.a(th2);
                }
                tw1 tw1Var = (tw1) (objA2 instanceof dm3 ? null : objA2);
                if (tw1Var != null) {
                    Iterator itN = tw1Var.n();
                    xv1.e(itN, "keys(...)");
                    na1 na1VarL = as3.l(as3.b(itN), new AnonymousClass1(tw1Var));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    ma1 ma1Var = new ma1(na1VarL);
                    while (ma1Var.hasNext()) {
                        qw2 qw2Var = (qw2) ma1Var.next();
                        linkedHashMap.put(qw2Var.R, qw2Var.S);
                    }
                    return q82.g(linkedHashMap);
                }
            }
        }
        return k21.R;
    }

    public final cq1 stripHeaders(cq1 cq1Var) {
        xv1.f(cq1Var, "url");
        String str = cq1Var.h;
        if (str == null) {
            return cq1Var;
        }
        List listA0 = c24.a0(str, new String[]{"&"}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (!k24.u((String) obj, "sf_headers=", false)) {
                arrayList.add(obj);
            }
        }
        String strA0 = ic0.a0(arrayList, "&", null, null, null, 62);
        if (c24.J(strA0)) {
            strA0 = null;
        }
        bq1 bq1VarF = cq1Var.f();
        bq1VarF.h = strA0 != null ? hl0.z(0, 0, 187, strA0, "") : null;
        return bq1VarF.c();
    }

    public final String withHeaders(String str, String str2, String str3, String str4, String str5, String str6) {
        if (str != null) {
            if (c24.J(str)) {
                str = null;
            }
            if (str != null) {
                tw1 tw1Var = new tw1();
                if (str2 != null) {
                    if (c24.J(str2)) {
                        str2 = null;
                    }
                    if (str2 != null) {
                        tw1Var.y(str2, "Referer");
                    }
                }
                if (str3 != null) {
                    if (c24.J(str3)) {
                        str3 = null;
                    }
                    if (str3 != null) {
                        tw1Var.y(str3, "Origin");
                    }
                }
                if (str4 != null) {
                    if (c24.J(str4)) {
                        str4 = null;
                    }
                    if (str4 != null) {
                        tw1Var.y(str4, "User-Agent");
                    }
                }
                if (str5 != null) {
                    if (c24.J(str5)) {
                        str5 = null;
                    }
                    if (str5 != null) {
                        tw1Var.y(str5, "Accept");
                    }
                }
                if (str6 != null) {
                    if (c24.J(str6)) {
                        str6 = null;
                    }
                    if (str6 != null) {
                        tw1Var.y(str6, "Cookie");
                    }
                }
                if (tw1Var.a.size() == 0) {
                    return str;
                }
                String string = tw1Var.toString();
                xv1.e(string, "toString(...)");
                byte[] bytes = string.getBytes(u80.a);
                xv1.e(bytes, "getBytes(...)");
                return cd2.q(str, c24.w(str, "#", false) ? "&" : "#", "sf_headers=", Base64.encodeToString(bytes, 10));
            }
        }
        return null;
    }
}
