package com.streamflixreborn.streamflix.extractors;

import android.net.Uri;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import defpackage.ae3;
import defpackage.bz1;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.j21;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.p66;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.u32;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux;
import defpackage.xv1;
import defpackage.xy1;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class RpmvidExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36";
    private static final byte[] IV;
    private static final byte[] KEY;
    private final ut2 client;
    private final String name = "Rpmvid";
    private final String mainUrl = "https://rpmvid.com";
    private final List<String> aliasUrls = jc0.v("https://cubeembed.rpmvid.com", "https://bummi.upns.xyz", "https://loadm.cam", "https://anibum.playerp2p.online", "https://pelisplus.upns.pro", "https://pelisplus.rpmstream.live", "https://pelisplus.strp2p.com", "https://flemmix.upns.pro", "https://moflix.rpmplay.xyz", "https://moflix.upns.xyz", "https://flix2day.xyz", "https://primevid.click", "https://totocoutouno.rpmlive.online", "https://dismoiceline.uns.bio", "https://doremifasol.ezplayer.me", "https://marcus.p2pstream.vip", "https://animeav1.uns.bio");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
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

            public final Service build(String str, ut2 ut2Var) {
                xv1.f(str, "baseUrl");
                xv1.f(ut2Var, "client");
                r74 r74Var = new r74(21);
                r74Var.w(str);
                r74Var.p(new ux(2));
                r74Var.S = ut2Var;
                return (Service) t00.i(r74Var, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, String str3, String str4, String str5, String str6, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 32) != 0) {
                    str6 = "";
                }
                return service.get(str, str2, str3, str4, str5, str6, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @me3(TranslateLanguage.INDONESIAN) String str3, @me3("w") String str4, @me3("h") String str5, @me3("r") String str6, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.RpmvidExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.RpmvidExtractor", f = "RpmvidExtractor.kt", l = {78}, m = "extract")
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
            return RpmvidExtractor.this.extract(null, this);
        }
    }

    static {
        Charset charset = u80.a;
        byte[] bytes = "kiemtienmua911ca".getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        KEY = bytes;
        byte[] bytes2 = "1234567890oiuytr".getBytes(charset);
        xv1.e(bytes2, "getBytes(...)");
        IV = bytes2;
    }

    public RpmvidExtractor() {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c(DnsResolver.INSTANCE.getDoh());
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.RpmvidExtractor$client$1
            @Override // defpackage.qv1
            public ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
                return kg3Var.b(ck3VarB.b());
            }
        });
        this.client = new ut2(tt2VarA);
    }

    private final String decryptHexPayload(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bArrHexToBytes = hexToBytes(str);
        Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
        cipher.init(2, new SecretKeySpec(KEY, "AES"), new IvParameterSpec(IV));
        byte[] bArrDoFinal = cipher.doFinal(bArrHexToBytes);
        xv1.c(bArrDoFinal);
        return new String(bArrDoFinal, u80.a);
    }

    private final String extractId(String str) {
        int iG = c24.G(str, '#', 0, 6);
        if (iG == -1 || iG == c24.D(str)) {
            return null;
        }
        String strSubstring = str.substring(iG + 1);
        xv1.e(strSubstring, "substring(...)");
        return c24.i0(strSubstring, "&", strSubstring);
    }

    private final byte[] hexToBytes(String str) {
        Locale locale = Locale.US;
        String strR = cd2.r("[^0-9a-f]", "compile(...)", sc0.j(locale, "US", str, locale, "toLowerCase(...)"), "", "replaceAll(...)");
        if (strR.length() % 2 != 0) {
            strR = "0".concat(strR);
        }
        byte[] bArr = new byte[strR.length() / 2];
        int i = 0;
        int i2 = 0;
        while (i < strR.length()) {
            bArr[i2] = (byte) ((p66.b(strR.charAt(i)) << 4) | p66.b(strR.charAt(i + 1)));
            i += 2;
            i2++;
        }
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:125:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:156:0x0227  */
    /* JADX WARN: Code duplicated, block: B:166:0x023f  */
    /* JADX WARN: Code duplicated, block: B:199:0x0317  */
    /* JADX WARN: Code duplicated, block: B:202:0x0320  */
    /* JADX WARN: Code duplicated, block: B:205:0x033e  */
    /* JADX WARN: Code duplicated, block: B:207:0x035e  */
    /* JADX WARN: Code duplicated, block: B:208:0x0361  */
    /* JADX WARN: Code duplicated, block: B:215:0x0375  */
    /* JADX WARN: Code duplicated, block: B:218:0x038b  */
    /* JADX WARN: Code duplicated, block: B:33:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x010b  */
    /* JADX WARN: Code duplicated, block: B:85:0x0129  */
    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v13, types: [j21] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.ArrayList] */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        RpmvidExtractor rpmvidExtractor;
        String str2;
        String strL;
        String strS;
        String strL2;
        String strL3;
        String strL4;
        qw2 qw2Var;
        String strL5;
        String strL6;
        boolean z;
        boolean z2;
        ky1 ky1VarQ;
        ky1 ky1VarQ2;
        String strL7;
        String strL8;
        bz1 bz1VarS;
        ky1 ky1VarQ3;
        bz1 bz1VarS2;
        bz1 bz1VarS3;
        ?? arrayList;
        boolean z3;
        String strL9;
        String str3;
        boolean z4;
        ky1 ky1VarQ4;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj);
            String strExtractId = extractId(str);
            if (strExtractId == null) {
                throw new Exception("Invalid link: missing id after #");
            }
            String strF = sc0.f(new URL(str).getProtocol(), "://", new URL(str).getHost());
            Service serviceBuild = Service.Companion.build(strF, this.client);
            String strP = t00.p(strF, "/api/v1/video");
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = strF;
            anonymousClass2.label = 1;
            obj = Service.DefaultImpls.get$default(serviceBuild, strP, strF, strExtractId, "1920", "1080", null, anonymousClass2, 32, null);
            if (obj == tk0Var) {
                return tk0Var;
            }
            rpmvidExtractor = this;
            str2 = strF;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) anonymousClass2.L$1;
            rpmvidExtractor = (RpmvidExtractor) anonymousClass2.L$0;
            o56.d(obj);
        }
        bz1 bz1VarH = kh5.b(rpmvidExtractor.decryptHexPayload((String) obj)).h();
        ky1 ky1VarQ5 = bz1VarH.q("hls");
        String strL10 = null;
        if (ky1VarQ5 == null) {
            strL = null;
        } else {
            if (ky1VarQ5 instanceof xy1) {
                ky1VarQ5 = null;
            }
            if (ky1VarQ5 == null || (strL = ky1VarQ5.l()) == null || strL.length() <= 0) {
                strL = null;
            }
        }
        ky1 ky1VarQ6 = bz1VarH.q("hlsVideoTiktok");
        if (ky1VarQ6 == null) {
            strS = null;
        } else {
            if (ky1VarQ6 instanceof xy1) {
                ky1VarQ6 = null;
            }
            if (ky1VarQ6 == null || (strS = ky1VarQ6.l()) == null || strS.length() <= 0) {
                strS = null;
            }
        }
        ky1 ky1VarQ7 = bz1VarH.q("source");
        if (ky1VarQ7 == null) {
            strL2 = null;
        } else {
            if (ky1VarQ7 instanceof xy1) {
                ky1VarQ7 = null;
            }
            if (ky1VarQ7 == null || (strL2 = ky1VarQ7.l()) == null || strL2.length() <= 0) {
                strL2 = null;
            }
        }
        ky1 ky1VarQ8 = bz1VarH.q("cf");
        if (ky1VarQ8 == null) {
            strL3 = null;
        } else {
            if (ky1VarQ8 instanceof xy1) {
                ky1VarQ8 = null;
            }
            if (ky1VarQ8 == null || (strL3 = ky1VarQ8.l()) == null || strL3.length() <= 0) {
                strL3 = null;
            }
        }
        ky1 ky1VarQ9 = bz1VarH.q("cfExpire");
        if (ky1VarQ9 == null) {
            strL4 = null;
        } else {
            if (ky1VarQ9 instanceof xy1) {
                ky1VarQ9 = null;
            }
            if (ky1VarQ9 == null || (strL4 = ky1VarQ9.l()) == null || strL4.length() <= 0) {
                strL4 = null;
            }
        }
        if (strL == null || strL.length() == 0) {
            if (strS == null || strS.length() == 0) {
                if (strL3 == null || strL3.length() == 0 || c24.w(strL3, "skyforgeconcepts.shop", false)) {
                    if (strL2 == null || strL2.length() == 0) {
                        throw new Exception("Missing hls, hlsVideoTiktok, cf or source in response");
                    }
                    qw2Var = new qw2(strL2, t00.v("Referer", str2));
                } else {
                    bz1 bz1VarS4 = bz1VarH.s("pk");
                    if (bz1VarS4 == null || (ky1VarQ2 = bz1VarS4.q("k")) == null) {
                        strL5 = null;
                    } else {
                        if (ky1VarQ2 instanceof xy1) {
                            ky1VarQ2 = null;
                        }
                        if (ky1VarQ2 != null) {
                            strL5 = ky1VarQ2.l();
                        } else {
                            strL5 = null;
                        }
                    }
                    if (bz1VarS4 == null || (ky1VarQ = bz1VarS4.q("kx")) == null) {
                        strL6 = null;
                    } else {
                        if (ky1VarQ instanceof xy1) {
                            ky1VarQ = null;
                        }
                        if (ky1VarQ != null) {
                            strL6 = ky1VarQ.l();
                        } else {
                            strL6 = null;
                        }
                    }
                    if (strL5 != null && strL5.length() != 0 && strL6 != null && strL6.length() != 0) {
                        strL3 = strL3 + "?k=" + strL5 + "&kx=" + strL6;
                    } else if (strL4 != null && strL4.length() != 0) {
                        List listA0 = c24.a0(strL4, new String[]{"::"}, 0, 6);
                        if (listA0.size() >= 2) {
                            strL3 = strL3 + "?t=" + listA0.get(0) + "&e=" + listA0.get(1);
                        }
                    }
                    if (strL3 == null || !c24.w(strL3, "?", false)) {
                        z = false;
                    } else {
                        TokenManager.INSTANCE.setLatestQuery(Uri.parse(strL3).getEncodedQuery());
                        z = true;
                    }
                    qw2Var = new qw2(strL3, q82.e(new qw2("Referer", str2), new qw2("Origin", str2)));
                    z2 = z;
                }
                String str4 = (String) qw2Var.R;
                Map map = (Map) qw2Var.S;
                bz1VarS2 = bz1VarH.s("defaultSubtitle");
                if (bz1VarS2 != null && (ky1VarQ4 = bz1VarS2.q("defaultSubtitle")) != null) {
                    strL10 = ky1VarQ4.l();
                }
                if (strL10 == null) {
                    strL10 = "";
                }
                bz1VarS3 = bz1VarH.s("subtitle");
                if (bz1VarS3 != null) {
                    Set setEntrySet = bz1VarS3.R.entrySet();
                    arrayList = new ArrayList(kc0.B(setEntrySet, 10));
                    z3 = false;
                    for (Map.Entry entry : (u32) setEntrySet) {
                        xv1.c(entry);
                        String str5 = (String) entry.getKey();
                        ky1 ky1Var = (ky1) entry.getValue();
                        xv1.c(str5);
                        strL9 = ky1Var.l();
                        if (strL9 == null) {
                            str3 = "";
                        } else {
                            str3 = strL9;
                        }
                        if (z3 && strL10.length() > 0 && c24.w(str5, strL10, false)) {
                            z3 = true;
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        arrayList.add(new Video.Subtitle(str5, str3, z4, false, 8, null));
                    }
                } else {
                    arrayList = j21.R;
                }
                return new Video(str4, arrayList, map, "application/x-mpegURL", false, false, z2, 48, null);
            }
            try {
                ky1 ky1VarQ10 = bz1VarH.q("streamingConfig");
                String strL11 = ky1VarQ10 != null ? ky1VarQ10.l() : null;
                if (strL11 == null || strL11.length() == 0) {
                    strL8 = "";
                    strL7 = strL8;
                } else {
                    bz1 bz1VarS5 = kh5.b(strL11).h().s("adjust");
                    bz1 bz1VarS6 = bz1VarS5 != null ? bz1VarS5.s("Tiktok") : null;
                    strL7 = (bz1VarS6 == null || (bz1VarS = bz1VarS6.s("params")) == null || (ky1VarQ3 = bz1VarS.q("v")) == null) ? null : ky1VarQ3.l();
                    if (strL7 == null) {
                        strL7 = "";
                    }
                    if (bz1VarS6 != null) {
                        try {
                            ky1 ky1VarQ11 = bz1VarS6.q("domain");
                            if (ky1VarQ11 != null) {
                                strL8 = ky1VarQ11.l();
                            } else {
                                strL8 = null;
                            }
                        } catch (Exception unused) {
                        }
                    } else {
                        strL8 = null;
                    }
                    if (strL8 == null) {
                        strL8 = "";
                    }
                }
            } catch (Exception unused2) {
                strL7 = "";
            }
            if (strL8.length() > 0 && k24.u(strS, "/hls/", false)) {
                strS = k24.s(strS, "/hls/", "/hlsmod/" + strL8 + "/");
            }
            qw2Var = new qw2(sc0.f(str2, strS, strL7.length() > 0 ? "?v=".concat(strL7) : ""), t00.v("Referer", str2));
        } else {
            qw2Var = new qw2(t00.p(str2, strL), t00.v("Referer", str2));
        }
        z2 = false;
        String str6 = (String) qw2Var.R;
        Map map2 = (Map) qw2Var.S;
        bz1VarS2 = bz1VarH.s("defaultSubtitle");
        if (bz1VarS2 != null) {
            strL10 = ky1VarQ4.l();
        }
        if (strL10 == null) {
            strL10 = "";
        }
        bz1VarS3 = bz1VarH.s("subtitle");
        if (bz1VarS3 != null) {
            Set setEntrySet2 = bz1VarS3.R.entrySet();
            arrayList = new ArrayList(kc0.B(setEntrySet2, 10));
            z3 = false;
            while (r1.hasNext()) {
                xv1.c(entry);
                String str7 = (String) entry.getKey();
                ky1 ky1Var2 = (ky1) entry.getValue();
                xv1.c(str7);
                strL9 = ky1Var2.l();
                if (strL9 == null) {
                    str3 = "";
                } else {
                    str3 = strL9;
                }
                if (z3) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                arrayList.add(new Video.Subtitle(str7, str3, z4, false, 8, null));
            }
        } else {
            arrayList = j21.R;
        }
        return new Video(str6, arrayList, map2, "application/x-mpegURL", false, false, z2, 48, null);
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
