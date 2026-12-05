package com.streamflixreborn.streamflix.extractors;

import android.net.Uri;
import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.ic0;
import defpackage.j24;
import defpackage.jw0;
import defpackage.k24;
import defpackage.l46;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.pu4;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tt2;
import defpackage.u80;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.y82;
import defpackage.yh3;
import defpackage.z82;
import defpackage.zh1;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidxGoExtractor extends Extractor {
    private final String name = "VidxGo";
    private final String mainUrl = "https://v.vidxgo.co";

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidxGoExtractor$extract$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidxGoExtractor$extract$2", f = "VidxGoExtractor.kt", l = {73}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ ut2 $client;
        final /* synthetic */ yh3 $expireTime;
        final /* synthetic */ String $link;
        final /* synthetic */ String $referer;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(yh3 yh3Var, String str, String str2, ut2 ut2Var, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$expireTime = yh3Var;
            this.$link = str;
            this.$referer = str2;
            this.$client = ut2Var;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$expireTime, this.$link, this.$referer, this.$client, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super pu4> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        /* JADX WARN: Code duplicated, block: B:13:0x0038  */
        /* JADX WARN: Code duplicated, block: B:15:0x0040  */
        /* JADX WARN: Code duplicated, block: B:18:0x004b A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x007e A[Catch: Exception -> 0x0083, TryCatch #0 {Exception -> 0x0083, blocks: (B:19:0x004c, B:21:0x007e, B:25:0x0087, B:27:0x008c, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00d1, B:37:0x00df, B:39:0x00e9, B:41:0x0100, B:42:0x0105, B:43:0x010a), top: B:46:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0086  */
        /* JADX WARN: Code duplicated, block: B:27:0x008c A[Catch: Exception -> 0x0083, TryCatch #0 {Exception -> 0x0083, blocks: (B:19:0x004c, B:21:0x007e, B:25:0x0087, B:27:0x008c, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00d1, B:37:0x00df, B:39:0x00e9, B:41:0x0100, B:42:0x0105, B:43:0x010a), top: B:46:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[Catch: Exception -> 0x0083, TryCatch #0 {Exception -> 0x0083, blocks: (B:19:0x004c, B:21:0x007e, B:25:0x0087, B:27:0x008c, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00d1, B:37:0x00df, B:39:0x00e9, B:41:0x0100, B:42:0x0105, B:43:0x010a), top: B:46:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:35:0x00d1 A[Catch: Exception -> 0x0083, TryCatch #0 {Exception -> 0x0083, blocks: (B:19:0x004c, B:21:0x007e, B:25:0x0087, B:27:0x008c, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00d1, B:37:0x00df, B:39:0x00e9, B:41:0x0100, B:42:0x0105, B:43:0x010a), top: B:46:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00e9 A[Catch: Exception -> 0x0083, TryCatch #0 {Exception -> 0x0083, blocks: (B:19:0x004c, B:21:0x007e, B:25:0x0087, B:27:0x008c, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00d1, B:37:0x00df, B:39:0x00e9, B:41:0x0100, B:42:0x0105, B:43:0x010a), top: B:46:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:41:0x0100 A[Catch: Exception -> 0x0083, TryCatch #0 {Exception -> 0x0083, blocks: (B:19:0x004c, B:21:0x007e, B:25:0x0087, B:27:0x008c, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00d1, B:37:0x00df, B:39:0x00e9, B:41:0x0100, B:42:0x0105, B:43:0x010a), top: B:46:0x004c }] */
        /* JADX WARN: Code duplicated, block: B:43:0x010a A[Catch: Exception -> 0x0083, TRY_LEAVE, TryCatch #0 {Exception -> 0x0083, blocks: (B:19:0x004c, B:21:0x007e, B:25:0x0087, B:27:0x008c, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00d1, B:37:0x00df, B:39:0x00e9, B:41:0x0100, B:42:0x0105, B:43:0x010a), top: B:46:0x004c }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0049 -> B:46:0x004c). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:0:?
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.nr
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 298
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.VidxGoExtractor.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidxGoExtractor$extract$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidxGoExtractor$extract$3", f = "VidxGoExtractor.kt", l = {190}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends v54 implements rf1 {
        final /* synthetic */ ut2 $client;
        final /* synthetic */ String $filmRefreshUrl;
        final /* synthetic */ Long $initialExpireTime;
        final /* synthetic */ String $referer;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Long l, String str, String str2, ut2 ut2Var, qj0<? super AnonymousClass3> qj0Var) {
            super(2, qj0Var);
            this.$initialExpireTime = l;
            this.$filmRefreshUrl = str;
            this.$referer = str2;
            this.$client = ut2Var;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass3(this.$initialExpireTime, this.$filmRefreshUrl, this.$referer, this.$client, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super pu4> qj0Var) {
            return ((AnonymousClass3) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0026 A[DONT_INVERT, PHI: r3
  0x0026: PHI (r3v2 java.lang.Long) = (r3v1 java.lang.Long), (r3v5 java.lang.Long), (r3v3 java.lang.Long) binds: [B:9:0x0025, B:44:0x0108, B:26:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:11:0x0028  */
        /* JADX WARN: Code duplicated, block: B:13:0x003b  */
        /* JADX WARN: Code duplicated, block: B:15:0x0042  */
        /* JADX WARN: Code duplicated, block: B:18:0x004d A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:21:0x0080 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:19:0x004e, B:21:0x0080, B:25:0x0089, B:27:0x008e, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00cf, B:37:0x00dd, B:39:0x00e7, B:41:0x00fa, B:42:0x0101), top: B:45:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0088  */
        /* JADX WARN: Code duplicated, block: B:27:0x008e A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:19:0x004e, B:21:0x0080, B:25:0x0089, B:27:0x008e, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00cf, B:37:0x00dd, B:39:0x00e7, B:41:0x00fa, B:42:0x0101), top: B:45:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:29:0x00a5 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:19:0x004e, B:21:0x0080, B:25:0x0089, B:27:0x008e, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00cf, B:37:0x00dd, B:39:0x00e7, B:41:0x00fa, B:42:0x0101), top: B:45:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:35:0x00cf A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:19:0x004e, B:21:0x0080, B:25:0x0089, B:27:0x008e, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00cf, B:37:0x00dd, B:39:0x00e7, B:41:0x00fa, B:42:0x0101), top: B:45:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:39:0x00e7 A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:19:0x004e, B:21:0x0080, B:25:0x0089, B:27:0x008e, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00cf, B:37:0x00dd, B:39:0x00e7, B:41:0x00fa, B:42:0x0101), top: B:45:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:41:0x00fa A[Catch: Exception -> 0x0085, TryCatch #0 {Exception -> 0x0085, blocks: (B:19:0x004e, B:21:0x0080, B:25:0x0089, B:27:0x008e, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00cf, B:37:0x00dd, B:39:0x00e7, B:41:0x00fa, B:42:0x0101), top: B:45:0x004e }] */
        /* JADX WARN: Code duplicated, block: B:42:0x0101 A[Catch: Exception -> 0x0085, TRY_LEAVE, TryCatch #0 {Exception -> 0x0085, blocks: (B:19:0x004e, B:21:0x0080, B:25:0x0089, B:27:0x008e, B:29:0x00a5, B:31:0x00b3, B:33:0x00b9, B:35:0x00cf, B:37:0x00dd, B:39:0x00e7, B:41:0x00fa, B:42:0x0101), top: B:45:0x004e }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004b -> B:45:0x004e). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:27:0x008e
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.nr
        public final java.lang.Object invokeSuspend(java.lang.Object r12) {
            /*
                Method dump skipped, instruction units count: 283
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.VidxGoExtractor.AnonymousClass3.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        Long l;
        Object obj;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        tt2 tt2VarA = ae3.a();
        tt2VarA.c(DnsResolver.INSTANCE.getDoh());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.b(30L, timeUnit);
        tt2VarA.e(30L, timeUnit);
        ut2 ut2Var = new ut2(tt2VarA);
        Uri uri = Uri.parse(str);
        String strQ = cd2.q(uri.getScheme(), "://", uri.getHost(), "/");
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        ck3Var.d("Referer", strQ);
        ck3Var.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
        if (!c24.w(str, "/t/", false)) {
            ck3Var.d("sec-fetch-dest", "iframe");
        }
        wl3 wl3Var = ut2Var.b(ck3Var.b()).g().X;
        if (wl3Var == null) {
            throw new Exception("Failed to get HTML from VidxGo");
        }
        String strQ2 = wl3Var.q();
        boolean zW = c24.w(str, "/t/", false);
        zh1 zh1Var = zh1.R;
        String str7 = "compile(...)";
        Object objL = null;
        if (zW) {
            b92 b92VarA = b56.a(t00.x("\"url\"\\s*:\\s*\"([^\"]+)\"", "compile(...)", strQ2, "matcher(...)"), 0, strQ2);
            if (b92VarA == null || (str5 = (String) ((z82) b92VarA.a()).get(1)) == null) {
                throw new Exception("VidxGo: Could not find url in TV series response");
            }
            String strQ3 = k24.q(str5, "\\/", "/", false);
            yh3 yh3Var = new yh3();
            b92 b92VarA2 = b56.a(t00.x("\"expire\"\\s*:\\s*(\\d+)", "compile(...)", strQ2, "matcher(...)"), 0, strQ2);
            if (b92VarA2 != null && (str6 = (String) ((z82) b92VarA2.a()).get(1)) != null) {
                objL = j24.l(str6);
            }
            yh3Var.R = objL;
            Uri uri2 = Uri.parse(strQ3);
            TokenManager tokenManager = TokenManager.INSTANCE;
            tokenManager.setLatestQuery(uri2.getEncodedQuery());
            Object obj2 = yh3Var.R;
            String latestQuery = tokenManager.getLatestQuery();
            if (latestQuery != null) {
                c24.m0(60, latestQuery);
            }
            Objects.toString(obj2);
            l46.c(zh1Var, jw0.b, new AnonymousClass2(yh3Var, str, strQ, ut2Var, null), 2);
            return new Video(strQ3, null, q82.e(new qw2("origin", "https://v.vidxgo.co"), new qw2("referer", "https://v.vidxgo.co/"), new qw2("sec-fetch-dest", "empty"), new qw2("sec-fetch-site", "cross-site"), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/151.0.0.0 Safari/537.36")), null, false, false, true, 58, null);
        }
        Iterator it = as3.o(mi3.c(new mi3("<script[\\s\\S]*?>[\\s\\S]*?\\(function\\(\\)\\s*\\{[\\s\\S]*?\\}\\s*\\)\\(\\);[\\s\\S]*?</script>", ni3.IGNORE_CASE), strQ2)).iterator();
        String str8 = null;
        while (true) {
            if (it.hasNext()) {
                String strC = ((b92) ((y82) it.next())).c();
                it = it;
                b92 b92VarA3 = b56.a(t00.x("var\\s+k\\s*=\\s*['\"]([^'\"]+)['\"]", str7, strC, "matcher(...)"), 0, strC);
                if (b92VarA3 == null || (str3 = (String) ((z82) b92VarA3.a()).get(1)) == null) {
                    str2 = str8;
                } else {
                    str2 = str8;
                    b92 b92VarA4 = b56.a(t00.x("atob\\(['\"]([^'\"]+)['\"]\\)", str7, strC, "matcher(...)"), 0, strC);
                    if (b92VarA4 != null && (str4 = (String) ((z82) b92VarA4.a()).get(1)) != null) {
                        try {
                            byte[] bArrDecode = Base64.decode(str4, 0);
                            byte[] bArr = new byte[bArrDecode.length];
                            int length = bArrDecode.length;
                            int i = 0;
                            while (i < length) {
                                int i2 = i;
                                try {
                                    bArr[i2] = (byte) ((bArrDecode[i2] & 255) ^ (str3.charAt(i2 % str3.length()) & 255));
                                    i = i2 + 1;
                                } catch (Exception unused) {
                                    str8 = str2;
                                }
                            }
                            String str9 = new String(bArr, u80.a);
                            Pattern patternCompile = Pattern.compile("currentSrc\\s*=\\s*['\"]([^'\"]+)['\"]");
                            xv1.e(patternCompile, str7);
                            Matcher matcher = patternCompile.matcher(str9);
                            xv1.e(matcher, "matcher(...)");
                            b92 b92VarA5 = b56.a(matcher, 0, str9);
                            str8 = b92VarA5 != null ? (String) ((z82) b92VarA5.a()).get(1) : null;
                            if (str8 != null) {
                                try {
                                    Pattern patternCompile2 = Pattern.compile("let\\s+currentToken\\s*=\\s*['\"]([^'\"]+)['\"]");
                                    xv1.e(patternCompile2, str7);
                                    Matcher matcher2 = patternCompile2.matcher(str9);
                                    xv1.e(matcher2, "matcher(...)");
                                    b92 b92VarA6 = b56.a(matcher2, 0, str9);
                                    if (b92VarA6 != null) {
                                    }
                                    Pattern patternCompile3 = Pattern.compile("let\\s+currentExpire\\s*=\\s*(\\d+)");
                                    xv1.e(patternCompile3, str7);
                                    Matcher matcher3 = patternCompile3.matcher(str9);
                                    xv1.e(matcher3, "matcher(...)");
                                    b92 b92VarA7 = b56.a(matcher3, 0, str9);
                                    if (b92VarA7 != null) {
                                        try {
                                            String str10 = (String) ((z82) b92VarA7.a()).get(1);
                                            if (str10 != null) {
                                                l = j24.l(str10);
                                                break;
                                            }
                                        } catch (Exception unused2) {
                                        }
                                    }
                                } catch (Exception unused3) {
                                }
                            }
                        } catch (Exception unused4) {
                            str8 = str2;
                        }
                    }
                }
                str8 = str2;
            }
            l = null;
            break;
        }
        if (str8 == null) {
            throw new Exception("VidxGo: Could not find currentSrc in any encrypted script");
        }
        String strQ4 = k24.q(str8, "\\/", "/", false);
        List<String> pathSegments = uri.getPathSegments();
        xv1.e(pathSegments, "getPathSegments(...)");
        String str11 = (String) ic0.V(pathSegments);
        String strConcat = str11 != null ? "https://v.vidxgo.co/t/".concat(str11) : null;
        TokenManager.INSTANCE.setLatestQuery(Uri.parse(strQ4).getEncodedQuery());
        if (strConcat != 0) {
            obj = "empty";
            l46.c(zh1Var, jw0.b, new AnonymousClass3(l, strConcat, strQ, ut2Var, null), 2);
        } else {
            obj = "empty";
        }
        return new Video(strQ4, null, q82.e(new qw2("origin", "https://v.vidxgo.co"), new qw2("referer", "https://v.vidxgo.co/"), new qw2("sec-fetch-dest", obj), new qw2("sec-fetch-site", "cross-site"), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/151.0.0.0 Safari/537.36")), null, false, false, true, 58, null);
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
