package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.b92;
import defpackage.bz1;
import defpackage.cd2;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.ut2;
import defpackage.ux1;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.z82;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class PcloudExtractor extends Extractor {
    private final String name = "Pcloud";
    private final String mainUrl = "https://u.pcloud.link";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build() {
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f("https://api.pcloud.com/");
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1("getpublinkdownload")
        Object getPublinkDownload(@me3("code") String str, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.PcloudExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.PcloudExtractor", f = "PcloudExtractor.kt", l = {25}, m = "extract")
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
            return PcloudExtractor.this.extract(null, this);
        }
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
        Object publinkDownload = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(publinkDownload);
            Pattern patternCompile = Pattern.compile("code=([^&]+)");
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str, "input");
            b92 b92VarD = t00.d(patternCompile, str, "matcher(...)", 0, str);
            if (b92VarD == null || (str2 = (String) ((z82) b92VarD.a()).get(1)) == null) {
                throw new Exception("Code not found in URL");
            }
            Service serviceBuild = Service.Companion.build();
            anonymousClass1.label = 1;
            publinkDownload = serviceBuild.getPublinkDownload(str2, anonymousClass1);
            if (publinkDownload == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(publinkDownload);
        }
        try {
            bz1 bz1VarH = kh5.b(((wl3) publinkDownload).q()).h();
            ky1 ky1VarQ = bz1VarH.q("path");
            String strL = ky1VarQ != null ? ky1VarQ.l() : null;
            if (strL == null) {
                throw new Exception("Path not found in API response");
            }
            ux1 ux1VarR = bz1VarH.r("hosts");
            if (ux1VarR == null) {
                throw new Exception("Hosts not found in API response");
            }
            if (ux1VarR.R.size() != 0) {
                return new Video(cd2.p("https://", ux1VarR.o(0).l(), strL), null, null, null, false, false, false, 126, null);
            }
            throw new Exception("Hosts array is empty");
        } catch (Exception e) {
            throw new Exception(t00.z("Failed to parse API response: ", e.getMessage()));
        }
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
