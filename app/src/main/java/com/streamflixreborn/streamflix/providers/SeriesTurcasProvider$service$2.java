package com.streamflixreborn.streamflix.providers;

import com.streamflixreborn.streamflix.extractors.NekostreamExtractor;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bf1;
import defpackage.ck3;
import defpackage.kg3;
import defpackage.pv1;
import defpackage.qv1;
import defpackage.r74;
import defpackage.tt2;
import defpackage.u02;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.xv1;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeriesTurcasProvider$service$2 extends u02 implements bf1 {
    public static final SeriesTurcasProvider$service$2 INSTANCE = new SeriesTurcasProvider$service$2();

    public SeriesTurcasProvider$service$2() {
        super(0);
    }

    @Override // defpackage.bf1
    public final SeriesTurcasProvider.SeriesTurcasService invoke() {
        tt2 tt2VarA = ae3.a();
        tt2VarA.c(DnsResolver.INSTANCE.getDoh());
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.SeriesTurcasProvider$service$2$invoke$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", NekostreamExtractor.USER_AGENT);
                ck3VarB.d("Referer", SeriesTurcasProvider.INSTANCE.getBaseUrl() + "/");
                ck3VarB.d("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,*/*;q=0.8");
                ck3VarB.d("Accept-Language", "en-US,en;q=0.5");
                ck3VarB.d("Sec-Fetch-Dest", "document");
                ck3VarB.d("Sec-Fetch-Mode", "navigate");
                ck3VarB.d("Sec-Fetch-Site", "same-origin");
                ck3VarB.d("Upgrade-Insecure-Requests", "1");
                return kg3Var.b(ck3VarB.b());
            }
        });
        ut2 ut2Var = new ut2(tt2VarA);
        r74 r74Var = new r74(21);
        r74Var.w(SeriesTurcasProvider.INSTANCE.getBaseUrl() + "/");
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.S = ut2Var;
        return (SeriesTurcasProvider.SeriesTurcasService) r74Var.z().b(SeriesTurcasProvider.SeriesTurcasService.class);
    }
}
