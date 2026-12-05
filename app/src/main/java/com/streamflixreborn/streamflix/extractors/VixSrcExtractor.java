package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.dj1;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.k24;
import defpackage.ke0;
import defpackage.kg3;
import defpackage.ls3;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.s66;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk1;
import defpackage.sp1;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tt2;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;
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
public final class VixSrcExtractor extends Extractor {
    private final String name = "VixSrc";
    private final String mainUrl = "https://vixsrc.to";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface VixSrcExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final VixSrcExtractorService build(final String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.h = true;
                tt2VarA.i = true;
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.VixSrcExtractor$VixSrcExtractorService$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("Referer", str);
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                Object objB = r74VarF.z().b(VixSrcExtractorService.class);
                xv1.e(objB, "create(...)");
                return (VixSrcExtractorService) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class VixSrcApiResponse {
            private final String src;

            public VixSrcApiResponse(String str) {
                xv1.f(str, "src");
                this.src = str;
            }

            public static /* synthetic */ VixSrcApiResponse copy$default(VixSrcApiResponse vixSrcApiResponse, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = vixSrcApiResponse.src;
                }
                return vixSrcApiResponse.copy(str);
            }

            public final String component1() {
                return this.src;
            }

            public final VixSrcApiResponse copy(String str) {
                xv1.f(str, "src");
                return new VixSrcApiResponse(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof VixSrcApiResponse) && xv1.a(this.src, ((VixSrcApiResponse) obj).src);
            }

            public final String getSrc() {
                return this.src;
            }

            public int hashCode() {
                return this.src.hashCode();
            }

            public String toString() {
                return cd2.p("VixSrcApiResponse(src=", this.src, ")");
            }
        }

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

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7", "Accept-Language: it-IT,it;q=0.9,en-US;q=0.8,en;q=0.7", "X-Requested-With: XMLHttpRequest"})
        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", "Accept: application/json, text/plain, */*", "X-Requested-With: XMLHttpRequest"})
        @mg1
        Object getSourceApi(@qv4 String str, qj0<? super VixSrcApiResponse> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VixSrcExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VixSrcExtractor", f = "VixSrcExtractor.kt", l = {58, 68, 73, 75}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VixSrcExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0289 A[LOOP:0: B:99:0x0283->B:101:0x0289, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0350 A[Catch: all -> 0x0390, TryCatch #0 {all -> 0x0390, blocks: (B:115:0x034a, B:117:0x0350, B:119:0x0354, B:120:0x0373, B:122:0x0379, B:124:0x0386, B:135:0x03ad, B:128:0x0398, B:130:0x039e, B:132:0x03a5, B:134:0x03ab), top: B:251:0x034a }] */
    /* JADX WARN: Code duplicated, block: B:149:0x046d  */
    /* JADX WARN: Code duplicated, block: B:199:0x057a  */
    /* JADX WARN: Code duplicated, block: B:200:0x057d  */
    /* JADX WARN: Code duplicated, block: B:201:0x0581 A[PHI: r10
  0x0581: PHI (r10v27 boolean) = (r10v26 boolean), (r10v26 boolean), (r10v29 boolean), (r10v26 boolean), (r10v26 boolean), (r10v26 boolean) binds: [B:186:0x054e, B:188:0x0554, B:205:0x0592, B:192:0x0560, B:194:0x0568, B:196:0x0570] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:204:0x058b A[Catch: all -> 0x0471, TryCatch #3 {all -> 0x0471, blocks: (B:138:0x03fe, B:140:0x043f, B:142:0x0458, B:144:0x045e, B:146:0x0464, B:153:0x0474, B:155:0x047a, B:157:0x0483, B:159:0x048b, B:161:0x0493, B:163:0x049b, B:165:0x04a3, B:171:0x04b8, B:167:0x04ac, B:172:0x04c1, B:173:0x04d8, B:175:0x04f3, B:177:0x0536, B:179:0x053c, B:185:0x054a, B:187:0x0550, B:189:0x0556, B:191:0x055c, B:193:0x0562, B:195:0x056a, B:197:0x0572, B:220:0x05be, B:223:0x05cc, B:202:0x0585, B:204:0x058b, B:206:0x0594, B:208:0x059c, B:210:0x05a4, B:212:0x05ad, B:225:0x05e1, B:226:0x05ef), top: B:257:0x03fe }] */
    /* JADX WARN: Code duplicated, block: B:206:0x0594 A[Catch: all -> 0x0471, TryCatch #3 {all -> 0x0471, blocks: (B:138:0x03fe, B:140:0x043f, B:142:0x0458, B:144:0x045e, B:146:0x0464, B:153:0x0474, B:155:0x047a, B:157:0x0483, B:159:0x048b, B:161:0x0493, B:163:0x049b, B:165:0x04a3, B:171:0x04b8, B:167:0x04ac, B:172:0x04c1, B:173:0x04d8, B:175:0x04f3, B:177:0x0536, B:179:0x053c, B:185:0x054a, B:187:0x0550, B:189:0x0556, B:191:0x055c, B:193:0x0562, B:195:0x056a, B:197:0x0572, B:220:0x05be, B:223:0x05cc, B:202:0x0585, B:204:0x058b, B:206:0x0594, B:208:0x059c, B:210:0x05a4, B:212:0x05ad, B:225:0x05e1, B:226:0x05ef), top: B:257:0x03fe }] */
    /* JADX WARN: Code duplicated, block: B:210:0x05a4 A[Catch: all -> 0x0471, TryCatch #3 {all -> 0x0471, blocks: (B:138:0x03fe, B:140:0x043f, B:142:0x0458, B:144:0x045e, B:146:0x0464, B:153:0x0474, B:155:0x047a, B:157:0x0483, B:159:0x048b, B:161:0x0493, B:163:0x049b, B:165:0x04a3, B:171:0x04b8, B:167:0x04ac, B:172:0x04c1, B:173:0x04d8, B:175:0x04f3, B:177:0x0536, B:179:0x053c, B:185:0x054a, B:187:0x0550, B:189:0x0556, B:191:0x055c, B:193:0x0562, B:195:0x056a, B:197:0x0572, B:220:0x05be, B:223:0x05cc, B:202:0x0585, B:204:0x058b, B:206:0x0594, B:208:0x059c, B:210:0x05a4, B:212:0x05ad, B:225:0x05e1, B:226:0x05ef), top: B:257:0x03fe }] */
    /* JADX WARN: Code duplicated, block: B:215:0x05b6  */
    /* JADX WARN: Code duplicated, block: B:228:0x0626  */
    /* JADX WARN: Code duplicated, block: B:245:0x0664  */
    /* JADX WARN: Code duplicated, block: B:273:0x02f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x0153  */
    /* JADX WARN: Code duplicated, block: B:60:0x0157  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:81:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:84:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:87:0x0241  */
    /* JADX WARN: Code duplicated, block: B:89:0x0248  */
    /* JADX WARN: Code duplicated, block: B:98:0x0277  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String language;
        String strU0;
        int i;
        VixSrcExtractorService vixSrcExtractorService;
        String str2;
        VixSrcExtractor vixSrcExtractor;
        String strU1;
        String str3;
        String str4;
        String str5;
        VixSrcExtractorService vixSrcExtractorService2;
        sp1 sp1Var;
        String message;
        String str6;
        bx0 bx0Var;
        String strU2;
        Object source;
        String str7;
        VixSrcExtractor vixSrcExtractor2;
        c11 c11VarB0;
        String strR;
        VixSrcExtractor vixSrcExtractor3;
        boolean zW;
        boolean zW2;
        LinkedHashMap linkedHashMap;
        cq1 cq1Var;
        cq1 cq1VarC;
        bq1 bq1VarF;
        String str8;
        ArrayList arrayList;
        ul3 ul3VarG;
        wl3 wl3Var;
        cq1 cq1VarJ;
        String str9;
        String str10;
        ArrayList arrayList2;
        String str11;
        boolean z;
        boolean z2;
        String str12;
        String str13 = "forced";
        String str14 = "#";
        int iY = hl0.y(2);
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(qj0Var);
        }
        Object sourceApi = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass1.label;
        String str15 = "VixSrcDebug";
        String str16 = TranslateLanguage.ENGLISH;
        try {
            try {
                if (i3 == 0) {
                    o56.d(sourceApi);
                    VixSrcExtractorService vixSrcExtractorServiceBuild = VixSrcExtractorService.Companion.build(getMainUrl());
                    Provider currentProvider = UserPreferences.INSTANCE.getCurrentProvider();
                    if (currentProvider == null || (language = currentProvider.getLanguage()) == null) {
                        language = TranslateLanguage.ENGLISH;
                    }
                    strU0 = c24.u0(c24.f0(str, getMainUrl(), str), '/');
                    if (!k24.u(strU0, "api/", false)) {
                        strU0 = "api/".concat(strU0);
                    }
                    if (!c24.w(strU0, "lang=", false)) {
                        strU0 = cd2.q(strU0, c24.w(strU0, "?", false) ? "&" : "?", "lang=", language);
                    }
                    getMainUrl();
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = vixSrcExtractorServiceBuild;
                    anonymousClass1.L$2 = language;
                    anonymousClass1.L$3 = strU0;
                    i = 1;
                    anonymousClass1.label = 1;
                    Object sourceApi2 = vixSrcExtractorServiceBuild.getSourceApi(strU0, anonymousClass1);
                    if (sourceApi2 != tk0Var) {
                        String str17 = language;
                        vixSrcExtractorService = vixSrcExtractorServiceBuild;
                        sourceApi = sourceApi2;
                        str2 = str17;
                        vixSrcExtractor = this;
                    }
                    return tk0Var;
                }
                if (i3 != 1) {
                    if (i3 == 2) {
                        str4 = (String) anonymousClass1.L$4;
                        str3 = (String) anonymousClass1.L$3;
                        str2 = (String) anonymousClass1.L$2;
                        vixSrcExtractorService = (VixSrcExtractorService) anonymousClass1.L$1;
                        vixSrcExtractor = (VixSrcExtractor) anonymousClass1.L$0;
                        try {
                            o56.d(sourceApi);
                            bx0Var = (bx0) sourceApi;
                            str15 = "VixSrcDebug";
                        } catch (Exception e) {
                            e = e;
                            str5 = str2;
                            vixSrcExtractorService2 = vixSrcExtractorService;
                            if (e instanceof sp1) {
                                sp1Var = (sp1) e;
                            } else {
                                sp1Var = null;
                            }
                            if ((sp1Var != null || sp1Var.R != 410) && ((message = e.getMessage()) == null || !c24.w(message, "410", false))) {
                                throw e;
                            }
                            anonymousClass1.L$0 = vixSrcExtractor;
                            anonymousClass1.L$1 = vixSrcExtractorService2;
                            anonymousClass1.L$2 = str5;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.L$4 = null;
                            anonymousClass1.label = 3;
                            sourceApi = vixSrcExtractorService2.getSourceApi(str3, anonymousClass1);
                            if (sourceApi != tk0Var) {
                                str6 = str5;
                                strU2 = c24.u0(((VixSrcExtractorService.VixSrcApiResponse) sourceApi).getSrc(), '/');
                                anonymousClass1.L$0 = vixSrcExtractor;
                                anonymousClass1.L$1 = str6;
                                anonymousClass1.L$2 = strU2;
                                anonymousClass1.label = 4;
                                source = vixSrcExtractorService2.getSource(strU2, anonymousClass1);
                                if (source != tk0Var) {
                                    str7 = strU2;
                                    sourceApi = source;
                                    vixSrcExtractor2 = vixSrcExtractor;
                                    bx0Var = (bx0) sourceApi;
                                    vixSrcExtractor = vixSrcExtractor2;
                                    str2 = str6;
                                    str4 = str7;
                                }
                            }
                            return tk0Var;
                        }
                        c11VarB0 = bx0Var.e0().b0("script");
                        if (c11VarB0 != null) {
                            strR = c11VarB0.R();
                        } else {
                            strR = null;
                        }
                        String str18 = "";
                        if (strR == null) {
                            strR = "";
                        }
                        String string = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.video = {", ""), "id: '", ""), "',", "")).toString();
                        String string2 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'token': '", ""), "',", "")).toString();
                        String string3 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'expires': '", ""), "',", "")).toString();
                        vixSrcExtractor3 = vixSrcExtractor;
                        zW = c24.w(c24.i0(c24.f0(strR, "url:", ""), ",", ""), "b=1", false);
                        zW2 = c24.w(strR, "window.canPlayFHD = true", false);
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("token", string2);
                        linkedHashMap.put("expires", string3);
                        if (zW) {
                            linkedHashMap.put("b", "1");
                        }
                        if (zW2) {
                            linkedHashMap.put("h", "1");
                        }
                        linkedHashMap.put("lang", str2);
                        String str19 = "https://vixsrc.to/playlist/" + string;
                        xv1.f(str19, "<this>");
                        bq1 bq1Var = new bq1();
                        cq1Var = null;
                        bq1Var.f(null, str19);
                        cq1VarC = bq1Var.c();
                        if (cq1VarC != null) {
                            throw new IllegalArgumentException("Invalid base URL");
                        }
                        bq1VarF = cq1VarC.f();
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                        }
                        str8 = bq1VarF.c().i;
                        LinkedHashMap linkedHashMapF = q82.f(new qw2("Referer", sc0.f(vixSrcExtractor3.getMainUrl(), "/", str4)), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"));
                        tt2 tt2VarA = ae3.a();
                        tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                        tt2VarA.e(15L, TimeUnit.SECONDS);
                        ut2 ut2Var = new ut2(tt2VarA);
                        arrayList = new ArrayList(20);
                        for (Map.Entry entry2 : linkedHashMapF.entrySet()) {
                            String str20 = (String) entry2.getKey();
                            String str21 = (String) entry2.getValue();
                            xv1.f(str20, "name");
                            xv1.f(str21, "value");
                            zc6.a(str20);
                            zc6.b(str21, str20);
                            arrayList.add(str20);
                            arrayList.add(c24.p0(str21).toString());
                        }
                        ck3 ck3Var = new ck3();
                        ck3Var.h(str8);
                        ck3Var.e(new sk1((String[]) arrayList.toArray(new String[0])));
                        ul3VarG = ut2Var.b(ck3Var.b()).g();
                        if (ul3VarG.f()) {
                            ul3VarG = ul3VarG;
                        } else {
                            ul3VarG = ul3VarG;
                        }
                        ul3VarG.close();
                        return new Video(str8, j21.R, linkedHashMapF, "application/x-mpegURL", false, false, false, 112, null);
                    }
                    if (i3 == 3) {
                        str6 = (String) anonymousClass1.L$2;
                        vixSrcExtractorService2 = (VixSrcExtractorService) anonymousClass1.L$1;
                        VixSrcExtractor vixSrcExtractor4 = (VixSrcExtractor) anonymousClass1.L$0;
                        o56.d(sourceApi);
                        str15 = "VixSrcDebug";
                        vixSrcExtractor = vixSrcExtractor4;
                        strU2 = c24.u0(((VixSrcExtractorService.VixSrcApiResponse) sourceApi).getSrc(), '/');
                        anonymousClass1.L$0 = vixSrcExtractor;
                        anonymousClass1.L$1 = str6;
                        anonymousClass1.L$2 = strU2;
                        anonymousClass1.label = 4;
                        source = vixSrcExtractorService2.getSource(strU2, anonymousClass1);
                        if (source != tk0Var) {
                            str7 = strU2;
                            sourceApi = source;
                            vixSrcExtractor2 = vixSrcExtractor;
                        }
                        return tk0Var;
                    }
                    if (i3 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str7 = (String) anonymousClass1.L$2;
                    str6 = (String) anonymousClass1.L$1;
                    vixSrcExtractor2 = (VixSrcExtractor) anonymousClass1.L$0;
                    o56.d(sourceApi);
                    str15 = "VixSrcDebug";
                    bx0Var = (bx0) sourceApi;
                    vixSrcExtractor = vixSrcExtractor2;
                    str2 = str6;
                    str4 = str7;
                    c11VarB0 = bx0Var.e0().b0("script");
                    if (c11VarB0 != null) {
                        strR = c11VarB0.R();
                    } else {
                        strR = null;
                    }
                    String str110 = "";
                    if (strR == null) {
                        strR = "";
                    }
                    String string4 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.video = {", ""), "id: '", ""), "',", "")).toString();
                    String string5 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'token': '", ""), "',", "")).toString();
                    String string6 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'expires': '", ""), "',", "")).toString();
                    vixSrcExtractor3 = vixSrcExtractor;
                    zW = c24.w(c24.i0(c24.f0(strR, "url:", ""), ",", ""), "b=1", false);
                    zW2 = c24.w(strR, "window.canPlayFHD = true", false);
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("token", string5);
                    linkedHashMap.put("expires", string6);
                    if (zW) {
                        linkedHashMap.put("b", "1");
                    }
                    if (zW2) {
                        linkedHashMap.put("h", "1");
                    }
                    linkedHashMap.put("lang", str2);
                    String str111 = "https://vixsrc.to/playlist/" + string4;
                    xv1.f(str111, "<this>");
                    try {
                        bq1 bq1Var2 = new bq1();
                        cq1Var = null;
                        try {
                            bq1Var2.f(null, str111);
                            cq1VarC = bq1Var2.c();
                        } catch (IllegalArgumentException unused) {
                            cq1VarC = cq1Var;
                        }
                    } catch (IllegalArgumentException unused2) {
                        cq1Var = null;
                    }
                    if (cq1VarC != null) {
                        throw new IllegalArgumentException("Invalid base URL");
                    }
                    bq1VarF = cq1VarC.f();
                    while (r6.hasNext()) {
                        bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                    }
                    str8 = bq1VarF.c().i;
                    LinkedHashMap linkedHashMapF2 = q82.f(new qw2("Referer", sc0.f(vixSrcExtractor3.getMainUrl(), "/", str4)), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"));
                    try {
                        tt2 tt2VarA2 = ae3.a();
                        tt2VarA2.c(DnsResolver.INSTANCE.getDoh());
                        tt2VarA2.e(15L, TimeUnit.SECONDS);
                        try {
                            ut2 ut2Var2 = new ut2(tt2VarA2);
                            arrayList = new ArrayList(20);
                            while (r9.hasNext()) {
                                try {
                                    String str22 = (String) entry2.getKey();
                                    String str23 = (String) entry2.getValue();
                                    xv1.f(str22, "name");
                                    xv1.f(str23, "value");
                                    zc6.a(str22);
                                    zc6.b(str23, str22);
                                    arrayList.add(str22);
                                    arrayList.add(c24.p0(str23).toString());
                                } catch (Exception e2) {
                                    e = e2;
                                    sc0.r("Error in patching: ", e.getMessage(), str15);
                                    return new Video(str8, j21.R, linkedHashMapF2, "application/x-mpegURL", false, false, false, 112, null);
                                }
                            }
                            ck3 ck3Var2 = new ck3();
                            ck3Var2.h(str8);
                            ck3Var2.e(new sk1((String[]) arrayList.toArray(new String[0])));
                            ul3VarG = ut2Var2.b(ck3Var2.b()).g();
                            try {
                                if (ul3VarG.f() || (wl3Var = ul3VarG.X) == null) {
                                    ul3VarG = ul3VarG;
                                } else {
                                    xv1.c(wl3Var);
                                    String strQ = wl3Var.q();
                                    cq1 cq1Var2 = ul3VarG.R.a;
                                    List listN = c24.N(strQ);
                                    ArrayList arrayList3 = new ArrayList();
                                    mi3 mi3Var = new mi3("URI=[\"']([^\"']+)[\"']");
                                    Iterator it = listN.iterator();
                                    while (it.hasNext()) {
                                        String strF = (String) it.next();
                                        if (k24.u(strF, str14, false)) {
                                            strF = mi3Var.f(strF, new VixSrcExtractor$extract$4$1(cq1Var2));
                                        } else if (!c24.J(strF) && !k24.u(strF, str14, false) && (cq1VarJ = cq1Var2.j(strF)) != null) {
                                            strF = cq1VarJ.i;
                                        }
                                        str8 = str8;
                                        str14 = str14;
                                        it = it;
                                        cq1Var2 = cq1Var2;
                                        mi3Var = mi3Var;
                                        ul3VarG = ul3VarG;
                                        String str24 = str13;
                                        String str25 = str110;
                                        ArrayList arrayList4 = arrayList3;
                                        String str26 = str16;
                                        if (k24.u(strF, "#EXT-X-MEDIA:TYPE=AUDIO", false)) {
                                            try {
                                                ni3 ni3Var = ni3.IGNORE_CASE;
                                                Pattern patternCompile = Pattern.compile("DEFAULT=YES", iY);
                                                xv1.e(patternCompile, "compile(...)");
                                                String strReplaceAll = patternCompile.matcher(strF).replaceAll("DEFAULT=NO");
                                                xv1.e(strReplaceAll, "replaceAll(...)");
                                                Pattern patternCompile2 = Pattern.compile("AUTOSELECT=YES", iY);
                                                xv1.e(patternCompile2, "compile(...)");
                                                String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("AUTOSELECT=NO");
                                                xv1.e(strReplaceAll2, "replaceAll(...)");
                                                if (c24.w(strReplaceAll2, "LANGUAGE=\"" + str2 + "\"", true)) {
                                                    str12 = str26;
                                                    strReplaceAll2 = k24.q(k24.q(strReplaceAll2, "DEFAULT=NO", "DEFAULT=YES", false), "AUTOSELECT=NO", "AUTOSELECT=YES", false);
                                                } else {
                                                    if (c24.w(strReplaceAll2, "NAME=\"" + str2 + "\"", true) || ((xv1.a(str2, TranslateLanguage.ITALIAN) && (c24.w(strReplaceAll2, "Italian", true) || c24.w(strReplaceAll2, "ita", true))) || (xv1.a(str2, TranslateLanguage.SPANISH) && (c24.w(strReplaceAll2, "Spanish", true) || c24.w(strReplaceAll2, "Español", true) || c24.w(strReplaceAll2, "Castellano", true) || c24.w(strReplaceAll2, "spa", true))))) {
                                                        str12 = str26;
                                                    } else {
                                                        str12 = str26;
                                                        if (xv1.a(str2, str12) && (c24.w(strReplaceAll2, "English", true) || c24.w(strReplaceAll2, "eng", true))) {
                                                        }
                                                    }
                                                    strReplaceAll2 = k24.q(k24.q(strReplaceAll2, "DEFAULT=NO", "DEFAULT=YES", false), "AUTOSELECT=NO", "AUTOSELECT=YES", false);
                                                }
                                                arrayList4.add(strReplaceAll2);
                                                arrayList3 = arrayList4;
                                                str16 = str12;
                                                str13 = str24;
                                                str110 = str25;
                                            } catch (Throwable th) {
                                                th = th;
                                                Throwable th2 = th;
                                                try {
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    try {
                                                        s66.a(ul3VarG, th2);
                                                        throw th3;
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str8 = str8;
                                                        sc0.r("Error in patching: ", e.getMessage(), str15);
                                                        return new Video(str8, j21.R, linkedHashMapF2, "application/x-mpegURL", false, false, false, 112, null);
                                                    }
                                                }
                                            }
                                        } else {
                                            if (k24.u(strF, "#EXT-X-MEDIA:TYPE=SUBTITLES", false)) {
                                                String strF0 = c24.f0(strF, "NAME=\"", "Unknown");
                                                String strI0 = c24.i0(strF0, "\"", strF0);
                                                str10 = str25;
                                                String strF1 = c24.f0(strF, "LANGUAGE=\"", str10);
                                                String strI1 = c24.i0(strF1, "\"", strF1);
                                                ni3 ni3Var2 = ni3.IGNORE_CASE;
                                                Pattern patternCompile3 = Pattern.compile("DEFAULT=YES", iY);
                                                xv1.e(patternCompile3, "compile(...)");
                                                String strReplaceAll3 = patternCompile3.matcher(strF).replaceAll("DEFAULT=NO");
                                                xv1.e(strReplaceAll3, "replaceAll(...)");
                                                Pattern patternCompile4 = Pattern.compile("AUTOSELECT=YES", iY);
                                                xv1.e(patternCompile4, "compile(...)");
                                                String strReplaceAll4 = patternCompile4.matcher(strReplaceAll3).replaceAll("AUTOSELECT=NO");
                                                xv1.e(strReplaceAll4, "replaceAll(...)");
                                                str9 = str24;
                                                boolean z3 = c24.w(strI0, str9, true) || c24.w(strI1, str9, true) || c24.w(strReplaceAll4, "FORCED=YES", true);
                                                boolean z4 = true;
                                                if (c24.w(strI1, str2, true) || c24.w(strI0, str2, true)) {
                                                    z = z4;
                                                    str11 = str26;
                                                } else if (!str2.equals(TranslateLanguage.SPANISH)) {
                                                    if (str2.equals(TranslateLanguage.ITALIAN)) {
                                                        z4 = true;
                                                        if (!c24.w(strI0, "Italian", true)) {
                                                            z = z4;
                                                            str11 = str26;
                                                        } else if (!c24.w(strI1, "ita", true)) {
                                                            str11 = str26;
                                                            z = true;
                                                        }
                                                    }
                                                    str11 = str26;
                                                    if (str2.equals(str11)) {
                                                        z = true;
                                                        z2 = (!c24.w(strI0, "English", true) || c24.w(strI1, "eng", true)) ? z : false;
                                                    }
                                                } else if (c24.w(strI0, "Spanish", true) || c24.w(strI0, "Español", true) || c24.w(strI0, "Castellano", true)) {
                                                    z = z4;
                                                    str11 = str26;
                                                } else if (c24.w(strI1, "spa", true)) {
                                                    str11 = str26;
                                                    z = true;
                                                } else {
                                                    if (str2.equals(TranslateLanguage.ITALIAN)) {
                                                        z4 = true;
                                                        if (!c24.w(strI0, "Italian", true)) {
                                                            z = z4;
                                                            str11 = str26;
                                                        } else if (!c24.w(strI1, "ita", true)) {
                                                            str11 = str26;
                                                            z = true;
                                                        }
                                                    }
                                                    str11 = str26;
                                                    if (str2.equals(str11)) {
                                                        z = true;
                                                        if (c24.w(strI0, "English", true)) {
                                                        }
                                                    }
                                                }
                                                if (z3 && z2) {
                                                    strReplaceAll4 = k24.q(k24.q(strReplaceAll4, "DEFAULT=NO", "DEFAULT=YES", false), "AUTOSELECT=NO", "AUTOSELECT=YES", false);
                                                }
                                                arrayList2 = arrayList4;
                                                arrayList2.add(strReplaceAll4);
                                            } else {
                                                str9 = str24;
                                                str10 = str25;
                                                arrayList2 = arrayList4;
                                                str11 = str26;
                                                arrayList2.add(strF);
                                            }
                                            str16 = str11;
                                            arrayList3 = arrayList2;
                                            str110 = str10;
                                            str13 = str9;
                                        }
                                    }
                                    str8 = str8;
                                    ul3VarG = ul3VarG;
                                    byte[] bytes = ic0.a0(arrayList3, "\n", null, null, null, 62).getBytes(u80.a);
                                    xv1.e(bytes, "getBytes(...)");
                                    str8 = "data:application/vnd.apple.mpegurl;base64," + Base64.encodeToString(bytes, 2);
                                }
                                ul3VarG.close();
                            } catch (Throwable th4) {
                                th = th4;
                                str8 = str8;
                                ul3VarG = ul3VarG;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str8 = str8;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                    return new Video(str8, j21.R, linkedHashMapF2, "application/x-mpegURL", false, false, false, 112, null);
                }
                String str27 = (String) anonymousClass1.L$3;
                String str28 = (String) anonymousClass1.L$2;
                VixSrcExtractorService vixSrcExtractorService3 = (VixSrcExtractorService) anonymousClass1.L$1;
                VixSrcExtractor vixSrcExtractor5 = (VixSrcExtractor) anonymousClass1.L$0;
                o56.d(sourceApi);
                vixSrcExtractor = vixSrcExtractor5;
                str2 = str28;
                strU0 = str27;
                vixSrcExtractorService = vixSrcExtractorService3;
                i = 1;
                anonymousClass1.L$0 = vixSrcExtractor;
                anonymousClass1.L$1 = vixSrcExtractorService;
                anonymousClass1.L$2 = str2;
                anonymousClass1.L$3 = strU0;
                anonymousClass1.L$4 = strU1;
                anonymousClass1.label = 2;
                Object source2 = vixSrcExtractorService.getSource(strU1, anonymousClass1);
                if (source2 != tk0Var) {
                    str3 = strU0;
                    str4 = strU1;
                    sourceApi = source2;
                    bx0Var = (bx0) sourceApi;
                    str15 = "VixSrcDebug";
                    c11VarB0 = bx0Var.e0().b0("script");
                    if (c11VarB0 != null) {
                        strR = c11VarB0.R();
                    } else {
                        strR = null;
                    }
                    String str112 = "";
                    if (strR == null) {
                        strR = "";
                    }
                    String string7 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.video = {", ""), "id: '", ""), "',", "")).toString();
                    String string8 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'token': '", ""), "',", "")).toString();
                    String string9 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'expires': '", ""), "',", "")).toString();
                    vixSrcExtractor3 = vixSrcExtractor;
                    zW = c24.w(c24.i0(c24.f0(strR, "url:", ""), ",", ""), "b=1", false);
                    zW2 = c24.w(strR, "window.canPlayFHD = true", false);
                    linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("token", string8);
                    linkedHashMap.put("expires", string9);
                    if (zW) {
                        linkedHashMap.put("b", "1");
                    }
                    if (zW2) {
                        linkedHashMap.put("h", "1");
                    }
                    linkedHashMap.put("lang", str2);
                    String str113 = "https://vixsrc.to/playlist/" + string7;
                    xv1.f(str113, "<this>");
                    bq1 bq1Var3 = new bq1();
                    cq1Var = null;
                    bq1Var3.f(null, str113);
                    cq1VarC = bq1Var3.c();
                    if (cq1VarC != null) {
                        throw new IllegalArgumentException("Invalid base URL");
                    }
                    bq1VarF = cq1VarC.f();
                    while (r6.hasNext()) {
                        bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                    }
                    str8 = bq1VarF.c().i;
                    LinkedHashMap linkedHashMapF3 = q82.f(new qw2("Referer", sc0.f(vixSrcExtractor3.getMainUrl(), "/", str4)), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"));
                    tt2 tt2VarA3 = ae3.a();
                    tt2VarA3.c(DnsResolver.INSTANCE.getDoh());
                    tt2VarA3.e(15L, TimeUnit.SECONDS);
                    ut2 ut2Var3 = new ut2(tt2VarA3);
                    arrayList = new ArrayList(20);
                    while (r9.hasNext()) {
                        String str29 = (String) entry2.getKey();
                        String str210 = (String) entry2.getValue();
                        xv1.f(str29, "name");
                        xv1.f(str210, "value");
                        zc6.a(str29);
                        zc6.b(str210, str29);
                        arrayList.add(str29);
                        arrayList.add(c24.p0(str210).toString());
                    }
                    ck3 ck3Var3 = new ck3();
                    ck3Var3.h(str8);
                    ck3Var3.e(new sk1((String[]) arrayList.toArray(new String[0])));
                    ul3VarG = ut2Var3.b(ck3Var3.b()).g();
                    if (ul3VarG.f()) {
                        ul3VarG = ul3VarG;
                    } else {
                        ul3VarG = ul3VarG;
                    }
                    ul3VarG.close();
                    return new Video(str8, j21.R, linkedHashMapF3, "application/x-mpegURL", false, false, false, 112, null);
                }
            } catch (Exception e6) {
                e = e6;
                str3 = strU0;
                str5 = str2;
                vixSrcExtractorService2 = vixSrcExtractorService;
                if (e instanceof sp1) {
                    sp1Var = (sp1) e;
                } else {
                    sp1Var = null;
                }
                if (sp1Var != null) {
                    throw e;
                }
                throw e;
                anonymousClass1.L$0 = vixSrcExtractor;
                anonymousClass1.L$1 = vixSrcExtractorService2;
                anonymousClass1.L$2 = str5;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.label = 3;
                sourceApi = vixSrcExtractorService2.getSourceApi(str3, anonymousClass1);
                if (sourceApi != tk0Var) {
                    str6 = str5;
                    strU2 = c24.u0(((VixSrcExtractorService.VixSrcApiResponse) sourceApi).getSrc(), '/');
                    anonymousClass1.L$0 = vixSrcExtractor;
                    anonymousClass1.L$1 = str6;
                    anonymousClass1.L$2 = strU2;
                    anonymousClass1.label = 4;
                    source = vixSrcExtractorService2.getSource(strU2, anonymousClass1);
                    if (source != tk0Var) {
                        str7 = strU2;
                        sourceApi = source;
                        vixSrcExtractor2 = vixSrcExtractor;
                        bx0Var = (bx0) sourceApi;
                        vixSrcExtractor = vixSrcExtractor2;
                        str2 = str6;
                        str4 = str7;
                        c11VarB0 = bx0Var.e0().b0("script");
                        if (c11VarB0 != null) {
                            strR = c11VarB0.R();
                        } else {
                            strR = null;
                        }
                        String str114 = "";
                        if (strR == null) {
                            strR = "";
                        }
                        String string10 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.video = {", ""), "id: '", ""), "',", "")).toString();
                        String string11 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'token': '", ""), "',", "")).toString();
                        String string12 = c24.p0(c24.i0(c24.f0(c24.f0(strR, "window.masterPlaylist", ""), "'expires': '", ""), "',", "")).toString();
                        vixSrcExtractor3 = vixSrcExtractor;
                        zW = c24.w(c24.i0(c24.f0(strR, "url:", ""), ",", ""), "b=1", false);
                        zW2 = c24.w(strR, "window.canPlayFHD = true", false);
                        linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("token", string11);
                        linkedHashMap.put("expires", string12);
                        if (zW) {
                            linkedHashMap.put("b", "1");
                        }
                        if (zW2) {
                            linkedHashMap.put("h", "1");
                        }
                        linkedHashMap.put("lang", str2);
                        String str115 = "https://vixsrc.to/playlist/" + string10;
                        xv1.f(str115, "<this>");
                        bq1 bq1Var4 = new bq1();
                        cq1Var = null;
                        bq1Var4.f(null, str115);
                        cq1VarC = bq1Var4.c();
                        if (cq1VarC != null) {
                            throw new IllegalArgumentException("Invalid base URL");
                        }
                        bq1VarF = cq1VarC.f();
                        while (r6.hasNext()) {
                            bq1VarF.b((String) entry.getKey(), (String) entry.getValue());
                        }
                        str8 = bq1VarF.c().i;
                        LinkedHashMap linkedHashMapF4 = q82.f(new qw2("Referer", sc0.f(vixSrcExtractor3.getMainUrl(), "/", str4)), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"));
                        tt2 tt2VarA4 = ae3.a();
                        tt2VarA4.c(DnsResolver.INSTANCE.getDoh());
                        tt2VarA4.e(15L, TimeUnit.SECONDS);
                        ut2 ut2Var4 = new ut2(tt2VarA4);
                        arrayList = new ArrayList(20);
                        while (r9.hasNext()) {
                            String str211 = (String) entry2.getKey();
                            String str212 = (String) entry2.getValue();
                            xv1.f(str211, "name");
                            xv1.f(str212, "value");
                            zc6.a(str211);
                            zc6.b(str212, str211);
                            arrayList.add(str211);
                            arrayList.add(c24.p0(str212).toString());
                        }
                        ck3 ck3Var4 = new ck3();
                        ck3Var4.h(str8);
                        ck3Var4.e(new sk1((String[]) arrayList.toArray(new String[0])));
                        ul3VarG = ut2Var4.b(ck3Var4.b()).g();
                        if (ul3VarG.f()) {
                            ul3VarG = ul3VarG;
                        } else {
                            ul3VarG = ul3VarG;
                        }
                        ul3VarG.close();
                        return new Video(str8, j21.R, linkedHashMapF4, "application/x-mpegURL", false, false, false, 112, null);
                    }
                }
            }
            String src = ((VixSrcExtractorService.VixSrcApiResponse) sourceApi).getSrc();
            char[] cArr = new char[i];
            cArr[0] = '/';
            strU1 = c24.u0(src, cArr);
            return tk0Var;
        } catch (Exception e7) {
            sc0.r("API call failed: ", e7.getMessage(), "VixSrcDebug");
            throw e7;
        }
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final Video.Server server(Video.Type type) {
        String strF;
        xv1.f(type, "videoType");
        String name = getName();
        String name2 = getName();
        if (type instanceof Video.Type.Episode) {
            Video.Type.Episode episode = (Video.Type.Episode) type;
            strF = getMainUrl() + "/api/tv/" + episode.getTvShow().getId() + "/" + episode.getSeason().getNumber() + "/" + episode.getNumber();
        } else {
            if (!(type instanceof Video.Type.Movie)) {
                throw new ke0();
            }
            strF = sc0.f(getMainUrl(), "/api/movie/", ((Video.Type.Movie) type).getId());
        }
        return new Video.Server(name, name2, strF);
    }
}
