package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.AADecoder;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.a36;
import defpackage.bx0;
import defpackage.c24;
import defpackage.ic0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u80;
import defpackage.xv1;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MStreamDayExtractor extends Extractor {
    private final String mainUrl;
    private final String name;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface MStreamDayExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final MStreamDayExtractorService build(String str, String str2) {
                xv1.f(str, "baseUrl");
                xv1.f(str2, "originalLink");
                r74 r74Var = new r74(21);
                r74Var.w(str);
                return (MStreamDayExtractorService) t00.j(JsoupConverterFactory.Companion, r74Var, MStreamDayExtractorService.class, "create(...)");
            }
        }

        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.MStreamDayExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.MStreamDayExtractor", f = "MStreamDayExtractor.kt", l = {31}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MStreamDayExtractor.this.extract(null, this);
        }
    }

    public MStreamDayExtractor() {
        byte[] bArrDecode = Base64.decode("bW9mbGl4", 2);
        xv1.e(bArrDecode, "decode(...)");
        Charset charset = u80.a;
        String str = new String(bArrDecode, charset);
        byte[] bArrDecode2 = Base64.decode("LXN0cmVhbS5kYXk=", 2);
        xv1.e(bArrDecode2, "decode(...)");
        this.name = str.concat(new String(bArrDecode2, charset));
        byte[] bArrDecode3 = Base64.decode("aHR0cHM6Ly9tb2ZsaXg=", 2);
        xv1.e(bArrDecode3, "decode(...)");
        String str2 = new String(bArrDecode3, charset);
        byte[] bArrDecode4 = Base64.decode("LXN0cmVhbS5kYXk=", 2);
        xv1.e(bArrDecode4, "decode(...)");
        this.mainUrl = str2.concat(new String(bArrDecode4, charset));
    }

    private final String sigDecode(String str) {
        String str2;
        String str3 = (String) c24.a0((CharSequence) c24.a0(str, new String[]{"sig="}, 0, 6).get(1), new String[]{"&"}, 0, 6).get(0);
        String strA0 = ic0.a0(c24.v(2, str3), "", null, null, MStreamDayExtractor$sigDecode$sigChunkedXOR$1.INSTANCE, 30);
        int length = strA0.length() % 4;
        if (length != 2) {
            str2 = length != 3 ? "" : "=";
        } else {
            str2 = "==";
        }
        String strConcat = strA0.concat(str2);
        Charset charset = u80.a;
        byte[] bytes = strConcat.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrDecode = Base64.decode(bytes, 0);
        xv1.e(bArrDecode, "decode(...)");
        char[] charArray = c24.X(c24.A(5, new String(bArrDecode, charset))).toString().toCharArray();
        xv1.e(charArray, "toCharArray(...)");
        int iB = a36.b(0, charArray.length - 1, 2);
        if (iB >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 < charArray.length) {
                    char c = charArray[i2];
                    charArray[i2] = charArray[i];
                    charArray[i] = c;
                }
                if (i == iB) {
                    break;
                }
                i += 2;
            }
        }
        return k24.q(str, str3, c24.A(5, new String(charArray)), false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        MStreamDayExtractor mStreamDayExtractor;
        String strDecode;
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
        Object source = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(source);
            MStreamDayExtractorService mStreamDayExtractorServiceBuild = MStreamDayExtractorService.Companion.build(getMainUrl(), str);
            String strQ = k24.q(str, getMainUrl(), "", false);
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            source = mStreamDayExtractorServiceBuild.getSource(strQ, anonymousClass1);
            if (source == tk0Var) {
                return tk0Var;
            }
            mStreamDayExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            mStreamDayExtractor = (MStreamDayExtractor) anonymousClass1.L$0;
            o56.d(source);
        }
        String strV = ((bx0) source).V();
        xv1.c(strV);
        String strQ2 = k24.q(k24.q(k24.q(k24.q(k24.q(k24.q((String) c24.a0((CharSequence) c24.a0(strV, new String[]{"window.ADBLOCKER = false;\\n"}, 0, 6).get(1), new String[]{"\");</script>"}, 0, 6).get(0), "\\u002b", "+", false), "\\u0027", "'", false), "\\u0022", "\"", false), "\\/", "/", false), "\\\\", "\\", false), "\\\"", "\"", false);
        String strDecodeWithRhino = null;
        try {
            strDecode = AADecoder.decode(strQ2, true);
        } catch (Exception unused) {
            strDecode = null;
        }
        if (strDecode == null || !c24.w(strDecode, "window.svg", false)) {
            try {
                strDecodeWithRhino = AADecoder.decodeWithRhino(strQ2);
            } catch (Exception unused2) {
            }
            strDecode = strDecodeWithRhino;
        }
        if (strDecode == null || !c24.w(strDecode, "window.svg={\"stream\":\"", false)) {
            throw new Exception("Could not extract MStreamDayVideo");
        }
        return new Video(mStreamDayExtractor.sigDecode((String) c24.a0((CharSequence) c24.a0(strDecode, new String[]{"window.svg={\"stream\":\""}, 0, 6).get(1), new String[]{"\",\"hash"}, 0, 6).get(0)), null, null, null, false, false, false, 126, null);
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
