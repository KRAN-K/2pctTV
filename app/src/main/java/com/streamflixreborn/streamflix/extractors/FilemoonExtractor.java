package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.google.mlkit.common.MlKitException;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.cd2;
import defpackage.cq1;
import defpackage.dj1;
import defpackage.ew2;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pk1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.su;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tw1;
import defpackage.u80;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xv1;
import defpackage.yg;
import defpackage.yj0;
import defpackage.z82;
import defpackage.zj0;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECGenParameterSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.regex.Matcher;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class FilemoonExtractor extends Extractor {
    private String deviceId;
    private final String name = "Filemoon";
    private final String mainUrl = "https://filemoon.site";
    private final List<String> aliasUrls = jc0.v("https://bf0skv.org", "https://bysejikuar.com", "https://moflix-stream.link", "https://bysezoxexe.com", "https://bysebuho.com", "https://filemoon.sx", "https://bysekoze.com", "https://bysesayeveum.com");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class Any extends FilemoonExtractor {
        private final String mainUrl;

        public Any(String str) {
            xv1.f(str, "hostUrl");
            this.mainUrl = str;
        }

        @Override // com.streamflixreborn.streamflix.extractors.FilemoonExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AttestResponse {
        private final Double confidence;
        private final String device_id;
        private final String token;
        private final String viewer_id;

        public AttestResponse(String str, String str2, String str3, Double d) {
            this.token = str;
            this.viewer_id = str2;
            this.device_id = str3;
            this.confidence = d;
        }

        public static /* synthetic */ AttestResponse copy$default(AttestResponse attestResponse, String str, String str2, String str3, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attestResponse.token;
            }
            if ((i & 2) != 0) {
                str2 = attestResponse.viewer_id;
            }
            if ((i & 4) != 0) {
                str3 = attestResponse.device_id;
            }
            if ((i & 8) != 0) {
                d = attestResponse.confidence;
            }
            return attestResponse.copy(str, str2, str3, d);
        }

        public final String component1() {
            return this.token;
        }

        public final String component2() {
            return this.viewer_id;
        }

        public final String component3() {
            return this.device_id;
        }

        public final Double component4() {
            return this.confidence;
        }

        public final AttestResponse copy(String str, String str2, String str3, Double d) {
            return new AttestResponse(str, str2, str3, d);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof AttestResponse)) {
                return false;
            }
            AttestResponse attestResponse = (AttestResponse) obj;
            return xv1.a(this.token, attestResponse.token) && xv1.a(this.viewer_id, attestResponse.viewer_id) && xv1.a(this.device_id, attestResponse.device_id) && xv1.a(this.confidence, attestResponse.confidence);
        }

        public final Double getConfidence() {
            return this.confidence;
        }

        public final String getDevice_id() {
            return this.device_id;
        }

        public final String getToken() {
            return this.token;
        }

        public final String getViewer_id() {
            return this.viewer_id;
        }

        public int hashCode() {
            String str = this.token;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.viewer_id;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.device_id;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            Double d = this.confidence;
            return iHashCode3 + (d != null ? d.hashCode() : 0);
        }

        public String toString() {
            String str = this.token;
            String str2 = this.viewer_id;
            String str3 = this.device_id;
            Double d = this.confidence;
            StringBuilder sbT = t00.t("AttestResponse(token=", str, ", viewer_id=", str2, ", device_id=");
            sbT.append(str3);
            sbT.append(", confidence=");
            sbT.append(d);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Attestation {
        private final Map<String, Object> publicKey;
        private final String signature;

        public Attestation(String str, Map<String, ? extends Object> map) {
            xv1.f(str, "signature");
            xv1.f(map, "publicKey");
            this.signature = str;
            this.publicKey = map;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Attestation copy$default(Attestation attestation, String str, Map map, int i, Object obj) {
            if ((i & 1) != 0) {
                str = attestation.signature;
            }
            if ((i & 2) != 0) {
                map = attestation.publicKey;
            }
            return attestation.copy(str, map);
        }

        public final String component1() {
            return this.signature;
        }

        public final Map<String, Object> component2() {
            return this.publicKey;
        }

        public final Attestation copy(String str, Map<String, ? extends Object> map) {
            xv1.f(str, "signature");
            xv1.f(map, "publicKey");
            return new Attestation(str, map);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Attestation)) {
                return false;
            }
            Attestation attestation = (Attestation) obj;
            return xv1.a(this.signature, attestation.signature) && xv1.a(this.publicKey, attestation.publicKey);
        }

        public final Map<String, Object> getPublicKey() {
            return this.publicKey;
        }

        public final String getSignature() {
            return this.signature;
        }

        public int hashCode() {
            return this.publicKey.hashCode() + (this.signature.hashCode() * 31);
        }

        public String toString() {
            return "Attestation(signature=" + this.signature + ", publicKey=" + this.publicKey + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class ChallengeResponse {
        private final String challenge_id;
        private final String nonce;
        private final String viewer_hint;

        public ChallengeResponse(String str, String str2, String str3) {
            this.challenge_id = str;
            this.nonce = str2;
            this.viewer_hint = str3;
        }

        public static /* synthetic */ ChallengeResponse copy$default(ChallengeResponse challengeResponse, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = challengeResponse.challenge_id;
            }
            if ((i & 2) != 0) {
                str2 = challengeResponse.nonce;
            }
            if ((i & 4) != 0) {
                str3 = challengeResponse.viewer_hint;
            }
            return challengeResponse.copy(str, str2, str3);
        }

        public final String component1() {
            return this.challenge_id;
        }

        public final String component2() {
            return this.nonce;
        }

        public final String component3() {
            return this.viewer_hint;
        }

        public final ChallengeResponse copy(String str, String str2, String str3) {
            return new ChallengeResponse(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ChallengeResponse)) {
                return false;
            }
            ChallengeResponse challengeResponse = (ChallengeResponse) obj;
            return xv1.a(this.challenge_id, challengeResponse.challenge_id) && xv1.a(this.nonce, challengeResponse.nonce) && xv1.a(this.viewer_hint, challengeResponse.viewer_hint);
        }

        public final String getChallenge_id() {
            return this.challenge_id;
        }

        public final String getNonce() {
            return this.nonce;
        }

        public final String getViewer_hint() {
            return this.viewer_hint;
        }

        public int hashCode() {
            String str = this.challenge_id;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.nonce;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.viewer_hint;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            String str = this.challenge_id;
            String str2 = this.nonce;
            return sc0.i(t00.t("ChallengeResponse(challenge_id=", str, ", nonce=", str2, ", viewer_hint="), this.viewer_hint, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class DetailsResponse {
        private final String embed_frame_url;

        public DetailsResponse(String str) {
            this.embed_frame_url = str;
        }

        public static /* synthetic */ DetailsResponse copy$default(DetailsResponse detailsResponse, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = detailsResponse.embed_frame_url;
            }
            return detailsResponse.copy(str);
        }

        public final String component1() {
            return this.embed_frame_url;
        }

        public final DetailsResponse copy(String str) {
            return new DetailsResponse(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DetailsResponse) && xv1.a(this.embed_frame_url, ((DetailsResponse) obj).embed_frame_url);
        }

        public final String getEmbed_frame_url() {
            return this.embed_frame_url;
        }

        public int hashCode() {
            String str = this.embed_frame_url;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            return cd2.p("DetailsResponse(embed_frame_url=", this.embed_frame_url, ")");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class PlaybackData {
        private final String iv;
        private final List<String> key_parts;
        private final String payload;

        public PlaybackData(String str, String str2, List<String> list) {
            xv1.f(str, "iv");
            xv1.f(str2, "payload");
            xv1.f(list, "key_parts");
            this.iv = str;
            this.payload = str2;
            this.key_parts = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ PlaybackData copy$default(PlaybackData playbackData, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = playbackData.iv;
            }
            if ((i & 2) != 0) {
                str2 = playbackData.payload;
            }
            if ((i & 4) != 0) {
                list = playbackData.key_parts;
            }
            return playbackData.copy(str, str2, list);
        }

        public final String component1() {
            return this.iv;
        }

        public final String component2() {
            return this.payload;
        }

        public final List<String> component3() {
            return this.key_parts;
        }

        public final PlaybackData copy(String str, String str2, List<String> list) {
            xv1.f(str, "iv");
            xv1.f(str2, "payload");
            xv1.f(list, "key_parts");
            return new PlaybackData(str, str2, list);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PlaybackData)) {
                return false;
            }
            PlaybackData playbackData = (PlaybackData) obj;
            return xv1.a(this.iv, playbackData.iv) && xv1.a(this.payload, playbackData.payload) && xv1.a(this.key_parts, playbackData.key_parts);
        }

        public final String getIv() {
            return this.iv;
        }

        public final List<String> getKey_parts() {
            return this.key_parts;
        }

        public final String getPayload() {
            return this.payload;
        }

        public int hashCode() {
            return this.key_parts.hashCode() + sc0.c(this.iv.hashCode() * 31, 31, this.payload);
        }

        public String toString() {
            String str = this.iv;
            String str2 = this.payload;
            List<String> list = this.key_parts;
            StringBuilder sbT = t00.t("PlaybackData(iv=", str, ", payload=", str2, ", key_parts=");
            sbT.append(list);
            sbT.append(")");
            return sbT.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class PlaybackResponse {
        private final PlaybackData playback;

        public PlaybackResponse(PlaybackData playbackData) {
            this.playback = playbackData;
        }

        public static /* synthetic */ PlaybackResponse copy$default(PlaybackResponse playbackResponse, PlaybackData playbackData, int i, Object obj) {
            if ((i & 1) != 0) {
                playbackData = playbackResponse.playback;
            }
            return playbackResponse.copy(playbackData);
        }

        public final PlaybackData component1() {
            return this.playback;
        }

        public final PlaybackResponse copy(PlaybackData playbackData) {
            return new PlaybackResponse(playbackData);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PlaybackResponse) && xv1.a(this.playback, ((PlaybackResponse) obj).playback);
        }

        public final PlaybackData getPlayback() {
            return this.playback;
        }

        public int hashCode() {
            PlaybackData playbackData = this.playback;
            if (playbackData == null) {
                return 0;
            }
            return playbackData.hashCode();
        }

        public String toString() {
            return "PlaybackResponse(playback=" + this.playback + ")";
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;
        public static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36";

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            public static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36";

            private Companion() {
            }

            public final Service build(String str) {
                xv1.f(str, "baseUrl");
                zj0 zj0Var = new zj0() { // from class: com.streamflixreborn.streamflix.extractors.FilemoonExtractor$Service$Companion$build$cookieJar$1
                    private final HashMap<String, List<yj0>> cookieStore = new HashMap<>();

                    @Override // defpackage.zj0
                    public List<yj0> loadForRequest(cq1 cq1Var) {
                        xv1.f(cq1Var, "url");
                        List<yj0> list = this.cookieStore.get(cq1Var.d);
                        return list == null ? new ArrayList() : list;
                    }

                    @Override // defpackage.zj0
                    public void saveFromResponse(cq1 cq1Var, List<yj0> list) {
                        xv1.f(cq1Var, "url");
                        xv1.f(list, "cookies");
                        this.cookieStore.put(cq1Var.d, list);
                    }
                };
                tt2 tt2VarA = ae3.a();
                tt2VarA.j = zj0Var;
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2VarE;
                r74VarF.p(dj1.a());
                Object objB = r74VarF.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        @ew2
        Object attest(@qv4 String str, @su Map<String, Object> map, @pk1 Map<String, String> map2, qj0<AttestResponse> qj0Var);

        @ew2
        Object getChallenge(@qv4 String str, @pk1 Map<String, String> map, qj0<? super ChallengeResponse> qj0Var);

        @mg1
        Object getDetails(@qv4 String str, qj0<? super DetailsResponse> qj0Var);

        @ew2
        Object getPlayback(@qv4 String str, @su Map<String, Object> map, @pk1 Map<String, String> map2, qj0<PlaybackResponse> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.FilemoonExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.FilemoonExtractor", f = "FilemoonExtractor.kt", l = {47, 57, MlKitException.MODEL_HASH_MISMATCH, 127}, m = "extract$suspendImpl")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FilemoonExtractor.extract$suspendImpl(FilemoonExtractor.this, null, this);
        }
    }

    public FilemoonExtractor() {
        String string = UUID.randomUUID().toString();
        xv1.e(string, "toString(...)");
        this.deviceId = k24.q(string, "-", "", false);
    }

    private final String decryptPlayback(PlaybackData playbackData) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrDecode = Base64.decode(playbackData.getIv(), 8);
        byte[] bArrDecode2 = Base64.decode(playbackData.getPayload(), 8);
        byte[] bArrDecode3 = Base64.decode(playbackData.getKey_parts().get(0), 8);
        byte[] bArrDecode4 = Base64.decode(playbackData.getKey_parts().get(1), 8);
        byte[] bArr = new byte[bArrDecode3.length + bArrDecode4.length];
        System.arraycopy(bArrDecode3, 0, bArr, 0, bArrDecode3.length);
        System.arraycopy(bArrDecode4, 0, bArr, bArrDecode3.length, bArrDecode4.length);
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(2, new SecretKeySpec(bArr, "AES"), new GCMParameterSpec(128, bArrDecode));
        byte[] bArrDoFinal = cipher.doFinal(bArrDecode2);
        xv1.c(bArrDoFinal);
        return new String(bArrDoFinal, u80.a);
    }

    private final byte[] derToRawSignature(byte[] bArr) {
        byte b = bArr[3];
        byte[] bArrStripLeadingZero = stripLeadingZero(yg.s(4, bArr, 4 + b));
        byte b2 = bArr[b + 5];
        int i = b + 6;
        byte[] bArrStripLeadingZero2 = stripLeadingZero(yg.s(i, bArr, b2 + i));
        byte[] bArr2 = new byte[64];
        System.arraycopy(bArrStripLeadingZero, 0, bArr2, 32 - bArrStripLeadingZero.length, bArrStripLeadingZero.length);
        System.arraycopy(bArrStripLeadingZero2, 0, bArr2, 64 - bArrStripLeadingZero2.length, bArrStripLeadingZero2.length);
        return bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x01da  */
    /* JADX WARN: Code duplicated, block: B:46:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:49:0x0367  */
    /* JADX WARN: Code duplicated, block: B:52:0x0376  */
    /* JADX WARN: Code duplicated, block: B:55:0x037d  */
    /* JADX WARN: Code duplicated, block: B:58:0x0387  */
    /* JADX WARN: Code duplicated, block: B:59:0x038a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0394  */
    /* JADX WARN: Code duplicated, block: B:64:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:65:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:69:0x042a  */
    /* JADX WARN: Code duplicated, block: B:72:0x0435  */
    /* JADX WARN: Code duplicated, block: B:74:0x0446  */
    /* JADX WARN: Code duplicated, block: B:76:0x047c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0484  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x048c  */
    /* JADX WARN: Code duplicated, block: B:82:0x0494  */
    /* JADX WARN: Code duplicated, block: B:84:0x049c  */
    /* JADX WARN: Code duplicated, block: B:86:0x04a4  */
    public static Object extract$suspendImpl(FilemoonExtractor filemoonExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Service serviceBuild;
        String str2;
        String str3;
        String str4;
        Object details;
        String str5;
        Object obj;
        FilemoonExtractor filemoonExtractor2;
        Service service;
        String str6;
        String str7;
        String str8;
        String str9;
        Object obj2;
        ChallengeResponse challengeResponse;
        String challenge_id;
        String nonce;
        String strQ;
        String str10;
        Object obj3;
        Object obj4;
        String str11;
        String str12;
        Object objAttest;
        String str13;
        String str14;
        String str15;
        String str16;
        AttestResponse attestResponse;
        String token;
        String viewer_id;
        String device_id;
        String str17;
        Double confidence;
        String str18;
        String str19;
        Object playback;
        String str20;
        String str21;
        FilemoonExtractor filemoonExtractor3;
        PlaybackData playback2;
        rw1 rw1VarS;
        FilemoonExtractor filemoonExtractor4 = filemoonExtractor;
        String str22 = str;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = filemoonExtractor4.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = filemoonExtractor4.new AnonymousClass1(qj0Var);
        }
        Object obj5 = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        String str23 = "";
        String str24 = "/api/videos/";
        if (i2 == 0) {
            o56.d(obj5);
            serviceBuild = Service.Companion.build(filemoonExtractor4.getMainUrl());
            Matcher matcherY = t00.y("/(e|d)/([a-zA-Z0-9]+)", "compile(...)", str22, "input", str22);
            xv1.e(matcherY, "matcher(...)");
            b92 b92VarA = b56.a(matcherY, 0, str22);
            if (b92VarA == null) {
                throw new Exception("Could not extract video ID or type");
            }
            str2 = (String) ((z82) b92VarA.a()).get(1);
            str3 = (String) ((z82) b92VarA.a()).get(2);
            b92 b92VarA2 = b56.a(t00.x("(https?://[^/]+)", "compile(...)", str22, "matcher(...)"), 0, str22);
            if (b92VarA2 == null || (str4 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
                throw new Exception("Could not extract Base URL");
            }
            String strQ2 = cd2.q(str4, "/api/videos/", str3, "/embed/details");
            anonymousClass1.L$0 = filemoonExtractor4;
            anonymousClass1.L$1 = str22;
            anonymousClass1.L$2 = serviceBuild;
            anonymousClass1.L$3 = str2;
            anonymousClass1.L$4 = str3;
            anonymousClass1.label = 1;
            details = serviceBuild.getDetails(strQ2, anonymousClass1);
            if (details != tk0Var) {
            }
            return tk0Var;
        }
        if (i2 == 1) {
            String str25 = (String) anonymousClass1.L$4;
            String str26 = (String) anonymousClass1.L$3;
            serviceBuild = (Service) anonymousClass1.L$2;
            String str27 = (String) anonymousClass1.L$1;
            FilemoonExtractor filemoonExtractor5 = (FilemoonExtractor) anonymousClass1.L$0;
            o56.d(obj5);
            str2 = str26;
            str22 = str27;
            details = obj5;
            str3 = str25;
            filemoonExtractor4 = filemoonExtractor5;
        } else {
            if (i2 == 2) {
                str6 = (String) anonymousClass1.L$6;
                str8 = (String) anonymousClass1.L$5;
                String str28 = (String) anonymousClass1.L$4;
                String str29 = (String) anonymousClass1.L$3;
                Service service2 = (Service) anonymousClass1.L$2;
                String str30 = (String) anonymousClass1.L$1;
                filemoonExtractor2 = (FilemoonExtractor) anonymousClass1.L$0;
                o56.d(obj5);
                str9 = str28;
                str7 = str30;
                service = service2;
                str2 = str29;
                obj = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36";
                obj2 = obj5;
                str23 = "";
                challengeResponse = (ChallengeResponse) obj2;
                challenge_id = challengeResponse.getChallenge_id();
                if (challenge_id != null) {
                    throw new Exception("No challenge_id");
                }
                nonce = challengeResponse.getNonce();
                if (nonce != null) {
                    throw new Exception("No nonce");
                }
                String string = UUID.randomUUID().toString();
                xv1.e(string, "toString(...)");
                String str31 = str23;
                String str32 = str9;
                strQ = k24.q(string, "-", str31, false);
                Attestation attestationGenerateAttestation = filemoonExtractor2.generateAttestation(nonce);
                String strP = t00.p(str6, "/api/videos/access/attest");
                str10 = str31;
                obj3 = "device_id";
                Map<String, Object> mapE = q82.e(new qw2("viewer_id", strQ), new qw2("device_id", filemoonExtractor2.deviceId), new qw2("challenge_id", challenge_id), new qw2("nonce", nonce), new qw2("signature", attestationGenerateAttestation.getSignature()), new qw2("public_key", attestationGenerateAttestation.getPublicKey()), new qw2("client", q82.e(new qw2("user_agent", obj), new qw2("architecture", "x86"), new qw2("bitness", "64"), new qw2("platform", "Windows"), new qw2("platform_version", "10.0.0"), new qw2("pixel_ratio", new Double(1.0d)), new qw2("screen_width", new Integer(1920)), new qw2("screen_height", new Integer(1080)), new qw2("languages", v66.p("en-US")))), new qw2("storage", q82.e(new qw2("cookie", strQ), new qw2("local_storage", strQ), new qw2("indexed_db", sc0.f(strQ, ":", filemoonExtractor2.deviceId)), new qw2("cache_storage", sc0.f(strQ, ":", filemoonExtractor2.deviceId)))), new qw2("attributes", t00.v("entropy", "high")));
                obj4 = "Origin";
                Map<String, String> mapE2 = q82.e(new qw2("Referer", str8), new qw2(obj4, str6), new qw2("User-Agent", obj));
                anonymousClass1.L$0 = filemoonExtractor2;
                anonymousClass1.L$1 = str7;
                anonymousClass1.L$2 = service;
                str11 = str2;
                anonymousClass1.L$3 = str11;
                str12 = str32;
                anonymousClass1.L$4 = str12;
                anonymousClass1.L$5 = str8;
                anonymousClass1.L$6 = str6;
                anonymousClass1.L$7 = strQ;
                anonymousClass1.label = 3;
                objAttest = service.attest(strP, mapE, mapE2, anonymousClass1);
                tk0Var = tk0Var;
                if (objAttest != tk0Var) {
                    String str33 = str8;
                    str13 = str6;
                    str14 = strQ;
                    str15 = str7;
                    str16 = str33;
                    attestResponse = (AttestResponse) objAttest;
                    token = attestResponse.getToken();
                    if (token == null) {
                        throw new Exception("No attest token");
                    }
                    viewer_id = attestResponse.getViewer_id();
                    if (viewer_id != null) {
                        str14 = viewer_id;
                    }
                    device_id = attestResponse.getDevice_id();
                    if (device_id == null) {
                        str17 = filemoonExtractor2.deviceId;
                    } else {
                        str17 = device_id;
                    }
                    filemoonExtractor2.deviceId = str17;
                    confidence = attestResponse.getConfidence();
                    if (confidence == null) {
                        throw new Exception("No confidence in response");
                    }
                    str18 = str15;
                    Service service3 = service;
                    double dDoubleValue = confidence.doubleValue();
                    tk0 tk0Var2 = tk0Var;
                    String strQ3 = cd2.q(str13, str24, str12, "/embed/playback");
                    Map<String, Object> mapD = q82.d(new qw2("fingerprint", q82.e(new qw2("token", token), new qw2("viewer_id", str14), new qw2(obj3, filemoonExtractor2.deviceId), new qw2("confidence", new Double(dDoubleValue)))));
                    qw2 qw2Var = new qw2("Referer", str16);
                    qw2 qw2Var2 = new qw2(obj4, str13);
                    if (xv1.a(str11, "e")) {
                        str19 = str18;
                    } else {
                        str19 = str10;
                    }
                    Map<String, String> mapE3 = q82.e(qw2Var, qw2Var2, new qw2("X-Embed-Parent", str19), new qw2("User-Agent", obj));
                    anonymousClass1.L$0 = filemoonExtractor2;
                    anonymousClass1.L$1 = str16;
                    anonymousClass1.L$2 = str13;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.label = 4;
                    playback = service3.getPlayback(strQ3, mapD, mapE3, anonymousClass1);
                    tk0Var = tk0Var2;
                    if (playback != tk0Var) {
                        str20 = str13;
                        str21 = str16;
                        filemoonExtractor3 = filemoonExtractor2;
                    }
                }
                return tk0Var;
            }
            if (i2 == 3) {
                str14 = (String) anonymousClass1.L$7;
                str13 = (String) anonymousClass1.L$6;
                str16 = (String) anonymousClass1.L$5;
                String str34 = (String) anonymousClass1.L$4;
                str11 = (String) anonymousClass1.L$3;
                service = (Service) anonymousClass1.L$2;
                String str35 = (String) anonymousClass1.L$1;
                FilemoonExtractor filemoonExtractor6 = (FilemoonExtractor) anonymousClass1.L$0;
                o56.d(obj5);
                str10 = "";
                str12 = str34;
                str24 = "/api/videos/";
                obj4 = "Origin";
                str15 = str35;
                filemoonExtractor2 = filemoonExtractor6;
                obj3 = "device_id";
                obj = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36";
                objAttest = obj5;
                attestResponse = (AttestResponse) objAttest;
                token = attestResponse.getToken();
                if (token == null) {
                    throw new Exception("No attest token");
                }
                viewer_id = attestResponse.getViewer_id();
                if (viewer_id != null) {
                    str14 = viewer_id;
                }
                device_id = attestResponse.getDevice_id();
                if (device_id == null) {
                    str17 = filemoonExtractor2.deviceId;
                } else {
                    str17 = device_id;
                }
                filemoonExtractor2.deviceId = str17;
                confidence = attestResponse.getConfidence();
                if (confidence == null) {
                    throw new Exception("No confidence in response");
                }
                str18 = str15;
                Service service4 = service;
                double dDoubleValue2 = confidence.doubleValue();
                tk0 tk0Var3 = tk0Var;
                String strQ4 = cd2.q(str13, str24, str12, "/embed/playback");
                Map<String, Object> mapD2 = q82.d(new qw2("fingerprint", q82.e(new qw2("token", token), new qw2("viewer_id", str14), new qw2(obj3, filemoonExtractor2.deviceId), new qw2("confidence", new Double(dDoubleValue2)))));
                qw2 qw2Var3 = new qw2("Referer", str16);
                qw2 qw2Var4 = new qw2(obj4, str13);
                if (xv1.a(str11, "e")) {
                    str19 = str18;
                } else {
                    str19 = str10;
                }
                Map<String, String> mapE4 = q82.e(qw2Var3, qw2Var4, new qw2("X-Embed-Parent", str19), new qw2("User-Agent", obj));
                anonymousClass1.L$0 = filemoonExtractor2;
                anonymousClass1.L$1 = str16;
                anonymousClass1.L$2 = str13;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 4;
                playback = service4.getPlayback(strQ4, mapD2, mapE4, anonymousClass1);
                tk0Var = tk0Var3;
                if (playback != tk0Var) {
                    str20 = str13;
                    str21 = str16;
                    filemoonExtractor3 = filemoonExtractor2;
                }
                return tk0Var;
            }
            if (i2 != 4) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str20 = (String) anonymousClass1.L$2;
            str21 = (String) anonymousClass1.L$1;
            filemoonExtractor3 = (FilemoonExtractor) anonymousClass1.L$0;
            o56.d(obj5);
            obj4 = "Origin";
            obj = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36";
            playback = obj5;
        }
        playback2 = ((PlaybackResponse) playback).getPlayback();
        if (playback2 != null) {
            throw new Exception("No playback data");
        }
        rw1VarS = new tw1(filemoonExtractor3.decryptPlayback(playback2)).s("sources");
        if (rw1VarS != null) {
            return new Video(rw1VarS.f(0).k("url"), null, q82.e(new qw2("Referer", str21), new qw2("User-Agent", obj), new qw2(obj4, str20)), null, false, false, false, 122, null);
        }
        throw new Exception("No sources found");
        String embed_frame_url = ((DetailsResponse) details).getEmbed_frame_url();
        if (embed_frame_url == null) {
            throw new Exception("embed_frame_url not found");
        }
        b92 b92VarA3 = b56.a(t00.x("(https?://[^/]+)", "compile(...)", embed_frame_url, "matcher(...)"), 0, embed_frame_url);
        if (b92VarA3 == null || (str5 = (String) ((z82) b92VarA3.a()).get(1)) == null) {
            throw new Exception("Could not extract playback domain");
        }
        String strConcat = str5.concat("/api/videos/access/challenge");
        obj = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/147.0.0.0 Safari/537.36";
        Map<String, String> mapE5 = q82.e(new qw2("Referer", embed_frame_url), new qw2("Origin", str5), new qw2("User-Agent", obj));
        anonymousClass1.L$0 = filemoonExtractor4;
        anonymousClass1.L$1 = str22;
        anonymousClass1.L$2 = serviceBuild;
        anonymousClass1.L$3 = str2;
        anonymousClass1.L$4 = str3;
        anonymousClass1.L$5 = embed_frame_url;
        anonymousClass1.L$6 = str5;
        anonymousClass1.label = 2;
        Object challenge = serviceBuild.getChallenge(strConcat, mapE5, anonymousClass1);
        if (challenge != tk0Var) {
            filemoonExtractor2 = filemoonExtractor4;
            service = serviceBuild;
            str6 = str5;
            str7 = str22;
            str8 = embed_frame_url;
            str9 = str3;
            obj2 = challenge;
            challengeResponse = (ChallengeResponse) obj2;
            challenge_id = challengeResponse.getChallenge_id();
            if (challenge_id != null) {
                throw new Exception("No challenge_id");
            }
            nonce = challengeResponse.getNonce();
            if (nonce != null) {
                throw new Exception("No nonce");
            }
            String string2 = UUID.randomUUID().toString();
            xv1.e(string2, "toString(...)");
            String str36 = str23;
            String str37 = str9;
            strQ = k24.q(string2, "-", str36, false);
            Attestation attestationGenerateAttestation2 = filemoonExtractor2.generateAttestation(nonce);
            String strP2 = t00.p(str6, "/api/videos/access/attest");
            str10 = str36;
            obj3 = "device_id";
            Map<String, Object> mapE6 = q82.e(new qw2("viewer_id", strQ), new qw2("device_id", filemoonExtractor2.deviceId), new qw2("challenge_id", challenge_id), new qw2("nonce", nonce), new qw2("signature", attestationGenerateAttestation2.getSignature()), new qw2("public_key", attestationGenerateAttestation2.getPublicKey()), new qw2("client", q82.e(new qw2("user_agent", obj), new qw2("architecture", "x86"), new qw2("bitness", "64"), new qw2("platform", "Windows"), new qw2("platform_version", "10.0.0"), new qw2("pixel_ratio", new Double(1.0d)), new qw2("screen_width", new Integer(1920)), new qw2("screen_height", new Integer(1080)), new qw2("languages", v66.p("en-US")))), new qw2("storage", q82.e(new qw2("cookie", strQ), new qw2("local_storage", strQ), new qw2("indexed_db", sc0.f(strQ, ":", filemoonExtractor2.deviceId)), new qw2("cache_storage", sc0.f(strQ, ":", filemoonExtractor2.deviceId)))), new qw2("attributes", t00.v("entropy", "high")));
            obj4 = "Origin";
            Map<String, String> mapE7 = q82.e(new qw2("Referer", str8), new qw2(obj4, str6), new qw2("User-Agent", obj));
            anonymousClass1.L$0 = filemoonExtractor2;
            anonymousClass1.L$1 = str7;
            anonymousClass1.L$2 = service;
            str11 = str2;
            anonymousClass1.L$3 = str11;
            str12 = str37;
            anonymousClass1.L$4 = str12;
            anonymousClass1.L$5 = str8;
            anonymousClass1.L$6 = str6;
            anonymousClass1.L$7 = strQ;
            anonymousClass1.label = 3;
            objAttest = service.attest(strP2, mapE6, mapE7, anonymousClass1);
            tk0Var = tk0Var;
            if (objAttest != tk0Var) {
                String str38 = str8;
                str13 = str6;
                str14 = strQ;
                str15 = str7;
                str16 = str38;
                attestResponse = (AttestResponse) objAttest;
                token = attestResponse.getToken();
                if (token == null) {
                    throw new Exception("No attest token");
                }
                viewer_id = attestResponse.getViewer_id();
                if (viewer_id != null) {
                    str14 = viewer_id;
                }
                device_id = attestResponse.getDevice_id();
                if (device_id == null) {
                    str17 = filemoonExtractor2.deviceId;
                } else {
                    str17 = device_id;
                }
                filemoonExtractor2.deviceId = str17;
                confidence = attestResponse.getConfidence();
                if (confidence == null) {
                    throw new Exception("No confidence in response");
                }
                str18 = str15;
                Service service5 = service;
                double dDoubleValue3 = confidence.doubleValue();
                tk0 tk0Var4 = tk0Var;
                String strQ5 = cd2.q(str13, str24, str12, "/embed/playback");
                Map<String, Object> mapD3 = q82.d(new qw2("fingerprint", q82.e(new qw2("token", token), new qw2("viewer_id", str14), new qw2(obj3, filemoonExtractor2.deviceId), new qw2("confidence", new Double(dDoubleValue3)))));
                qw2 qw2Var5 = new qw2("Referer", str16);
                qw2 qw2Var6 = new qw2(obj4, str13);
                if (xv1.a(str11, "e")) {
                    str19 = str18;
                } else {
                    str19 = str10;
                }
                Map<String, String> mapE8 = q82.e(qw2Var5, qw2Var6, new qw2("X-Embed-Parent", str19), new qw2("User-Agent", obj));
                anonymousClass1.L$0 = filemoonExtractor2;
                anonymousClass1.L$1 = str16;
                anonymousClass1.L$2 = str13;
                anonymousClass1.L$3 = null;
                anonymousClass1.L$4 = null;
                anonymousClass1.L$5 = null;
                anonymousClass1.L$6 = null;
                anonymousClass1.L$7 = null;
                anonymousClass1.label = 4;
                playback = service5.getPlayback(strQ5, mapD3, mapE8, anonymousClass1);
                tk0Var = tk0Var4;
                if (playback != tk0Var) {
                    str20 = str13;
                    str21 = str16;
                    filemoonExtractor3 = filemoonExtractor2;
                    playback2 = ((PlaybackResponse) playback).getPlayback();
                    if (playback2 != null) {
                        throw new Exception("No playback data");
                    }
                    rw1VarS = new tw1(filemoonExtractor3.decryptPlayback(playback2)).s("sources");
                    if (rw1VarS != null) {
                        return new Video(rw1VarS.f(0).k("url"), null, q82.e(new qw2("Referer", str21), new qw2("User-Agent", obj), new qw2(obj4, str20)), null, false, false, false, 122, null);
                    }
                    throw new Exception("No sources found");
                }
            }
        }
        return tk0Var;
    }

    private final Attestation generateAttestation(String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, InvalidAlgorithmParameterException {
        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("EC");
        keyPairGenerator.initialize(new ECGenParameterSpec("secp256r1"));
        KeyPair keyPairGenerateKeyPair = keyPairGenerator.generateKeyPair();
        PrivateKey privateKey = keyPairGenerateKeyPair.getPrivate();
        PublicKey publicKey = keyPairGenerateKeyPair.getPublic();
        xv1.d(publicKey, "null cannot be cast to non-null type java.security.interfaces.ECPublicKey");
        ECPublicKey eCPublicKey = (ECPublicKey) publicKey;
        byte[] byteArray = eCPublicKey.getW().getAffineX().toByteArray();
        xv1.e(byteArray, "toByteArray(...)");
        String strEncodeToString = Base64.encodeToString(stripLeadingZero(byteArray), 11);
        byte[] byteArray2 = eCPublicKey.getW().getAffineY().toByteArray();
        xv1.e(byteArray2, "toByteArray(...)");
        String strEncodeToString2 = Base64.encodeToString(stripLeadingZero(byteArray2), 11);
        Signature signature = Signature.getInstance("SHA256withECDSA");
        signature.initSign(privateKey);
        byte[] bytes = str.getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        signature.update(bytes);
        byte[] bArrSign = signature.sign();
        xv1.c(bArrSign);
        String strEncodeToString3 = Base64.encodeToString(derToRawSignature(bArrSign), 11);
        Map mapE = q82.e(new qw2("crv", "P-256"), new qw2("ext", Boolean.TRUE), new qw2("key_ops", v66.p("verify")), new qw2("kty", "EC"), new qw2("x", strEncodeToString), new qw2("y", strEncodeToString2));
        xv1.c(strEncodeToString3);
        return new Attestation(strEncodeToString3, mapE);
    }

    private final byte[] stripLeadingZero(byte[] bArr) {
        return ((bArr.length == 0) || bArr[0] != 0) ? bArr : yg.s(1, bArr, bArr.length);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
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
