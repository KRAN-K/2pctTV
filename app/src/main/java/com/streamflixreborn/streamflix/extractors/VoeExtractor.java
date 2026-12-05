package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.ck3;
import defpackage.jc0;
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
import defpackage.tk1;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.z82;
import java.net.URL;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VoeExtractor extends Extractor {
    private final String name = "VOE";
    private final String mainUrl = "https://voe.sx/";
    private final List<String> aliasUrls = jc0.v("https://jilliandescribecompany.com", "https://mikaylaarealike.com", "https://christopheruntilpoint.com", "https://walterprettytheir.com", "https://crystaltreatmenteast.com", "https://lauradaydo.com", "https://lancewhosedifficult.com", "https://dianaavoidthey.com", "https://jefferycontrolmodel.com", "https://charlestoughrace.com", "https://richardquestionbuilding.com", "https://jessicayeahcatch.com", "https://juliewomanwish.com", "https://rebeccapracticeloss.com", "https://johnbeyondnation.com");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface VoeExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object build(String str, final String str2, qj0<? super VoeExtractorService> qj0Var) throws Exception {
                VoeExtractor$VoeExtractorService$Companion$build$1 voeExtractor$VoeExtractorService$Companion$build$1;
                String strP;
                if (qj0Var instanceof VoeExtractor$VoeExtractorService$Companion$build$1) {
                    voeExtractor$VoeExtractorService$Companion$build$1 = (VoeExtractor$VoeExtractorService$Companion$build$1) qj0Var;
                    int i = voeExtractor$VoeExtractorService$Companion$build$1.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        voeExtractor$VoeExtractorService$Companion$build$1.label = i - Integer.MIN_VALUE;
                    } else {
                        voeExtractor$VoeExtractorService$Companion$build$1 = new VoeExtractor$VoeExtractorService$Companion$build$1(this, qj0Var);
                    }
                } else {
                    voeExtractor$VoeExtractorService$Companion$build$1 = new VoeExtractor$VoeExtractorService$Companion$build$1(this, qj0Var);
                }
                Object source = voeExtractor$VoeExtractorService$Companion$build$1.result;
                tk0 tk0Var = tk0.R;
                int i2 = voeExtractor$VoeExtractorService$Companion$build$1.label;
                if (i2 == 0) {
                    o56.d(source);
                    tt2 tt2VarA = ae3.a();
                    tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                    tt2VarA.h = true;
                    tt2VarA.i = true;
                    tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.VoeExtractor$VoeExtractorService$Companion$build$$inlined$-addInterceptor$1
                        @Override // defpackage.qv1
                        public final ul3 intercept(pv1 pv1Var) {
                            xv1.f(pv1Var, "chain");
                            kg3 kg3Var = (kg3) pv1Var;
                            ck3 ck3VarB = kg3Var.e.b();
                            ck3VarB.d("Referer", str2);
                            return kg3Var.b(ck3VarB.b());
                        }
                    });
                    ut2 ut2Var = new ut2(tt2VarA);
                    r74 r74VarF = t00.f(str);
                    r74VarF.S = ut2Var;
                    r74VarF.p(JsoupConverterFactory.Companion.create());
                    VoeExtractorService voeExtractorService = (VoeExtractorService) r74VarF.z().b(VoeExtractorService.class);
                    if (k24.u(str2, str, false)) {
                        strP = k24.q(str2, str, "", false);
                    } else {
                        URL url = new URL(str2);
                        strP = t00.p(url.getPath(), url.getQuery() != null ? t00.z("?", url.getQuery()) : "");
                    }
                    voeExtractor$VoeExtractorService$Companion$build$1.label = 1;
                    source = voeExtractorService.getSource(strP, voeExtractor$VoeExtractorService$Companion$build$1);
                    if (source == tk0Var) {
                        return tk0Var;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    o56.d(source);
                }
                String strV = ((bx0) source).V();
                Pattern patternCompile = Pattern.compile("https://([a-zA-Z0-9.-]+)(?:/[^'\"]*)?");
                xv1.e(patternCompile, "compile(...)");
                xv1.c(strV);
                Matcher matcher = patternCompile.matcher(strV);
                xv1.e(matcher, "matcher(...)");
                b92 b92VarA = b56.a(matcher, 0, strV);
                if (b92VarA == null) {
                    throw new Exception("Base url not found for VOE");
                }
                return t00.j(JsoupConverterFactory.Companion, t00.f("https://" + ((z82) b92VarA.a()).get(1) + "/"), VoeExtractorService.class, "create(...)");
            }
        }

        @tk1({"User-Agent: Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36", "Accept: text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7", "Accept-Language: it-IT,it;q=0.9,en-US;q=0.8,en;q=0.7", "X-Requested-With: XMLHttpRequest"})
        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VoeExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VoeExtractor", f = "VoeExtractor.kt", l = {25, 31}, m = "extract")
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
            return VoeExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0082, code lost:
    
        if (r1 == r4) goto L25;
     */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object extract(java.lang.String r21, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r22) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 411
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.VoeExtractor.extract(java.lang.String, qj0):java.lang.Object");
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
