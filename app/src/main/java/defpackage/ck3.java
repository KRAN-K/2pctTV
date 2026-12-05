package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class ck3 {
    public cq1 a;
    public hk3 d;
    public LinkedHashMap e = new LinkedHashMap();
    public String b = "GET";
    public rk1 c = new rk1();

    public final void a(String str, String str2) {
        xv1.f(str, "name");
        xv1.f(str2, "value");
        this.c.a(str, str2);
    }

    public final dk3 b() {
        Map mapUnmodifiableMap;
        cq1 cq1Var = this.a;
        if (cq1Var == null) {
            throw new IllegalStateException("url == null");
        }
        String str = this.b;
        sk1 sk1VarE = this.c.e();
        hk3 hk3Var = this.d;
        LinkedHashMap linkedHashMap = this.e;
        byte[] bArr = kw4.a;
        xv1.f(linkedHashMap, "<this>");
        if (linkedHashMap.isEmpty()) {
            mapUnmodifiableMap = k21.R;
        } else {
            mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            xv1.e(mapUnmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
        }
        return new dk3(cq1Var, str, sk1VarE, hk3Var, mapUnmodifiableMap);
    }

    public final void c() {
        f("GET", null);
    }

    public final void d(String str, String str2) {
        xv1.f(str, "name");
        xv1.f(str2, "value");
        rk1 rk1Var = this.c;
        rk1Var.getClass();
        zc6.a(str);
        zc6.b(str2, str);
        rk1Var.j(str);
        rk1Var.c(str, str2);
    }

    public final void e(sk1 sk1Var) {
        xv1.f(sk1Var, "headers");
        this.c = sk1Var.f();
    }

    public final void f(String str, hk3 hk3Var) {
        xv1.f(str, "method");
        if (str.length() <= 0) {
            throw new IllegalArgumentException("method.isEmpty() == true");
        }
        if (hk3Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                throw new IllegalArgumentException(cd2.p("method ", str, " must have a request body.").toString());
            }
        } else if (!ah.c(str)) {
            throw new IllegalArgumentException(cd2.p("method ", str, " must not have a request body.").toString());
        }
        this.b = str;
        this.d = hk3Var;
    }

    public final void g(Class cls, Object obj) {
        xv1.f(cls, "type");
        if (obj == null) {
            this.e.remove(cls);
            return;
        }
        if (this.e.isEmpty()) {
            this.e = new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = this.e;
        Object objCast = cls.cast(obj);
        xv1.c(objCast);
        linkedHashMap.put(cls, objCast);
    }

    public final void h(String str) {
        xv1.f(str, "url");
        if (k24.u(str, "ws:", true)) {
            String strSubstring = str.substring(3);
            xv1.e(strSubstring, "this as java.lang.String).substring(startIndex)");
            str = "http:".concat(strSubstring);
        } else if (k24.u(str, "wss:", true)) {
            String strSubstring2 = str.substring(4);
            xv1.e(strSubstring2, "this as java.lang.String).substring(startIndex)");
            str = "https:".concat(strSubstring2);
        }
        xv1.f(str, "<this>");
        bq1 bq1Var = new bq1();
        bq1Var.f(null, str);
        this.a = bq1Var.c();
    }
}
