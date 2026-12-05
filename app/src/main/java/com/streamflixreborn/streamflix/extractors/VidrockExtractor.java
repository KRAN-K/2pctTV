package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.c24;
import defpackage.dj1;
import defpackage.ic0;
import defpackage.j21;
import defpackage.k24;
import defpackage.ke0;
import defpackage.mg1;
import defpackage.o56;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u80;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.yg;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidrockExtractor extends Extractor {
    private final String name = "Vidrock";
    private final String mainUrl = "https://vidrock.net";
    private final String passphrase = "x7k9mPqT2rWvY8zA5bC3nF6hJ2lK4mN9";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AtlasQuality {
        private final int resolution;
        private final String url;

        public AtlasQuality(int i, String str) {
            xv1.f(str, "url");
            this.resolution = i;
            this.url = str;
        }

        public static /* synthetic */ AtlasQuality copy$default(AtlasQuality atlasQuality, int i, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                i = atlasQuality.resolution;
            }
            if ((i2 & 2) != 0) {
                str = atlasQuality.url;
            }
            return atlasQuality.copy(i, str);
        }

        public final int component1() {
            return this.resolution;
        }

        public final String component2() {
            return this.url;
        }

        public final AtlasQuality copy(int i, String str) {
            xv1.f(str, "url");
            return new AtlasQuality(i, str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AtlasQuality)) {
                return false;
            }
            AtlasQuality atlasQuality = (AtlasQuality) obj;
            return this.resolution == atlasQuality.resolution && xv1.a(this.url, atlasQuality.url);
        }

        public final int getResolution() {
            return this.resolution;
        }

        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode() + (Integer.hashCode(this.resolution) * 31);
        }

        public String toString() {
            return "AtlasQuality(resolution=" + this.resolution + ", url=" + this.url + ")";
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
                r74VarF.p(dj1.a());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1
        Object getAtlasQualities(@qv4 String str, qj0<? super List<AtlasQuality>> qj0Var);

        @mg1
        Object getStreams(@qv4 String str, qj0<? super Map<String, ? extends Map<String, String>>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidrockExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidrockExtractor", f = "VidrockExtractor.kt", l = {64, 78}, m = "extract")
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
            return VidrockExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidrockExtractor$server$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidrockExtractor", f = "VidrockExtractor.kt", l = {56}, m = "server")
    public static final class C00121 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C00121(qj0<? super C00121> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VidrockExtractor.this.server(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidrockExtractor$servers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidrockExtractor", f = "VidrockExtractor.kt", l = {38}, m = "servers")
    public static final class C00131 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C00131(qj0<? super C00131> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return VidrockExtractor.this.servers(null, this);
        }
    }

    private final String encryptAndEncode(String str) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        String str2 = this.passphrase;
        Charset charset = u80.a;
        byte[] bytes = str2.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrS = yg.s(0, bytes, 16);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(1, new SecretKeySpec(bytes, "AES"), new IvParameterSpec(bArrS));
        byte[] bytes2 = str.getBytes(charset);
        xv1.e(bytes2, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(cipher.doFinal(bytes2), 11);
        xv1.e(strEncodeToString, "encodeToString(...)");
        return strEncodeToString;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0133  */
    /* JADX WARN: Code duplicated, block: B:66:0x013e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0152  */
    /* JADX WARN: Code duplicated, block: B:74:0x015e  */
    /* JADX WARN: Code duplicated, block: B:76:0x0168  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        AnonymousClass1 anonymousClass1;
        Service service;
        String str2;
        VidrockExtractor vidrockExtractor;
        Object next;
        Map.Entry entry;
        String url;
        String str3;
        String str4;
        VidrockExtractor vidrockExtractor2;
        String str5;
        Object next2;
        Iterable iterable;
        String str6;
        String str7;
        Iterator it;
        AtlasQuality atlasQuality;
        int resolution;
        Object next3;
        int resolution2;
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
        Object atlasQualities = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        Object next4 = null;
        if (i2 == 0) {
            o56.d(atlasQualities);
            String strF0 = c24.f0(str, "#", "");
            if (strF0.equals(str)) {
                strF0 = null;
            }
            String strI0 = c24.i0(str, "#", str);
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass1.L$0 = this;
            anonymousClass1.L$1 = strF0;
            anonymousClass1.L$2 = serviceBuild;
            anonymousClass1.label = 1;
            Object streams = serviceBuild.getStreams(strI0, anonymousClass1);
            if (streams != tk0Var) {
                String str8 = strF0;
                atlasQualities = streams;
                service = serviceBuild;
                str2 = str8;
                vidrockExtractor = this;
            }
            return tk0Var;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str5 = (String) anonymousClass1.L$2;
            str4 = (String) anonymousClass1.L$1;
            vidrockExtractor2 = (VidrockExtractor) anonymousClass1.L$0;
            try {
                o56.d(atlasQualities);
                iterable = (List) atlasQualities;
            } catch (Exception unused) {
                iterable = j21.R;
            }
            it = iterable.iterator();
            if (it.hasNext()) {
                next4 = it.next();
                if (it.hasNext()) {
                    resolution = ((AtlasQuality) next4).getResolution();
                    do {
                        next3 = it.next();
                        resolution2 = ((AtlasQuality) next3).getResolution();
                        if (resolution < resolution2) {
                            next4 = next3;
                            resolution = resolution2;
                        }
                    } while (it.hasNext());
                }
            }
            atlasQuality = (AtlasQuality) next4;
            if (atlasQuality != null) {
                url = atlasQuality.getUrl();
                str3 = "video/mp4";
                vidrockExtractor = vidrockExtractor2;
                str7 = url;
                str6 = str3;
            } else {
                str6 = str5;
                vidrockExtractor = vidrockExtractor2;
                str7 = str4;
            }
            return new Video(str7, null, q82.e(new qw2("Referer", t00.p(vidrockExtractor.getMainUrl(), "/")), new qw2("Origin", vidrockExtractor.getMainUrl())), str6, false, false, false, 114, null);
        }
        service = (Service) anonymousClass1.L$2;
        str2 = (String) anonymousClass1.L$1;
        vidrockExtractor = (VidrockExtractor) anonymousClass1.L$0;
        o56.d(atlasQualities);
        Map map = (Map) atlasQualities;
        if (str2 == null || str2.length() == 0) {
            Iterator it2 = map.entrySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                String str9 = (String) ((Map) ((Map.Entry) next).getValue()).get("url");
                if (str9 != null && str9.length() > 0) {
                    break;
                }
            }
            entry = (Map.Entry) next;
        } else {
            Iterator it3 = map.entrySet().iterator();
            do {
                if (!it3.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it3.next();
            } while (!k24.n((String) ((Map.Entry) next2).getKey(), str2));
            entry = (Map.Entry) next2;
        }
        if (entry == null) {
            throw new IllegalStateException("No video sources found");
        }
        String str10 = (String) entry.getKey();
        Object obj = ((Map) entry.getValue()).get("url");
        xv1.c(obj);
        url = (String) obj;
        str3 = "application/x-mpegURL";
        if (k24.n(str10, "Atlas")) {
            try {
                anonymousClass1.L$0 = vidrockExtractor;
                anonymousClass1.L$1 = url;
                anonymousClass1.L$2 = "application/x-mpegURL";
                anonymousClass1.label = 2;
                atlasQualities = service.getAtlasQualities(url, anonymousClass1);
                if (atlasQualities != tk0Var) {
                    str4 = url;
                    vidrockExtractor2 = vidrockExtractor;
                    str5 = "application/x-mpegURL";
                    iterable = (List) atlasQualities;
                    it = iterable.iterator();
                    if (it.hasNext()) {
                        next4 = it.next();
                        if (it.hasNext()) {
                            resolution = ((AtlasQuality) next4).getResolution();
                            do {
                                next3 = it.next();
                                resolution2 = ((AtlasQuality) next3).getResolution();
                                if (resolution < resolution2) {
                                    next4 = next3;
                                    resolution = resolution2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    atlasQuality = (AtlasQuality) next4;
                    if (atlasQuality != null) {
                        url = atlasQuality.getUrl();
                        str3 = "video/mp4";
                        vidrockExtractor = vidrockExtractor2;
                        str7 = url;
                        str6 = str3;
                    } else {
                        str6 = str5;
                        vidrockExtractor = vidrockExtractor2;
                        str7 = str4;
                    }
                }
                return tk0Var;
            } catch (Exception unused2) {
                str4 = url;
                vidrockExtractor2 = vidrockExtractor;
                str5 = "application/x-mpegURL";
                iterable = j21.R;
            }
        } else {
            str7 = url;
            str6 = str3;
        }
        return new Video(str7, null, q82.e(new qw2("Referer", t00.p(vidrockExtractor.getMainUrl(), "/")), new qw2("Origin", vidrockExtractor.getMainUrl())), str6, false, false, false, 114, null);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object server(Video.Type type, qj0<? super Video.Server> qj0Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C00121 c00121;
        if (qj0Var instanceof C00121) {
            c00121 = (C00121) qj0Var;
            int i = c00121.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00121.label = i - Integer.MIN_VALUE;
            } else {
                c00121 = new C00121(qj0Var);
            }
        } else {
            c00121 = new C00121(qj0Var);
        }
        Object objServers = c00121.result;
        Object obj = tk0.R;
        int i2 = c00121.label;
        if (i2 == 0) {
            o56.d(objServers);
            c00121.label = 1;
            objServers = servers(type, c00121);
            if (objServers == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objServers);
        }
        return ic0.V((List) objServers);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object servers(Video.Type type, qj0<? super List<Video.Server>> qj0Var) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        C00131 c00131;
        String strEncryptAndEncode;
        String strF;
        if (qj0Var instanceof C00131) {
            c00131 = (C00131) qj0Var;
            int i = c00131.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c00131.label = i - Integer.MIN_VALUE;
            } else {
                c00131 = new C00131(qj0Var);
            }
        } else {
            c00131 = new C00131(qj0Var);
        }
        Object streams = c00131.result;
        tk0 tk0Var = tk0.R;
        int i2 = c00131.label;
        try {
            if (i2 == 0) {
                o56.d(streams);
                boolean z = type instanceof Video.Type.Movie;
                if (z) {
                    strEncryptAndEncode = encryptAndEncode(((Video.Type.Movie) type).getId());
                } else {
                    if (!(type instanceof Video.Type.Episode)) {
                        throw new ke0();
                    }
                    Video.Type.Episode episode = (Video.Type.Episode) type;
                    strEncryptAndEncode = encryptAndEncode(episode.getTvShow().getId() + "_" + episode.getSeason().getNumber() + "_" + episode.getNumber());
                }
                if (type instanceof Video.Type.Episode) {
                    strF = sc0.f(getMainUrl(), "/api/tv/", strEncryptAndEncode);
                } else {
                    if (!z) {
                        throw new ke0();
                    }
                    strF = sc0.f(getMainUrl(), "/api/movie/", strEncryptAndEncode);
                }
                Service serviceBuild = Service.Companion.build(getMainUrl());
                c00131.L$0 = strF;
                c00131.label = 1;
                streams = serviceBuild.getStreams(strF, c00131);
                if (streams == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                strF = (String) c00131.L$0;
                o56.d(streams);
            }
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : ((Map) streams).entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) ((Map) entry.getValue()).get("url");
                Video.Server server = null;
                if (str2 != null && str2.length() != 0) {
                    server = new Video.Server(str + "-" + str2 + " (Vidrock)", str + " (Vidrock)", strF + "#" + str);
                }
                if (server != null) {
                    arrayList.add(server);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }
}
