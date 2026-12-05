package com.streamflixreborn.streamflix.providers;

import android.util.Base64;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.at0;
import defpackage.bt0;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.ck3;
import defpackage.dz;
import defpackage.e86;
import defpackage.f11;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kg3;
import defpackage.l46;
import defpackage.mg1;
import defpackage.nm3;
import defpackage.o56;
import defpackage.pu4;
import defpackage.pv1;
import defpackage.qj0;
import defpackage.qv1;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.u80;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.v66;
import defpackage.xv1;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class LatanimeProvider implements Provider {
    public static final LatanimeProvider INSTANCE;
    private static final String baseUrl;
    private static final ut2 client;
    private static final String language;
    private static final String name;
    private static final nm3 retrofit;
    private static final LatanimeService service;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface LatanimeService {
        @mg1
        Object getPage(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getEpisodesBySeason$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {259}, m = "getEpisodesBySeason")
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
            return LatanimeProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {299}, m = "getGenre")
    public static final class C02941 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02941(qj0<? super C02941> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {61}, m = "getHome")
    public static final class C02951 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02951(qj0<? super C02951> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getHome$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider$getHome$2", f = "LatanimeProvider.kt", l = {68, 104, 110, 116, 122}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        public AnonymousClass2(qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
        }

        private static final List<TvShow> invokeSuspend$parseAnimesFromPage(bx0 bx0Var) {
            String strH;
            f11 f11VarA0 = bx0Var.a0("div.row > div:has(a)");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size = f11VarA0.size();
            int i = 0;
            while (i < size) {
                Object obj = f11VarA0.get(i);
                i++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("img");
                if (c11VarB0 == null || (strH = c11VarB0.h("data-src")) == null) {
                    c11 c11VarB1 = c11Var.b0("img");
                    strH = c11VarB1 != null ? c11VarB1.h("src") : null;
                    if (strH == null) {
                        strH = "";
                    }
                }
                c11 c11VarB2 = c11Var.b0("a");
                xv1.c(c11VarB2);
                String strH2 = c11VarB2.h("href");
                xv1.e(strH2, "attr(...)");
                c11 c11VarB3 = c11Var.b0("div.seriedetails > h3");
                xv1.c(c11VarB3);
                String strD0 = c11VarB3.d0();
                xv1.e(strD0, "text(...)");
                if (!k24.u(strH, "http", false)) {
                    strH = t00.p(LatanimeProvider.INSTANCE.getBaseUrl(), strH);
                }
                arrayList.add(new TvShow(strH2, strD0, null, null, null, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261884, null));
            }
            return arrayList;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Category>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:117:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:77:0x02a2  */
        /* JADX WARN: Code duplicated, block: B:81:0x02cb  */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r16v0 */
        /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, tk0] */
        /* JADX WARN: Type inference failed for: r1v1 */
        /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r1v22 */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v39, types: [java.util.List] */
        /* JADX WARN: Type inference failed for: r1v45 */
        /* JADX WARN: Type inference failed for: r1v46 */
        /* JADX WARN: Type inference failed for: r1v47 */
        /* JADX WARN: Type inference failed for: r4v11, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v23, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v24 */
        /* JADX WARN: Type inference failed for: r4v25, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v26 */
        /* JADX WARN: Type inference failed for: r4v27 */
        /* JADX WARN: Type inference failed for: r4v28 */
        /* JADX WARN: Type inference failed for: r4v29, types: [java.lang.Object] */
        /* JADX WARN: Type inference failed for: r4v30 */
        /* JADX WARN: Type inference failed for: r4v32 */
        /* JADX WARN: Type inference failed for: r4v33 */
        /* JADX WARN: Type inference failed for: r4v34 */
        /* JADX WARN: Type inference failed for: r4v35 */
        /* JADX WARN: Type inference failed for: r4v38 */
        /* JADX WARN: Type inference failed for: r4v39 */
        /* JADX WARN: Type inference failed for: r4v40 */
        /* JADX WARN: Type inference failed for: r4v41 */
        /* JADX WARN: Type inference failed for: r4v42 */
        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) throws Throwable {
            at0 at0VarA;
            at0 at0VarA2;
            at0 at0VarA3;
            Object objT;
            at0 at0Var;
            ?? r16;
            String str;
            at0 at0Var2;
            at0 at0Var3;
            List listX;
            at0 at0Var4;
            at0 at0Var5;
            at0 at0Var6;
            Object objL;
            String str2;
            at0 at0Var7;
            at0 at0Var8;
            Object objL2;
            Object objL3;
            Object objL4;
            ?? r1 = tk0.R;
            int i = this.label;
            try {
                try {
                    try {
                        if (i != 0) {
                            if (i == 1) {
                                at0VarA3 = (at0) this.L$3;
                                at0 at0Var9 = (at0) this.L$2;
                                at0Var = (at0) this.L$1;
                                at0VarA = (at0) this.L$0;
                                o56.d(obj);
                                at0VarA2 = at0Var9;
                                objT = obj;
                            } else if (i == 2) {
                                listX = (List) this.L$3;
                                at0Var5 = (at0) this.L$2;
                                at0Var6 = (at0) this.L$1;
                                at0Var = (at0) this.L$0;
                                try {
                                    o56.d(obj);
                                    objL = obj;
                                    r16 = r1;
                                    try {
                                        listX.add(new Category("Animes del 2026", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL), 12)));
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception unused2) {
                                    r16 = r1;
                                }
                                at0Var7 = at0Var5;
                                at0Var8 = at0Var6;
                                try {
                                    this.L$0 = at0Var8;
                                    this.L$1 = at0Var7;
                                    this.L$2 = listX;
                                    this.L$3 = null;
                                    this.label = 3;
                                    objL2 = at0Var.L(this);
                                    r16 = r16;
                                    if (objL2 == r16) {
                                        return r16;
                                    }
                                    listX.add(new Category("Animes del 2025", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL2), 12)));
                                } catch (Exception unused3) {
                                }
                                this.L$0 = at0Var7;
                                this.L$1 = listX;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 4;
                                objL3 = at0Var8.L(this);
                                r16 = r16;
                                if (objL3 == r16) {
                                    return r16;
                                }
                                listX.add(new Category("Animes del 2024", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL3), 12)));
                                List list = listX;
                                this.L$0 = list;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 5;
                                objL4 = at0Var7.L(this);
                                r1 = list;
                                if (objL4 == r16) {
                                    return r16;
                                }
                            } else if (i == 3) {
                                listX = (List) this.L$2;
                                at0Var7 = (at0) this.L$1;
                                at0Var8 = (at0) this.L$0;
                                try {
                                    o56.d(obj);
                                    r16 = r1;
                                    objL2 = obj;
                                    listX.add(new Category("Animes del 2025", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL2), 12)));
                                } catch (Exception unused4) {
                                    r16 = r1;
                                }
                                try {
                                    this.L$0 = at0Var7;
                                    this.L$1 = listX;
                                    this.L$2 = null;
                                    this.L$3 = null;
                                    this.label = 4;
                                    objL3 = at0Var8.L(this);
                                    r16 = r16;
                                    if (objL3 == r16) {
                                        return r16;
                                    }
                                    listX.add(new Category("Animes del 2024", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL3), 12)));
                                } catch (Exception unused5) {
                                }
                                List list2 = listX;
                                this.L$0 = list2;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 5;
                                objL4 = at0Var7.L(this);
                                r1 = list2;
                                if (objL4 == r16) {
                                    return r16;
                                }
                            } else if (i == 4) {
                                listX = (List) this.L$1;
                                at0 at0Var10 = (at0) this.L$0;
                                try {
                                    o56.d(obj);
                                    at0Var7 = at0Var10;
                                    r16 = r1;
                                    objL3 = obj;
                                    listX.add(new Category("Animes del 2024", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL3), 12)));
                                } catch (Exception unused6) {
                                    at0Var7 = at0Var10;
                                    r16 = r1;
                                }
                                List list3 = listX;
                                this.L$0 = list3;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.L$3 = null;
                                this.label = 5;
                                objL4 = at0Var7.L(this);
                                r1 = list3;
                                if (objL4 == r16) {
                                    return r16;
                                }
                            } else {
                                if (i != 5) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                List list4 = (List) this.L$0;
                                o56.d(obj);
                                objL4 = obj;
                                r1 = list4;
                            }
                            r1.add(new Category("Animes del 2023", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL4), 12)));
                            return r1;
                        }
                        o56.d(obj);
                        sk0 sk0Var = (sk0) this.L$0;
                        bt0 bt0VarA = l46.a(sk0Var, null, new LatanimeProvider$getHome$2$homeDeferred$1(null), 3);
                        at0VarA = l46.a(sk0Var, null, new LatanimeProvider$getHome$2$animes2026Deferred$1(null), 3);
                        bt0 bt0VarA2 = l46.a(sk0Var, null, new LatanimeProvider$getHome$2$animes2025Deferred$1(null), 3);
                        at0VarA2 = l46.a(sk0Var, null, new LatanimeProvider$getHome$2$animes2024Deferred$1(null), 3);
                        at0VarA3 = l46.a(sk0Var, null, new LatanimeProvider$getHome$2$animes2023Deferred$1(null), 3);
                        this.L$0 = at0VarA;
                        this.L$1 = bt0VarA2;
                        this.L$2 = at0VarA2;
                        this.L$3 = at0VarA3;
                        this.label = 1;
                        objT = bt0VarA.t(this);
                        if (objT == r1) {
                            return r1;
                        }
                        at0Var = bt0VarA2;
                        this.L$2 = at0Var4;
                        this.L$3 = listX;
                        this.label = 2;
                        objL = at0Var2.L(this);
                        ?? r4 = r16;
                        if (objL == r4) {
                            return r4;
                        }
                        at0Var5 = at0Var4;
                        at0Var6 = at0VarA2;
                        r16 = r4;
                        listX.add(new Category("Animes del 2026", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL), 12)));
                        at0Var7 = at0Var5;
                        at0Var8 = at0Var6;
                        this.L$0 = at0Var8;
                        this.L$1 = at0Var7;
                        this.L$2 = listX;
                        this.L$3 = null;
                        this.label = 3;
                        objL2 = at0Var.L(this);
                        r16 = r16;
                        if (objL2 == r16) {
                            return r16;
                        }
                        listX.add(new Category("Animes del 2025", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL2), 12)));
                        this.L$0 = at0Var7;
                        this.L$1 = listX;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                        objL3 = at0Var8.L(this);
                        r16 = r16;
                        if (objL3 == r16) {
                            return r16;
                        }
                        listX.add(new Category("Animes del 2024", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL3), 12)));
                        List list5 = listX;
                        this.L$0 = list5;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 5;
                        objL4 = at0Var7.L(this);
                        r1 = list5;
                        if (objL4 == r16) {
                            return r16;
                        }
                        r1.add(new Category("Animes del 2023", ic0.p0(invokeSuspend$parseAnimesFromPage((bx0) objL4), 12)));
                        return r1;
                    } catch (Exception unused7) {
                        at0Var5 = at0Var4;
                        at0Var6 = at0VarA2;
                    }
                    this.L$0 = at0Var;
                    this.L$1 = at0VarA2;
                    at0Var4 = at0Var3;
                } catch (Exception unused8) {
                    at0Var4 = at0Var3;
                }
                bx0 bx0Var = (bx0) objT;
                f11 f11VarA0 = bx0Var.a0("div.carousel-item");
                xv1.e(f11VarA0, "select(...)");
                ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
                int size = f11VarA0.size();
                int i2 = 0;
                ?? r2 = r1;
                while (true) {
                    r16 = r2;
                    str = "a";
                    at0Var2 = at0VarA;
                    at0Var3 = at0VarA3;
                    if (i2 >= size) {
                        break;
                    }
                    Object obj2 = f11VarA0.get(i2);
                    i2++;
                    int i3 = size;
                    c11 c11Var = (c11) obj2;
                    c11 c11VarB0 = c11Var.b0("img");
                    String strH = c11VarB0 != null ? c11VarB0.h("data-src") : null;
                    c11 c11VarB1 = c11Var.b0("a");
                    xv1.c(c11VarB1);
                    String strH2 = c11VarB1.h("href");
                    xv1.e(strH2, "attr(...)");
                    c11 c11VarB2 = c11Var.b0("span.span-slider");
                    xv1.c(c11VarB2);
                    String strD0 = c11VarB2.d0();
                    xv1.e(strD0, "text(...)");
                    if (strH != null) {
                        if (!k24.u(strH, "http", false)) {
                            strH = t00.p(LatanimeProvider.INSTANCE.getBaseUrl(), strH);
                        }
                        str2 = strH;
                    } else {
                        str2 = null;
                    }
                    arrayList.add(new TvShow(strH2, strD0, null, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, false, 261628, null));
                    r2 = r16;
                    at0VarA = at0Var2;
                    at0VarA3 = at0Var3;
                    size = i3;
                }
                f11 f11VarA1 = bx0Var.a0("h2:contains(Añadidos recientemente) + div.row div.col-6");
                xv1.e(f11VarA1, "select(...)");
                ArrayList arrayList2 = new ArrayList(kc0.B(f11VarA1, 10));
                int size2 = f11VarA1.size();
                int i4 = 0;
                while (true) {
                    if (i4 >= size2) {
                        break;
                    }
                    Object obj3 = f11VarA1.get(i4);
                    i4++;
                    f11 f11Var = f11VarA1;
                    c11 c11Var2 = (c11) obj3;
                    int i5 = size2;
                    c11 c11VarB3 = c11Var2.b0("img");
                    String strH3 = c11VarB3 != null ? c11VarB3.h("data-src") : null;
                    String strP = strH3 != null ? strH3 : "";
                    c11 c11VarB4 = c11Var2.b0(str);
                    xv1.c(c11VarB4);
                    String strH4 = c11VarB4.h("href");
                    xv1.e(strH4, "attr(...)");
                    String str3 = str;
                    c11 c11VarB5 = c11Var2.b0("h2.mt-3");
                    xv1.c(c11VarB5);
                    String strD1 = c11VarB5.d0();
                    xv1.e(strD1, "text(...)");
                    String strF0 = c24.f0(strD1, " - ", strD1);
                    if (!k24.u(strP, "http", false)) {
                        strP = t00.p(LatanimeProvider.INSTANCE.getBaseUrl(), strP);
                    }
                    arrayList2.add(new TvShow(strH4, strF0, null, null, null, null, null, null, strP, null, null, null, null, null, null, null, null, false, 261884, null));
                    f11VarA1 = f11Var;
                    size2 = i5;
                    str = str3;
                }
                listX = jc0.x(new Category("", arrayList), new Category("Añadidos Recientemente", arrayList2));
            } catch (Exception unused9) {
            }
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {217}, m = "getMovie")
    public static final class C02961 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02961(qj0<? super C02961> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {186}, m = "getMovies")
    public static final class C02971 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02971(qj0<? super C02971> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {277}, m = "getServers")
    public static final class C02981 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C02981(qj0<? super C02981> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {234}, m = "getTvShow")
    public static final class C02991 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C02991(qj0<? super C02991> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {MlKitException.CODE_SCANNER_CAMERA_PERMISSION_NOT_GRANTED}, m = "getTvShows")
    public static final class C03001 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03001(qj0<? super C03001> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.LatanimeProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.LatanimeProvider", f = "LatanimeProvider.kt", l = {170}, m = "search")
    public static final class C03011 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C03011(qj0<? super C03011> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return LatanimeProvider.this.search(null, 0, this);
        }
    }

    static {
        LatanimeProvider latanimeProvider = new LatanimeProvider();
        INSTANCE = latanimeProvider;
        name = "Latanime";
        baseUrl = "https://latanime.org";
        language = TranslateLanguage.SPANISH;
        ut2 okHttpClient = latanimeProvider.getOkHttpClient();
        client = okHttpClient;
        r74 r74Var = new r74(21);
        r74Var.w(latanimeProvider.getBaseUrl());
        r74Var.p(JsoupConverterFactory.Companion.create());
        r74Var.D(okHttpClient);
        nm3 nm3VarZ = r74Var.z();
        retrofit = nm3VarZ;
        service = (LatanimeService) nm3VarZ.b(LatanimeService.class);
    }

    private LatanimeProvider() {
    }

    private final ut2 getOkHttpClient() {
        dz dzVar = new dz(new File("cacheDir", "okhttpcache"));
        tt2 tt2VarA = ae3.a();
        tt2VarA.k = dzVar;
        tt2VarA.c.add(new qv1() { // from class: com.streamflixreborn.streamflix.providers.LatanimeProvider$getOkHttpClient$$inlined$-addInterceptor$1
            @Override // defpackage.qv1
            public final ul3 intercept(pv1 pv1Var) {
                xv1.f(pv1Var, "chain");
                kg3 kg3Var = (kg3) pv1Var;
                ck3 ck3VarB = kg3Var.e.b();
                ck3VarB.d("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36");
                return kg3Var.b(ck3VarB.b());
            }
        });
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tt2VarA.e(30L, timeUnit);
        tt2VarA.b(30L, timeUnit);
        return t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        AnonymousClass1 anonymousClass1;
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
        Object page = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                LatanimeService latanimeService = service;
                anonymousClass1.label = 1;
                page = latanimeService.getPage(str, anonymousClass1);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("div.row > div > div.row > div > a");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size = f11VarA0.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = f11VarA0.get(i3);
                i3++;
                c11 c11Var = (c11) obj;
                String strD0 = c11Var.d0();
                c11 c11VarB0 = c11Var.b0("img");
                String str2 = null;
                String strH = c11VarB0 != null ? c11VarB0.h("data-src") : null;
                String strH2 = c11Var.h("href");
                xv1.e(strH2, "attr(...)");
                xv1.c(strD0);
                Integer numK = j24.k(c24.f0(strD0, "Capitulo ", strD0));
                int iIntValue = numK != null ? numK.intValue() : 0;
                String strQ = k24.q(strD0, "- ", "", false);
                if (strH != null) {
                    if (k24.u(strH, "http", false)) {
                        str2 = strH;
                    } else {
                        str2 = INSTANCE.getBaseUrl() + strH;
                    }
                }
                arrayList.add(new Episode(strH2, iIntValue, strQ, null, str2, null, null, null, 232, null));
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C02941 c02941;
        LatanimeProvider latanimeProvider;
        String strE;
        String str2 = str;
        if (qj0Var instanceof C02941) {
            c02941 = (C02941) qj0Var;
            int i2 = c02941.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02941.label = i2 - Integer.MIN_VALUE;
                latanimeProvider = this;
            } else {
                latanimeProvider = this;
                c02941 = latanimeProvider.new C02941(qj0Var);
            }
        } else {
            latanimeProvider = this;
            c02941 = latanimeProvider.new C02941(qj0Var);
        }
        Object page = c02941.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02941.label;
        if (i3 == 0) {
            o56.d(page);
            LatanimeService latanimeService = service;
            String str3 = latanimeProvider.getBaseUrl() + "/genero/" + str2 + "?p=" + i;
            c02941.L$0 = str2;
            c02941.label = 1;
            page = latanimeService.getPage(str3, c02941);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c02941.L$0;
            o56.d(page);
        }
        f11 f11VarA0 = ((bx0) page).a0("div.row > div:has(a)");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("img");
            xv1.c(c11VarB0);
            String strH = c11VarB0.h("src");
            c11 c11VarB1 = c11Var.b0("a");
            xv1.c(c11VarB1);
            String strH2 = c11VarB1.h("href");
            xv1.e(strH2, "attr(...)");
            c11 c11VarB2 = c11Var.b0("div.seriedetails > h3");
            xv1.c(c11VarB2);
            String strD0 = c11VarB2.d0();
            xv1.e(strD0, "text(...)");
            xv1.c(strH);
            if (!k24.u(strH, "http", false)) {
                strH = t00.p(INSTANCE.getBaseUrl(), strH);
            }
            arrayList.add(new TvShow(strH2, strD0, null, null, null, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261884, null));
        }
        if (str2.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(str2.charAt(0));
            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
            strE = sc0.e(str2, 1, "substring(...)", sb);
        } else {
            strE = str2;
        }
        return new Genre(str2, strE, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) {
        C02951 c02951;
        if (qj0Var instanceof C02951) {
            c02951 = (C02951) qj0Var;
            int i = c02951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02951.label = i - Integer.MIN_VALUE;
            } else {
                c02951 = new C02951(qj0Var);
            }
        } else {
            c02951 = new C02951(qj0Var);
        }
        Object objB = c02951.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02951.label;
        try {
            if (i2 == 0) {
                o56.d(objB);
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                c02951.label = 1;
                objB = e86.b(anonymousClass2, c02951);
                if (objB == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objB);
            }
            return (List) objB;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return "https://latanime.org/public/img/logito.png";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C02961 c02961;
        String str2;
        String str3 = str;
        if (qj0Var instanceof C02961) {
            c02961 = (C02961) qj0Var;
            int i = c02961.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02961.label = i - Integer.MIN_VALUE;
            } else {
                c02961 = new C02961(qj0Var);
            }
        } else {
            c02961 = new C02961(qj0Var);
        }
        Object page = c02961.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02961.label;
        if (i2 == 0) {
            o56.d(page);
            LatanimeService latanimeService = service;
            c02961.L$0 = str3;
            c02961.label = 1;
            page = latanimeService.getPage(str3, c02961);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c02961.L$0;
            o56.d(page);
        }
        String str4 = str3;
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0("div.serieimgficha > img");
        String strH = c11VarB0 != null ? c11VarB0.h("src") : null;
        c11 c11VarB1 = bx0Var.b0("div.row > div > h2");
        String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
        if (strD0 == null) {
            strD0 = "";
        }
        String str5 = strD0;
        int i3 = 0;
        if (strH != null) {
            if (!k24.u(strH, "http", false)) {
                strH = t00.p(INSTANCE.getBaseUrl(), strH);
            }
            str2 = strH;
        } else {
            str2 = null;
        }
        c11 c11VarB2 = bx0Var.b0("div.row > div > p.my-2");
        String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
        f11 f11VarA0 = bx0Var.a0("div.row > div > a:has(div.btn)");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            String strH2 = c11Var.h("href");
            xv1.e(strH2, "attr(...)");
            String strH0 = c24.h0(strH2, "/");
            String strD2 = c11Var.d0();
            xv1.e(strD2, "text(...)");
            arrayList.add(new Genre(strH0, strD2, null, 4, null));
        }
        return new Movie(str4, str5, strD1, null, null, null, null, null, str2, null, null, null, arrayList, null, null, null, false, 126712, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C02971 c02971;
        LatanimeProvider latanimeProvider;
        String strH;
        if (qj0Var instanceof C02971) {
            c02971 = (C02971) qj0Var;
            int i2 = c02971.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c02971.label = i2 - Integer.MIN_VALUE;
                latanimeProvider = this;
            } else {
                latanimeProvider = this;
                c02971 = latanimeProvider.new C02971(qj0Var);
            }
        } else {
            latanimeProvider = this;
            c02971 = latanimeProvider.new C02971(qj0Var);
        }
        Object page = c02971.result;
        tk0 tk0Var = tk0.R;
        int i3 = c02971.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                LatanimeService latanimeService = service;
                String str = latanimeProvider.getBaseUrl() + "/animes?fecha=false&genero=false&letra=false&categoria=Película&p=" + i;
                c02971.label = 1;
                page = latanimeService.getPage(str, c02971);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("div.row > div:has(a)");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("img");
                if (c11VarB0 == null || (strH = c11VarB0.h("data-src")) == null) {
                    c11 c11VarB1 = c11Var.b0("img");
                    strH = c11VarB1 != null ? c11VarB1.h("src") : null;
                    if (strH == null) {
                        strH = "";
                    }
                }
                c11 c11VarB2 = c11Var.b0("a");
                xv1.c(c11VarB2);
                String strH2 = c11VarB2.h("href");
                xv1.e(strH2, "attr(...)");
                c11 c11VarB3 = c11Var.b0("div.seriedetails > h3");
                xv1.c(c11VarB3);
                String strD0 = c11VarB3.d0();
                xv1.e(strD0, "text(...)");
                if (!k24.u(strH, "http", false)) {
                    strH = INSTANCE.getBaseUrl() + strH;
                }
                arrayList.add(new Movie(strH2, strD0, null, null, null, null, null, null, strH, null, null, null, null, null, null, null, false, 130812, null));
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getName() {
        return name;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getPeople(String str, int i, qj0<? super People> qj0Var) throws Exception {
        throw new Exception("No soportado");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var) {
        C02981 c02981;
        if (qj0Var instanceof C02981) {
            c02981 = (C02981) qj0Var;
            int i = c02981.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02981.label = i - Integer.MIN_VALUE;
            } else {
                c02981 = new C02981(qj0Var);
            }
        } else {
            c02981 = new C02981(qj0Var);
        }
        Object page = c02981.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02981.label;
        try {
            if (i2 == 0) {
                o56.d(page);
                LatanimeService latanimeService = service;
                c02981.label = 1;
                page = latanimeService.getPage(str, c02981);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("li#play-video > a.play-video");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size = f11VarA0.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = f11VarA0.get(i3);
                i3++;
                c11 c11Var = (c11) obj;
                String strX = c11Var.X();
                xv1.e(strX, "ownText(...)");
                String string = c24.p0(strX).toString();
                byte[] bArrDecode = Base64.decode(c11Var.h("data-player"), 0);
                xv1.e(bArrDecode, "decode(...)");
                arrayList.add(new Video.Server(new String(bArrDecode, u80.a), string, null, 4, null));
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C02991 c02991;
        String str2;
        String str3 = str;
        if (qj0Var instanceof C02991) {
            c02991 = (C02991) qj0Var;
            int i = c02991.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02991.label = i - Integer.MIN_VALUE;
            } else {
                c02991 = new C02991(qj0Var);
            }
        } else {
            c02991 = new C02991(qj0Var);
        }
        Object page = c02991.result;
        tk0 tk0Var = tk0.R;
        int i2 = c02991.label;
        if (i2 == 0) {
            o56.d(page);
            LatanimeService latanimeService = service;
            c02991.L$0 = str3;
            c02991.label = 1;
            page = latanimeService.getPage(str3, c02991);
            if (page == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c02991.L$0;
            o56.d(page);
        }
        String str4 = str3;
        bx0 bx0Var = (bx0) page;
        c11 c11VarB0 = bx0Var.b0("div.serieimgficha > img");
        String strH = c11VarB0 != null ? c11VarB0.h("src") : null;
        c11 c11VarB1 = bx0Var.b0("div.row > div > h2");
        String strD0 = c11VarB1 != null ? c11VarB1.d0() : null;
        if (strD0 == null) {
            strD0 = "";
        }
        int i3 = 0;
        if (strH != null) {
            if (!k24.u(strH, "http", false)) {
                strH = t00.p(INSTANCE.getBaseUrl(), strH);
            }
            str2 = strH;
        } else {
            str2 = null;
        }
        c11 c11VarB2 = bx0Var.b0("div.row > div > p.my-2");
        String strD1 = c11VarB2 != null ? c11VarB2.d0() : null;
        f11 f11VarA0 = bx0Var.a0("div.row > div > a:has(div.btn)");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        while (i3 < size) {
            Object obj = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj;
            String strH2 = c11Var.h("href");
            xv1.e(strH2, "attr(...)");
            String strH0 = c24.h0(strH2, "/");
            String strD2 = c11Var.d0();
            xv1.e(strD2, "text(...)");
            arrayList.add(new Genre(strH0, strD2, null, 4, null));
        }
        return new TvShow(str4, strD0, strD1, null, null, null, null, null, str2, null, null, null, v66.p(new Season(str4, 1, "Episodios", null, null, null, 56, null)), arrayList, null, null, null, false, 249592, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C03001 c03001;
        LatanimeProvider latanimeProvider;
        String strH;
        if (qj0Var instanceof C03001) {
            c03001 = (C03001) qj0Var;
            int i2 = c03001.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03001.label = i2 - Integer.MIN_VALUE;
                latanimeProvider = this;
            } else {
                latanimeProvider = this;
                c03001 = latanimeProvider.new C03001(qj0Var);
            }
        } else {
            latanimeProvider = this;
            c03001 = latanimeProvider.new C03001(qj0Var);
        }
        Object page = c03001.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03001.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                LatanimeService latanimeService = service;
                String str = latanimeProvider.getBaseUrl() + "/animes?p=" + i;
                c03001.label = 1;
                page = latanimeService.getPage(str, c03001);
                if (page == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(page);
            }
            f11 f11VarA0 = ((bx0) page).a0("div.row > div:has(a)");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("img");
                if (c11VarB0 == null || (strH = c11VarB0.h("data-src")) == null) {
                    c11 c11VarB1 = c11Var.b0("img");
                    strH = c11VarB1 != null ? c11VarB1.h("src") : null;
                    if (strH == null) {
                        strH = "";
                    }
                }
                c11 c11VarB2 = c11Var.b0("a");
                xv1.c(c11VarB2);
                String strH2 = c11VarB2.h("href");
                xv1.e(strH2, "attr(...)");
                c11 c11VarB3 = c11Var.b0("div.seriedetails > h3");
                xv1.c(c11VarB3);
                String strD0 = c11VarB3.d0();
                xv1.e(strD0, "text(...)");
                if (!k24.u(strH, "http", false)) {
                    strH = INSTANCE.getBaseUrl() + strH;
                }
                arrayList.add(new TvShow(strH2, strD0, null, null, null, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261884, null));
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getId(), server, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C03011 c03011;
        LatanimeProvider latanimeProvider;
        if (qj0Var instanceof C03011) {
            c03011 = (C03011) qj0Var;
            int i2 = c03011.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c03011.label = i2 - Integer.MIN_VALUE;
                latanimeProvider = this;
            } else {
                latanimeProvider = this;
                c03011 = latanimeProvider.new C03011(qj0Var);
            }
        } else {
            latanimeProvider = this;
            c03011 = latanimeProvider.new C03011(qj0Var);
        }
        Object page = c03011.result;
        tk0 tk0Var = tk0.R;
        int i3 = c03011.label;
        try {
            if (i3 == 0) {
                o56.d(page);
                if (c24.J(str)) {
                    return jc0.v(new Genre("accion", "Acción", null, 4, null), new Genre("aventura", "Aventura", null, 4, null), new Genre("carreras", "Carreras", null, 4, null), new Genre("ciencia-ficcion", "Ciencia Ficción", null, 4, null), new Genre("comedia", "Comedia", null, 4, null), new Genre("deportes", "Deportes", null, 4, null), new Genre("drama", "Drama", null, 4, null), new Genre("escolares", "Escolares", null, 4, null), new Genre("fantasia", "Fantasía", null, 4, null), new Genre("harem", "Harem", null, 4, null), new Genre("horror", "Horror", null, 4, null), new Genre("josei", "Josei", null, 4, null), new Genre("lucha", "Lucha", null, 4, null), new Genre("magia", "Magia", null, 4, null), new Genre("mecha", "Mecha", null, 4, null), new Genre("militar", "Militar", null, 4, null), new Genre("misterio", "Misterio", null, 4, null), new Genre("musica", "Música", null, 4, null), new Genre("psicologico", "Psicológico", null, 4, null), new Genre("romance", "Romance", null, 4, null), new Genre("seinen", "Seinen", null, 4, null), new Genre("shojo", "Shojo", null, 4, null), new Genre("shonen", "Shonen", null, 4, null), new Genre("sobrenatural", "Sobrenatural", null, 4, null), new Genre("vampiros", "Vampiros", null, 4, null), new Genre("yaoi", "Yaoi", null, 4, null), new Genre("yuri", "Yuri", null, 4, null));
                }
                if (i <= 1) {
                    LatanimeService latanimeService = service;
                    String str2 = latanimeProvider.getBaseUrl() + "/buscar?q=" + str;
                    c03011.label = 1;
                    page = latanimeService.getPage(str2, c03011);
                    if (page == tk0Var) {
                        return tk0Var;
                    }
                }
                return j21.R;
            }
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(page);
            f11 f11VarA0 = ((bx0) page).a0("div.row > div:has(a)");
            xv1.e(f11VarA0, "select(...)");
            ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
            int size = f11VarA0.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = f11VarA0.get(i4);
                i4++;
                c11 c11Var = (c11) obj;
                c11 c11VarB0 = c11Var.b0("img");
                xv1.c(c11VarB0);
                String strH = c11VarB0.h("src");
                c11 c11VarB1 = c11Var.b0("a");
                xv1.c(c11VarB1);
                String strH2 = c11VarB1.h("href");
                xv1.e(strH2, "attr(...)");
                c11 c11VarB2 = c11Var.b0("div.seriedetails > h3");
                xv1.c(c11VarB2);
                String strD0 = c11VarB2.d0();
                xv1.e(strD0, "text(...)");
                xv1.c(strH);
                if (!k24.u(strH, "http", false)) {
                    strH = INSTANCE.getBaseUrl() + strH;
                }
                arrayList.add(new TvShow(strH2, strD0, null, null, null, null, null, null, strH, null, null, null, null, null, null, null, null, false, 261884, null));
            }
            return arrayList;
        } catch (Exception unused) {
        }
    }
}
