package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import android.util.Log;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.TMDb3;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.df1;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jj;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ls3;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.p66;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.s66;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk1;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u02;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;
import defpackage.zc6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VixcloudExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final ut2 client;
    private static final Map<String, VixcloudExtractorService> retrofitCache;
    private String customReferer;
    private final String mainUrl;
    private final String name;
    private final String preferredLanguage;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final VixcloudExtractorService getService(String str) {
            Map map = VixcloudExtractor.retrofitCache;
            Object obj = map.get(str);
            if (obj == null) {
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.D(VixcloudExtractor.client);
                Object objB = r74VarF.z().b(VixcloudExtractorService.class);
                xv1.e(objB, "create(...)");
                obj = (VixcloudExtractorService) objB;
                map.put(str, obj);
            }
            return (VixcloudExtractorService) obj;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface VixcloudExtractorService {

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class WindowParams {

            @ls3("expires")
            private final String expires;

            @ls3("token")
            private final String token;

            public WindowParams(String str, String str2) {
                this.token = str;
                this.expires = str2;
            }

            public static /* synthetic */ WindowParams copy$default(WindowParams windowParams, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = windowParams.token;
                }
                if ((i & 2) != 0) {
                    str2 = windowParams.expires;
                }
                return windowParams.copy(str, str2);
            }

            public final String component1() {
                return this.token;
            }

            public final String component2() {
                return this.expires;
            }

            public final WindowParams copy(String str, String str2) {
                return new WindowParams(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof WindowParams)) {
                    return false;
                }
                WindowParams windowParams = (WindowParams) obj;
                return xv1.a(this.token, windowParams.token) && xv1.a(this.expires, windowParams.expires);
            }

            public final String getExpires() {
                return this.expires;
            }

            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                String str = this.token;
                int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                String str2 = this.expires;
                return iHashCode + (str2 != null ? str2.hashCode() : 0);
            }

            public String toString() {
                return cd2.B("WindowParams(token=", this.token, ", expires=", this.expires, ")");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class WindowVideo {

            @ls3("filename")
            private final String filename;

            @ls3(TranslateLanguage.INDONESIAN)
            private final int id;

            public WindowVideo(int i, String str) {
                xv1.f(str, "filename");
                this.id = i;
                this.filename = str;
            }

            public static /* synthetic */ WindowVideo copy$default(WindowVideo windowVideo, int i, String str, int i2, Object obj) {
                if ((i2 & 1) != 0) {
                    i = windowVideo.id;
                }
                if ((i2 & 2) != 0) {
                    str = windowVideo.filename;
                }
                return windowVideo.copy(i, str);
            }

            public final int component1() {
                return this.id;
            }

            public final String component2() {
                return this.filename;
            }

            public final WindowVideo copy(int i, String str) {
                xv1.f(str, "filename");
                return new WindowVideo(i, str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof WindowVideo)) {
                    return false;
                }
                WindowVideo windowVideo = (WindowVideo) obj;
                return this.id == windowVideo.id && xv1.a(this.filename, windowVideo.filename);
            }

            public final String getFilename() {
                return this.filename;
            }

            public final int getId() {
                return this.id;
            }

            public int hashCode() {
                return this.filename.hashCode() + (Integer.hashCode(this.id) * 31);
            }

            public String toString() {
                return "WindowVideo(id=" + this.id + ", filename=" + this.filename + ")";
            }
        }

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/150.0.0.0 Safari/537.36", "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7", "Accept-Language: it-IT,it;q=0.9,en-US;q=0.8,en;q=0.7"})
        @mg1
        Object getSource(@qv4 String str, @mk1("Referer") String str2, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VixcloudExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VixcloudExtractor", f = "VixcloudExtractor.kt", l = {85}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VixcloudExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VixcloudExtractor$sanitizeJsonKeysAndQuotes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C00151 extends u02 implements df1 {
        public static final C00151 INSTANCE = new C00151();

        public C00151() {
            super(1);
        }

        @Override // defpackage.df1
        public final CharSequence invoke(y82 y82Var) {
            xv1.f(y82Var, "matchResult");
            return "\"" + ((z82) ((b92) y82Var).a()).get(1) + "\":";
        }
    }

    static {
        tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(15L, timeUnit);
        tt2VarA.b(10L, timeUnit);
        client = new ut2(tt2VarA);
        retrofitCache = new LinkedHashMap();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VixcloudExtractor() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    private final String removeTrailingCommaFromJsonObjectString(String str) {
        String string = c24.p0(str).toString();
        int iL = c24.L(string, '}', 0, 6);
        if (iL <= 0 || !k24.u(string, "{", false)) {
            return str;
        }
        int i = iL - 1;
        while (i >= 0 && p66.d(string.charAt(i))) {
            i--;
        }
        if (i < 0 || string.charAt(i) != ',') {
            return str;
        }
        String strM0 = c24.m0(i, string);
        String strSubstring = string.substring(i + 1);
        xv1.e(strSubstring, "substring(...)");
        return strM0.concat(strSubstring);
    }

    private final String sanitizeJsonKeysAndQuotes(String str) {
        return new mi3("(\\b(?:id|filename|token|expires|asn)\\b)\\s*:").f(k24.q(str, "'", "\"", false), C00151.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:182:0x04f5  */
    /* JADX WARN: Code duplicated, block: B:226:0x05dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        cq1 cq1VarC;
        String str2;
        Object obj;
        VixcloudExtractor vixcloudExtractor;
        cq1 cq1Var;
        Exception e;
        String strP;
        cq1 cq1Var2;
        cq1 cq1VarC2;
        String str3;
        wl3 wl3Var;
        cq1 cq1VarJ;
        String str4;
        String str5;
        String str6;
        boolean z;
        String str7 = str;
        String str8 = "forced";
        String str9 = "#";
        String str10 = "value";
        int iY = hl0.y(2);
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object obj2 = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        String str11 = "";
        if (i2 == 0) {
            o56.d(obj2);
            xv1.f(str7, "<this>");
            try {
                bq1 bq1Var = new bq1();
                bq1Var.f(null, str7);
                cq1VarC = bq1Var.c();
            } catch (IllegalArgumentException unused) {
                cq1VarC = null;
            }
            if (cq1VarC == null) {
                throw new Exception("Invalid Vixcloud link");
            }
            String strQ = cd2.q(cq1VarC.a, "://", cq1VarC.d, "/");
            String str12 = this.customReferer;
            if (str12 == null) {
                str12 = strQ;
            }
            VixcloudExtractorService service = Companion.getService(strQ);
            try {
                String strB = cq1VarC.b();
                String str13 = cq1VarC.d() != null ? "?" + cq1VarC.d() : "";
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = str7;
                anonymousClass1.L$2 = cq1VarC;
                anonymousClass1.L$3 = strQ;
                anonymousClass1.label = 1;
                Object source = service.getSource(strB + str13, str12, anonymousClass1);
                if (source == tk0Var) {
                    return tk0Var;
                }
                str2 = strQ;
                obj = source;
                vixcloudExtractor = this;
                cq1Var = cq1VarC;
            } catch (Exception e2) {
                e = e2;
                Log.e("VixcloudDebug", "Failed to get source from " + str7 + ": " + e.getMessage());
                throw e;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str14 = (String) anonymousClass1.L$3;
            cq1Var = (cq1) anonymousClass1.L$2;
            String str15 = (String) anonymousClass1.L$1;
            vixcloudExtractor = (VixcloudExtractor) anonymousClass1.L$0;
            try {
                o56.d(obj2);
                obj = obj2;
                str9 = "#";
                str10 = "value";
                str2 = str14;
                str7 = str15;
            } catch (Exception e3) {
                e = e3;
                str7 = str15;
                Log.e("VixcloudDebug", "Failed to get source from " + str7 + ": " + e.getMessage());
                throw e;
            }
        }
        c11 c11VarB0 = ((bx0) obj).e0().b0("script");
        String strR = c11VarB0 != null ? c11VarB0.R() : null;
        if (strR == null) {
            strR = "";
        }
        String string = c24.p0(c24.i0(c24.f0(strR, "window.video = ", ""), ";", "")).toString();
        if (string.length() == 0) {
            string = c24.p0(c24.i0(c24.f0(strR, "window.video=", ""), ";", "")).toString();
        }
        if (string.length() > 0) {
            string = vixcloudExtractor.removeTrailingCommaFromJsonObjectString(vixcloudExtractor.sanitizeJsonKeysAndQuotes(string));
            if (!k24.u(string, "{", false) && c24.w(string, ":", false)) {
                string = "{".concat(string);
            }
            if (!k24.m(string, "}", false) && c24.w(string, ":", false)) {
                string = string.concat("}");
            }
        } else {
            Log.e("VixcloudDebug", "Could not find window.video in script");
        }
        String string2 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "params: {", ""), "},", "")).toString();
        String strF0 = c24.f0(strR, "token: \"", "");
        String str16 = "\"";
        String strI0 = c24.i0(strF0, "\"", strF0);
        String strF1 = c24.f0(strR, "expires: \"", "");
        String strI1 = c24.i0(strF1, "\"", strF1);
        if (string2.length() > 0) {
            String string3 = c24.p0(vixcloudExtractor.sanitizeJsonKeysAndQuotes(string2)).toString();
            if (k24.m(string3, ",", false)) {
                string3 = c24.p0(c24.A(1, string3)).toString();
            }
            strP = cd2.p("{", string3, "}");
        } else {
            strP = "{}";
        }
        boolean zW = c24.w(c24.i0(c24.f0(strR, "url:", ""), ",", ""), "b=1", false);
        jj jjVar = new jj();
        VixcloudExtractorService.WindowVideo windowVideo = (VixcloudExtractorService.WindowVideo) jjVar.d(VixcloudExtractorService.WindowVideo.class, string);
        VixcloudExtractorService.WindowParams windowParams = (VixcloudExtractorService.WindowParams) jjVar.d(VixcloudExtractorService.WindowParams.class, strP);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((windowParams != null ? windowParams.getToken() : null) != null) {
            linkedHashMap.put("token", windowParams.getToken());
        } else if (strI0.length() > 0) {
            linkedHashMap.put("token", strI0);
        }
        if ((windowParams != null ? windowParams.getExpires() : null) != null) {
            linkedHashMap.put("expires", windowParams.getExpires());
        } else if (strI1.length() > 0) {
            linkedHashMap.put("expires", strI1);
        }
        List listA0 = c24.a0(str7, new String[]{"&"}, 0, 6);
        int i3 = 10;
        ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
        Iterator it = listA0.iterator();
        while (it.hasNext()) {
            arrayList.add(c24.a0((String) it.next(), new String[]{"="}, 0, 6));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj3 = arrayList.get(i4);
            i4++;
            if (((List) obj3).size() == 2) {
                arrayList2.add(obj3);
            }
            i3 = 10;
        }
        int iC = q82.c(kc0.B(arrayList2, i3));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC);
        int size2 = arrayList2.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj4 = arrayList2.get(i5);
            i5++;
            List list = (List) obj4;
            linkedHashMap2.put(list.get(0), list.get(1));
        }
        if (zW) {
            linkedHashMap.put("b", "1");
        }
        if (linkedHashMap2.containsKey("canPlayFHD")) {
            linkedHashMap.put("h", "1");
        }
        String str17 = vixcloudExtractor.preferredLanguage;
        if (str17 != null) {
            linkedHashMap.put(TMDb3.Params.Key.LANGUAGE, str17);
        }
        String str18 = "https://" + cq1Var.d + "/playlist/" + windowVideo.getId();
        xv1.f(str18, "<this>");
        try {
            bq1 bq1Var2 = new bq1();
            cq1Var2 = null;
            try {
                bq1Var2.f(null, str18);
                cq1VarC2 = bq1Var2.c();
            } catch (IllegalArgumentException unused2) {
                cq1VarC2 = cq1Var2;
            }
        } catch (IllegalArgumentException unused3) {
            cq1Var2 = null;
        }
        if (cq1VarC2 == null) {
            throw new IllegalArgumentException("Invalid base URL");
        }
        bq1 bq1VarF = cq1VarC2.f();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
        }
        String str19 = bq1VarF.c().i;
        LinkedHashMap linkedHashMapF = q82.f(new qw2("Referer", str2), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/150.0.0.0 Safari/537.36"));
        String str20 = vixcloudExtractor.preferredLanguage;
        String str21 = TranslateLanguage.ENGLISH;
        if (str20 != null) {
            linkedHashMapF.put("Accept-Language", str20.equals(TranslateLanguage.ENGLISH) ? "en-US,en;q=0.9" : "it-IT,it;q=0.9");
            linkedHashMapF.put("Cookie", "language=".concat(str20));
        }
        if (vixcloudExtractor.preferredLanguage != null) {
            try {
                ArrayList arrayList3 = new ArrayList(20);
                try {
                    for (Map.Entry entry2 : linkedHashMapF.entrySet()) {
                        try {
                            String str22 = (String) entry2.getKey();
                            String str23 = (String) entry2.getValue();
                            xv1.f(str22, "name");
                            String str24 = str10;
                            xv1.f(str23, str24);
                            zc6.a(str22);
                            zc6.b(str23, str22);
                            arrayList3.add(str22);
                            arrayList3.add(c24.p0(str23).toString());
                            str10 = str24;
                        } catch (Exception e4) {
                            e = e4;
                            linkedHashMapF = linkedHashMapF;
                            sc0.r("Error in patching: ", e.getMessage(), "VixcloudDebug");
                            str3 = str19;
                            return new Video(str3, j21.R, linkedHashMapF, "application/x-mpegURL", false, false, false, 112, null);
                        }
                    }
                    ck3 ck3Var = new ck3();
                    ck3Var.h(str19);
                    ck3Var.e(new sk1((String[]) arrayList3.toArray(new String[0])));
                    ul3 ul3VarG = client.b(ck3Var.b()).g();
                    try {
                        if (!ul3VarG.f() || (wl3Var = ul3VarG.X) == null) {
                            linkedHashMapF = linkedHashMapF;
                            ul3VarG = ul3VarG;
                        } else {
                            String strQ2 = wl3Var.q();
                            String str25 = vixcloudExtractor.preferredLanguage;
                            if (!xv1.a(str25, TranslateLanguage.ENGLISH)) {
                                xv1.a(str25, TranslateLanguage.ITALIAN);
                            }
                            cq1 cq1Var3 = ul3VarG.R.a;
                            List listN = c24.N(strQ2);
                            ArrayList arrayList4 = new ArrayList();
                            mi3 mi3Var = new mi3("URI=[\"']([^\"']+)[\"']");
                            Iterator it2 = listN.iterator();
                            while (it2.hasNext()) {
                                String strF = (String) it2.next();
                                String str26 = str9;
                                if (k24.u(strF, str26, false)) {
                                    strF = mi3Var.f(strF, new VixcloudExtractor$extract$6$1(cq1Var3));
                                } else if (!c24.J(strF) && !k24.u(strF, str26, false) && (cq1VarJ = cq1Var3.j(strF)) != null) {
                                    strF = cq1VarJ.i;
                                }
                                it2 = it2;
                                str19 = str19;
                                linkedHashMapF = linkedHashMapF;
                                cq1Var3 = cq1Var3;
                                mi3Var = mi3Var;
                                str9 = str26;
                                ul3VarG = ul3VarG;
                                if (k24.u(strF, "#EXT-X-MEDIA:TYPE=AUDIO", false)) {
                                    try {
                                        ni3 ni3Var = ni3.IGNORE_CASE;
                                        String str27 = str11;
                                        int i6 = iY;
                                        ArrayList arrayList5 = arrayList4;
                                        Pattern patternCompile = Pattern.compile("DEFAULT=YES", i6);
                                        xv1.e(patternCompile, "compile(...)");
                                        String strReplaceAll = patternCompile.matcher(strF).replaceAll("DEFAULT=NO");
                                        xv1.e(strReplaceAll, "replaceAll(...)");
                                        Pattern patternCompile2 = Pattern.compile("AUTOSELECT=YES", i6);
                                        xv1.e(patternCompile2, "compile(...)");
                                        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("AUTOSELECT=NO");
                                        xv1.e(strReplaceAll2, "replaceAll(...)");
                                        StringBuilder sb = new StringBuilder();
                                        sb.append("LANGUAGE=\"");
                                        sb.append(str25);
                                        String str28 = str16;
                                        sb.append(str28);
                                        if (c24.w(strReplaceAll2, sb.toString(), true)) {
                                            strReplaceAll2 = k24.q(k24.q(strReplaceAll2, "DEFAULT=NO", "DEFAULT=YES", false), "AUTOSELECT=NO", "AUTOSELECT=YES", false);
                                        } else {
                                            if (c24.w(strReplaceAll2, "NAME=\"" + str25 + str28, true) || (xv1.a(str25, TranslateLanguage.ITALIAN) && c24.w(strReplaceAll2, "Italian", true))) {
                                                strReplaceAll2 = k24.q(k24.q(strReplaceAll2, "DEFAULT=NO", "DEFAULT=YES", false), "AUTOSELECT=NO", "AUTOSELECT=YES", false);
                                            } else if (xv1.a(str25, str21) && c24.w(strReplaceAll2, "English", true)) {
                                                strReplaceAll2 = k24.q(k24.q(strReplaceAll2, "DEFAULT=NO", "DEFAULT=YES", false), "AUTOSELECT=NO", "AUTOSELECT=YES", false);
                                            }
                                        }
                                        arrayList4 = arrayList5;
                                        arrayList4.add(strReplaceAll2);
                                        str16 = str28;
                                        iY = i6;
                                        str11 = str27;
                                    } catch (Throwable th) {
                                        th = th;
                                        Throwable th2 = th;
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            try {
                                                s66.a(ul3VarG, th2);
                                                throw th3;
                                            } catch (Exception e5) {
                                                e = e5;
                                                str19 = str19;
                                                sc0.r("Error in patching: ", e.getMessage(), "VixcloudDebug");
                                                str3 = str19;
                                                return new Video(str3, j21.R, linkedHashMapF, "application/x-mpegURL", false, false, false, 112, null);
                                            }
                                        }
                                    }
                                } else {
                                    String str29 = str11;
                                    int i7 = iY;
                                    ArrayList arrayList6 = arrayList4;
                                    str16 = str16;
                                    String str30 = str21;
                                    if (k24.u(strF, "#EXT-X-MEDIA:TYPE=SUBTITLES", false)) {
                                        String strF2 = c24.f0(strF, "NAME=\"", "Unknown");
                                        String strI2 = c24.i0(strF2, str16, strF2);
                                        str5 = str29;
                                        String strF3 = c24.f0(strF, "LANGUAGE=\"", str5);
                                        String strI3 = c24.i0(strF3, str16, strF3);
                                        ni3 ni3Var2 = ni3.IGNORE_CASE;
                                        Pattern patternCompile3 = Pattern.compile("DEFAULT=YES", i7);
                                        xv1.e(patternCompile3, "compile(...)");
                                        String strReplaceAll3 = patternCompile3.matcher(strF).replaceAll("DEFAULT=NO");
                                        xv1.e(strReplaceAll3, "replaceAll(...)");
                                        Pattern patternCompile4 = Pattern.compile("AUTOSELECT=YES", i7);
                                        xv1.e(patternCompile4, "compile(...)");
                                        String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll("AUTOSELECT=NO");
                                        xv1.e(strReplaceAll4, "replaceAll(...)");
                                        str4 = str8;
                                        boolean z2 = c24.w(strI2, str4, true) || c24.w(strI3, str4, true) || c24.w(strReplaceAll4, "FORCED=YES", true);
                                        if (c24.w(strI3, str25, true) || c24.w(strI2, str25, true) || (str25.equals(TranslateLanguage.ITALIAN) && c24.w(strI2, "Italian", true))) {
                                            str6 = str30;
                                        } else {
                                            str6 = str30;
                                            if (!str25.equals(str6) || !c24.w(strI2, "English", true)) {
                                                z = false;
                                            }
                                            if (!z2 && z) {
                                                strReplaceAll4 = k24.q(k24.q(strReplaceAll4, "DEFAULT=NO", "DEFAULT=YES", false), "AUTOSELECT=NO", "AUTOSELECT=YES", false);
                                            }
                                            arrayList4 = arrayList6;
                                            arrayList4.add(strReplaceAll4);
                                        }
                                        z = true;
                                        if (!z2) {
                                        }
                                        arrayList4 = arrayList6;
                                        arrayList4.add(strReplaceAll4);
                                    } else {
                                        str4 = str8;
                                        arrayList4 = arrayList6;
                                        str5 = str29;
                                        str6 = str30;
                                        arrayList4.add(strF);
                                    }
                                    str8 = str4;
                                    iY = i7;
                                    str11 = str5;
                                    str21 = str6;
                                }
                            }
                            str19 = str19;
                            linkedHashMapF = linkedHashMapF;
                            ul3VarG = ul3VarG;
                            byte[] bytes = ic0.a0(arrayList4, "\n", null, null, null, 62).getBytes(u80.a);
                            xv1.e(bytes, "getBytes(...)");
                            str19 = "data:application/vnd.apple.mpegurl;base64," + Base64.encodeToString(bytes, 2);
                        }
                        try {
                            ul3VarG.close();
                        } catch (Exception e6) {
                            e = e6;
                            sc0.r("Error in patching: ", e.getMessage(), "VixcloudDebug");
                        }
                        str3 = str19;
                    } catch (Throwable th4) {
                        th = th4;
                        str19 = str19;
                        linkedHashMapF = linkedHashMapF;
                        ul3VarG = ul3VarG;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Exception e8) {
                e = e8;
                str19 = str19;
                linkedHashMapF = linkedHashMapF;
            }
        } else {
            linkedHashMapF = linkedHashMapF;
            str3 = str19;
        }
        return new Video(str3, j21.R, linkedHashMapF, "application/x-mpegURL", false, false, false, 112, null);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public /* synthetic */ VixcloudExtractor(String str, String str2, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public VixcloudExtractor(String str, String str2) {
        this.preferredLanguage = str;
        this.customReferer = str2;
        this.name = "vixcloud";
        this.mainUrl = "https://vixcloud.co/";
    }
}
