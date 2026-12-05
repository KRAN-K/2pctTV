package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import defpackage.b92;
import defpackage.c24;
import defpackage.ck3;
import defpackage.dm3;
import defpackage.ic0;
import defpackage.jw0;
import defpackage.k24;
import defpackage.l46;
import defpackage.mi3;
import defpackage.ni3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.s66;
import defpackage.sk0;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.u80;
import defpackage.ul3;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class JKPlayerExtractor extends Extractor {
    private static final mi3 ATOB_URL_REGEX;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final String JKANIME_URL = "https://jkanime.net";
    private static final mi3 RAW_HLS_REGEX;
    private final String name = "JKPlayer";
    private final String mainUrl = "https://jkanime.net/jkplayer/";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final mi3 getATOB_URL_REGEX() {
            return JKPlayerExtractor.ATOB_URL_REGEX;
        }

        public final mi3 getRAW_HLS_REGEX() {
            return JKPlayerExtractor.RAW_HLS_REGEX;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.JKPlayerExtractor$extract$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.JKPlayerExtractor$extract$2", f = "JKPlayerExtractor.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ String $link;
        int label;
        final /* synthetic */ JKPlayerExtractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, JKPlayerExtractor jKPlayerExtractor, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$link = str;
            this.this$0 = jKPlayerExtractor;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            return new AnonymousClass2(this.$link, this.this$0, qj0Var);
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super Video> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            String strDecodeBase64Url;
            tk0 tk0Var = tk0.R;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
            ck3 ck3Var = new ck3();
            ck3Var.h(this.$link);
            ck3Var.d("User-Agent", NetworkClient.USER_AGENT);
            ck3Var.d("Referer", "https://jkanime.net/");
            ul3 ul3VarG = NetworkClient.INSTANCE.getDefault().b(ck3Var.b()).g();
            try {
                if (!ul3VarG.f()) {
                    throw new IllegalStateException("JKPlayer request failed (" + ul3VarG.U + ")");
                }
                wl3 wl3Var = ul3VarG.X;
                String strQ = wl3Var != null ? wl3Var.q() : null;
                if (strQ == null) {
                    strQ = "";
                }
                ul3VarG.close();
                b92 b92VarB = JKPlayerExtractor.Companion.getATOB_URL_REGEX().b(strQ);
                String str = b92VarB != null ? (String) ic0.W(1, b92VarB.a()) : null;
                if (str == null || (strDecodeBase64Url = this.this$0.decodeBase64Url(str)) == null) {
                    b92 b92VarB2 = JKPlayerExtractor.Companion.getRAW_HLS_REGEX().b(strQ);
                    String str2 = b92VarB2 != null ? (String) ic0.W(1, b92VarB2.a()) : null;
                    if (str2 == null) {
                        throw new IllegalStateException("JKPlayer HLS source was not found");
                    }
                    strDecodeBase64Url = str2;
                }
                return new Video(k24.q(strDecodeBase64Url, "\\/", "/", false), null, q82.e(new qw2("Origin", JKPlayerExtractor.JKANIME_URL), new qw2("Referer", "https://jkanime.net/"), new qw2("User-Agent", NetworkClient.USER_AGENT)), "application/x-mpegURL", false, false, false, 114, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(ul3VarG, th);
                    throw th2;
                }
            }
        }
    }

    static {
        ni3 ni3Var = ni3.IGNORE_CASE;
        ATOB_URL_REGEX = new mi3("url\\s*:\\s*atob\\(\\s*['\\\"]([^'\\\"]+)['\\\"]\\s*\\)", ni3Var);
        RAW_HLS_REGEX = new mi3("(?:url\\s*:\\s*|loadSource\\(\\s*)['\\\"](https?://[^'\\\"]+\\.m3u8[^'\\\"]*)['\\\"]", ni3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String decodeBase64Url(String str) {
        Object objA;
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            xv1.e(bArrDecode, "decode(...)");
            objA = c24.p0(new String(bArrDecode, u80.a)).toString();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str2 = (String) objA;
        if (str2 == null || !k24.u(str2, "http", false)) {
            return null;
        }
        return str2;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return l46.g(jw0.b, new AnonymousClass2(str, this, null), qj0Var);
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
