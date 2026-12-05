package com.streamflixreborn.streamflix.extractors;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import defpackage.ae3;
import defpackage.bz1;
import defpackage.c24;
import defpackage.ck3;
import defpackage.ic0;
import defpackage.kg3;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.oc0;
import defpackage.of3;
import defpackage.p80;
import defpackage.pv1;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.tx2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.ux1;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import defpackage.y1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class DailymotionExtractor extends Extractor {
    private final String name = "Dailymotion";
    private final String mainUrl = "https://www.dailymotion.com";
    private final List<String> aliasUrls = v66.p("https://geo.dailymotion.com");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36";
            private static final ut2 client;

            static {
                tt2 tt2VarA = ae3.a();
                tt2VarA.c(DnsResolver.INSTANCE.getDoh());
                tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.extractors.DailymotionExtractor$Service$Companion$special$$inlined$-addInterceptor$1
                    @Override // defpackage.qv1
                    public final ul3 intercept(pv1 pv1Var) {
                        xv1.f(pv1Var, "chain");
                        kg3 kg3Var = (kg3) pv1Var;
                        ck3 ck3VarB = kg3Var.e.b();
                        ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/121.0.0.0 Safari/537.36");
                        return kg3Var.b(ck3VarB.b());
                    }
                });
                client = new ut2(tt2VarA);
            }

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.D(client);
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }

            public final ut2 getClient() {
                return client;
            }
        }

        @mg1("video/{id}.json?legacy=true&player-id=xtv3w&is_native_app=0&app=com.dailymotion.neon&client_type=website&section_type=player&component_style=_&parallelCalls=1")
        Object getJson(@tx2(TranslateLanguage.INDONESIAN) String str, @mk1("Referer") String str2, @me3("locale") String str3, @me3("dmV1st") String str4, @me3("dmTs") String str5, @me3("dmViewId") String str6, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.DailymotionExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.DailymotionExtractor", f = "DailymotionExtractor.kt", l = {30}, m = "extract")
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
            return DailymotionExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        DailymotionExtractor dailymotionExtractor;
        ArrayList arrayListI0;
        ux1 ux1VarR;
        ky1 ky1VarO;
        ky1 ky1VarQ;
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object json = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(json);
            String strH0 = c24.h0(str, "/");
            String strF0 = c24.f0(strH0, "video=", strH0);
            Service serviceBuild = Service.Companion.build(getAliasUrls().get(0));
            String str2 = ((Object) getAliasUrls().get(0)) + "/player/xtv3w.html?";
            String language = Locale.getDefault().getLanguage();
            xv1.e(language, "getLanguage(...)");
            String string = UUID.randomUUID().toString();
            xv1.e(string, "toString(...)");
            String strValueOf = String.valueOf(System.currentTimeMillis() / ((long) 1000));
            ArrayList arrayList = new ArrayList(19);
            int i3 = 0;
            for (int i4 = 19; i3 < i4; i4 = 19) {
                Iterable p80Var = new p80('a', 'z');
                p80 p80Var2 = new p80('0', '9');
                if (p80Var instanceof Collection) {
                    arrayListI0 = ic0.i0(p80Var2, (Collection) p80Var);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    oc0.F(p80Var, arrayList2);
                    oc0.F(p80Var2, arrayList2);
                    arrayListI0 = arrayList2;
                }
                y1 y1Var = of3.R;
                arrayList.add(new Character(((Character) ic0.k0(arrayListI0)).charValue()));
                i3++;
            }
            String strA0 = ic0.a0(arrayList, "", null, null, null, 62);
            anonymousClass2.L$0 = this;
            anonymousClass2.label = 1;
            json = serviceBuild.getJson(strF0, str2, language, string, strValueOf, strA0, anonymousClass2);
            if (json == tk0Var) {
                return tk0Var;
            }
            dailymotionExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dailymotionExtractor = (DailymotionExtractor) anonymousClass2.L$0;
            o56.d(json);
        }
        bz1 bz1VarS = kh5.b(((wl3) json).q()).h().s("qualities");
        String strL = (bz1VarS == null || (ux1VarR = bz1VarS.r("auto")) == null || (ky1VarO = ux1VarR.o(0)) == null || (ky1VarQ = ky1VarO.h().q("url")) == null) ? null : ky1VarQ.l();
        if (strL != null) {
            return new Video(strL, null, q82.d(new qw2("Referer", dailymotionExtractor.getAliasUrls().get(0))), null, false, false, false, 122, null);
        }
        throw new Exception("Manifest URL not found");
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
