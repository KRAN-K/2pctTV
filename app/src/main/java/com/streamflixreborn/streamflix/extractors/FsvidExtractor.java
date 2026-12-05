package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.Provider;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.streamflixreborn.streamflix.utils.UserPreferences;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.ck3;
import defpackage.k24;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tp0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux;
import defpackage.xv1;
import defpackage.z82;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class FsvidExtractor extends Extractor {
    public static final Companion Companion = new Companion(null);
    private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36";
    private final ut2 client;
    private final FsvidService service;
    private final String name = "FSVid";
    private final String mainUrl = "https://fsvid.lol";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface FsvidService {
        @mg1
        Object get(@qv4 String str, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.FsvidExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.FsvidExtractor", f = "FsvidExtractor.kt", l = {51}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FsvidExtractor.this.extract(null, this);
        }
    }

    public FsvidExtractor() {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.FsvidExtractor$special$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                String baseUrl;
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
                Provider currentProvider = UserPreferences.INSTANCE.getCurrentProvider();
                if (currentProvider != null && (baseUrl = currentProvider.getBaseUrl()) != null) {
                    ck3VarB.d("Referer", baseUrl);
                }
                return kg3Var.b(ck3VarB.b());
            }
        });
        ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
        this.client = ut2VarE;
        r74 r74Var = new r74(21);
        r74Var.w(getMainUrl());
        r74Var.p(new ux(2));
        r74Var.S = ut2VarE;
        this.service = (FsvidService) r74Var.z().b(FsvidService.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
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
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(obj);
            FsvidService fsvidService = this.service;
            anonymousClass1.label = 1;
            obj = fsvidService.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        String str3 = (String) obj;
        String strF0 = c24.f0(str3, "eval(function(p,a,c,k,e,d)", str3);
        String strConcat = "eval(function(p,a,c,k,e,d)".concat(c24.i0(strF0, "</script>", strF0));
        if (!k24.u(strConcat, "eval", false)) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(strConcat).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpack failed");
        }
        b92 b92VarA = b56.a(t00.x("src\\s*:\\s*[\"']([^\"']+)[\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("Stream URL not found in src field");
        }
        return new Video(str2, null, null, null, false, false, false, 126, null);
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
