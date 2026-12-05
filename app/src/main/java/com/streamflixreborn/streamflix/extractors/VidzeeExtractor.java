package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.e86;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.o56;
import defpackage.pu4;
import defpackage.q46;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tw1;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.yg;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidzeeExtractor extends Extractor {
    private final String name = "Vidzee";
    private final String mainUrl = "https://player.vidzee.wtf";
    private final String coreApi = "https://core.vidzee.wtf";
    private final String staticPass = "4f2a9c7d1e8b3a6f0d5c2e9a7b1f4d8c";
    private final ut2 client = new ut2(ae3.a());
    private final List<ServerConfig> servers = jc0.v(new ServerConfig("Nflix", 0), new ServerConfig("Duke", 1), new ServerConfig("Glory", 2), new ServerConfig("Nazy", 3), new ServerConfig("Atlas", 4), new ServerConfig("Drag", 5), new ServerConfig("Achilles", 6), new ServerConfig("Viet", 7), new ServerConfig("Velocità", 8), new ServerConfig("Hindi", 9), new ServerConfig("Bengali", 10), new ServerConfig("Tamil", 11), new ServerConfig("Telugu", 12), new ServerConfig("Malayalam", 13));

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ServerConfig {
        private final int index;
        private final String name;

        public ServerConfig(String str, int i) {
            xv1.f(str, "name");
            this.name = str;
            this.index = i;
        }

        public static /* synthetic */ ServerConfig copy$default(ServerConfig serverConfig, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = serverConfig.name;
            }
            if ((i2 & 2) != 0) {
                i = serverConfig.index;
            }
            return serverConfig.copy(str, i);
        }

        public final String component1() {
            return this.name;
        }

        public final int component2() {
            return this.index;
        }

        public final ServerConfig copy(String str, int i) {
            xv1.f(str, "name");
            return new ServerConfig(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ServerConfig)) {
                return false;
            }
            ServerConfig serverConfig = (ServerConfig) obj;
            return xv1.a(this.name, serverConfig.name) && this.index == serverConfig.index;
        }

        public final int getIndex() {
            return this.index;
        }

        public final String getName() {
            return this.name;
        }

        public int hashCode() {
            return Integer.hashCode(this.index) + (this.name.hashCode() * 31);
        }

        public String toString() {
            return "ServerConfig(name=" + this.name + ", index=" + this.index + ")";
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidzeeExtractor$extract$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidzeeExtractor$extract$2", f = "VidzeeExtractor.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $link;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$link = str;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return VidzeeExtractor.this.new AnonymousClass2(this.$link, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Video> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Exception {
            tk0 tk0Var = tk0.R;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            String masterKey = VidzeeExtractor.this.getMasterKey();
            if (masterKey == null) {
                throw new Exception("Failed to get Vidzee master key");
            }
            try {
                ck3 ck3Var = new ck3();
                ck3Var.h(this.$link);
                ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36");
                ck3Var.d("Origin", VidzeeExtractor.this.getMainUrl());
                ck3Var.d("Referer", VidzeeExtractor.this.getMainUrl() + "/");
                ul3 ul3VarG = VidzeeExtractor.this.client.b(ck3Var.b()).g();
                if (!ul3VarG.f()) {
                    throw new Exception("Network error");
                }
                wl3 wl3Var = ul3VarG.X;
                if (wl3Var == null) {
                    throw new Exception("Empty body");
                }
                tw1 tw1Var = new tw1(wl3Var.q());
                rw1 rw1VarS = tw1Var.s("url");
                if (rw1VarS == null) {
                    throw new Exception("No URLs found");
                }
                if (rw1VarS.R.size() == 0) {
                    throw new Exception("Empty URL array");
                }
                String strW = rw1VarS.f(0).w("link", "");
                xv1.c(strW);
                if (strW.length() == 0) {
                    throw new Exception("Empty encrypted link");
                }
                String strDecryptLink = VidzeeExtractor.this.decryptLink(strW, masterKey);
                if (strDecryptLink == null) {
                    throw new Exception("Failed to decrypt link");
                }
                rw1 rw1VarS2 = tw1Var.s("tracks");
                ArrayList arrayList = new ArrayList();
                if (rw1VarS2 != null) {
                    int size = rw1VarS2.R.size();
                    for (int i = 0; i < size; i++) {
                        tw1 tw1VarF = rw1VarS2.f(i);
                        String strW2 = tw1VarF.w("url", "");
                        xv1.c(strW2);
                        if (strW2.length() > 0) {
                            String strW3 = tw1VarF.w("lang", "Unknown");
                            xv1.e(strW3, "optString(...)");
                            arrayList.add(new Video.Subtitle(strW3, strW2, false, false, 12, null));
                        }
                    }
                }
                return new Video(strDecryptLink, arrayList, q82.e(new qw2("Referer", VidzeeExtractor.this.getMainUrl()), new qw2("Origin", VidzeeExtractor.this.getMainUrl()), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/129.0.0.0 Safari/537.36")), c24.w(this.$link, "sr=1", false) ? "video/mp4" : "application/x-mpegURL", false, false, false, 112, null);
            } catch (Exception e) {
                throw new Exception(t00.z("Failed to extract video: ", e.getMessage()));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String decryptLink(String str, String str2) {
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.e(bArrDecode, "decode(...)");
            Charset charset = u80.a;
            List listA0 = c24.a0(new String(bArrDecode, charset), new String[]{":"}, 0, 6);
            byte[] bArrDecode2 = Base64.decode((String) listA0.get(0), 0);
            byte[] bArrDecode3 = Base64.decode((String) listA0.get(1), 0);
            byte[] bytes = str2.getBytes(charset);
            xv1.e(bytes, "getBytes(...)");
            byte[] bArr = new byte[32];
            int i = 0;
            while (i < 32) {
                bArr[i] = i < bytes.length ? bytes[i] : (byte) 0;
                i++;
            }
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(bArr, "AES"), new IvParameterSpec(bArrDecode2));
            byte[] bArrDoFinal = cipher.doFinal(bArrDecode3);
            xv1.c(bArrDoFinal);
            return new String(bArrDoFinal, u80.a);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getMasterKey() {
        wl3 wl3Var;
        try {
            ck3 ck3Var = new ck3();
            ck3Var.h(this.coreApi + "/api-key");
            ck3Var.d("User-Agent", NekostreamExtractor.USER_AGENT);
            ck3Var.d("Origin", getMainUrl());
            ck3Var.d("Referer", getMainUrl() + "/");
            ul3 ul3VarG = this.client.b(ck3Var.b()).g();
            if (!ul3VarG.f() || (wl3Var = ul3VarG.X) == null) {
                return null;
            }
            byte[] bArrDecode = Base64.decode(wl3Var.q(), 0);
            xv1.c(bArrDecode);
            byte[] bArrZ = yg.z(bArrDecode, q46.h(0, 12));
            byte[] bArrZ2 = yg.z(bArrDecode, q46.h(12, 28));
            byte[] bArrZ3 = yg.z(bArrDecode, q46.h(28, bArrDecode.length));
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            String str = this.staticPass;
            Charset charset = u80.a;
            byte[] bytes = str.getBytes(charset);
            xv1.e(bytes, "getBytes(...)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(bArrDigest, "AES"), new GCMParameterSpec(128, bArrZ));
            byte[] bArrDoFinal = cipher.doFinal(yg.y(bArrZ3, bArrZ2));
            xv1.c(bArrDoFinal);
            return new String(bArrDoFinal, charset);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return e86.b(new AnonymousClass2(str, null), qj0Var);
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
        xv1.f(type, "videoType");
        return (Video.Server) ic0.U(servers(type));
    }

    public final List<Video.Server> servers(Video.Type type) {
        String strF;
        xv1.f(type, "videoType");
        if (type instanceof Video.Type.Movie) {
            strF = sc0.f(getMainUrl(), "/api/server?id=", ((Video.Type.Movie) type).getId());
        } else {
            if (!(type instanceof Video.Type.Episode)) {
                throw new ke0();
            }
            Video.Type.Episode episode = (Video.Type.Episode) type;
            strF = getMainUrl() + "/api/server?id=" + episode.getTvShow().getId() + "&ss=" + episode.getSeason().getNumber() + "&ep=" + episode.getNumber();
        }
        List<ServerConfig> list = this.servers;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        for (ServerConfig serverConfig : list) {
            arrayList.add(new Video.Server(t00.p(serverConfig.getName(), " (Vidzee)"), t00.p(serverConfig.getName(), " (Vidzee)"), cd2.m(serverConfig.getIndex(), strF, "&sr=")));
        }
        return arrayList;
    }
}
