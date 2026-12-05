package com.streamflixreborn.streamflix.extractors;

import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.ck3;
import defpackage.hl0;
import defpackage.k24;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux;
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class SupervideoExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36";
    private final ut2 client;
    private final SupervideoService service;
    private final String name = "Supervideo";
    private final String mainUrl = "https://supervideo.cc";
    private final List<String> aliasUrls = v66.p("https://superplayer.ws");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface SupervideoService {
        @mg1
        Object get(@qv4 String str, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.SupervideoExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.SupervideoExtractor", f = "SupervideoExtractor.kt", l = {AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES, 52}, m = "extract")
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
            return SupervideoExtractor.this.extract(null, this);
        }
    }

    public SupervideoExtractor() {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.SupervideoExtractor$client$1
            @Override // defpackage.qv1
            public ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
                return kg3Var.b(ck3VarB.b());
            }
        });
        ut2 ut2Var = new ut2(tt2VarA);
        this.client = ut2Var;
        r74 r74Var = new r74(21);
        r74Var.w(getMainUrl());
        r74Var.p(new ux(2));
        r74Var.S = ut2Var;
        this.service = (SupervideoService) r74Var.z().b(SupervideoService.class);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x0072  */
    /* JADX WARN: Code duplicated, block: B:33:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x009f  */
    /* JADX WARN: Code duplicated, block: B:39:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:63:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x016e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        SupervideoExtractor supervideoExtractor;
        String strConcat;
        SupervideoExtractor supervideoExtractor2;
        String str2;
        String strConcat2;
        String strUnpack;
        b92 b92VarA;
        String str3;
        String str4;
        String mainUrl;
        String strConcat3 = str;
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
            try {
                SupervideoService supervideoService = this.service;
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = strConcat3;
                anonymousClass1.label = 1;
                obj = supervideoService.get(strConcat3, anonymousClass1);
                if (obj != tk0Var) {
                    supervideoExtractor = this;
                }
            } catch (Exception unused) {
                supervideoExtractor = this;
                SupervideoService supervideoService2 = supervideoExtractor.service;
                if (k24.u(strConcat3, "http", false)) {
                    strConcat = strConcat3;
                } else {
                    strConcat = "https:".concat(strConcat3);
                }
                anonymousClass1.L$0 = supervideoExtractor;
                anonymousClass1.L$1 = strConcat3;
                anonymousClass1.label = 2;
                obj = supervideoService2.get(strConcat, anonymousClass1);
                if (obj != tk0Var) {
                    supervideoExtractor2 = supervideoExtractor;
                    str2 = (String) obj;
                    supervideoExtractor = supervideoExtractor2;
                    String strF0 = c24.f0(str2, "eval(function(p,a,c,k,e,d)", str2);
                    strConcat2 = "eval(function(p,a,c,k,e,d)".concat(c24.i0(strF0, "</script>", strF0));
                    if (!k24.u(strConcat2, "eval", false)) {
                        throw new Exception("Packed JS not found");
                    }
                    strUnpack = new JsUnpacker(strConcat2).unpack();
                    if (strUnpack == null) {
                        throw new Exception("Unpack failed");
                    }
                    b92VarA = b56.a(t00.x("file\\s*:\\s*[\\\"']([^\\\"']+)[\\\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
                    if (b92VarA != null) {
                    }
                    throw new Exception("Stream URL not found in file field");
                }
            }
            return tk0Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strConcat3 = (String) anonymousClass1.L$1;
            supervideoExtractor2 = (SupervideoExtractor) anonymousClass1.L$0;
            o56.d(obj);
            str2 = (String) obj;
            supervideoExtractor = supervideoExtractor2;
            String strF1 = c24.f0(str2, "eval(function(p,a,c,k,e,d)", str2);
            strConcat2 = "eval(function(p,a,c,k,e,d)".concat(c24.i0(strF1, "</script>", strF1));
            if (!k24.u(strConcat2, "eval", false)) {
                throw new Exception("Packed JS not found");
            }
            strUnpack = new JsUnpacker(strConcat2).unpack();
            if (strUnpack == null) {
                throw new Exception("Unpack failed");
            }
            b92VarA = b56.a(t00.x("file\\s*:\\s*[\\\"']([^\\\"']+)[\\\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
            if (b92VarA != null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null) {
                throw new Exception("Stream URL not found in file field");
            }
            ni3 ni3Var = ni3.IGNORE_CASE;
            Pattern patternCompile = Pattern.compile("tracks\\s*:\\s*\\[(.*?)\\]", hl0.y(32));
            xv1.e(patternCompile, "compile(...)");
            Matcher matcher = patternCompile.matcher(strUnpack);
            xv1.e(matcher, "matcher(...)");
            b92 b92VarA2 = b56.a(matcher, 0, strUnpack);
            if (b92VarA2 == null || (str4 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
                str4 = "";
            }
            List listO = as3.o(as3.k(t00.c("file\\s*:\\s*\\\"(.*?)\\\"\\s*,\\s*label\\s*:\\s*\\\"(.*?)\\\"\\s*,\\s*kind\\s*:\\s*\\\"captions\\\"", str4), SupervideoExtractor$extract$subtitles$1.INSTANCE));
            Pattern patternCompile2 = Pattern.compile("^(https?://[^/]+)");
            xv1.e(patternCompile2, "compile(...)");
            if (!k24.u(strConcat3, "http", false)) {
                strConcat3 = "https:".concat(strConcat3);
            }
            xv1.f(strConcat3, "input");
            Matcher matcher2 = patternCompile2.matcher(strConcat3);
            xv1.e(matcher2, "matcher(...)");
            b92 b92VarA3 = b56.a(matcher2, 0, strConcat3);
            if (b92VarA3 == null || (mainUrl = (String) ((z82) b92VarA3.a()).get(1)) == null) {
                mainUrl = supervideoExtractor.getMainUrl();
            }
            return new Video(str3, listO, t00.v("Referer", t00.p(mainUrl, "/")), null, true, false, false, 104, null);
        }
        strConcat3 = (String) anonymousClass1.L$1;
        supervideoExtractor = (SupervideoExtractor) anonymousClass1.L$0;
        try {
            o56.d(obj);
        } catch (Exception unused2) {
            SupervideoService supervideoService3 = supervideoExtractor.service;
            if (k24.u(strConcat3, "http", false)) {
                strConcat = strConcat3;
            } else {
                strConcat = "https:".concat(strConcat3);
            }
            anonymousClass1.L$0 = supervideoExtractor;
            anonymousClass1.L$1 = strConcat3;
            anonymousClass1.label = 2;
            obj = supervideoService3.get(strConcat, anonymousClass1);
            if (obj != tk0Var) {
                supervideoExtractor2 = supervideoExtractor;
                str2 = (String) obj;
                supervideoExtractor = supervideoExtractor2;
            }
            return tk0Var;
        }
        str2 = (String) obj;
        String strF2 = c24.f0(str2, "eval(function(p,a,c,k,e,d)", str2);
        strConcat2 = "eval(function(p,a,c,k,e,d)".concat(c24.i0(strF2, "</script>", strF2));
        if (!k24.u(strConcat2, "eval", false)) {
            throw new Exception("Packed JS not found");
        }
        strUnpack = new JsUnpacker(strConcat2).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpack failed");
        }
        b92VarA = b56.a(t00.x("file\\s*:\\s*[\\\"']([^\\\"']+)[\\\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA != null) {
        }
        throw new Exception("Stream URL not found in file field");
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
