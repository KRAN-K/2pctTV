package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.j21;
import defpackage.jc0;
import defpackage.mi3;
import defpackage.qj0;
import defpackage.tp0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class Extractor {
    public static final Companion Companion = new Companion(null);
    private static final List<Extractor> extractors = jc0.v(new JKPlayerExtractor(), new RabbitstreamExtractor(), new RabbitstreamExtractor.MegacloudExtractor(), new RabbitstreamExtractor.DokicloudExtractor(), new RabbitstreamExtractor.PremiumEmbedingExtractor(), new UpzoneExtractor(), new StreamhubExtractor(), new VtubeExtractor(), new NuuploadExtractor(), new VoeExtractor(), new StreamtapeExtractor(), new VidozaExtractor(), new VidsrcToExtractor(), new VidplayExtractor(), new NekostreamExtractor(), new FilemoonExtractor(), new VidplayExtractor.MyCloud(), new VidplayExtractor.VidplayOnline(), new MyFileStorageExtractor(), new MoflixExtractor(), new MStreamDayExtractor(), new VidsrcNetExtractor(), new StreamWishExtractor(), new StreamWishExtractor.UqloadsXyz(), new StreamWishExtractor.SwishExtractor(), new StreamWishExtractor.HlswishExtractor(), new StreamWishExtractor.PlayerwishExtractor(), new StreamWishExtractor.SwiftPlayersExtractor(), new TwoEmbedExtractor(), new ChillxExtractor(), new ChillxExtractor.JeanExtractor(), new MoviesapiExtractor(), new CloseloadExtractor(), new LuluVdoExtractor(), new DoodLaExtractor(), new DoodLaExtractor.DoodLiExtractor(), new VidPlyExtractor(), new MagaSavorExtractor(), new VidMoLyExtractor(), new VidMoLyExtractor.ToDomain(), new VideoSibNetExtractor(), new SaveFilesExtractor(), new BigWarpExtractor(), new DoodLaExtractor.DoodExtractor(), new LoadXExtractor(), new VidHideExtractor(), new VeevExtractor(), new RidooExtractor(), new USTRExtractor(), new VidGuardExtractor(), new OkruExtractor(), new StreamSBExtractor(), new Mp4UploadExtractor(), new StreamlareExtractor(), new NinjaStreamExtractor(), new UchExtractor(), new VixSrcExtractor(), new GoodstreamExtractor(), new LamovieExtractor(), new UqloadExtractor(), new MailRuExtractor(), new MixDropExtractor(), new SupervideoExtractor(), new DroploadExtractor(), new RpmvidExtractor(), new YourUploadExtractor(), new PlusPomlaExtractor(), new OneuploadExtractor(), new FsvidExtractor(), new GoogleDriveExtractor(), new PcloudExtractor(), new AmazonDriveExtractor(), new VidzyExtractor(), new GuploadExtractor(), new StreamUpExtractor(), new EinschaltenExtractor(), new VidLinkExtractor(), new VidsrcRuExtractor(), new VidflixExtractor(), new VidrockExtractor(), new VideasyExtractor(), new VidzeeExtractor(), new VidnestExtractor(), new PrimeSrcExtractor(), new VidoraExtractor(), new GxPlayerExtractor(), new UpZurExtractor(), new DailymotionExtractor(), new ApiVoirFilmExtractor(), new StreamixExtractor(), new ShareCloudyExtractor(), new StreamrubyExtractor(), new VidaraExtractor(), new VidsonicExtractor(), new HxfileExtractor(), new ZillaExtractor(), new PDrainExtractor(), new MaxstreamExtractor(), new VidxGoExtractor());
    private final List<String> aliasUrls;
    private final List<mi3> rotatingDomain;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public static /* synthetic */ Object extract$default(Companion companion, String str, Video.Server server, qj0 qj0Var, int i, Object obj) {
            if ((i & 2) != 0) {
                server = null;
            }
            return companion.extract(str, server, qj0Var);
        }

        /* JADX WARN: Code duplicated, block: B:104:0x023a  */
        /* JADX WARN: Code duplicated, block: B:109:0x0252  */
        /* JADX WARN: Code duplicated, block: B:114:0x026c  */
        /* JADX WARN: Code duplicated, block: B:121:0x0129 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:122:0x016d A[EDGE_INSN: B:122:0x016d->B:62:0x016d BREAK  A[LOOP:0: B:47:0x0103->B:61:0x0167], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:124:0x015d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:126:0x019f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:127:0x01d8 A[EDGE_INSN: B:127:0x01d8->B:80:0x01d8 BREAK  A[LOOP:2: B:64:0x0177->B:79:0x01d5], SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:128:0x01d0 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:129:0x01ca A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:133:0x0211 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:137:? A[LOOP:5: B:90:0x01ff->B:137:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:139:0x024f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:140:? A[LOOP:6: B:97:0x021c->B:140:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:49:0x010b  */
        /* JADX WARN: Code duplicated, block: B:52:0x012c  */
        /* JADX WARN: Code duplicated, block: B:55:0x013a  */
        /* JADX WARN: Code duplicated, block: B:58:0x0160 A[LOOP:1: B:53:0x0134->B:58:0x0160, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:61:0x0167 A[LOOP:0: B:47:0x0103->B:61:0x0167, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:63:0x016f  */
        /* JADX WARN: Code duplicated, block: B:66:0x017d  */
        /* JADX WARN: Code duplicated, block: B:69:0x01a2  */
        /* JADX WARN: Code duplicated, block: B:72:0x01b0  */
        /* JADX WARN: Code duplicated, block: B:75:0x01cd A[LOOP:3: B:70:0x01aa->B:75:0x01cd, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:79:0x01d5 A[LOOP:2: B:64:0x0177->B:79:0x01d5, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:7:0x001b  */
        /* JADX WARN: Code duplicated, block: B:81:0x01da  */
        /* JADX WARN: Code duplicated, block: B:84:0x01e8  */
        /* JADX WARN: Code duplicated, block: B:92:0x0205  */
        /* JADX WARN: Code duplicated, block: B:96:0x0214  */
        /* JADX WARN: Code duplicated, block: B:99:0x0222  */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x0263, code lost:
        
            if (r0 == r5) goto L111;
         */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r6v0, types: [int] */
        /* JADX WARN: Type inference failed for: r6v1 */
        /* JADX WARN: Type inference failed for: r6v12 */
        /* JADX WARN: Type inference failed for: r6v13 */
        /* JADX WARN: Type inference failed for: r6v14 */
        /* JADX WARN: Type inference failed for: r6v15 */
        /* JADX WARN: Type inference failed for: r6v16 */
        /* JADX WARN: Type inference failed for: r6v17 */
        /* JADX WARN: Type inference failed for: r6v2 */
        /* JADX WARN: Type inference failed for: r6v3, types: [com.streamflixreborn.streamflix.models.Video$Server] */
        /* JADX WARN: Type inference failed for: r6v4 */
        /* JADX WARN: Type inference failed for: r6v7 */
        /* JADX WARN: Type inference failed for: r6v8 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final java.lang.Object extract(java.lang.String r19, com.streamflixreborn.streamflix.models.Video.Server r20, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r21) throws java.lang.Exception {
            /*
                Method dump skipped, instruction units count: 632
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.Extractor.Companion.extract(java.lang.String, com.streamflixreborn.streamflix.models.Video$Server, qj0):java.lang.Object");
        }

        private Companion() {
        }
    }

    public Extractor() {
        j21 j21Var = j21.R;
        this.aliasUrls = j21Var;
        this.rotatingDomain = j21Var;
    }

    public static /* synthetic */ Object extract$default(Extractor extractor, String str, Video.Server server, qj0 qj0Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: extract");
        }
        if ((i & 2) != 0) {
            server = null;
        }
        return extractor.extract(str, server, qj0Var);
    }

    public static /* synthetic */ Object extract$suspendImpl(Extractor extractor, String str, Video.Server server, qj0<? super Video> qj0Var) {
        return extractor.extract(str, qj0Var);
    }

    public Object extract(String str, Video.Server server, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, server, qj0Var);
    }

    public abstract Object extract(String str, qj0<? super Video> qj0Var);

    public List<String> getAliasUrls() {
        return this.aliasUrls;
    }

    public abstract String getMainUrl();

    public abstract String getName();

    public List<mi3> getRotatingDomain() {
        return this.rotatingDomain;
    }
}
