package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.dj1;
import defpackage.jc0;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.o56;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class LuluVdoExtractor extends Extractor {
    private final String name = "LuluVdo";
    private final String mainUrl = "https://luluvdo.com/";
    private final List<String> aliasUrls = jc0.v("https://luluvdoo.com", "https://luluvid.com");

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
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", "Accept-Language: en-US,en;q=0.9"})
        @mg1
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.LuluVdoExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.LuluVdoExtractor", f = "LuluVdoExtractor.kt", l = {25}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LuluVdoExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        LuluVdoExtractor luluVdoExtractor;
        String str2;
        String str3;
        String str4;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                luluVdoExtractor = this;
            } else {
                luluVdoExtractor = this;
                anonymousClass1 = luluVdoExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            luluVdoExtractor = this;
            anonymousClass1 = luluVdoExtractor.new AnonymousClass1(qj0Var);
        }
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(luluVdoExtractor.getMainUrl());
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        String strV = ((bx0) obj).V();
        xv1.e(strV, "toString(...)");
        Pattern patternCompile = Pattern.compile("(eval\\(function\\(p,a,c,k,e,d\\)(.|\\n)*?)</script>");
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(strV);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strV);
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(str2).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpacked is null");
        }
        b92 b92VarA2 = b56.a(t00.x("sources:\\s*\\[\\{file:\"(.*?)\"\\}", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA2 == null || (str3 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
            throw new Exception("Can't retrieve source");
        }
        mi3 mi3Var = new mi3("file:\\s*\"(.*?)\",\\s*label:\\s*\"(.*?)\"");
        b92 b92VarA3 = b56.a(t00.x("tracks:\\s*\\[(.*?)]", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA3 == null || (str4 = (String) ((z82) b92VarA3.a()).get(1)) == null) {
            str4 = "";
        }
        List listO = as3.o(as3.k(mi3.c(mi3Var, str4), LuluVdoExtractor$extract$subtitles$1.INSTANCE));
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listO) {
            if (!xv1.a(((Video.Subtitle) obj2).getLabel(), "Upload captions")) {
                arrayList.add(obj2);
            }
        }
        return new Video(str3, arrayList, q82.e(new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36"), new qw2("Accept-Language", "en-US,en;q=0.9")), null, false, false, false, 120, null);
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
