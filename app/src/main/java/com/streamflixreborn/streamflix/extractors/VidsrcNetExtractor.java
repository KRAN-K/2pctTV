package com.streamflixreborn.streamflix.extractors;

import android.net.Uri;
import android.text.Html;
import android.util.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.a36;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.p66;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.u80;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidsrcNetExtractor extends Extractor {
    private final String name = "Vidsrc.net";
    private final String mainUrl = "https://vidsrc-embed.ru";
    private final List<String> aliasUrls = v66.p("https://vsembed.ru");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final ut2 client;

            static {
                tt2 tt2VarA = ae3.a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.e(30L, timeUnit);
                tt2VarA.b(30L, timeUnit);
                client = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
            }

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.p(JsoupConverterFactory.Companion.create());
                r74VarG.D(client);
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                return service.get(str, str2, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("referer") String str2, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidsrcNetExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidsrcNetExtractor", f = "VidsrcNetExtractor.kt", l = {40, 45, 51}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VidsrcNetExtractor.this.extract(null, this);
        }
    }

    private final String IhWrImMIGL(String str) {
        int i;
        String string = c24.X(str).toString();
        ArrayList arrayList = new ArrayList(string.length());
        for (int i2 = 0; i2 < string.length(); i2++) {
            char cCharAt = string.charAt(i2);
            if (('a' > cCharAt || cCharAt >= 'n') && ('A' > cCharAt || cCharAt >= 'N')) {
                if (('n' <= cCharAt && cCharAt < '{') || ('N' <= cCharAt && cCharAt < '[')) {
                    i = cCharAt - '\r';
                }
                arrayList.add(Character.valueOf(cCharAt));
            } else {
                i = cCharAt + '\r';
            }
            cCharAt = (char) i;
            arrayList.add(Character.valueOf(cCharAt));
        }
        byte[] bArrDecode = Base64.decode(c24.X(ic0.a0(arrayList, "", null, null, null, 62)).toString(), 0);
        xv1.e(bArrDecode, "decode(...)");
        return new String(bArrDecode, u80.a);
    }

    private final String JoAHUMCLXV(String str) {
        byte[] bArrDecode = Base64.decode(k24.q(k24.q(c24.X(str).toString(), "-", "+", false), "_", "/", false), 0);
        xv1.e(bArrDecode, "decode(...)");
        String str2 = new String(bArrDecode, u80.a);
        int length = str2.length();
        String str3 = "";
        for (int i = 0; i < length; i++) {
            str3 = str3 + ((char) (str2.charAt(i) - 3));
        }
        return str3;
    }

    private final String KJHidj7det(String str) {
        String strSubstring = str.substring(10, str.length() - 16);
        xv1.e(strSubstring, "substring(...)");
        byte[] bArrDecode = Base64.decode(strSubstring, 0);
        xv1.e(bArrDecode, "decode(...)");
        String str2 = new String(bArrDecode, u80.a);
        String strM0 = c24.m0(str2.length(), k24.p((str2.length() + 31) / 32, "3SAY~#%Y(V%>5d/Yg\"$G[Lh1rK4a;7ok"));
        int length = str2.length();
        String str3 = "";
        for (int i = 0; i < length; i++) {
            str3 = str3 + ((char) (str2.charAt(i) ^ strM0.charAt(i)));
        }
        return str3;
    }

    private final String NdonQLf1Tzyx7bMG(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int iB = a36.b(0, str.length() - 1, 3);
        if (iB >= 0) {
            while (true) {
                int i2 = i + 3;
                String strSubstring = str.substring(i, Math.min(i2, str.length()));
                xv1.e(strSubstring, "substring(...)");
                arrayList.add(strSubstring);
                if (i == iB) {
                    break;
                }
                i = i2;
            }
        }
        return ic0.a0(ic0.m0(arrayList), "", null, null, null, 62);
    }

    private final String Oi3v1dAlaM(String str) {
        byte[] bArrDecode = Base64.decode(k24.q(k24.q(c24.X(str).toString(), "-", "+", false), "_", "/", false), 0);
        xv1.e(bArrDecode, "decode(...)");
        String str2 = new String(bArrDecode, u80.a);
        int length = str2.length();
        String str3 = "";
        for (int i = 0; i < length; i++) {
            str3 = str3 + ((char) (str2.charAt(i) - 5));
        }
        return str3;
    }

    private final String TsA2KGDGux(String str) {
        byte[] bArrDecode = Base64.decode(k24.q(k24.q(c24.X(str).toString(), "-", "+", false), "_", "/", false), 0);
        xv1.e(bArrDecode, "decode(...)");
        String str2 = new String(bArrDecode, u80.a);
        int length = str2.length();
        String str3 = "";
        for (int i = 0; i < length; i++) {
            str3 = str3 + ((char) (str2.charAt(i) - 7));
        }
        return str3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final String decrypt(String str, String str2) throws Exception {
        switch (str.hashCode()) {
            case -2067013265:
                if (str.equals("o2VSUnjnZl")) {
                    return o2VSUnjnZl(str2);
                }
                break;
            case -1611365689:
                if (str.equals("Oi3v1dAlaM")) {
                    return Oi3v1dAlaM(str2);
                }
                break;
            case -1222770887:
                if (str.equals("xTyBxQyGTA")) {
                    return xTyBxQyGTA(str2);
                }
                break;
            case -1176510395:
                if (str.equals("NdonQLf1Tzyx7bMG")) {
                    return NdonQLf1Tzyx7bMG(str2);
                }
                break;
            case -1120108789:
                if (str.equals("JoAHUMCLXV")) {
                    return JoAHUMCLXV(str2);
                }
                break;
            case -235832515:
                if (str.equals("ux8qjPHC66")) {
                    return ux8qjPHC66(str2);
                }
                break;
            case -67178318:
                if (str.equals("TsA2KGDGux")) {
                    return TsA2KGDGux(str2);
                }
                break;
            case 128189634:
                if (str.equals("KJHidj7det")) {
                    return KJHidj7det(str2);
                }
                break;
            case 258656854:
                if (str.equals("eSfH1IRMyL")) {
                    return eSfH1IRMyL(str2);
                }
                break;
            case 1132519359:
                if (str.equals("IhWrImMIGL")) {
                    return IhWrImMIGL(str2);
                }
                break;
            case 1900419062:
                if (str.equals("sXnL9MQIry")) {
                    return sXnL9MQIry(str2);
                }
                break;
        }
        throw new Exception("Encryption type not implemented yet: ".concat(str));
    }

    private final String eSfH1IRMyL(String str) {
        String string = c24.X(str).toString();
        ArrayList arrayList = new ArrayList(string.length());
        int i = 0;
        for (int i2 = 0; i2 < string.length(); i2++) {
            arrayList.add(Character.valueOf((char) (string.charAt(i2) - 1)));
        }
        ArrayList arrayListV = c24.v(2, ic0.a0(arrayList, "", null, null, null, 62));
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayListV, 10));
        int size = arrayListV.size();
        while (i < size) {
            Object obj = arrayListV.get(i);
            i++;
            p66.a(16);
            arrayList2.add(Character.valueOf((char) Integer.parseInt((String) obj, 16)));
        }
        return ic0.a0(arrayList2, "", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0025 A[PHI: r2
  0x0025: PHI (r2v7 char) = (r2v4 char), (r2v11 char) binds: [B:17:0x0038, B:10:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    private final String o2VSUnjnZl(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if ('a' <= cCharAt && cCharAt < '{') {
                cCharAt = (char) (cCharAt - 3);
                if (xv1.g(cCharAt, 97) < 0) {
                    cCharAt = (char) (cCharAt + 26);
                }
            } else if ('A' <= cCharAt && cCharAt < '[') {
                cCharAt = (char) (cCharAt - 3);
                if (xv1.g(cCharAt, 65) < 0) {
                    cCharAt = (char) (cCharAt + 26);
                }
            }
            arrayList.add(Character.valueOf(cCharAt));
        }
        return ic0.a0(arrayList, "", null, null, null, 62);
    }

    private final String sXnL9MQIry(String str) {
        ArrayList arrayListV = c24.v(2, str);
        ArrayList arrayList = new ArrayList(kc0.B(arrayListV, 10));
        int size = arrayListV.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListV.get(i);
            i++;
            p66.a(16);
            arrayList.add(Character.valueOf((char) Integer.parseInt((String) obj, 16)));
        }
        String strA0 = ic0.a0(arrayList, "", null, null, null, 62);
        int length = strA0.length();
        String str2 = "";
        String str3 = "";
        for (int i2 = 0; i2 < length; i2++) {
            str3 = str3 + ((char) (strA0.charAt(i2) ^ "pWB9V)[*4I`nJpp?ozyB~dbr9yt!_n4u".charAt(i2 % 32)));
        }
        int length2 = str3.length();
        for (int i3 = 0; i3 < length2; i3++) {
            str2 = str2 + ((char) (str3.charAt(i3) - 3));
        }
        byte[] bArrDecode = Base64.decode(str2, 0);
        xv1.e(bArrDecode, "decode(...)");
        return new String(bArrDecode, u80.a);
    }

    private final String ux8qjPHC66(String str) {
        ArrayList arrayListV = c24.v(2, c24.X(str).toString());
        ArrayList arrayList = new ArrayList(kc0.B(arrayListV, 10));
        int size = arrayListV.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListV.get(i);
            i++;
            p66.a(16);
            arrayList.add(Character.valueOf((char) Integer.parseInt((String) obj, 16)));
        }
        String strA0 = ic0.a0(arrayList, "", null, null, null, 62);
        int length = strA0.length();
        String str2 = "";
        for (int i2 = 0; i2 < length; i2++) {
            str2 = str2 + ((char) (strA0.charAt(i2) ^ "X9a(O;FMV2-7VO5x;Ao\u0005:dN1NoFs?j,".charAt(i2 % 31)));
        }
        return str2;
    }

    private final String xTyBxQyGTA(String str) {
        String string = c24.X(str).toString();
        StringBuilder sb = new StringBuilder();
        int i = 0;
        int i2 = 0;
        while (i < string.length()) {
            char cCharAt = string.charAt(i);
            int i3 = i2 + 1;
            if (i2 % 2 == 0) {
                sb.append(cCharAt);
            }
            i++;
            i2 = i3;
        }
        String string2 = sb.toString();
        xv1.e(string2, "toString(...)");
        byte[] bArrDecode = Base64.decode(string2, 0);
        xv1.e(bArrDecode, "decode(...)");
        return new String(bArrDecode, u80.a);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r18v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v25, types: [j21] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v31, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        VidsrcNetExtractor vidsrcNetExtractor;
        Service service;
        Object obj;
        String str3;
        String strH;
        Object obj2;
        b92 b92VarD;
        String str4;
        String strConcat;
        Object obj3;
        String str5;
        VidsrcNetExtractor vidsrcNetExtractor2;
        String str6;
        String strDecrypt;
        String str7;
        ?? arrayList;
        boolean z;
        boolean z2;
        Object subtitle;
        UserPreferences userPreferences;
        String providerLanguage;
        String providerLanguage2;
        String str8;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj4 = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj4);
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = str;
            anonymousClass2.L$2 = serviceBuild;
            anonymousClass2.label = 1;
            str2 = null;
            Object obj5 = Service.DefaultImpls.get$default(serviceBuild, str, null, anonymousClass2, 2, null);
            if (obj5 != tk0Var) {
                vidsrcNetExtractor = this;
                service = serviceBuild;
                obj = obj5;
                str3 = str;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            Service service2 = (Service) anonymousClass2.L$2;
            str3 = (String) anonymousClass2.L$1;
            vidsrcNetExtractor = (VidsrcNetExtractor) anonymousClass2.L$0;
            o56.d(obj4);
            obj = obj4;
            str2 = null;
            service = service2;
        } else {
            if (i2 == 2) {
                strH = (String) anonymousClass2.L$2;
                Service service3 = (Service) anonymousClass2.L$1;
                vidsrcNetExtractor = (VidsrcNetExtractor) anonymousClass2.L$0;
                o56.d(obj4);
                obj2 = obj4;
                str2 = null;
                service = service3;
                Pattern patternCompile = Pattern.compile("src: '(/prorcp/.*?)'");
                xv1.e(patternCompile, "compile(...)");
                String strV = ((bx0) obj2).V();
                xv1.e(strV, "toString(...)");
                b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
                if (b92VarD != null || (str4 = (String) ((z82) b92VarD.a()).get(1)) == null || (strConcat = c24.i0(strH, "/rcp", strH).concat(str4)) == null) {
                    throw new Exception("Can't retrieve prorcp");
                }
                anonymousClass2.L$0 = vidsrcNetExtractor;
                anonymousClass2.L$1 = strH;
                anonymousClass2.L$2 = str2;
                anonymousClass2.label = 3;
                obj3 = service.get(strConcat, strH, anonymousClass2);
                if (obj3 != tk0Var) {
                    str5 = strH;
                    vidsrcNetExtractor2 = vidsrcNetExtractor;
                }
                return tk0Var;
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str5 = (String) anonymousClass2.L$1;
            vidsrcNetExtractor2 = (VidsrcNetExtractor) anonymousClass2.L$0;
            o56.d(obj4);
            obj3 = obj4;
            str2 = null;
        }
        String strV2 = ((bx0) obj3).V();
        xv1.e(strV2, "toString(...)");
        Pattern patternCompile2 = Pattern.compile("Playerjs.*file: ([a-zA-Z0-9]*?) ,");
        xv1.e(patternCompile2, "compile(...)");
        Matcher matcher = patternCompile2.matcher(strV2);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strV2);
        String str9 = "";
        if (b92VarA == null || (str6 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            str6 = "";
        }
        if (c24.J(str6)) {
            b92 b92VarA2 = b56.a(t00.x("Playerjs.*file: \"([^\"]*?)\" ,", "compile(...)", strV2, "matcher(...)"), 0, strV2);
            strDecrypt = b92VarA2 != null ? (String) ((z82) b92VarA2.a()).get(1) : str2;
        } else {
            String str10 = "<div id=\"" + str6 + "\" style=\"display:none;\">\\s*(.*?)\\s*</div>";
            xv1.f(str10, "pattern");
            Pattern patternCompile3 = Pattern.compile(str10);
            xv1.e(patternCompile3, "compile(...)");
            b92 b92VarD2 = t00.d(patternCompile3, strV2, "matcher(...)", 0, strV2);
            if (b92VarD2 == null || (str8 = (String) ((z82) b92VarD2.a()).get(1)) == null) {
                throw new Exception("Can't retrieve encrypted source");
            }
            strDecrypt = vidsrcNetExtractor2.decrypt(str6, str8);
        }
        if (strDecrypt == null || c24.J(strDecrypt)) {
            throw new Exception("Can't retrieve file");
        }
        String str11 = (String) ic0.V(c24.a0(strDecrypt, new String[]{" or "}, 0, 6));
        if (str11 == null) {
            throw new Exception("No stream found after decryption");
        }
        String strR = cd2.r("\\{[a-z]\\d+\\}", "compile(...)", str11, "quibblezoomfable.com", "replaceAll(...)");
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile4 = Pattern.compile("default_subtitles\\s*=\\s*[\"']([^\"']+)[\"']", hl0.y(32));
        xv1.e(patternCompile4, "compile(...)");
        Matcher matcher2 = patternCompile4.matcher(strV2);
        xv1.e(matcher2, "matcher(...)");
        b92 b92VarA3 = b56.a(matcher2, 0, strV2);
        if (b92VarA3 == null || (str7 = (String) ((z82) b92VarA3.a()).get(1)) == null) {
            str7 = "";
        }
        if (c24.J(str7)) {
            arrayList = j21.R;
        } else {
            Uri uri = Uri.parse(str5);
            String strF = sc0.f(uri.getScheme(), "://", uri.getHost());
            if (str7.length() > 0 && (providerLanguage = (userPreferences = UserPreferences.INSTANCE).getProviderLanguage()) != null && providerLanguage.length() != 0 && !xv1.a(userPreferences.getProviderLanguage(), TranslateLanguage.ENGLISH) && (providerLanguage2 = userPreferences.getProviderLanguage()) != null) {
                str9 = providerLanguage2;
            }
            List<String> listA0 = c24.a0(str7, new String[]{","}, 0, 6);
            arrayList = new ArrayList();
            boolean z3 = false;
            for (String str12 : listA0) {
                String strF0 = c24.f0(str12, "[", str12);
                String strI0 = c24.i0(strF0, "]", strF0);
                String strF1 = c24.f0(str12, "]", str12);
                if (k24.u(strF1, "/", false)) {
                    String string = Html.fromHtml(strI0).toString();
                    String strF2 = sc0.f(strF, "/", strF1);
                    if (z3 || str9.length() <= 0 || !c24.w(strI0, str9, true)) {
                        z = false;
                    } else {
                        z3 = true;
                        z = true;
                    }
                    z2 = z3;
                    subtitle = new Video.Subtitle(string, strF2, z, false, 8, null);
                } else {
                    z2 = z3;
                    subtitle = str2;
                }
                if (subtitle != null) {
                    arrayList.add(subtitle);
                }
                z3 = z2;
            }
        }
        return new Video(strR, arrayList, t00.v("Referer", str5), null, false, false, false, 120, null);
        c11 c11VarB0 = ((bx0) obj).b0("iframe#player_iframe");
        if (c11VarB0 != null && (strH = c11VarB0.h("src")) != null) {
            if (k24.u(strH, "//", false)) {
                strH = "https:".concat(strH);
            }
            if (strH != null) {
                anonymousClass2.L$0 = vidsrcNetExtractor;
                anonymousClass2.L$1 = service;
                anonymousClass2.L$2 = strH;
                anonymousClass2.label = 2;
                obj2 = service.get(strH, str3, anonymousClass2);
                if (obj2 != tk0Var) {
                    Pattern patternCompile5 = Pattern.compile("src: '(/prorcp/.*?)'");
                    xv1.e(patternCompile5, "compile(...)");
                    String strV3 = ((bx0) obj2).V();
                    xv1.e(strV3, "toString(...)");
                    b92VarD = t00.d(patternCompile5, strV3, "matcher(...)", 0, strV3);
                    if (b92VarD != null) {
                    }
                    throw new Exception("Can't retrieve prorcp");
                }
                return tk0Var;
            }
        }
        throw new Exception("Can't retrieve rcp");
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

    public final Video.Server server(Video.Type type) {
        String strF;
        xv1.f(type, "videoType");
        String name = getName();
        String name2 = getName();
        if (type instanceof Video.Type.Episode) {
            Video.Type.Episode episode = (Video.Type.Episode) type;
            strF = getMainUrl() + "/embed/tv?tmdb=" + episode.getTvShow().getId() + "&season=" + episode.getSeason().getNumber() + "&episode=" + episode.getNumber();
        } else {
            if (!(type instanceof Video.Type.Movie)) {
                throw new ke0();
            }
            strF = sc0.f(getMainUrl(), "/embed/movie?tmdb=", ((Video.Type.Movie) type).getId());
        }
        return new Video.Server(name, name2, strF);
    }
}
