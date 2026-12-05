package com.streamflixreborn.streamflix.extractors;

import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.AesHelper;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.dj1;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u80;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.z82;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ChillxExtractor extends Extractor {
    private final String name = "Chillx";
    private final String mainUrl = "https://chillx.top";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class JeanExtractor extends ChillxExtractor {
        private final String name = "Jean";
        private final String mainUrl = "https://player.jeansaispasplus.homes/";

        @Override // com.streamflixreborn.streamflix.extractors.ChillxExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.ChillxExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class MoviesapiExtractor extends ChillxExtractor {
        private final String name = "Moviesapi";
        private final String mainUrl = "https://moviesapi.club/";

        @Override // com.streamflixreborn.streamflix.extractors.ChillxExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.ChillxExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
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
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Keys {
            private final List<String> chillx;

            public Keys(List<String> list) {
                xv1.f(list, "chillx");
                this.chillx = list;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Keys copy$default(Keys keys, List list, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = keys.chillx;
                }
                return keys.copy(list);
            }

            public final List<String> component1() {
                return this.chillx;
            }

            public final Keys copy(List<String> list) {
                xv1.f(list, "chillx");
                return new Keys(list);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Keys) && xv1.a(this.chillx, ((Keys) obj).chillx);
            }

            public final List<String> getChillx() {
                return this.chillx;
            }

            public int hashCode() {
                return this.chillx.hashCode();
            }

            public String toString() {
                return "Keys(chillx=" + this.chillx + ")";
            }
        }

        @mg1
        Object getDocument(@qv4 String str, @mk1("referer") String str2, qj0<? super bx0> qj0Var);

        @mg1("https://raw.githubusercontent.com/Rowdy-Avocado/multi-keys/keys/index.html")
        Object getKeys(qj0<? super Keys> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.ChillxExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.ChillxExtractor", f = "ChillxExtractor.kt", l = {InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES, 29}, m = "extract$suspendImpl")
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
            return ChillxExtractor.extract$suspendImpl(ChillxExtractor.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:37:0x0130  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public static Object extract$suspendImpl(ChillxExtractor chillxExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service serviceBuild;
        Object document;
        String str2;
        ChillxExtractor chillxExtractor2;
        String str3;
        String strCryptoAESHandler$default;
        b92 b92VarA;
        String str4;
        ChillxExtractor chillxExtractor3 = chillxExtractor;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = chillxExtractor3.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = chillxExtractor3.new AnonymousClass1(qj0Var);
        }
        Object keys = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(keys);
            serviceBuild = Service.Companion.build(chillxExtractor3.getMainUrl());
            String mainUrl = chillxExtractor3.getMainUrl();
            anonymousClass1.L$0 = chillxExtractor3;
            anonymousClass1.L$1 = serviceBuild;
            anonymousClass1.label = 1;
            document = serviceBuild.getDocument(str, mainUrl, anonymousClass1);
            if (document != tk0Var) {
            }
            return tk0Var;
        }
        if (i2 == 1) {
            Service service = (Service) anonymousClass1.L$1;
            ChillxExtractor chillxExtractor4 = (ChillxExtractor) anonymousClass1.L$0;
            o56.d(keys);
            serviceBuild = service;
            chillxExtractor3 = chillxExtractor4;
            document = keys;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str5 = (String) anonymousClass1.L$1;
            chillxExtractor2 = (ChillxExtractor) anonymousClass1.L$0;
            o56.d(keys);
            str3 = str5;
        }
        String str6 = ((Service.Keys) keys).getChillx().get(0);
        AesHelper aesHelper = AesHelper.INSTANCE;
        byte[] bytes = str6.getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        strCryptoAESHandler$default = AesHelper.cryptoAESHandler$default(aesHelper, str3, bytes, false, null, 8, null);
        if (strCryptoAESHandler$default != null) {
            throw new Exception("Failed to decrypt");
        }
        String strQ = k24.q(k24.q(strCryptoAESHandler$default, "\\n", "\n", false), "\\", "", false);
        b92VarA = b56.a(t00.x("\"?file\"?:\\s*\"([^\"]+)", "compile(...)", strQ, "matcher(...)"), 0, strQ);
        if (b92VarA != null || (str4 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("Can't retrieve source");
        }
        return new Video(str4, as3.o(as3.k(t00.c("\\{\"file\":\"([^\"]+)\",\"label\":\"([^\"]+)\",\"kind\":\"captions\",\"default\":\\w+\\}", strQ), ChillxExtractor$extract$video$1.INSTANCE)), t00.v("Referer", chillxExtractor2.getMainUrl()), null, false, false, false, 120, null);
        Pattern patternCompile = Pattern.compile("\\s*=\\s*'([^']+)");
        xv1.e(patternCompile, "compile(...)");
        String strV = ((bx0) document).V();
        xv1.e(strV, "toString(...)");
        b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
        if (b92VarD == null || (str2 = (String) ((z82) b92VarD.a()).get(1)) == null) {
            throw new Exception("Can't retrieve content");
        }
        anonymousClass1.L$0 = chillxExtractor3;
        anonymousClass1.L$1 = str2;
        anonymousClass1.label = 2;
        keys = serviceBuild.getKeys(anonymousClass1);
        if (keys != tk0Var) {
            chillxExtractor2 = chillxExtractor3;
            str3 = str2;
            String str7 = ((Service.Keys) keys).getChillx().get(0);
            AesHelper aesHelper2 = AesHelper.INSTANCE;
            byte[] bytes2 = str7.getBytes(u80.a);
            xv1.e(bytes2, "getBytes(...)");
            strCryptoAESHandler$default = AesHelper.cryptoAESHandler$default(aesHelper2, str3, bytes2, false, null, 8, null);
            if (strCryptoAESHandler$default != null) {
                throw new Exception("Failed to decrypt");
            }
            String strQ2 = k24.q(k24.q(strCryptoAESHandler$default, "\\n", "\n", false), "\\", "", false);
            b92VarA = b56.a(t00.x("\"?file\"?:\\s*\"([^\"]+)", "compile(...)", strQ2, "matcher(...)"), 0, strQ2);
            if (b92VarA != null) {
            }
            throw new Exception("Can't retrieve source");
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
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
