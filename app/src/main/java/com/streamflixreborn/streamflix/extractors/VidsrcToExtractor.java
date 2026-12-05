package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.ExtensionsKt;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.u80;
import defpackage.ut2;
import defpackage.xv1;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidsrcToExtractor extends Extractor {
    private final String name = "Vidsrc.to";
    private final String mainUrl = "https://vidsrc.to";
    private final String key = "https://raw.githubusercontent.com/Ciarands/vidsrc-keys/main/keys.json";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class EmbedSource {
        private final Result result;
        private final int status;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Result {
            private final String url;

            public Result(String str) {
                xv1.f(str, "url");
                this.url = str;
            }

            public static /* synthetic */ Result copy$default(Result result, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = result.url;
                }
                return result.copy(str);
            }

            public final String component1() {
                return this.url;
            }

            public final Result copy(String str) {
                xv1.f(str, "url");
                return new Result(str);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Result) && xv1.a(this.url, ((Result) obj).url);
            }

            public final String getUrl() {
                return this.url;
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            public String toString() {
                return cd2.p("Result(url=", this.url, ")");
            }
        }

        public EmbedSource(int i, Result result) {
            xv1.f(result, "result");
            this.status = i;
            this.result = result;
        }

        public static /* synthetic */ EmbedSource copy$default(EmbedSource embedSource, int i, Result result, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = embedSource.status;
            }
            if ((i2 & 2) != 0) {
                result = embedSource.result;
            }
            return embedSource.copy(i, result);
        }

        public final int component1() {
            return this.status;
        }

        public final Result component2() {
            return this.result;
        }

        public final EmbedSource copy(int i, Result result) {
            xv1.f(result, "result");
            return new EmbedSource(i, result);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EmbedSource)) {
                return false;
            }
            EmbedSource embedSource = (EmbedSource) obj;
            return this.status == embedSource.status && xv1.a(this.result, embedSource.result);
        }

        public final Result getResult() {
            return this.result;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            return this.result.hashCode() + (Integer.hashCode(this.status) * 31);
        }

        public String toString() {
            return "EmbedSource(status=" + this.status + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class EpisodeSources {
        private final List<Result> result;
        private final int status;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Result {
            private final String id;
            private final String title;

            public Result(String str, String str2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "title");
                this.id = str;
                this.title = str2;
            }

            public static /* synthetic */ Result copy$default(Result result, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = result.id;
                }
                if ((i & 2) != 0) {
                    str2 = result.title;
                }
                return result.copy(str, str2);
            }

            public final String component1() {
                return this.id;
            }

            public final String component2() {
                return this.title;
            }

            public final Result copy(String str, String str2) {
                xv1.f(str, TranslateLanguage.INDONESIAN);
                xv1.f(str2, "title");
                return new Result(str, str2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Result)) {
                    return false;
                }
                Result result = (Result) obj;
                return xv1.a(this.id, result.id) && xv1.a(this.title, result.title);
            }

            public final String getId() {
                return this.id;
            }

            public final String getTitle() {
                return this.title;
            }

            public int hashCode() {
                return this.title.hashCode() + (this.id.hashCode() * 31);
            }

            public String toString() {
                return cd2.B("Result(id=", this.id, ", title=", this.title, ")");
            }
        }

        public EpisodeSources(int i, List<Result> list) {
            this.status = i;
            this.result = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ EpisodeSources copy$default(EpisodeSources episodeSources, int i, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = episodeSources.status;
            }
            if ((i2 & 2) != 0) {
                list = episodeSources.result;
            }
            return episodeSources.copy(i, list);
        }

        public final int component1() {
            return this.status;
        }

        public final List<Result> component2() {
            return this.result;
        }

        public final EpisodeSources copy(int i, List<Result> list) {
            return new EpisodeSources(i, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EpisodeSources)) {
                return false;
            }
            EpisodeSources episodeSources = (EpisodeSources) obj;
            return this.status == episodeSources.status && xv1.a(this.result, episodeSources.result);
        }

        public final List<Result> getResult() {
            return this.result;
        }

        public final int getStatus() {
            return this.status;
        }

        public int hashCode() {
            int iHashCode = Integer.hashCode(this.status) * 31;
            List<Result> list = this.result;
            return iHashCode + (list == null ? 0 : list.hashCode());
        }

        public String toString() {
            return "EpisodeSources(status=" + this.status + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Keys {
        private final List<String> decrypt;
        private final List<String> encrypt;

        public Keys(List<String> list, List<String> list2) {
            xv1.f(list, "encrypt");
            xv1.f(list2, "decrypt");
            this.encrypt = list;
            this.decrypt = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Keys copy$default(Keys keys, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = keys.encrypt;
            }
            if ((i & 2) != 0) {
                list2 = keys.decrypt;
            }
            return keys.copy(list, list2);
        }

        public final List<String> component1() {
            return this.encrypt;
        }

        public final List<String> component2() {
            return this.decrypt;
        }

        public final Keys copy(List<String> list, List<String> list2) {
            xv1.f(list, "encrypt");
            xv1.f(list2, "decrypt");
            return new Keys(list, list2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Keys)) {
                return false;
            }
            Keys keys = (Keys) obj;
            return xv1.a(this.encrypt, keys.encrypt) && xv1.a(this.decrypt, keys.decrypt);
        }

        public final List<String> getDecrypt() {
            return this.decrypt;
        }

        public final List<String> getEncrypt() {
            return this.encrypt;
        }

        public int hashCode() {
            return this.decrypt.hashCode() + (this.encrypt.hashCode() * 31);
        }

        public String toString() {
            return "Keys(encrypt=" + this.encrypt + ", decrypt=" + this.decrypt + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final ut2 client;

            static {
                tt2 tt2VarA = ae3.a();
                client = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
            }

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.D(client);
                r74VarG.p(JsoupConverterFactory.Companion.create());
                r74VarG.p(dj1.a());
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }

            public final ut2 getClient() {
                return client;
            }
        }

        @mg1
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1("ajax/embed/source/{sourceId}")
        Object getEmbedSource(@tx2("sourceId") String str, @me3("token") String str2, qj0<? super EmbedSource> qj0Var);

        @mg1
        Object getKeys(@qv4 String str, qj0<? super Keys> qj0Var);

        @mg1("ajax/embed/episode/{mediaId}/sources")
        Object getSources(@tx2("mediaId") String str, @me3("token") String str2, qj0<? super EpisodeSources> qj0Var);

        @mg1("ajax/embed/episode/{mediaId}/subtitles")
        Object getSubtitles(@tx2("mediaId") String str, qj0<? super List<Subtitles>> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Subtitles {
        private final String file;
        private final String label;

        public Subtitles(String str, String str2) {
            xv1.f(str, "label");
            xv1.f(str2, "file");
            this.label = str;
            this.file = str2;
        }

        public static /* synthetic */ Subtitles copy$default(Subtitles subtitles, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = subtitles.label;
            }
            if ((i & 2) != 0) {
                str2 = subtitles.file;
            }
            return subtitles.copy(str, str2);
        }

        public final String component1() {
            return this.label;
        }

        public final String component2() {
            return this.file;
        }

        public final Subtitles copy(String str, String str2) {
            xv1.f(str, "label");
            xv1.f(str2, "file");
            return new Subtitles(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Subtitles)) {
                return false;
            }
            Subtitles subtitles = (Subtitles) obj;
            return xv1.a(this.label, subtitles.label) && xv1.a(this.file, subtitles.file);
        }

        public final String getFile() {
            return this.file;
        }

        public final String getLabel() {
            return this.label;
        }

        public int hashCode() {
            return this.file.hashCode() + (this.label.hashCode() * 31);
        }

        public String toString() {
            return cd2.B("Subtitles(label=", this.label, ", file=", this.file, ")");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidsrcToExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidsrcToExtractor", f = "VidsrcToExtractor.kt", l = {42, 47, 49, 55, 79}, m = "extract")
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
            return VidsrcToExtractor.this.extract(null, this);
        }
    }

    private final byte[] decodeData(String str, String str2) {
        byte[] bytes = str.getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArr = new byte[256];
        for (int i = 0; i < 256; i++) {
            bArr[i] = (byte) i;
        }
        int i2 = 0;
        for (int i3 = 0; i3 < 256; i3++) {
            byte b = bArr[i3];
            i2 = (i2 + b + bytes[i3 % bytes.length]) & 255;
            byte b2 = bArr[i2];
            bArr[i2] = b;
            bArr[i3] = b2;
        }
        int length = str2.length();
        byte[] bArr2 = new byte[length];
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            i4 = (i4 + 1) & 255;
            byte b3 = bArr[i4];
            i5 = (i5 + b3) & 255;
            byte b4 = bArr[i5];
            bArr[i5] = b3;
            bArr[i4] = b4;
            bArr2[i6] = (byte) (bArr[(b4 + bArr[i5]) & 255] ^ str2.charAt(i6));
        }
        return bArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String decryptUrl(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, UnsupportedEncodingException, InvalidAlgorithmParameterException {
        Charset charset = u80.a;
        byte[] bytes = str2.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrDecode = Base64.decode(bytes, 8);
        byte[] bytes2 = str.getBytes(charset);
        xv1.e(bytes2, "getBytes(...)");
        SecretKeySpec secretKeySpec = new SecretKeySpec(bytes2, "RC4");
        Cipher cipher = Cipher.getInstance("RC4");
        cipher.init(2, secretKeySpec, cipher.getParameters());
        byte[] bArrDoFinal = cipher.doFinal(bArrDecode);
        xv1.c(bArrDoFinal);
        String strDecode = URLDecoder.decode(new String(bArrDoFinal, charset), "utf-8");
        xv1.e(strDecode, "decode(...)");
        return strDecode;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String encode(String str, String str2) {
        byte[] bArrEncode = Base64.encode(decodeData(str, str2), 2);
        xv1.e(bArrEncode, "encode(...)");
        return k24.q(k24.q(new String(bArrEncode, u80.a), "/", "_", false), "+", "-", false);
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x011a  */
    /* JADX WARN: Code duplicated, block: B:49:0x012a  */
    /* JADX WARN: Code duplicated, block: B:53:0x0146 A[LOOP:0: B:51:0x0140->B:53:0x0146, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:56:0x0170  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service serviceBuild;
        VidsrcToExtractor vidsrcToExtractor;
        String str2;
        Service service;
        Keys keys;
        Object sources;
        Keys keys2;
        Service service2;
        VidsrcToExtractor vidsrcToExtractor2;
        List<EpisodeSources.Result> result;
        Service service3;
        Video video;
        Object subtitles;
        Video video2;
        ArrayList arrayList;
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
        Object objRetry = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(objRetry);
            serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = serviceBuild;
            anonymousClass1.label = 1;
            objRetry = serviceBuild.get(str, anonymousClass1);
            if (objRetry != tk0Var) {
                vidsrcToExtractor = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            serviceBuild = (Service) anonymousClass1.L$1;
            vidsrcToExtractor = (VidsrcToExtractor) anonymousClass1.L$0;
            o56.d(objRetry);
        } else {
            if (i2 == 2) {
                str2 = (String) anonymousClass1.L$2;
                service = (Service) anonymousClass1.L$1;
                vidsrcToExtractor = (VidsrcToExtractor) anonymousClass1.L$0;
                o56.d(objRetry);
                keys = (Keys) objRetry;
                String strEncode = vidsrcToExtractor.encode(keys.getEncrypt().get(0), str2);
                anonymousClass1.L$0 = vidsrcToExtractor;
                anonymousClass1.L$1 = service;
                anonymousClass1.L$2 = str2;
                anonymousClass1.L$3 = keys;
                anonymousClass1.label = 3;
                sources = service.getSources(str2, strEncode, anonymousClass1);
                if (sources != tk0Var) {
                    keys2 = keys;
                    objRetry = sources;
                    service2 = service;
                    vidsrcToExtractor2 = vidsrcToExtractor;
                    result = ((EpisodeSources) objRetry).getResult();
                    if (result == null) {
                        throw new Exception("Can't retrieve sources");
                    }
                    int size = result.size();
                    VidsrcToExtractor$extract$video$1 vidsrcToExtractor$extract$video$1 = new VidsrcToExtractor$extract$video$1(result, service2, vidsrcToExtractor2, keys2, null);
                    anonymousClass1.L$0 = service2;
                    anonymousClass1.L$1 = str2;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.label = 4;
                    objRetry = ExtensionsKt.retry(size, vidsrcToExtractor$extract$video$1, anonymousClass1);
                    if (objRetry != tk0Var) {
                        service3 = service2;
                        video = (Video) objRetry;
                        anonymousClass1.L$0 = video;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.label = 5;
                        subtitles = service3.getSubtitles(str2, anonymousClass1);
                        if (subtitles != tk0Var) {
                            video2 = video;
                            objRetry = subtitles;
                        }
                    }
                }
                return tk0Var;
            }
            if (i2 == 3) {
                Keys keys3 = (Keys) anonymousClass1.L$3;
                String str3 = (String) anonymousClass1.L$2;
                service = (Service) anonymousClass1.L$1;
                vidsrcToExtractor = (VidsrcToExtractor) anonymousClass1.L$0;
                o56.d(objRetry);
                keys2 = keys3;
                str2 = str3;
                service2 = service;
                vidsrcToExtractor2 = vidsrcToExtractor;
                result = ((EpisodeSources) objRetry).getResult();
                if (result == null) {
                    throw new Exception("Can't retrieve sources");
                }
                int size2 = result.size();
                VidsrcToExtractor$extract$video$1 vidsrcToExtractor$extract$video$2 = new VidsrcToExtractor$extract$video$1(result, service2, vidsrcToExtractor2, keys2, null);
                anonymousClass1.L$0 = service2;
                anonymousClass1.L$1 = str2;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 4;
                objRetry = ExtensionsKt.retry(size2, vidsrcToExtractor$extract$video$2, anonymousClass1);
                if (objRetry != tk0Var) {
                    service3 = service2;
                    video = (Video) objRetry;
                    anonymousClass1.L$0 = video;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 5;
                    subtitles = service3.getSubtitles(str2, anonymousClass1);
                    if (subtitles != tk0Var) {
                        video2 = video;
                        objRetry = subtitles;
                    }
                }
                return tk0Var;
            }
            if (i2 == 4) {
                str2 = (String) anonymousClass1.L$1;
                service3 = (Service) anonymousClass1.L$0;
                o56.d(objRetry);
                video = (Video) objRetry;
                anonymousClass1.L$0 = video;
                anonymousClass1.L$1 = null;
                anonymousClass1.label = 5;
                subtitles = service3.getSubtitles(str2, anonymousClass1);
                if (subtitles != tk0Var) {
                    video2 = video;
                    objRetry = subtitles;
                }
                return tk0Var;
            }
            if (i2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            video2 = (Video) anonymousClass1.L$0;
            o56.d(objRetry);
        }
        Iterable<Subtitles> iterable = (Iterable) objRetry;
        arrayList = new ArrayList(kc0.B(iterable, 10));
        for (Subtitles subtitles2 : iterable) {
            arrayList.add(new Video.Subtitle(subtitles2.getLabel(), subtitles2.getFile(), false, false, 12, null));
        }
        return Video.copy$default(video2, null, arrayList, null, null, false, false, false, 125, null);
        c11 c11VarB0 = ((bx0) objRetry).b0("ul.episodes li a");
        String strH = c11VarB0 != null ? c11VarB0.h("data-id") : null;
        if (strH == null) {
            throw new Exception("Can't retrieve media ID");
        }
        String str4 = vidsrcToExtractor.key;
        anonymousClass1.L$0 = vidsrcToExtractor;
        anonymousClass1.L$1 = serviceBuild;
        anonymousClass1.L$2 = strH;
        anonymousClass1.label = 2;
        Object keys4 = serviceBuild.getKeys(str4, anonymousClass1);
        if (keys4 != tk0Var) {
            Service service4 = serviceBuild;
            str2 = strH;
            objRetry = keys4;
            service = service4;
            keys = (Keys) objRetry;
            String strEncode2 = vidsrcToExtractor.encode(keys.getEncrypt().get(0), str2);
            anonymousClass1.L$0 = vidsrcToExtractor;
            anonymousClass1.L$1 = service;
            anonymousClass1.L$2 = str2;
            anonymousClass1.L$3 = keys;
            anonymousClass1.label = 3;
            sources = service.getSources(str2, strEncode2, anonymousClass1);
            if (sources != tk0Var) {
                keys2 = keys;
                objRetry = sources;
                service2 = service;
                vidsrcToExtractor2 = vidsrcToExtractor;
                result = ((EpisodeSources) objRetry).getResult();
                if (result == null) {
                    throw new Exception("Can't retrieve sources");
                }
                int size3 = result.size();
                VidsrcToExtractor$extract$video$1 vidsrcToExtractor$extract$video$3 = new VidsrcToExtractor$extract$video$1(result, service2, vidsrcToExtractor2, keys2, null);
                anonymousClass1.L$0 = service2;
                anonymousClass1.L$1 = str2;
                anonymousClass1.L$2 = null;
                anonymousClass1.L$3 = null;
                anonymousClass1.label = 4;
                objRetry = ExtensionsKt.retry(size3, vidsrcToExtractor$extract$video$3, anonymousClass1);
                if (objRetry != tk0Var) {
                    service3 = service2;
                    video = (Video) objRetry;
                    anonymousClass1.L$0 = video;
                    anonymousClass1.L$1 = null;
                    anonymousClass1.label = 5;
                    subtitles = service3.getSubtitles(str2, anonymousClass1);
                    if (subtitles != tk0Var) {
                        video2 = video;
                        objRetry = subtitles;
                        Iterable<Subtitles> iterable2 = (Iterable) objRetry;
                        arrayList = new ArrayList(kc0.B(iterable2, 10));
                        while (r1.hasNext()) {
                            arrayList.add(new Video.Subtitle(subtitles2.getLabel(), subtitles2.getFile(), false, false, 12, null));
                        }
                        return Video.copy$default(video2, null, arrayList, null, null, false, false, false, 125, null);
                    }
                }
            }
        }
        return tk0Var;
    }

    public final String getKey() {
        return this.key;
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
            strF = getMainUrl() + "/embed/tv/" + episode.getTvShow().getId() + "/" + episode.getSeason().getNumber() + "/" + episode.getNumber();
        } else {
            if (!(type instanceof Video.Type.Movie)) {
                throw new ke0();
            }
            strF = sc0.f(getMainUrl(), "/embed/movie/", ((Video.Type.Movie) type).getId());
        }
        return new Video.Server(name, name2, strF);
    }
}
