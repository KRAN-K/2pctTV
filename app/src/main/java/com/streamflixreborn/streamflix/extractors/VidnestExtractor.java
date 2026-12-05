package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.df1;
import defpackage.f11;
import defpackage.hl0;
import defpackage.j21;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u02;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidnestExtractor extends Extractor {
    private final String name = "Vidnest";
    private final String mainUrl = "https://vidnest.io";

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
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidnestExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidnestExtractor", f = "VidnestExtractor.kt", l = {51}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VidnestExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidnestExtractor$extractSubtitles$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class C00111 extends u02 implements df1 {
        public static final C00111 INSTANCE = new C00111();

        public C00111() {
            super(1);
        }

        @Override // defpackage.df1
        public final Video.Subtitle invoke(y82 y82Var) {
            b92 b92VarA;
            String str;
            xv1.f(y82Var, "match");
            String str2 = (String) ((z82) ((b92) y82Var).a()).get(1);
            Matcher matcherY = t00.y("kind\\s*:\\s*\"([^\"]+)\"", "compile(...)", str2, "input", str2);
            xv1.e(matcherY, "matcher(...)");
            b92 b92VarA2 = b56.a(matcherY, 0, str2);
            if (xv1.a(b92VarA2 != null ? (String) ((z82) b92VarA2.a()).get(1) : null, "captions")) {
                b92 b92VarA3 = b56.a(t00.x("file\\s*:\\s*\"([^\"]+)\"", "compile(...)", str2, "matcher(...)"), 0, str2);
                String str3 = b92VarA3 != null ? (String) ((z82) b92VarA3.a()).get(1) : null;
                b92 b92VarA4 = b56.a(t00.x("label\\s*:\\s*\"([^\"]+)\"", "compile(...)", str2, "matcher(...)"), 0, str2);
                String str4 = b92VarA4 != null ? (String) ((z82) b92VarA4.a()).get(1) : null;
                b92 b92VarA5 = b56.a(t00.x("\"default\"\\s*:\\s*(true|false)", "compile(...)", str2, "matcher(...)"), 0, str2);
                boolean z = (b92VarA5 == null || (str = (String) ((z82) b92VarA5.a()).get(1)) == null) ? false : Boolean.parseBoolean(str);
                if (str3 != null && str4 != null && (b92VarA = b56.a(t00.x("https://[^\\s\"']+", "compile(...)", str3, "matcher(...)"), 0, str3)) != null) {
                    return new Video.Subtitle(str4, b92VarA.c(), UserPreferences.INSTANCE.getServerAutoSubtitlesDisabled() ? false : z, z);
                }
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        VidnestExtractor vidnestExtractor;
        String str2;
        List<Video.Subtitle> listExtractSubtitles;
        b92 b92VarA;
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
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
            vidnestExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            vidnestExtractor = (VidnestExtractor) anonymousClass1.L$0;
            o56.d(obj);
        }
        f11 f11VarA0 = ((bx0) obj).a0("script[type=text/javascript]");
        int size = f11VarA0.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                str2 = null;
                listExtractSubtitles = j21.R;
                break;
            }
            Object obj2 = f11VarA0.get(i3);
            i3++;
            String strR = ((c11) obj2).R();
            xv1.c(strR);
            if (c24.w(strR, "jwplayer", false) && c24.w(strR, "sources", false) && c24.w(strR, "file", false) && (b92VarA = b56.a(t00.x("file\\s*:\\s*[\"']([^\"']+)[\"']", "compile(...)", strR, "matcher(...)"), 0, strR)) != null) {
                str2 = (String) ((z82) b92VarA.a()).get(1);
                listExtractSubtitles = vidnestExtractor.extractSubtitles(strR);
                break;
            }
        }
        List<Video.Subtitle> list = listExtractSubtitles;
        String str3 = str2;
        if (str3 != null) {
            return new Video(str3, list, null, null, false, true, false, 92, null);
        }
        throw new Exception("Stream URL not found in script tags");
    }

    public final List<Video.Subtitle> extractSubtitles(String str) {
        String str2;
        xv1.f(str, "text");
        ni3 ni3Var = ni3.DOT_MATCHES_ALL;
        Pattern patternCompile = Pattern.compile("tracks\\s*:\\s*\\[(.*?)]", hl0.y(32));
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(str);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, str);
        return (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) ? j21.R : as3.o(as3.l(mi3.c(new mi3("\\{(.*?)\\}", ni3Var), str2), C00111.INSTANCE));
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
