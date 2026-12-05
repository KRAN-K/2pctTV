package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.StringConverterFactory;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bz1;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cj1;
import defpackage.dj1;
import defpackage.gy1;
import defpackage.hy1;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jj;
import defpackage.k24;
import defpackage.ke0;
import defpackage.ky1;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tp0;
import defpackage.u80;
import defpackage.xv1;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Type;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class VidplayExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private final String name = "Vidplay";
    private final String mainUrl = "https://vidplay.site";
    private final String key = "https://raw.githubusercontent.com/Ciarands/vidsrc-keys/main/keys.json";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Any extends VidplayExtractor {
        private final String mainUrl;

        public Any(String str) {
            xv1.f(str, "hostUrl");
            this.mainUrl = str;
        }

        @Override // com.streamflixreborn.streamflix.extractors.VidplayExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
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
        public final String encode(String str, String str2) {
            byte[] bArrEncode = Base64.encode(decodeData(str, str2), 2);
            xv1.e(bArrEncode, "encode(...)");
            return k24.q(k24.q(new String(bArrEncode, u80.a), "/", "_", false), "+", "-", false);
        }

        private Companion() {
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
    public static final class MyCloud extends VidplayExtractor {
        private final String name = "MyCloud";
        private final String mainUrl = "https://mcloud.bz";

        @Override // com.streamflixreborn.streamflix.extractors.VidplayExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.VidplayExtractor, com.streamflixreborn.streamflix.extractors.Extractor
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
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.p(JsoupConverterFactory.Companion.create());
                r74VarG.p(StringConverterFactory.Companion.create());
                cj1 cj1Var = new cj1();
                cj1Var.b(SourcesResponse.class, new SourcesResponse.Deserializer());
                r74VarG.p(new dj1(cj1Var.a()));
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        @mg1
        Object getKeys(@qv4 String str, qj0<? super Keys> qj0Var);

        @tk1({"Accept: application/json, text/javascript, */*; q=0.01", "X-Requested-With: XMLHttpRequest"})
        @mg1
        Object getSources(@qv4 String str, @mk1("referer") String str2, qj0<? super SourcesResponse> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Sources extends SourcesResponse {
        private final Result result;
        private final Integer status;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Encrypted extends SourcesResponse {
            private final String result;
            private final Integer status;

            public /* synthetic */ Encrypted(Integer num, String str, int i, tp0 tp0Var) {
                this((i & 1) != 0 ? null : num, str);
            }

            public static /* synthetic */ Encrypted copy$default(Encrypted encrypted, Integer num, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    num = encrypted.status;
                }
                if ((i & 2) != 0) {
                    str = encrypted.result;
                }
                return encrypted.copy(num, str);
            }

            private static final byte[] decrypt$decodeBase64UrlSafe(String str) {
                byte[] bArrDecode = Base64.decode(k24.r(k24.r(str, '_', '/'), '-', '+'), 2);
                xv1.e(bArrDecode, "decode(...)");
                return bArrDecode;
            }

            private static final byte[] decrypt$decodeData(String str, byte[] bArr) {
                byte[] bytes = str.getBytes(u80.a);
                xv1.e(bytes, "getBytes(...)");
                byte[] bArr2 = new byte[256];
                for (int i = 0; i < 256; i++) {
                    bArr2[i] = (byte) i;
                }
                int i2 = 0;
                for (int i3 = 0; i3 < 256; i3++) {
                    byte b = bArr2[i3];
                    i2 = (i2 + b + bytes[i3 % bytes.length]) & 255;
                    byte b2 = bArr2[i2];
                    bArr2[i2] = b;
                    bArr2[i3] = b2;
                }
                int length = bArr.length;
                byte[] bArr3 = new byte[length];
                int i4 = 0;
                int i5 = 0;
                for (int i6 = 0; i6 < length; i6++) {
                    i4 = (i4 + 1) & 255;
                    byte b3 = bArr2[i4];
                    i5 = (i5 + b3) & 255;
                    byte b4 = bArr2[i5];
                    bArr2[i5] = b3;
                    bArr2[i4] = b4;
                    bArr3[i6] = (byte) (bArr2[(b4 + bArr2[i5]) & 255] ^ bArr[i6]);
                }
                return bArr3;
            }

            private static final String decrypt$decodeEmbed(Encrypted encrypted, String str) throws UnsupportedEncodingException {
                String strDecode = URLDecoder.decode(new String(decrypt$decodeData(str, decrypt$decodeBase64UrlSafe(encrypted.result)), u80.a), "utf-8");
                xv1.e(strDecode, "decode(...)");
                return strDecode;
            }

            public final Integer component1() {
                return this.status;
            }

            public final String component2() {
                return this.result;
            }

            public final Encrypted copy(Integer num, String str) {
                xv1.f(str, "result");
                return new Encrypted(num, str);
            }

            public final Sources decrypt(String str) throws UnsupportedEncodingException {
                xv1.f(str, "key");
                String strDecrypt$decodeEmbed = decrypt$decodeEmbed(this, str);
                Integer num = this.status;
                Object objD = new jj().d(Result.class, strDecrypt$decodeEmbed);
                xv1.e(objD, "fromJson(...)");
                return new Sources(num, (Result) objD);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Encrypted)) {
                    return false;
                }
                Encrypted encrypted = (Encrypted) obj;
                return xv1.a(this.status, encrypted.status) && xv1.a(this.result, encrypted.result);
            }

            public final String getResult() {
                return this.result;
            }

            public final Integer getStatus() {
                return this.status;
            }

            public int hashCode() {
                Integer num = this.status;
                return this.result.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
            }

            public String toString() {
                return "Encrypted(status=" + this.status + ", result=" + this.result + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Encrypted(Integer num, String str) {
                super(null);
                xv1.f(str, "result");
                this.status = num;
                this.result = str;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Result {
            private final List<C0002Sources> sources;
            private final List<Tracks> tracks;

            /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidplayExtractor$Sources$Result$Sources, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class C0002Sources {
                private final String file;

                /* JADX WARN: Multi-variable type inference failed */
                public C0002Sources() {
                    this(null, 1, 0 == true ? 1 : 0);
                }

                public static /* synthetic */ C0002Sources copy$default(C0002Sources c0002Sources, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = c0002Sources.file;
                    }
                    return c0002Sources.copy(str);
                }

                public final String component1() {
                    return this.file;
                }

                public final C0002Sources copy(String str) {
                    return new C0002Sources(str);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    return (obj instanceof C0002Sources) && xv1.a(this.file, ((C0002Sources) obj).file);
                }

                public final String getFile() {
                    return this.file;
                }

                public int hashCode() {
                    String str = this.file;
                    if (str == null) {
                        return 0;
                    }
                    return str.hashCode();
                }

                public String toString() {
                    return cd2.p("Sources(file=", this.file, ")");
                }

                public C0002Sources(String str) {
                    this.file = str;
                }

                public /* synthetic */ C0002Sources(String str, int i, tp0 tp0Var) {
                    this((i & 1) != 0 ? null : str);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Tracks {
                private final String file;
                private final String kind;
                private final String label;

                public Tracks() {
                    this(null, null, null, 7, null);
                }

                public static /* synthetic */ Tracks copy$default(Tracks tracks, String str, String str2, String str3, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = tracks.file;
                    }
                    if ((i & 2) != 0) {
                        str2 = tracks.label;
                    }
                    if ((i & 4) != 0) {
                        str3 = tracks.kind;
                    }
                    return tracks.copy(str, str2, str3);
                }

                public final String component1() {
                    return this.file;
                }

                public final String component2() {
                    return this.label;
                }

                public final String component3() {
                    return this.kind;
                }

                public final Tracks copy(String str, String str2, String str3) {
                    return new Tracks(str, str2, str3);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Tracks)) {
                        return false;
                    }
                    Tracks tracks = (Tracks) obj;
                    return xv1.a(this.file, tracks.file) && xv1.a(this.label, tracks.label) && xv1.a(this.kind, tracks.kind);
                }

                public final String getFile() {
                    return this.file;
                }

                public final String getKind() {
                    return this.kind;
                }

                public final String getLabel() {
                    return this.label;
                }

                public int hashCode() {
                    String str = this.file;
                    int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
                    String str2 = this.label;
                    int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
                    String str3 = this.kind;
                    return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
                }

                public String toString() {
                    String str = this.file;
                    String str2 = this.label;
                    return sc0.i(t00.t("Tracks(file=", str, ", label=", str2, ", kind="), this.kind, ")");
                }

                public Tracks(String str, String str2, String str3) {
                    this.file = str;
                    this.label = str2;
                    this.kind = str3;
                }

                public /* synthetic */ Tracks(String str, String str2, String str3, int i, tp0 tp0Var) {
                    this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            public Result() {
                this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Result copy$default(Result result, List list, List list2, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = result.sources;
                }
                if ((i & 2) != 0) {
                    list2 = result.tracks;
                }
                return result.copy(list, list2);
            }

            public final List<C0002Sources> component1() {
                return this.sources;
            }

            public final List<Tracks> component2() {
                return this.tracks;
            }

            public final Result copy(List<C0002Sources> list, List<Tracks> list2) {
                return new Result(list, list2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Result)) {
                    return false;
                }
                Result result = (Result) obj;
                return xv1.a(this.sources, result.sources) && xv1.a(this.tracks, result.tracks);
            }

            public final List<C0002Sources> getSources() {
                return this.sources;
            }

            public final List<Tracks> getTracks() {
                return this.tracks;
            }

            public int hashCode() {
                List<C0002Sources> list = this.sources;
                int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
                List<Tracks> list2 = this.tracks;
                return iHashCode + (list2 != null ? list2.hashCode() : 0);
            }

            public String toString() {
                return "Result(sources=" + this.sources + ", tracks=" + this.tracks + ")";
            }

            public Result(List<C0002Sources> list, List<Tracks> list2) {
                this.sources = list;
                this.tracks = list2;
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Result(List list, List list2, int i, tp0 tp0Var) {
                int i2 = i & 1;
                j21 j21Var = j21.R;
                this(i2 != 0 ? j21Var : list, (i & 2) != 0 ? j21Var : list2);
            }
        }

        public /* synthetic */ Sources(Integer num, Result result, int i, tp0 tp0Var) {
            this((i & 1) != 0 ? null : num, result);
        }

        public static /* synthetic */ Sources copy$default(Sources sources, Integer num, Result result, int i, Object obj) {
            if ((i & 1) != 0) {
                num = sources.status;
            }
            if ((i & 2) != 0) {
                result = sources.result;
            }
            return sources.copy(num, result);
        }

        public final Integer component1() {
            return this.status;
        }

        public final Result component2() {
            return this.result;
        }

        public final Sources copy(Integer num, Result result) {
            xv1.f(result, "result");
            return new Sources(num, result);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Sources)) {
                return false;
            }
            Sources sources = (Sources) obj;
            return xv1.a(this.status, sources.status) && xv1.a(this.result, sources.result);
        }

        public final Result getResult() {
            return this.result;
        }

        public final Integer getStatus() {
            return this.status;
        }

        public int hashCode() {
            Integer num = this.status;
            return this.result.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        public String toString() {
            return "Sources(status=" + this.status + ", result=" + this.result + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Sources(Integer num, Result result) {
            super(null);
            xv1.f(result, "result");
            this.status = num;
            this.result = result;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static abstract class SourcesResponse {

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Deserializer implements hy1 {
            @Override // defpackage.hy1
            public SourcesResponse deserialize(ky1 ky1Var, Type type, gy1 gy1Var) {
                bz1 bz1VarH = ky1Var != null ? ky1Var.h() : null;
                if (bz1VarH == null) {
                    bz1VarH = new bz1();
                }
                ky1 ky1VarQ = bz1VarH.q("result");
                boolean z = ky1VarQ != null ? ky1VarQ instanceof bz1 : false;
                if (z) {
                    Object objB = new jj().b(ky1Var, Sources.class);
                    xv1.e(objB, "fromJson(...)");
                    return (SourcesResponse) objB;
                }
                if (z) {
                    throw new ke0();
                }
                Object objB2 = new jj().b(ky1Var, Sources.Encrypted.class);
                xv1.e(objB2, "fromJson(...)");
                return (SourcesResponse) objB2;
            }
        }

        public /* synthetic */ SourcesResponse(tp0 tp0Var) {
            this();
        }

        private SourcesResponse() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class VidplayOnline extends VidplayExtractor {
        private final String mainUrl = "https://vidplay.online";

        @Override // com.streamflixreborn.streamflix.extractors.VidplayExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidplayExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidplayExtractor", f = "VidplayExtractor.kt", l = {36, 41}, m = "extract$suspendImpl")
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
            return VidplayExtractor.extract$suspendImpl(VidplayExtractor.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:26:0x00db  */
    /* JADX WARN: Code duplicated, block: B:28:0x00df  */
    /* JADX WARN: Code duplicated, block: B:60:0x0188  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [j21] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.util.List] */
    public static Object extract$suspendImpl(VidplayExtractor vidplayExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service serviceBuild;
        String strH0;
        Object keys;
        Keys keys2;
        SourcesResponse sourcesResponse;
        Sources.Result result;
        List<Sources.Result.C0002Sources> sources;
        Sources.Result.C0002Sources c0002Sources;
        String file;
        ?? arrayList;
        VidplayExtractor vidplayExtractor2 = vidplayExtractor;
        String str2 = str;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = vidplayExtractor2.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = vidplayExtractor2.new AnonymousClass1(qj0Var);
        }
        Object sources2 = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(sources2);
            serviceBuild = Service.Companion.build(vidplayExtractor2.getMainUrl());
            strH0 = c24.h0(c24.i0(str2, "?", str2), "/");
            String key = vidplayExtractor2.getKey();
            anonymousClass1.L$0 = vidplayExtractor2;
            anonymousClass1.L$1 = str2;
            anonymousClass1.L$2 = serviceBuild;
            anonymousClass1.L$3 = strH0;
            anonymousClass1.label = 1;
            keys = serviceBuild.getKeys(key, anonymousClass1);
            if (keys != tk0Var) {
            }
            return tk0Var;
        }
        if (i2 == 1) {
            String str3 = (String) anonymousClass1.L$3;
            Service service = (Service) anonymousClass1.L$2;
            String str4 = (String) anonymousClass1.L$1;
            VidplayExtractor vidplayExtractor3 = (VidplayExtractor) anonymousClass1.L$0;
            o56.d(sources2);
            strH0 = str3;
            vidplayExtractor2 = vidplayExtractor3;
            keys = sources2;
            serviceBuild = service;
            str2 = str4;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            keys2 = (Keys) anonymousClass1.L$0;
            o56.d(sources2);
        }
        sourcesResponse = (SourcesResponse) sources2;
        if (sourcesResponse instanceof Sources) {
            result = ((Sources) sourcesResponse).getResult();
        } else {
            if (sourcesResponse instanceof Sources.Encrypted) {
                throw new ke0();
            }
            result = ((Sources.Encrypted) sourcesResponse).decrypt(keys2.getDecrypt().get(1)).getResult();
        }
        sources = result.getSources();
        if (sources != null || (c0002Sources = (Sources.Result.C0002Sources) ic0.U(sources)) == null || (file = c0002Sources.getFile()) == null) {
            throw new Exception("Can't retrieve source");
        }
        List<Sources.Result.Tracks> tracks = result.getTracks();
        if (tracks != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : tracks) {
                if (xv1.a(((Sources.Result.Tracks) obj).getKind(), "captions")) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList();
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                Sources.Result.Tracks tracks2 = (Sources.Result.Tracks) obj2;
                String label = tracks2.getLabel();
                if (label == null) {
                    label = "Unknow";
                }
                String str5 = label;
                String file2 = tracks2.getFile();
                Video.Subtitle subtitle = file2 == null ? null : new Video.Subtitle(str5, file2, false, false, 12, null);
                if (subtitle != null) {
                    arrayList.add(subtitle);
                }
            }
        } else {
            arrayList = j21.R;
        }
        return new Video(file, arrayList, null, null, false, false, false, 124, null);
        Keys keys3 = (Keys) keys;
        Companion companion = Companion;
        String strI = sc0.i(cd2.u(vidplayExtractor2.getMainUrl(), "/mediainfo/", companion.encode(keys3.getEncrypt().get(1), strH0), "?", c24.f0(str2, "?", str2)), "&autostart=true&ads=0&h=", companion.encode(keys3.getEncrypt().get(2), strH0));
        anonymousClass1.L$0 = keys3;
        anonymousClass1.L$1 = null;
        anonymousClass1.L$2 = null;
        anonymousClass1.L$3 = null;
        anonymousClass1.label = 2;
        sources2 = serviceBuild.getSources(strI, str2, anonymousClass1);
        if (sources2 != tk0Var) {
            keys2 = keys3;
            sourcesResponse = (SourcesResponse) sources2;
            if (sourcesResponse instanceof Sources) {
                result = ((Sources) sourcesResponse).getResult();
            } else {
                if (sourcesResponse instanceof Sources.Encrypted) {
                    throw new ke0();
                }
                result = ((Sources.Encrypted) sourcesResponse).decrypt(keys2.getDecrypt().get(1)).getResult();
            }
            sources = result.getSources();
            if (sources != null) {
            }
            throw new Exception("Can't retrieve source");
        }
        return tk0Var;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
    }

    public String getKey() {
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
}
