package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.ck3;
import defpackage.dm3;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux;
import defpackage.xv1;
import defpackage.z82;
import java.net.URL;
import java.util.regex.Matcher;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class GuploadExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36";
    private final ut2 client;
    private final GuploadService service;
    private final String name = "Gupload";
    private final String mainUrl = "https://gupload.xyz";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface GuploadService {
        @mg1
        Object get(@qv4 String str, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.GuploadExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.GuploadExtractor", f = "GuploadExtractor.kt", l = {46}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return GuploadExtractor.this.extract(null, this);
        }
    }

    public GuploadExtractor() {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.GuploadExtractor$special$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", NekostreamExtractor.USER_AGENT);
                return kg3Var.b(ck3VarB.b());
            }
        });
        ut2 ut2Var = new ut2(tt2VarA);
        this.client = ut2Var;
        r74 r74Var = new r74(21);
        r74Var.w(getMainUrl() + "/");
        r74Var.p(new ux(2));
        r74Var.S = ut2Var;
        this.service = (GuploadService) r74Var.z().b(GuploadService.class);
    }

    private final String findDirectConfigVideoUrl(String str) {
        Object objA;
        String strW;
        String strFindObjectLiteralAfter = findObjectLiteralAfter(str, "const config");
        if (strFindObjectLiteralAfter == null && (strFindObjectLiteralAfter = findObjectLiteralAfter(str, "var config")) == null) {
            strFindObjectLiteralAfter = findObjectLiteralAfter(str, "let config");
        }
        if (strFindObjectLiteralAfter == null) {
            return null;
        }
        try {
            objA = new tw1(strFindObjectLiteralAfter);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        tw1 tw1Var = (tw1) objA;
        if (tw1Var == null || (strW = tw1Var.w("videoUrl", "")) == null || c24.J(strW)) {
            return null;
        }
        return strW;
    }

    private final String findLegacyConfigVideoUrl(String str) {
        String str2;
        b92 b92VarA;
        String str3;
        String strXd;
        Object objA;
        String strW;
        Matcher matcherY = t00.y("_p\\s*=\\s*\\[([^\\]]+)]", "compile(...)", str, "input", str);
        xv1.e(matcherY, "matcher(...)");
        b92 b92VarA2 = b56.a(matcherY, 0, str);
        if (b92VarA2 == null || (str2 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
            return null;
        }
        String strJ = as3.j(t00.c("[\"']([^\"']+)[\"']", str2), "", GuploadExtractor$findLegacyConfigVideoUrl$key$1.INSTANCE, 30);
        if (strJ.length() <= 0) {
            strJ = null;
        }
        if (strJ == null || (b92VarA = b56.a(t00.x("_cfg\\s*=\\s*_(?:dp|xd)\\([\"']([^\"']+)[\"']\\)", "compile(...)", str, "matcher(...)"), 0, str)) == null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null || (strXd = xd(str3, strJ)) == null) {
            return null;
        }
        try {
            objA = new tw1(strXd);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        tw1 tw1Var = (tw1) objA;
        if (tw1Var == null || (strW = tw1Var.w("videoUrl", "")) == null || c24.J(strW)) {
            return null;
        }
        return strW;
    }

    private final String findObjectLiteralAfter(String str, String str2) {
        int iG;
        int iH = c24.H(str, str2, 0, false, 6);
        if (iH != -1 && (iG = c24.G(str, '{', iH, 4)) != -1) {
            int length = str.length();
            Character chValueOf = null;
            boolean z = false;
            int i = 0;
            for (int i2 = iG; i2 < length; i2++) {
                char cCharAt = str.charAt(i2);
                if (chValueOf != null) {
                    if (z) {
                        z = false;
                    } else if (cCharAt == '\\') {
                        z = true;
                    } else if (cCharAt == chValueOf.charValue()) {
                        chValueOf = null;
                    }
                } else if (cCharAt == '\"' || cCharAt == '\'') {
                    chValueOf = Character.valueOf(cCharAt);
                } else if (cCharAt == '{') {
                    i++;
                } else if (cCharAt == '}' && (i = i - 1) == 0) {
                    String strSubstring = str.substring(iG, i2 + 1);
                    xv1.e(strSubstring, "substring(...)");
                    return strSubstring;
                }
            }
        }
        return null;
    }

    private final String xd(String str, String str2) {
        try {
            if (!c24.w(str, "~", false)) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(c24.f0(str, "~", str), 0);
            StringBuilder sb = new StringBuilder();
            int length = bArrDecode.length;
            for (int i = 0; i < length; i++) {
                sb.append((char) (bArrDecode[i] ^ str2.charAt(i % str2.length())));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        GuploadExtractor guploadExtractor;
        Object objA;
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
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj);
            GuploadService guploadService = this.service;
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = str;
            anonymousClass1.label = 1;
            obj = guploadService.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
            guploadExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) anonymousClass1.L$1;
            GuploadExtractor guploadExtractor2 = (GuploadExtractor) anonymousClass1.L$0;
            o56.d(obj);
            guploadExtractor = guploadExtractor2;
        }
        String str2 = (String) obj;
        try {
            URL url = new URL(str);
            objA = url.getProtocol() + "://" + url.getHost();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object mainUrl = guploadExtractor.getMainUrl();
        if (objA instanceof dm3) {
            objA = mainUrl;
        }
        String str3 = (String) objA;
        String strFindDirectConfigVideoUrl = guploadExtractor.findDirectConfigVideoUrl(str2);
        if (strFindDirectConfigVideoUrl == null && (strFindDirectConfigVideoUrl = guploadExtractor.findLegacyConfigVideoUrl(str2)) == null) {
            throw new Exception("Video URL not found in Gupload page");
        }
        return new Video(strFindDirectConfigVideoUrl, null, q82.e(new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/131.0.0.0 Safari/537.36"), new qw2("Referer", str3)), null, false, false, false, 122, null);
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
