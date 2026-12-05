package defpackage;

import java.io.IOException;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class nn1 {
    public static final nk1[] a;
    public static final Map b;

    static {
        nk1 nk1Var = new nk1(nk1.i, "");
        uy uyVar = nk1.f;
        nk1 nk1Var2 = new nk1(uyVar, "GET");
        nk1 nk1Var3 = new nk1(uyVar, "POST");
        uy uyVar2 = nk1.g;
        nk1 nk1Var4 = new nk1(uyVar2, "/");
        nk1 nk1Var5 = new nk1(uyVar2, "/index.html");
        uy uyVar3 = nk1.h;
        nk1 nk1Var6 = new nk1(uyVar3, "http");
        nk1 nk1Var7 = new nk1(uyVar3, "https");
        uy uyVar4 = nk1.e;
        nk1[] nk1VarArr = {nk1Var, nk1Var2, nk1Var3, nk1Var4, nk1Var5, nk1Var6, nk1Var7, new nk1(uyVar4, "200"), new nk1(uyVar4, "204"), new nk1(uyVar4, "206"), new nk1(uyVar4, "304"), new nk1(uyVar4, "400"), new nk1(uyVar4, "404"), new nk1(uyVar4, "500"), new nk1("accept-charset", ""), new nk1("accept-encoding", "gzip, deflate"), new nk1("accept-language", ""), new nk1("accept-ranges", ""), new nk1("accept", ""), new nk1("access-control-allow-origin", ""), new nk1("age", ""), new nk1("allow", ""), new nk1("authorization", ""), new nk1("cache-control", ""), new nk1("content-disposition", ""), new nk1("content-encoding", ""), new nk1("content-language", ""), new nk1("content-length", ""), new nk1("content-location", ""), new nk1("content-range", ""), new nk1("content-type", ""), new nk1("cookie", ""), new nk1("date", ""), new nk1("etag", ""), new nk1("expect", ""), new nk1("expires", ""), new nk1("from", ""), new nk1("host", ""), new nk1("if-match", ""), new nk1("if-modified-since", ""), new nk1("if-none-match", ""), new nk1("if-range", ""), new nk1("if-unmodified-since", ""), new nk1("last-modified", ""), new nk1("link", ""), new nk1("location", ""), new nk1("max-forwards", ""), new nk1("proxy-authenticate", ""), new nk1("proxy-authorization", ""), new nk1("range", ""), new nk1("referer", ""), new nk1("refresh", ""), new nk1("retry-after", ""), new nk1("server", ""), new nk1("set-cookie", ""), new nk1("strict-transport-security", ""), new nk1("transfer-encoding", ""), new nk1("user-agent", ""), new nk1("vary", ""), new nk1("via", ""), new nk1("www-authenticate", "")};
        a = nk1VarArr;
        LinkedHashMap linkedHashMap = new LinkedHashMap(61);
        for (int i = 0; i < 61; i++) {
            if (!linkedHashMap.containsKey(nk1VarArr[i].a)) {
                linkedHashMap.put(nk1VarArr[i].a, Integer.valueOf(i));
            }
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        xv1.e(mapUnmodifiableMap, "unmodifiableMap(result)");
        b = mapUnmodifiableMap;
    }

    public static void a(uy uyVar) throws IOException {
        xv1.f(uyVar, "name");
        int iC = uyVar.c();
        for (int i = 0; i < iC; i++) {
            byte bF = uyVar.f(i);
            if (65 <= bF && bF < 91) {
                throw new IOException("PROTOCOL_ERROR response malformed: mixed case name: ".concat(uyVar.k()));
            }
        }
    }
}
