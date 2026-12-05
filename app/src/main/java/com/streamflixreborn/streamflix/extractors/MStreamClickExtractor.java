package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.ic0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u80;
import defpackage.xv1;
import defpackage.z82;
import java.nio.charset.Charset;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MStreamClickExtractor extends Extractor {
    private final String mainUrl;
    private final String name;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface MStreamClickExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final MStreamClickExtractorService build(String str, String str2) {
                xv1.f(str, "baseUrl");
                xv1.f(str2, "originalLink");
                r74 r74Var = new r74(21);
                r74Var.w(str);
                return (MStreamClickExtractorService) t00.j(JsoupConverterFactory.Companion, r74Var, MStreamClickExtractorService.class, "create(...)");
            }
        }

        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.MStreamClickExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.MStreamClickExtractor", f = "MStreamClickExtractor.kt", l = {28}, m = "extract")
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
            return MStreamClickExtractor.this.extract(null, this);
        }
    }

    public MStreamClickExtractor() {
        byte[] bArrDecode = Base64.decode("bW9mbGl4LQ==", 2);
        xv1.e(bArrDecode, "decode(...)");
        Charset charset = u80.a;
        String str = new String(bArrDecode, charset);
        byte[] bArrDecode2 = Base64.decode("c3RyZWFtLmNsaWNr", 2);
        xv1.e(bArrDecode2, "decode(...)");
        this.name = str.concat(new String(bArrDecode2, charset));
        byte[] bArrDecode3 = Base64.decode("aHR0cHM6Ly9tb2ZsaXgt", 2);
        xv1.e(bArrDecode3, "decode(...)");
        String str2 = new String(bArrDecode3, charset);
        byte[] bArrDecode4 = Base64.decode("c3RyZWFtLmNsaWNrLw==", 2);
        xv1.e(bArrDecode4, "decode(...)");
        this.mainUrl = str2.concat(new String(bArrDecode4, charset));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        String str3;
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
        Object source = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(source);
            MStreamClickExtractorService mStreamClickExtractorServiceBuild = MStreamClickExtractorService.Companion.build(getMainUrl(), str);
            String strQ = k24.q(str, getMainUrl(), "", false);
            anonymousClass1.label = 1;
            source = mStreamClickExtractorServiceBuild.getSource(strQ, anonymousClass1);
            if (source == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(source);
        }
        String strV = ((bx0) source).V();
        Pattern patternCompile = Pattern.compile("(eval\\(function\\(p,a,c,k,e,d\\)(.|\\n)*?)</script>");
        xv1.e(patternCompile, "compile(...)");
        xv1.c(strV);
        Matcher matcher = patternCompile.matcher(strV);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strV);
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(str2).unpack();
        if (strUnpack != null) {
            strV = strUnpack;
        }
        b92 b92VarA2 = b56.a(t00.x("[\"']hls(?:2|3|4)[\"']\\s*:\\s*[\"']([^\"']*?\\.m3u8[^\"']*)[\"']", "compile(...)", strV, "matcher(...)"), 0, strV);
        if (b92VarA2 == null || (str3 = (String) ic0.W(1, b92VarA2.a())) == null) {
            throw new Exception("Can't find m3u8");
        }
        return new Video(str3, null, null, null, false, false, false, 126, null);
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
