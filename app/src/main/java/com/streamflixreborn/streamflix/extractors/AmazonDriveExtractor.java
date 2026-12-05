package com.streamflixreborn.streamflix.extractors;

import defpackage.ae3;
import defpackage.ck3;
import defpackage.kg3;
import defpackage.me3;
import defpackage.mg1;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class AmazonDriveExtractor extends Extractor {
    private final String name = "AmazonDrive";
    private final String mainUrl = "https://www.amazon.com";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36";

            private Companion() {
            }

            public final Service build(final String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.AmazonDriveExtractor$Service$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("Accept", "application/json, text/plain, */*");
                        ck3VarB.d("Accept-Language", "en-US,en;q=0.9");
                        ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36");
                        ck3VarB.d("Referer", str + "/clouddrive");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1("drive/v1/nodes/{nodeId}/children")
        Object getChildren(@tx2("nodeId") String str, @me3("resourceVersion") String str2, @me3("ContentType") String str3, @me3("limit") String str4, @me3("sort") String str5, @me3("asset") String str6, @me3("tempLink") String str7, @me3("shareId") String str8, qj0<? super wl3> qj0Var);

        @mg1("drive/v1/shares/{shareId}")
        Object getShare(@tx2("shareId") String str, @me3("resourceVersion") String str2, @me3("ContentType") String str3, @me3("asset") String str4, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.AmazonDriveExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.AmazonDriveExtractor", f = "AmazonDriveExtractor.kt", l = {28, 38}, m = "extract")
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
            return AmazonDriveExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        if (r15 == r0) goto L34;
     */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object extract(java.lang.String r14, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.AmazonDriveExtractor.extract(java.lang.String, qj0):java.lang.Object");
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
