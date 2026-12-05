package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.as3;
import defpackage.b92;
import defpackage.c24;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.o56;
import defpackage.p66;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.rm3;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.tp0;
import defpackage.tw1;
import defpackage.u80;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.yh3;
import defpackage.z82;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class VeevExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    public static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/115.0";
    private final String name = "Veev";
    private final String mainUrl = "https://veev.to";
    private final List<String> aliasUrls = jc0.v("https://veev.to", "https://kinoger.pw", "https://poophq.com", "https://doods.to");
    private final mi3 pattern = new mi3("(?://|\\.)((?:veev|kinoger|poophq|doods)\\.(?:to|pw|com))/(?:e|d)/([0-9a-zA-Z]+)");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                return (Service) t00.j(JsoupConverterFactory.Companion, t00.g(str, "baseUrl", str), Service.class, "create(...)");
            }
        }

        @mg1
        Object getWithHeaders(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, @mk1("Origin") String str4, qj0<? super tl3<wl3>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VeevExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VeevExtractor", f = "VeevExtractor.kt", l = {54, 86}, m = "extract$suspendImpl")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VeevExtractor.extract$suspendImpl(VeevExtractor.this, null, this);
        }
    }

    private final List<List<Integer>> buildArray(String str) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayListO0 = c24.o0(str);
        int iJsInt = jsInt(((Character) arrayListO0.remove(0)).charValue());
        while (iJsInt != 0) {
            ArrayList arrayList2 = new ArrayList();
            for (int i = 0; i < iJsInt; i++) {
                arrayList2.add(0, Integer.valueOf(jsInt(((Character) arrayListO0.remove(0)).charValue())));
            }
            arrayList.add(arrayList2);
            iJsInt = jsInt(((Character) arrayListO0.remove(0)).charValue());
        }
        return arrayList;
    }

    private final String decodeUrl(String str, List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == 1) {
                str = c24.X(str).toString();
            }
            ArrayList arrayListV = c24.v(2, str);
            ArrayList arrayList = new ArrayList(kc0.B(arrayListV, 10));
            int size = arrayListV.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayListV.get(i);
                i++;
                p66.a(16);
                arrayList.add(Byte.valueOf((byte) Integer.parseInt((String) obj, 16)));
            }
            str = k24.q(new String(ic0.s0(arrayList), u80.a), "dXRmOA==", "", false);
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:57:0x0250  */
    /* JADX WARN: Code duplicated, block: B:59:0x0261  */
    /* JADX WARN: Code duplicated, block: B:61:0x0271  */
    /* JADX WARN: Code duplicated, block: B:63:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:65:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:67:0x02be  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static Object extract$suspendImpl(VeevExtractor veevExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service serviceBuild;
        String baseUrl;
        Map mapE;
        yh3 yh3Var;
        String str2;
        String strVeevDecode;
        VeevExtractor veevExtractor2;
        String str3;
        Map map;
        wl3 wl3Var;
        tw1 tw1VarT;
        VeevExtractor veevExtractor3 = veevExtractor;
        String str4 = str;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = veevExtractor3.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = veevExtractor3.new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object withHeaders = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 != 0) {
            if (i2 == 1) {
                Map map2 = (Map) anonymousClass2.L$5;
                String str5 = (String) anonymousClass2.L$4;
                serviceBuild = (Service) anonymousClass2.L$3;
                yh3Var = (yh3) anonymousClass2.L$2;
                String str6 = (String) anonymousClass2.L$1;
                VeevExtractor veevExtractor4 = (VeevExtractor) anonymousClass2.L$0;
                o56.d(withHeaders);
                baseUrl = str5;
                str4 = str6;
                mapE = map2;
                veevExtractor3 = veevExtractor4;
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) anonymousClass2.L$2;
                Map map3 = (Map) anonymousClass2.L$1;
                veevExtractor2 = (VeevExtractor) anonymousClass2.L$0;
                o56.d(withHeaders);
                map = map3;
            }
            wl3Var = (wl3) ((tl3) withHeaders).b;
            if (wl3Var != null) {
                throw new Exception("Empty JSON response from Veev");
            }
            tw1VarT = new tw1(wl3Var.q()).t("file");
            if (tw1VarT != null) {
                throw new Exception("Video removed");
            }
            if (xv1.a(tw1VarT.w("file_status", ""), "OK")) {
                throw new Exception("Video removed");
            }
            String strDecodeUrl = veevExtractor2.decodeUrl(veevExtractor2.veevDecode(tw1VarT.h("dv").f(0).k("s")), veevExtractor2.buildArray(str3).get(0));
            String strW = tw1VarT.w("file_mime_type", "");
            xv1.c(strW);
            return new Video(strDecodeUrl, null, map, veevExtractor2.toExoPlayerMimeType(strW), false, false, false, 114, null);
        }
        o56.d(withHeaders);
        b92 b92VarB = veevExtractor3.pattern.b(str4);
        if (b92VarB == null) {
            throw new Exception("Invalid Veev URL");
        }
        String str7 = (String) ((z82) b92VarB.a()).get(1);
        yh3 yh3Var2 = new yh3();
        String str8 = (String) ((z82) b92VarB.a()).get(2);
        yh3Var2.R = str8;
        String str9 = "https://" + str7 + "/e/" + ((Object) str8);
        serviceBuild = Service.Companion.build("https://" + str7);
        try {
            Provider currentProvider = UserPreferences.INSTANCE.getCurrentProvider();
            if (currentProvider == null || (baseUrl = currentProvider.getBaseUrl()) == null) {
                baseUrl = str4;
            }
        } catch (Throwable unused) {
        }
        mapE = q82.e(new qw2("User-Agent", DEFAULT_USER_AGENT), new qw2("Referer", baseUrl), new qw2("Origin", baseUrl));
        anonymousClass2.L$0 = veevExtractor3;
        anonymousClass2.L$1 = str4;
        anonymousClass2.L$2 = yh3Var2;
        anonymousClass2.L$3 = serviceBuild;
        anonymousClass2.L$4 = baseUrl;
        anonymousClass2.L$5 = mapE;
        anonymousClass2.label = 1;
        withHeaders = serviceBuild.getWithHeaders(str9, baseUrl, DEFAULT_USER_AGENT, str9, anonymousClass2);
        if (withHeaders != tk0Var) {
            yh3Var = yh3Var2;
        }
        return tk0Var;
        tl3 tl3Var = (tl3) withHeaders;
        b92 b92VarB2 = veevExtractor3.pattern.b(tl3Var.a.R.a.i);
        if (b92VarB2 != null) {
            String str10 = (String) ((z82) b92VarB2.a()).get(2);
            if (!xv1.a(str10, yh3Var.R)) {
                yh3Var.R = str10;
            }
        }
        wl3 wl3Var2 = (wl3) tl3Var.b;
        if (wl3Var2 == null) {
            throw new Exception("Empty response from Veev");
        }
        List listO = as3.o(as3.k(t00.c("[\\.\\s'](?:fc|_vvto\\[[^\\]]*)(?:['\\]]*)?\\s*[:=]\\s*['\"]([^'\"]+)", wl3Var2.q()), VeevExtractor$extract$items$1.INSTANCE));
        if (listO.isEmpty()) {
            throw new Exception("Video removed");
        }
        Iterator it = new z82(listO, 1).iterator();
        do {
            ListIterator listIterator = ((rm3) it).S;
            if (!listIterator.hasPrevious()) {
                throw new Exception("Unable to locate video");
            }
            str2 = (String) listIterator.previous();
            try {
                strVeevDecode = veevExtractor3.veevDecode(str2);
            } catch (Exception unused2) {
                strVeevDecode = str2;
            }
        } while (xv1.a(strVeevDecode, str2));
        Map mapE2 = q82.e(new qw2("op", "player_api"), new qw2("cmd", "gi"), new qw2("file_code", yh3Var.R), new qw2("r", URLEncoder.encode(baseUrl, "UTF-8")), new qw2("ch", strVeevDecode), new qw2("ie", "1"));
        String strF = sc0.f(new URL(str4).getProtocol(), "://", new URL(str4).getHost());
        ArrayList arrayList = new ArrayList(mapE2.size());
        for (Map.Entry entry : mapE2.entrySet()) {
            arrayList.add(entry.getKey() + "=" + entry.getValue());
        }
        String strF2 = sc0.f(strF, "/dl?", ic0.a0(arrayList, "&", null, null, null, 62));
        String mainUrl = veevExtractor3.getMainUrl();
        anonymousClass2.L$0 = veevExtractor3;
        anonymousClass2.L$1 = mapE;
        anonymousClass2.L$2 = strVeevDecode;
        anonymousClass2.L$3 = null;
        anonymousClass2.L$4 = null;
        anonymousClass2.L$5 = null;
        anonymousClass2.label = 2;
        withHeaders = serviceBuild.getWithHeaders(strF2, baseUrl, DEFAULT_USER_AGENT, mainUrl, anonymousClass2);
        if (withHeaders != tk0Var) {
            veevExtractor2 = veevExtractor3;
            str3 = strVeevDecode;
            map = mapE;
            wl3Var = (wl3) ((tl3) withHeaders).b;
            if (wl3Var != null) {
                throw new Exception("Empty JSON response from Veev");
            }
            tw1VarT = new tw1(wl3Var.q()).t("file");
            if (tw1VarT != null) {
                throw new Exception("Video removed");
            }
            if (xv1.a(tw1VarT.w("file_status", ""), "OK")) {
                throw new Exception("Video removed");
            }
            String strDecodeUrl2 = veevExtractor2.decodeUrl(veevExtractor2.veevDecode(tw1VarT.h("dv").f(0).k("s")), veevExtractor2.buildArray(str3).get(0));
            String strW2 = tw1VarT.w("file_mime_type", "");
            xv1.c(strW2);
            return new Video(strDecodeUrl2, null, map, veevExtractor2.toExoPlayerMimeType(strW2), false, false, false, 114, null);
        }
        return tk0Var;
    }

    private final int jsInt(char c) {
        if (Character.isDigit(c)) {
            return Integer.parseInt(String.valueOf(c));
        }
        return 0;
    }

    private final String veevDecode(String str) {
        String strValueOf;
        StringBuilder sb = new StringBuilder();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strValueOf2 = String.valueOf(str.charAt(0));
        sb.append(strValueOf2);
        String strZ = c24.z(1, str);
        int length = strZ.length();
        int i = 0;
        int i2 = 256;
        while (i < length) {
            char cCharAt = strZ.charAt(i);
            if (cCharAt < 256) {
                strValueOf = String.valueOf(cCharAt);
            } else {
                strValueOf = (String) linkedHashMap.get(Integer.valueOf(cCharAt));
                if (strValueOf == null) {
                    strValueOf = strValueOf2 + strValueOf2.charAt(0);
                }
            }
            sb.append(strValueOf);
            linkedHashMap.put(Integer.valueOf(i2), strValueOf2 + strValueOf.charAt(0));
            i2++;
            i++;
            strValueOf2 = strValueOf;
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public List<String> getAliasUrls() {
        return this.aliasUrls;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0057 A[RETURN] */
    public final String toExoPlayerMimeType(String str) {
        xv1.f(str, "<this>");
        String lowerCase = str.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1662095187:
                if (lowerCase.equals("video/webm")) {
                    return "video/x-matroska";
                }
                return "";
            case -979095690:
                return !lowerCase.equals("application/x-mpegurl") ? "" : "application/x-mpegURL";
            case -622808459:
                return !lowerCase.equals("application/vnd.apple.mpegurl") ? "" : "application/x-mpegURL";
            case 1331836736:
                return !lowerCase.equals("video/avi") ? "" : "video/x-msvideo";
            case 1331848029:
                return !lowerCase.equals("video/mp4") ? "" : "video/mp4";
            case 2039520277:
                if (lowerCase.equals("video/x-matroska")) {
                    return "video/x-matroska";
                }
                return "";
            default:
                return "";
        }
    }
}
