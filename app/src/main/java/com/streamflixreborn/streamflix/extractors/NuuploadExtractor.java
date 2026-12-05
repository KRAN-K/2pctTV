package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.a42;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.df1;
import defpackage.dm3;
import defpackage.f11;
import defpackage.ic0;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mx2;
import defpackage.ni3;
import defpackage.o56;
import defpackage.oc0;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.s66;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tk1;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u02;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xg1;
import defpackage.xv1;
import defpackage.y32;
import defpackage.y82;
import defpackage.yg;
import defpackage.z82;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class NuuploadExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36";
    private final String name = "Nuupload";
    private final String mainUrl = "https://nupload.top/";
    private final List<String> aliasUrls = jc0.v("https://nupupload.top/", "https://nupload.top", "https://ap.nupload.me/", "https://nupload.me/");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class FetchedPage {
        private final bx0 document;
        private final String finalUrl;
        private final String html;

        public FetchedPage(String str, String str2, bx0 bx0Var) {
            xv1.f(str, "html");
            xv1.f(str2, "finalUrl");
            xv1.f(bx0Var, "document");
            this.html = str;
            this.finalUrl = str2;
            this.document = bx0Var;
        }

        public static /* synthetic */ FetchedPage copy$default(FetchedPage fetchedPage, String str, String str2, bx0 bx0Var, int i, Object obj) {
            if ((i & 1) != 0) {
                str = fetchedPage.html;
            }
            if ((i & 2) != 0) {
                str2 = fetchedPage.finalUrl;
            }
            if ((i & 4) != 0) {
                bx0Var = fetchedPage.document;
            }
            return fetchedPage.copy(str, str2, bx0Var);
        }

        public final String component1() {
            return this.html;
        }

        public final String component2() {
            return this.finalUrl;
        }

        public final bx0 component3() {
            return this.document;
        }

        public final FetchedPage copy(String str, String str2, bx0 bx0Var) {
            xv1.f(str, "html");
            xv1.f(str2, "finalUrl");
            xv1.f(bx0Var, "document");
            return new FetchedPage(str, str2, bx0Var);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FetchedPage)) {
                return false;
            }
            FetchedPage fetchedPage = (FetchedPage) obj;
            return xv1.a(this.html, fetchedPage.html) && xv1.a(this.finalUrl, fetchedPage.finalUrl) && xv1.a(this.document, fetchedPage.document);
        }

        public final bx0 getDocument() {
            return this.document;
        }

        public final String getFinalUrl() {
            return this.finalUrl;
        }

        public final String getHtml() {
            return this.html;
        }

        public int hashCode() {
            return this.document.hashCode() + sc0.c(this.html.hashCode() * 31, 31, this.finalUrl);
        }

        public String toString() {
            String str = this.html;
            String str2 = this.finalUrl;
            bx0 bx0Var = this.document;
            StringBuilder sbT = t00.t("FetchedPage(html=", str, ", finalUrl=", str2, ", document=");
            sbT.append(bx0Var);
            sbT.append(")");
            return sbT.toString();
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
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.h = true;
                tt2VarA.i = true;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.b(30L, timeUnit);
                tt2VarA.e(30L, timeUnit);
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarF, Service.class, "create(...)");
            }
        }

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", "Referer: https://nupload.top/"})
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.NuuploadExtractor$findDelegatedLink$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass1 extends u02 implements df1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // defpackage.df1
        public final String invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            return c24.p0(str).toString();
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.NuuploadExtractor$findDelegatedLink$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass2 extends u02 implements df1 {
        final /* synthetic */ String $pageUrl;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str) {
            super(1);
            this.$pageUrl = str;
        }

        @Override // defpackage.df1
        public final String invoke(String str) {
            xv1.f(str, TranslateLanguage.ITALIAN);
            return NuuploadExtractor.this.normalizeDelegatedCandidate(str, this.$pageUrl);
        }
    }

    private final String absolutize(String str, String str2) {
        String string = c24.p0(str).toString();
        if (k24.u(string, "http://", false) || k24.u(string, "https://", false)) {
            return string;
        }
        if (k24.u(string, "//", false)) {
            return "https:".concat(string);
        }
        if (!k24.u(string, "/", false)) {
            return string;
        }
        URL url = new URL(str2);
        return cd2.q(url.getProtocol(), "://", url.getHost(), string);
    }

    private final String decodeUrlParameter(String str) throws UnsupportedEncodingException {
        cq1 cq1VarC;
        String strH;
        xv1.f(str, "<this>");
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str);
            cq1VarC = bq1Var.c();
        } catch (IllegalArgumentException unused) {
            cq1VarC = null;
        }
        if (cq1VarC != null && (strH = cq1VarC.h("url")) != null) {
            String strDecode = URLDecoder.decode(strH, "UTF-8");
            xv1.c(strDecode);
            if (k24.u(strDecode, "http", false)) {
                return strDecode;
            }
        }
        return null;
    }

    private final String extractObfuscatedNuuploadSource(String str, String str2) {
        String str3;
        Integer numK;
        String str4;
        String str5;
        Matcher matcherY = t00.y("String\\.fromCharCode\\(parseInt\\(atob\\(value\\)\\.replace\\(/\\\\D/g,''\\)\\)\\s*-\\s*(\\d+)\\)", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA = b56.a(matcherY, 0, str);
        String string = null;
        if (b92VarA != null && (str3 = (String) ic0.W(1, b92VarA.a())) != null && (numK = j24.k(str3)) != null) {
            int iIntValue = numK.intValue();
            b92 b92VarA2 = b56.a(t00.x("var\\s+\\w+\\s*=\\s*\\[((?:\"[^\"]*\"|'[^']*')(?:\\s*,\\s*(?:\"[^\"]*\"|'[^']*'))*)]", "compile(...)", str, "matcher(...)"), 0, str);
            if (b92VarA2 != null && (str4 = (String) ic0.W(1, b92VarA2.a())) != null) {
                List listO = as3.o(as3.k(t00.c("[\"']([^\"']+)[\"']", str4), NuuploadExtractor$extractObfuscatedNuuploadSource$encodedParts$1.INSTANCE));
                if (!listO.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it = listO.iterator();
                    while (it.hasNext()) {
                        String strSafeBase64Decode = safeBase64Decode((String) it.next());
                        if (strSafeBase64Decode != null) {
                            Pattern patternCompile = Pattern.compile("\\D");
                            xv1.e(patternCompile, "compile(...)");
                            String strReplaceAll = patternCompile.matcher(strSafeBase64Decode).replaceAll("");
                            xv1.e(strReplaceAll, "replaceAll(...)");
                            Integer numK2 = j24.k(strReplaceAll);
                            if (numK2 != null) {
                                sb.append((char) (numK2.intValue() - iIntValue));
                            }
                        }
                    }
                    String string2 = sb.toString();
                    xv1.e(string2, "toString(...)");
                    String string3 = c24.p0(string2).toString();
                    if (k24.u(string3, "http", false)) {
                        b92 b92VarA3 = b56.a(t00.x("var\\s+sesz\\s*=\\s*[\"']([^\"']+)[\"']", "compile(...)", str, "matcher(...)"), 0, str);
                        if (b92VarA3 != null && (str5 = (String) ic0.W(1, b92VarA3.a())) != null) {
                            string = c24.p0(str5).toString();
                        }
                        if (string != null && !c24.J(string)) {
                            string3 = string3 + (c24.x(string3, '?') ? '&' : '?') + "s=" + string;
                        }
                        return absolutize(string3, str2);
                    }
                }
            }
        }
        return null;
    }

    private final FetchedPage fetchPage(String str) {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c(DnsResolver.INSTANCE.getDoh());
        tt2VarA.h = true;
        tt2VarA.i = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(30L, timeUnit);
        tt2VarA.e(30L, timeUnit);
        ut2 ut2Var = new ut2(tt2VarA);
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
        ck3Var.d("Referer", getMainUrl());
        ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
        wl3 wl3Var = ul3VarG.X;
        String strQ = wl3Var != null ? wl3Var.q() : null;
        if (strQ == null) {
            strQ = "";
        }
        String str2 = ul3VarG.R.a.i;
        bx0 bx0VarB = mx2.b(strQ, str2);
        xv1.c(bx0VarB);
        return new FetchedPage(strQ, str2, bx0VarB);
    }

    private final String findDelegatedLink(bx0 bx0Var, String str, List<String> list) throws UnsupportedEncodingException {
        String strNormalizeDelegatedCandidate;
        String strH;
        c11 c11VarB0 = bx0Var.b0("iframe[src]");
        String strH2 = c11VarB0 != null ? c11VarB0.h("src") : null;
        c11 c11VarB1 = bx0Var.b0("a[href*='embed'], a[href*='watch'], a[href*='voe'], a[href*='filemoon']");
        String strH3 = c11VarB1 != null ? c11VarB1.h("href") : null;
        c11 c11VarB2 = bx0Var.b0("meta[http-equiv=refresh]");
        String str2 = (String) as3.g(as3.l(as3.k(ic0.L(yg.v(new String[]{strH2, strH3, (c11VarB2 == null || (strH = c11VarB2.h("content")) == null) ? null : c24.f0(strH, "url=", "")})), AnonymousClass1.INSTANCE), new AnonymousClass2(str)));
        if (str2 != null) {
            return str2;
        }
        for (String str3 : list) {
            ni3 ni3Var = ni3.IGNORE_CASE;
            Iterator it = jc0.v(new mi3("window\\.location(?:\\.href|\\.replace)?\\(['\"]([^'\"]+)['\"]\\)", ni3Var), new mi3("window\\.location\\.href\\s*=\\s*['\"]([^'\"]+)['\"]", ni3Var), new mi3("location\\.href\\s*=\\s*['\"]([^'\"]+)['\"]", ni3Var), new mi3("[\"']((?:https?:)?//[^\"'\\\\\\s<]+(?:voe|streamtape|filemoon|vidhide|streamwish|upzone|nupload)[^\"'\\\\\\s<]*)[\"']", ni3Var)).iterator();
            while (it.hasNext()) {
                xg1 xg1Var = new xg1(mi3.c((mi3) it.next(), str3));
                while (xg1Var.hasNext()) {
                    String str4 = (String) ic0.c0(((b92) ((y82) xg1Var.next())).a());
                    if (str4 == null) {
                        str4 = "";
                    }
                    String strNormalizeDelegatedCandidate2 = normalizeDelegatedCandidate(str4, str);
                    if (strNormalizeDelegatedCandidate2 != null) {
                        return strNormalizeDelegatedCandidate2;
                    }
                }
            }
            xg1 xg1Var2 = new xg1(t00.c("[\"'](aHR0[a-zA-Z0-9+/=]{20,})[\"']", str3));
            while (xg1Var2.hasNext()) {
                String strSafeBase64Decode = safeBase64Decode((String) ((z82) ((b92) ((y82) xg1Var2.next())).a()).get(1));
                if (strSafeBase64Decode != null && (strNormalizeDelegatedCandidate = normalizeDelegatedCandidate(strSafeBase64Decode, str)) != null) {
                    return strNormalizeDelegatedCandidate;
                }
            }
        }
        return null;
    }

    private final String findDirectSource(bx0 bx0Var, String str, List<String> list) {
        String str2;
        String strH;
        String string;
        c11 c11VarB0 = bx0Var.b0("source[src], video[src]");
        if (c11VarB0 != null && (strH = c11VarB0.h("src")) != null && (string = c24.p0(strH).toString()) != null) {
            if (c24.J(string)) {
                string = null;
            }
            if (string != null) {
                return absolutize(string, str);
            }
        }
        ni3 ni3Var = ni3.IGNORE_CASE;
        List listV = jc0.v(new mi3("[\"']file[\"']\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.(?:m3u8|mp4)[^\"']*)[\"']", ni3Var), new mi3("[\"']src[\"']\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.(?:m3u8|mp4)[^\"']*)[\"']", ni3Var), new mi3("[\"']hls\\d*[\"']\\s*[:=]\\s*[\"']((?:https?://|/)[^\"']+\\.m3u8[^\"']*)[\"']", ni3Var), new mi3("sources?\\s*:\\s*\\[\\s*\\{[^}]*file\\s*:\\s*[\"']((?:https?://|/)[^\"']+)[\"']", ni3Var), new mi3("https?://[^\"'\\\\\\s<]+\\.m3u8[^\"'\\\\\\s<]*", ni3Var), new mi3("https?://[^\"'\\\\\\s<]+\\.mp4[^\"'\\\\\\s<]*", ni3Var));
        for (String str3 : list) {
            String strExtractObfuscatedNuuploadSource = extractObfuscatedNuuploadSource(str3, str);
            if (strExtractObfuscatedNuuploadSource != null) {
                return strExtractObfuscatedNuuploadSource;
            }
            Iterator it = listV.iterator();
            while (it.hasNext()) {
                b92 b92VarB = ((mi3) it.next()).b(str3);
                if (b92VarB == null || (str2 = (String) ic0.c0(b92VarB.a())) == null || c24.J(str2)) {
                    str2 = null;
                }
                if (str2 != null) {
                    return absolutize(str2, str);
                }
            }
            xg1 xg1Var = new xg1(t00.c("[\"'](aHR0[a-zA-Z0-9+/=]{20,})[\"']", str3));
            while (xg1Var.hasNext()) {
                String strSafeBase64Decode = safeBase64Decode((String) ((z82) ((b92) ((y82) xg1Var.next())).a()).get(1));
                if (strSafeBase64Decode != null) {
                    String string2 = c24.p0(strSafeBase64Decode).toString();
                    if (k24.u(string2, "http", false) && (c24.w(string2, ".m3u8", false) || c24.w(string2, ".mp4", false))) {
                        return absolutize(string2, str);
                    }
                }
            }
        }
        return null;
    }

    private final boolean isInternalNuuploadUrl(String str) {
        cq1 cq1VarC;
        String str2;
        xv1.f(str, "<this>");
        String lowerCase = null;
        try {
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str);
            cq1VarC = bq1Var.c();
        } catch (IllegalArgumentException unused) {
            cq1VarC = null;
        }
        if (cq1VarC != null && (str2 = cq1VarC.d) != null) {
            lowerCase = str2.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
        }
        if (lowerCase == null) {
            lowerCase = "";
        }
        return !c24.J(lowerCase) && (c24.w(lowerCase, "nupload.top", false) || c24.w(lowerCase, "nupload.me", false) || c24.w(lowerCase, "nupupload.top", false));
    }

    private final boolean isLikelyHlsSessionUrl(String str, String str2, List<String> list) {
        if (c24.w(str2, "/watch/", false) && c24.w(str, "?s=", false) && (list == null || !list.isEmpty())) {
            for (String str3 : list) {
                if ((c24.w(str3, "jwplayer(", true) && c24.w(str3, "type:\"hls\"", true)) || c24.w(str3, "type:'hls'", true) || c24.w(str3, "type:\"application/vnd.apple.mpegurl\"", true) || (c24.w(str3, "file:", true) && c24.w(str3, "?s=", true))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String normalizeDelegatedCandidate(String str, String str2) throws UnsupportedEncodingException {
        String strQ0 = c24.q0(c24.S(c24.p0(str).toString(), "src="), '\"', '\'');
        if (!c24.J(strQ0)) {
            String strDecodeUrlParameter = decodeUrlParameter(strQ0);
            if (strDecodeUrlParameter != null) {
                return strDecodeUrlParameter;
            }
            String strAbsolutize = absolutize(strQ0, str2);
            if (k24.u(strAbsolutize, "http", false) && !strAbsolutize.equals(str2) && !isInternalNuuploadUrl(strAbsolutize)) {
                return strAbsolutize;
            }
        }
        return null;
    }

    private final String resolvePlayableUrl(String str, String str2) {
        Object objA;
        if (!k24.u(str, "http", false)) {
            return str;
        }
        tt2 tt2VarA = ae3.a();
        tt2VarA.c(DnsResolver.INSTANCE.getDoh());
        tt2VarA.h = true;
        tt2VarA.i = true;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(30L, timeUnit);
        tt2VarA.e(30L, timeUnit);
        ut2 ut2Var = new ut2(tt2VarA);
        URL url = new URL(str2);
        String strQ = cd2.q(url.getProtocol(), "://", url.getHost(), "/");
        String strF = sc0.f(url.getProtocol(), "://", url.getHost());
        try {
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
            ck3Var.d("Referer", strQ);
            ck3Var.d("Origin", strF);
            ck3Var.d("Accept", "*/*");
            ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
            try {
                objA = ul3VarG.R.a.i;
                ul3VarG.close();
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(ul3VarG, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        Object obj = str;
        if (!(objA instanceof dm3)) {
            obj = objA;
        }
        return (String) obj;
    }

    private final String safeBase64Decode(String str) {
        Object objA;
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.e(bArrDecode, "decode(...)");
            objA = c24.p0(new String(bArrDecode, u80.a)).toString();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        return (String) objA;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        String str2;
        Video.Subtitle subtitle;
        String strDecodeUrlParameter = decodeUrlParameter(str);
        if (strDecodeUrlParameter != null) {
            return Extractor.Companion.extract$default(Extractor.Companion, strDecodeUrlParameter, null, qj0Var, 2, null);
        }
        FetchedPage fetchedPageFetchPage = fetchPage(str);
        bx0 document = fetchedPageFetchPage.getDocument();
        a42 a42VarD = v66.d();
        a42VarD.add(fetchedPageFetchPage.getHtml());
        f11 f11VarA0 = document.a0("script");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = f11VarA0.get(i2);
            i2++;
            String strR = ((c11) obj).R();
            xv1.c(strR);
            if (!c24.J(strR)) {
                a42VarD.add(strR);
            }
        }
        a42 a42VarA = v66.a(a42VarD);
        ArrayList arrayList = new ArrayList();
        ListIterator listIterator = a42VarA.listIterator(0);
        while (true) {
            y32 y32Var = (y32) listIterator;
            String strUnpack = null;
            if (!y32Var.hasNext()) {
                break;
            }
            String str3 = (String) y32Var.next();
            JsUnpacker jsUnpacker = new JsUnpacker(str3);
            if (!jsUnpacker.detect()) {
                jsUnpacker = null;
            }
            if (jsUnpacker != null) {
                strUnpack = jsUnpacker.unpack();
            }
            oc0.F(yg.v(new String[]{str3, strUnpack}), arrayList);
        }
        List<String> listO = ic0.O(arrayList);
        String strFindDelegatedLink = findDelegatedLink(document, fetchedPageFetchPage.getFinalUrl(), listO);
        if (strFindDelegatedLink != null) {
            return Extractor.Companion.extract$default(Extractor.Companion, strFindDelegatedLink, null, qj0Var, 2, null);
        }
        String strFindDirectSource = findDirectSource(document, fetchedPageFetchPage.getFinalUrl(), listO);
        if (strFindDirectSource == null) {
            throw new Exception("No playable source found for Nuupload");
        }
        String strResolvePlayableUrl = resolvePlayableUrl(strFindDirectSource, fetchedPageFetchPage.getFinalUrl());
        String str4 = "application/x-mpegURL";
        if (c24.w(strResolvePlayableUrl, ".m3u8", true) || isLikelyHlsSessionUrl(strResolvePlayableUrl, fetchedPageFetchPage.getFinalUrl(), listO)) {
            str2 = str4;
        } else if (c24.w(strResolvePlayableUrl, ".mp4", true)) {
            str4 = "video/mp4";
            str2 = str4;
        } else {
            str2 = null;
        }
        f11 f11VarA1 = document.a0("track[src]");
        ArrayList arrayListU = t00.u(f11VarA1, "select(...)");
        int size2 = f11VarA1.size();
        while (i < size2) {
            Object obj2 = f11VarA1.get(i);
            i++;
            c11 c11Var = (c11) obj2;
            String strO = cd2.o(c11Var, "src", "attr(...)");
            if (c24.J(strO)) {
                subtitle = null;
            } else {
                String strH = c11Var.h("label");
                if (c24.J(strH)) {
                    strH = c11Var.h("srclang");
                    if (c24.J(strH)) {
                        strH = "Subtitle";
                    }
                }
                subtitle = new Video.Subtitle(strH, absolutize(strO, fetchedPageFetchPage.getFinalUrl()), c11Var.u("default"), c11Var.u("default"));
            }
            if (subtitle != null) {
                arrayListU.add(subtitle);
            }
        }
        return new Video(strResolvePlayableUrl, arrayListU, q82.e(new qw2("Referer", cd2.q(new URL(fetchedPageFetchPage.getFinalUrl()).getProtocol(), "://", new URL(fetchedPageFetchPage.getFinalUrl()).getHost(), "/")), new qw2("Origin", sc0.f(new URL(fetchedPageFetchPage.getFinalUrl()).getProtocol(), "://", new URL(fetchedPageFetchPage.getFinalUrl()).getHost()))), str2, false, false, false, 112, null);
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
}
