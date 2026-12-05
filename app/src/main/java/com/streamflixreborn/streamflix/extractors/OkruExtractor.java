package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.ck3;
import defpackage.ic0;
import defpackage.k24;
import defpackage.kg3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class OkruExtractor extends Extractor {
    private final String name = "Okru";
    private final String mainUrl = "https://ok.ru";
    private final Service service = Service.Companion.build(getMainUrl());

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                xv1.f(str, "baseUrl");
                tt2 tt2VarA = ae3.a();
                tt2VarA.h = true;
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.OkruExtractor$Service$Companion$build$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/115.0.0.0 Safari/537.36");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                ut2 ut2Var = new ut2(tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.OkruExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.OkruExtractor", f = "OkruExtractor.kt", l = {21}, m = "extract")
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
            return OkruExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:42:0x0064 A[RETURN] */
    private final String fixQuality(String str) {
        switch (str) {
            case "lowest":
                return "240p";
            case "mobile":
                return "144p";
            case "hd":
                return "720p";
            case "sd":
                return "480p";
            case "low":
                return "360p";
            case "full":
                return "1080p";
            case "quad":
                return "1440p";
            case "ultra":
                return "2160p";
            default:
                return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        OkruExtractor okruExtractor;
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
            Service service = this.service;
            anonymousClass1.L$0 = this;
            anonymousClass1.label = 1;
            obj = service.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
            okruExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            okruExtractor = (OkruExtractor) anonymousClass1.L$0;
            o56.d(obj);
        }
        c11 c11VarB0 = ((bx0) obj).b0("div[data-options]");
        String strH = c11VarB0 != null ? c11VarB0.h("data-options") : null;
        if (strH == null) {
            throw new Exception("No se encontró 'data-options' en la página de Ok.ru");
        }
        String strH0 = c24.h0(strH, "\\\"videos\\\":[{\\\"name\\\":\\\"");
        List<String> listM0 = ic0.m0(c24.a0(c24.i0(strH0, "]", strH0), new String[]{"{\\\"name\\\":\\\""}, 0, 6));
        ArrayList arrayList = new ArrayList();
        for (String str2 : listM0) {
            String strF0 = c24.f0(str2, "url\\\":\\\"", str2);
            String strQ = k24.q(c24.i0(strF0, "\\\"", strF0), "\\\\u0026", "&", false);
            qw2 qw2Var = k24.u(strQ, "https://", false) ? new qw2(okruExtractor.fixQuality(c24.i0(str2, "\\\"", str2)), strQ) : null;
            if (qw2Var != null) {
                arrayList.add(qw2Var);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Exception("No se encontraron videos válidos en el JSON de Ok.ru");
        }
        return new Video((String) ((qw2) ic0.U(arrayList)).S, null, q82.e(new qw2("Referer", okruExtractor.getMainUrl()), new qw2("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/115.0.0.0 Safari/537.36")), null, false, false, false, 122, null);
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
