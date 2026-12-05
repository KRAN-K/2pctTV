package com.streamflixreborn.streamflix.providers;

import android.content.Context;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.StreamFlixApp;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.extractors.Extractor;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.Show;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.NetworkClient;
import com.streamflixreborn.streamflix.utils.WebViewResolver;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.d76;
import defpackage.e86;
import defpackage.f11;
import defpackage.go2;
import defpackage.i24;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.jo2;
import defpackage.k24;
import defpackage.kc0;
import defpackage.kw4;
import defpackage.mx2;
import defpackage.o56;
import defpackage.pu4;
import defpackage.qj0;
import defpackage.rf1;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.sk0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.v54;
import defpackage.wl3;
import defpackage.xv1;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Cine24hProvider implements Provider {
    private static final String TAG = "Cine24hBypass";
    private static WebViewResolver webViewResolver;
    public static final Cine24hProvider INSTANCE = new Cine24hProvider();
    private static final String name = "Cine24h";
    private static final String baseUrl = "https://cine24h.online";
    private static final String language = TranslateLanguage.SPANISH;
    private static final String logo = "https://i.ibb.co/kgjcsFmj/Image-1.png";
    private static final go2 providerMutex = new jo2();

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getDocument$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {73}, m = "getDocument")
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
            return Cine24hProvider.this.getDocument(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {163}, m = "getEpisodesBySeason")
    public static final class C01171 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01171(qj0<? super C01171> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getEpisodesBySeason(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getGenre$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {139}, m = "getGenre")
    public static final class C01181 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01181(qj0<? super C01181> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getGenre(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getHome$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {220, 79}, m = "getHome")
    public static final class C01191 extends sj0 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C01191(qj0<? super C01191> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getHome(this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getIframeOptimized$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {209}, m = "getIframeOptimized")
    public static final class C01201 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01201(qj0<? super C01201> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getIframeOptimized(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {143}, m = "getMovie")
    public static final class C01211 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01211(qj0<? super C01211> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getMovie(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getMovies$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {135}, m = "getMovies")
    public static final class C01221 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01221(qj0<? super C01221> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getMovies(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {172, 175}, m = "getServers")
    public static final class C01231 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C01231(qj0<? super C01231> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getServers(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$2", f = "Cine24hProvider.kt", l = {194}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends v54 implements rf1 {
        final /* synthetic */ f11 $serverElements;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(f11 f11Var, qj0<? super AnonymousClass2> qj0Var) {
            super(2, qj0Var);
            this.$serverElements = f11Var;
        }

        @Override // defpackage.nr
        public final qj0<pu4> create(Object obj, qj0<?> qj0Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$serverElements, qj0Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.rf1
        public final Object invoke(sk0 sk0Var, qj0<? super List<Video.Server>> qj0Var) {
            return ((AnonymousClass2) create(sk0Var, qj0Var)).invokeSuspend(pu4.a);
        }

        /* JADX WARN: Code duplicated, block: B:14:0x0064  */
        /* JADX WARN: Code duplicated, block: B:16:0x0076 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:19:0x007b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0074 -> B:17:0x0077). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.nr
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                tk0 r0 = defpackage.tk0.R
                int r1 = r9.label
                r2 = 1
                if (r1 == 0) goto L1d
                if (r1 != r2) goto L15
                java.lang.Object r1 = r9.L$1
                java.util.Iterator r1 = (java.util.Iterator) r1
                java.lang.Object r3 = r9.L$0
                java.util.Collection r3 = (java.util.Collection) r3
                defpackage.o56.d(r10)
                goto L77
            L15:
                java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r10.<init>(r0)
                throw r10
            L1d:
                defpackage.o56.d(r10)
                java.lang.Object r10 = r9.L$0
                sk0 r10 = (defpackage.sk0) r10
                f11 r1 = r9.$serverElements
                java.lang.String r3 = "$serverElements"
                defpackage.xv1.e(r1, r3)
                java.util.ArrayList r3 = new java.util.ArrayList
                r4 = 10
                int r4 = defpackage.kc0.B(r1, r4)
                r3.<init>(r4)
                int r4 = r1.size()
                r5 = 0
            L3b:
                if (r5 >= r4) goto L54
                java.lang.Object r6 = r1.get(r5)
                int r5 = r5 + 1
                c11 r6 = (defpackage.c11) r6
                com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$2$1$1 r7 = new com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$2$1$1
                r8 = 0
                r7.<init>(r6, r8)
                r6 = 3
                bt0 r6 = defpackage.l46.a(r10, r8, r7, r6)
                r3.add(r6)
                goto L3b
            L54:
                java.util.ArrayList r10 = new java.util.ArrayList
                r10.<init>()
                java.util.Iterator r1 = r3.iterator()
                r3 = r10
            L5e:
                boolean r10 = r1.hasNext()
                if (r10 == 0) goto L7f
                java.lang.Object r10 = r1.next()
                at0 r10 = (defpackage.at0) r10
                r9.L$0 = r3
                r9.L$1 = r1
                r9.label = r2
                java.lang.Object r10 = r10.L(r9)
                if (r10 != r0) goto L77
                return r0
            L77:
                com.streamflixreborn.streamflix.models.Video$Server r10 = (com.streamflixreborn.streamflix.models.Video.Server) r10
                if (r10 == 0) goto L5e
                r3.add(r10)
                goto L5e
            L7f:
                java.util.List r3 = (java.util.List) r3
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.Cine24hProvider.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {150}, m = "getTvShow")
    public static final class C01241 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01241(qj0<? super C01241> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getTvShow(null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$getTvShows$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {136}, m = "getTvShows")
    public static final class C01251 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01251(qj0<? super C01251> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.getTvShows(0, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.providers.Cine24hProvider$search$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.providers.Cine24hProvider", f = "Cine24hProvider.kt", l = {112}, m = "search")
    public static final class C01261 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C01261(qj0<? super C01261> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return Cine24hProvider.this.search(null, 0, this);
        }
    }

    private Cine24hProvider() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object getDocument(String str, qj0<? super bx0> qj0Var) {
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
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj);
            try {
                tt2 tt2VarA = NetworkClient.INSTANCE.getDefault().a();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                tt2VarA.b(3L, timeUnit);
                tt2VarA.e(3L, timeUnit);
                tt2VarA.z = kw4.b("timeout", 3L, timeUnit);
                ut2 ut2Var = new ut2(tt2VarA);
                ck3 ck3Var = new ck3();
                ck3Var.h(str);
                ck3Var.d("Referer", getBaseUrl());
                ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
                if (ul3VarG.f()) {
                    wl3 wl3Var = ul3VarG.X;
                    String strQ = wl3Var != null ? wl3Var.q() : "";
                    if (!c24.w(strQ, "cf-browser-verification", false) && !c24.w(strQ, "Checking your browser", false) && !c24.w(strQ, "Just a moment...", false)) {
                        bx0 bx0VarB = mx2.b(strQ, "");
                        bx0VarB.L(INSTANCE.getBaseUrl());
                        return bx0VarB;
                    }
                }
            } catch (Exception unused) {
            }
            WebViewResolver resolver = getResolver();
            anonymousClass2.label = 1;
            obj = WebViewResolver.get$default(resolver, str, null, null, null, null, false, anonymousClass2, 62, null);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        bx0 bx0VarB2 = mx2.b((String) obj, "");
        bx0VarB2.L(INSTANCE.getBaseUrl());
        return bx0VarB2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getIframeOptimized(String str, qj0<? super String> qj0Var) {
        C01201 c01201;
        if (qj0Var instanceof C01201) {
            c01201 = (C01201) qj0Var;
            int i = c01201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01201.label = i - Integer.MIN_VALUE;
            } else {
                c01201 = new C01201(qj0Var);
            }
        } else {
            c01201 = new C01201(qj0Var);
        }
        Object document = c01201.result;
        Object obj = tk0.R;
        int i2 = c01201.label;
        if (i2 == 0) {
            o56.d(document);
            try {
                ut2 ut2Var = NetworkClient.INSTANCE.getDefault();
                ck3 ck3Var = new ck3();
                ck3Var.h(str);
                wl3 wl3Var = ut2Var.b(ck3Var.b()).g().X;
                String strQ = wl3Var != null ? wl3Var.q() : "";
                if (c24.w(strQ, "iframe", false)) {
                    c11 c11VarB0 = mx2.b(strQ, "").b0("iframe");
                    String strH = c11VarB0 != null ? c11VarB0.h("abs:src") : null;
                    if (strH != null && strH.length() != 0) {
                        return strH;
                    }
                }
            } catch (Exception unused) {
            }
            c01201.label = 1;
            document = getDocument(str, c01201);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(document);
        }
        c11 c11VarB1 = ((bx0) document).b0("iframe");
        if (c11VarB1 != null) {
            return c11VarB1.h("abs:src");
        }
        return null;
    }

    private final WebViewResolver getResolver() {
        WebViewResolver webViewResolver2 = webViewResolver;
        if (webViewResolver2 != null) {
            return webViewResolver2;
        }
        WebViewResolver webViewResolver3 = new WebViewResolver(StreamFlixApp.INSTANCE.getInstance());
        webViewResolver = webViewResolver3;
        return webViewResolver3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<AppAdapter.Item> parseShows(bx0 bx0Var) {
        String id;
        String strD0;
        Object movie;
        String strD1;
        String string;
        String strD2;
        f11 f11VarA0 = bx0Var.a0("article.TPost, li.TPostMv article, .TPost, .poster, .grid-item, .item, article[class*='post-']");
        xv1.c(f11VarA0);
        ArrayList arrayList = new ArrayList();
        int size = f11VarA0.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            String strQ = "";
            if (i2 >= size) {
                break;
            }
            Object obj = f11VarA0.get(i2);
            i2++;
            c11 c11Var = (c11) obj;
            c11 c11VarB0 = c11Var.b0("a");
            Object obj2 = null;
            if (c11VarB0 != null) {
                String strH = c11VarB0.h("href");
                c11 c11VarB1 = c11VarB0.b0("h2, h3, .Title, .text-md, .name, .poster__title");
                String string2 = (c11VarB1 == null || (strD2 = c11VarB1.d0()) == null) ? null : c24.p0(strD2).toString();
                if (string2 == null || string2.length() == 0) {
                    c11 c11VarB2 = c11Var.b0("h2, h3, .Title, .name");
                    string2 = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null) ? null : c24.p0(strD0).toString();
                }
                if (string2 != null) {
                    c11 c11VarB3 = c11VarB0.b0(".language-box .lang-item span");
                    if (c11VarB3 != null && (strD1 = c11VarB3.d0()) != null && (string = c24.p0(strD1).toString()) != null && string.length() > 0) {
                        string2 = ((Object) string2) + " [" + string + "]";
                    }
                    String str = string2;
                    c11 c11VarB4 = c11VarB0.b0("img");
                    if (c11VarB4 == null) {
                        c11VarB4 = c11Var.b0("img");
                    }
                    if (c11VarB4 != null) {
                        String strH2 = c11VarB4.h("abs:src");
                        if (strH2.length() == 0) {
                            strH2 = c11VarB4.h("abs:data-src");
                        }
                        if (strH2.length() == 0) {
                            strH2 = c11VarB4.h("src");
                        }
                        if (strH2 != null) {
                            strQ = k24.q(k24.q(strH2, "/w185/", "/w300/", false), "/w92/", "/w300/", false);
                        }
                    }
                    String str2 = strQ;
                    xv1.c(strH);
                    if (c24.w(strH, "/peliculas/", false) || c24.w(strH, "/movies/", false)) {
                        String strF0 = c24.f0(strH, "/peliculas/", strH);
                        movie = new Movie(c24.T(c24.f0(strF0, "/movies/", strF0), "/"), str, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, false, 130812, null);
                    } else if (c24.w(strH, "/series/", false)) {
                        movie = new TvShow(c24.T(c24.f0(strH, "/series/", strH), "/"), str, null, null, null, null, null, null, str2, null, null, null, null, null, null, null, null, false, 261884, null);
                    }
                    obj2 = movie;
                }
            }
            if (obj2 != null) {
                arrayList.add(obj2);
            }
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj3 = arrayList.get(i);
            i++;
            Show show = (Show) obj3;
            if (show instanceof Movie) {
                id = ((Movie) show).getId();
            } else {
                id = show instanceof TvShow ? ((TvShow) show).getId() : "";
            }
            if (hashSet.add(id)) {
                arrayList2.add(obj3);
            }
        }
        return arrayList2;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getBaseUrl() {
        return baseUrl;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var) {
        C01171 c01171;
        String str2;
        Object obj;
        f11 f11VarA0;
        Episode episode;
        String strH;
        String strD0;
        Integer numK;
        String strD1;
        if (qj0Var instanceof C01171) {
            c01171 = (C01171) qj0Var;
            int i = c01171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01171.label = i - Integer.MIN_VALUE;
            } else {
                c01171 = new C01171(qj0Var);
            }
        } else {
            c01171 = new C01171(qj0Var);
        }
        Object obj2 = c01171.result;
        Object obj3 = tk0.R;
        int i2 = c01171.label;
        try {
            if (i2 == 0) {
                o56.d(obj2);
                List listA0 = c24.a0(str, new String[]{"/"}, 0, 6);
                String str3 = (String) listA0.get(0);
                String str4 = (String) listA0.get(1);
                String str5 = getBaseUrl() + "/series/" + str3;
                c01171.L$0 = str4;
                c01171.label = 1;
                Object document = getDocument(str5, c01171);
                if (document == obj3) {
                    return obj3;
                }
                str2 = str4;
                obj2 = document;
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) c01171.L$0;
                o56.d(obj2);
            }
            f11 f11VarA1 = ((bx0) obj2).a0(".AABox");
            xv1.e(f11VarA1, "select(...)");
            int size = f11VarA1.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = f11VarA1.get(i3);
                i3++;
                c11 c11VarB0 = ((c11) obj).b0(".Title");
                strD1 = c11VarB0 != null ? c11VarB0.d0() : null;
                if (strD1 == null) {
                    strD1 = "";
                }
            } while (!k24.m(c24.p0(strD1).toString(), str2, false));
            c11 c11Var = (c11) obj;
            if (c11Var != null && (f11VarA0 = c11Var.a0(".TPTblCn tr, .TPTblCn li")) != null) {
                ArrayList arrayList = new ArrayList();
                int size2 = f11VarA0.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj4 = f11VarA0.get(i4);
                    i4++;
                    c11 c11Var2 = (c11) obj4;
                    c11 c11VarB1 = c11Var2.b0(".MvTbTtl a, a");
                    if (c11VarB1 == null) {
                        episode = null;
                    } else {
                        String strH2 = c11VarB1.h("abs:href");
                        c11 c11VarB2 = c11Var2.b0(".Num");
                        int iIntValue = (c11VarB2 == null || (strD0 = c11VarB2.d0()) == null || (numK = j24.k(strD0)) == null) ? 0 : numK.intValue();
                        String strD2 = c11VarB1.d0();
                        xv1.e(strD2, "text(...)");
                        String string = c24.p0(strD2).toString();
                        c11 c11VarB3 = c11Var2.b0(".MvTbImg img, img");
                        String strQ = (c11VarB3 == null || (strH = c11VarB3.h("abs:src")) == null) ? null : k24.q(strH, "/w154/", "/w300/", false);
                        c11 c11VarB4 = c11Var2.b0(".MvTbTtl span");
                        String strD3 = c11VarB4 != null ? c11VarB4.d0() : null;
                        xv1.c(strH2);
                        episode = new Episode(strH2, iIntValue, string, strD3, strQ, null, null, null, 224, null);
                    }
                    if (episode != null) {
                        arrayList.add(episode);
                    }
                }
                return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Cine24hProvider$getEpisodesBySeason$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        return d76.b(Integer.valueOf(((Episode) t).getNumber()), Integer.valueOf(((Episode) t2).getNumber()));
                    }
                }, arrayList);
            }
        } catch (Exception unused) {
        }
        return j21.R;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getGenre(String str, int i, qj0<? super Genre> qj0Var) {
        C01181 c01181;
        String str2;
        String str3;
        Cine24hProvider cine24hProvider;
        if (qj0Var instanceof C01181) {
            c01181 = (C01181) qj0Var;
            int i2 = c01181.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01181.label = i2 - Integer.MIN_VALUE;
            } else {
                c01181 = new C01181(qj0Var);
            }
        } else {
            c01181 = new C01181(qj0Var);
        }
        Object document = c01181.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01181.label;
        if (i3 == 0) {
            o56.d(document);
            try {
                String str4 = getBaseUrl() + "/" + str + "page/" + i;
                c01181.L$0 = str;
                c01181.L$1 = this;
                c01181.label = 1;
                document = getDocument(str4, c01181);
                if (document == tk0Var) {
                    return tk0Var;
                }
                str3 = str;
                cine24hProvider = this;
            } catch (Exception unused) {
                str2 = str;
                return new Genre(str2, "Error", null, 4, null);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cine24hProvider = (Cine24hProvider) c01181.L$1;
            str3 = (String) c01181.L$0;
            try {
                o56.d(document);
            } catch (Exception unused2) {
                str2 = str3;
                return new Genre(str2, "Error", null, 4, null);
            }
        }
        List<AppAdapter.Item> shows = cine24hProvider.parseShows((bx0) document);
        ArrayList arrayList = new ArrayList();
        for (Object obj : shows) {
            if (obj instanceof Show) {
                arrayList.add(obj);
            }
        }
        String strT = c24.T(c24.S(str3, "category/"), "/");
        if (strT.length() > 0) {
            StringBuilder sb = new StringBuilder();
            String strValueOf = String.valueOf(strT.charAt(0));
            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
            String upperCase = strValueOf.toUpperCase(Locale.ROOT);
            xv1.e(upperCase, "toUpperCase(...)");
            sb.append((Object) upperCase);
            String strSubstring = strT.substring(1);
            xv1.e(strSubstring, "substring(...)");
            sb.append(strSubstring);
            strT = sb.toString();
        }
        return new Genre(str3, strT, arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getHome(qj0<? super List<Category>> qj0Var) throws Throwable {
        C01191 c01191;
        go2 go2Var;
        go2 go2Var2;
        Throwable th;
        go2 go2Var3;
        List list;
        if (qj0Var instanceof C01191) {
            c01191 = (C01191) qj0Var;
            int i = c01191.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01191.label = i - Integer.MIN_VALUE;
            } else {
                c01191 = new C01191(qj0Var);
            }
        } else {
            c01191 = new C01191(qj0Var);
        }
        Object obj = c01191.result;
        tk0 tk0Var = tk0.R;
        int i2 = c01191.label;
        try {
            if (i2 == 0) {
                o56.d(obj);
                go2 go2Var4 = providerMutex;
                c01191.L$0 = go2Var4;
                c01191.label = 1;
                jo2 jo2Var = (jo2) go2Var4;
                Object objD = jo2Var.d(c01191);
                go2Var = jo2Var;
                if (objD != tk0Var) {
                }
                return tk0Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) c01191.L$1;
                go2Var2 = (go2) c01191.L$0;
                try {
                    o56.d(obj);
                    go2Var3 = go2Var2;
                    ((jo2) go2Var3).e(null);
                    return list;
                } catch (Throwable th2) {
                    th = th2;
                    ((jo2) go2Var2).e(null);
                    throw th;
                }
            }
            go2 go2Var5 = (go2) c01191.L$0;
            o56.d(obj);
            go2Var = go2Var5;
            ArrayList arrayList = new ArrayList();
            Cine24hProvider$getHome$2$1 cine24hProvider$getHome$2$1 = new Cine24hProvider$getHome$2$1(arrayList, null);
            c01191.L$0 = go2Var;
            c01191.L$1 = arrayList;
            c01191.label = 2;
            if (e86.b(cine24hProvider$getHome$2$1, c01191) != tk0Var) {
                go2Var3 = go2Var;
                list = arrayList;
                ((jo2) go2Var3).e(null);
                return list;
            }
            return tk0Var;
        } catch (Throwable th3) {
            go2Var2 = go2Var;
            th = th3;
            ((jo2) go2Var2).e(null);
            throw th;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLanguage() {
        return language;
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public String getLogo() {
        return logo;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovie(String str, qj0<? super Movie> qj0Var) {
        C01211 c01211;
        c11 c11VarB0;
        String strD0;
        String string;
        Integer numK;
        Integer numK2;
        c11 c11VarB1;
        c11 c11VarB2;
        String strD1;
        String strH;
        String str2 = str;
        if (qj0Var instanceof C01211) {
            c01211 = (C01211) qj0Var;
            int i = c01211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01211.label = i - Integer.MIN_VALUE;
            } else {
                c01211 = new C01211(qj0Var);
            }
        } else {
            c01211 = new C01211(qj0Var);
        }
        Object document = c01211.result;
        Object obj = tk0.R;
        int i2 = c01211.label;
        if (i2 == 0) {
            o56.d(document);
            String strF = sc0.f(getBaseUrl(), "/peliculas/", str2);
            c01211.L$0 = str2;
            c01211.label = 1;
            document = getDocument(strF, c01211);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01211.L$0;
            o56.d(document);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) document;
        c11 c11VarB3 = bx0Var.b0(".TPost footer .Info, .Info");
        c11 c11VarB4 = bx0Var.b0(".TPost header .Title, h1");
        Integer num = null;
        String strD2 = c11VarB4 != null ? c11VarB4.d0() : null;
        String str4 = strD2 == null ? "" : strD2;
        c11 c11VarB5 = bx0Var.b0(".TPost .Description, .Description, .page__text");
        String strD3 = c11VarB5 != null ? c11VarB5.d0() : null;
        c11 c11VarB6 = bx0Var.b0(".TPost .Image img, .pmovie__poster img");
        int i3 = 0;
        String strQ = (c11VarB6 == null || (strH = c11VarB6.h("abs:src")) == null) ? null : k24.q(strH, "/w185/", "/w500/", false);
        Double dG = (c11VarB3 == null || (c11VarB2 = c11VarB3.b0(".Rank")) == null || (strD1 = c11VarB2.d0()) == null) ? null : i24.g(strD1);
        String strD4 = (c11VarB3 == null || (c11VarB1 = c11VarB3.b0(".Date")) == null) ? null : c11VarB1.d0();
        if (c11VarB3 != null && (c11VarB0 = c11VarB3.b0(".Time")) != null && (strD0 = c11VarB0.d0()) != null && (string = c24.p0(k24.q(k24.q(strD0, "h", "", false), "m", "", false)).toString()) != null) {
            List listA0 = c24.a0(string, new String[]{" "}, 0, 6);
            String str5 = (String) ic0.W(0, listA0);
            int iIntValue = ((str5 == null || (numK2 = j24.k(str5)) == null) ? 0 : numK2.intValue()) * 60;
            String str6 = (String) ic0.W(1, listA0);
            num = new Integer(iIntValue + ((str6 == null || (numK = j24.k(str6)) == null) ? 0 : numK.intValue()));
        }
        Integer num2 = num;
        f11 f11VarA0 = bx0Var.a0(".TPost .Description .Genre a, a[href*='/category/']");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        while (i3 < size) {
            Object obj2 = f11VarA0.get(i3);
            i3++;
            c11 c11Var = (c11) obj2;
            String strH2 = c11Var.h("href");
            xv1.e(strH2, "attr(...)");
            String strD5 = c11Var.d0();
            xv1.e(strD5, "text(...)");
            arrayList.add(new Genre(strH2, strD5, null, 4, null));
        }
        return new Movie(str3, str4, strD3, strD4, num2, null, null, dG, strQ, null, null, null, arrayList, null, null, null, false, 126560, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getMovies(int i, qj0<? super List<Movie>> qj0Var) {
        C01221 c01221;
        Cine24hProvider cine24hProvider;
        if (qj0Var instanceof C01221) {
            c01221 = (C01221) qj0Var;
            int i2 = c01221.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01221.label = i2 - Integer.MIN_VALUE;
            } else {
                c01221 = new C01221(qj0Var);
            }
        } else {
            c01221 = new C01221(qj0Var);
        }
        Object document = c01221.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01221.label;
        try {
            if (i3 == 0) {
                o56.d(document);
                String str = getBaseUrl() + "/peliculas/page/" + i;
                c01221.L$0 = this;
                c01221.label = 1;
                document = getDocument(str, c01221);
                if (document == tk0Var) {
                    return tk0Var;
                }
                cine24hProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cine24hProvider = (Cine24hProvider) c01221.L$0;
                o56.d(document);
            }
            List<AppAdapter.Item> shows = cine24hProvider.parseShows((bx0) document);
            ArrayList arrayList = new ArrayList();
            for (Object obj : shows) {
                if (obj instanceof Movie) {
                    arrayList.add(obj);
                }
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
        throw new Exception("Not yet implemented");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008f, code lost:
    
        if (r8 == r1) goto L32;
     */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object getServers(java.lang.String r6, com.streamflixreborn.streamflix.models.Video.Type r7, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.models.Video.Server>> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.streamflixreborn.streamflix.providers.Cine24hProvider.C01231
            if (r0 == 0) goto L13
            r0 = r8
            com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$1 r0 = (com.streamflixreborn.streamflix.providers.Cine24hProvider.C01231) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$1 r0 = new com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            tk0 r1 = defpackage.tk0.R
            int r2 = r0.label
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L36
            if (r2 == r3) goto L32
            if (r2 != r4) goto L2a
            defpackage.o56.d(r8)     // Catch: java.lang.Exception -> L95
            goto L92
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L32:
            defpackage.o56.d(r8)     // Catch: java.lang.Exception -> L95
            goto L7b
        L36:
            defpackage.o56.d(r8)
            java.lang.String r8 = "http"
            r2 = 0
            boolean r8 = defpackage.k24.u(r6, r8, r2)     // Catch: java.lang.Exception -> L95
            if (r8 == 0) goto L43
            goto L72
        L43:
            boolean r7 = r7 instanceof com.streamflixreborn.streamflix.models.Video.Type.Movie     // Catch: java.lang.Exception -> L95
            if (r7 == 0) goto L60
            java.lang.String r7 = r5.getBaseUrl()     // Catch: java.lang.Exception -> L95
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L95
            r8.<init>()     // Catch: java.lang.Exception -> L95
            r8.append(r7)     // Catch: java.lang.Exception -> L95
            java.lang.String r7 = "/peliculas/"
            r8.append(r7)     // Catch: java.lang.Exception -> L95
        L58:
            r8.append(r6)     // Catch: java.lang.Exception -> L95
            java.lang.String r6 = r8.toString()     // Catch: java.lang.Exception -> L95
            goto L72
        L60:
            java.lang.String r7 = r5.getBaseUrl()     // Catch: java.lang.Exception -> L95
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L95
            r8.<init>()     // Catch: java.lang.Exception -> L95
            r8.append(r7)     // Catch: java.lang.Exception -> L95
            java.lang.String r7 = "/series/"
            r8.append(r7)     // Catch: java.lang.Exception -> L95
            goto L58
        L72:
            r0.label = r3     // Catch: java.lang.Exception -> L95
            java.lang.Object r8 = r5.getDocument(r6, r0)     // Catch: java.lang.Exception -> L95
            if (r8 != r1) goto L7b
            goto L91
        L7b:
            bx0 r8 = (defpackage.bx0) r8     // Catch: java.lang.Exception -> L95
            java.lang.String r6 = "ul.optnslst li[data-src], .optnslst li"
            f11 r6 = r8.a0(r6)     // Catch: java.lang.Exception -> L95
            com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$2 r7 = new com.streamflixreborn.streamflix.providers.Cine24hProvider$getServers$2     // Catch: java.lang.Exception -> L95
            r8 = 0
            r7.<init>(r6, r8)     // Catch: java.lang.Exception -> L95
            r0.label = r4     // Catch: java.lang.Exception -> L95
            java.lang.Object r8 = defpackage.e86.b(r7, r0)     // Catch: java.lang.Exception -> L95
            if (r8 != r1) goto L92
        L91:
            return r1
        L92:
            java.util.List r8 = (java.util.List) r8     // Catch: java.lang.Exception -> L95
            return r8
        L95:
            j21 r6 = defpackage.j21.R
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.providers.Cine24hProvider.getServers(java.lang.String, com.streamflixreborn.streamflix.models.Video$Type, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShow(String str, qj0<? super TvShow> qj0Var) {
        C01241 c01241;
        Object objD0;
        c11 c11VarB0;
        c11 c11VarB1;
        String strD0;
        String strH;
        String strD1;
        b92 b92VarA;
        Integer numK;
        String str2 = str;
        if (qj0Var instanceof C01241) {
            c01241 = (C01241) qj0Var;
            int i = c01241.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01241.label = i - Integer.MIN_VALUE;
            } else {
                c01241 = new C01241(qj0Var);
            }
        } else {
            c01241 = new C01241(qj0Var);
        }
        Object document = c01241.result;
        Object obj = tk0.R;
        int i2 = c01241.label;
        if (i2 == 0) {
            o56.d(document);
            String strF = sc0.f(getBaseUrl(), "/series/", str2);
            c01241.L$0 = str2;
            c01241.label = 1;
            document = getDocument(strF, c01241);
            if (document == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c01241.L$0;
            o56.d(document);
        }
        String str3 = str2;
        bx0 bx0Var = (bx0) document;
        c11 c11VarB2 = bx0Var.b0(".TPost footer .Info, .Info");
        f11 f11VarA0 = bx0Var.a0(".AABox");
        ArrayList arrayListU = t00.u(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objD0 = null;
            if (i4 >= size) {
                break;
            }
            Object obj2 = f11VarA0.get(i4);
            i4++;
            c11 c11VarB3 = ((c11) obj2).b0(".Title");
            if (c11VarB3 != null && (strD1 = c11VarB3.d0()) != null && (b92VarA = b56.a(t00.x("\\d+$", "compile(...)", strD1, "matcher(...)"), 0, strD1)) != null && (numK = j24.k(b92VarA.c())) != null) {
                int iIntValue = numK.intValue();
                objD0 = new Season(cd2.m(iIntValue, str3, "/"), iIntValue, strD1, null, null, null, 56, null);
            }
            if (objD0 != null) {
                arrayListU.add(objD0);
            }
        }
        List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.providers.Cine24hProvider$getTvShow$lambda$21$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(Integer.valueOf(((Season) t2).getNumber()), Integer.valueOf(((Season) t).getNumber()));
            }
        }, arrayListU);
        c11 c11VarB4 = bx0Var.b0(".TPost header .Title, h1");
        String strD2 = c11VarB4 != null ? c11VarB4.d0() : null;
        if (strD2 == null) {
            strD2 = "";
        }
        String str4 = strD2;
        c11 c11VarB5 = bx0Var.b0(".TPost .Description, .Description, .page__text");
        String strD3 = c11VarB5 != null ? c11VarB5.d0() : null;
        c11 c11VarB6 = bx0Var.b0(".TPost .Image img, .pmovie__poster img");
        String strQ = (c11VarB6 == null || (strH = c11VarB6.h("abs:src")) == null) ? null : k24.q(strH, "/w185/", "/w500/", false);
        Double dG = (c11VarB2 == null || (c11VarB1 = c11VarB2.b0(".Rank")) == null || (strD0 = c11VarB1.d0()) == null) ? null : i24.g(strD0);
        if (c11VarB2 != null && (c11VarB0 = c11VarB2.b0(".Date")) != null) {
            objD0 = c11VarB0.d0();
        }
        String str5 = objD0;
        f11 f11VarA1 = bx0Var.a0(".TPost .Description .Genre a, a[href*='/category/']");
        xv1.e(f11VarA1, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA1, 10));
        int size2 = f11VarA1.size();
        while (i3 < size2) {
            Object obj3 = f11VarA1.get(i3);
            i3++;
            c11 c11Var = (c11) obj3;
            String strH2 = c11Var.h("href");
            xv1.e(strH2, "attr(...)");
            String strD4 = c11Var.d0();
            xv1.e(strD4, "text(...)");
            arrayList.add(new Genre(strH2, strD4, null, 4, null));
        }
        return new TvShow(str3, str4, strD3, str5, null, null, null, dG, strQ, null, null, null, listO0, arrayList, null, null, null, false, 249456, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var) {
        C01251 c01251;
        Cine24hProvider cine24hProvider;
        if (qj0Var instanceof C01251) {
            c01251 = (C01251) qj0Var;
            int i2 = c01251.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01251.label = i2 - Integer.MIN_VALUE;
            } else {
                c01251 = new C01251(qj0Var);
            }
        } else {
            c01251 = new C01251(qj0Var);
        }
        Object document = c01251.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01251.label;
        try {
            if (i3 == 0) {
                o56.d(document);
                String str = getBaseUrl() + "/series/page/" + i;
                c01251.L$0 = this;
                c01251.label = 1;
                document = getDocument(str, c01251);
                if (document == tk0Var) {
                    return tk0Var;
                }
                cine24hProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cine24hProvider = (Cine24hProvider) c01251.L$0;
                o56.d(document);
            }
            List<AppAdapter.Item> shows = cine24hProvider.parseShows((bx0) document);
            ArrayList arrayList = new ArrayList();
            for (Object obj : shows) {
                if (obj instanceof TvShow) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return j21.R;
        }
    }

    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object getVideo(Video.Server server, qj0<? super Video> qj0Var) {
        return Extractor.Companion.extract(server.getSrc(), server, qj0Var);
    }

    public final void init(Context context) {
        xv1.f(context, "context");
        webViewResolver = new WebViewResolver(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.providers.Provider
    public Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var) {
        C01261 c01261;
        Cine24hProvider cine24hProvider;
        if (qj0Var instanceof C01261) {
            c01261 = (C01261) qj0Var;
            int i2 = c01261.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01261.label = i2 - Integer.MIN_VALUE;
            } else {
                c01261 = new C01261(qj0Var);
            }
        } else {
            c01261 = new C01261(qj0Var);
        }
        Object document = c01261.result;
        tk0 tk0Var = tk0.R;
        int i3 = c01261.label;
        try {
            if (i3 == 0) {
                o56.d(document);
                if (c24.J(str)) {
                    List<String> listV = jc0.v("accion", "animacion", "anime", "aventura", "belica", "ciencia-ficcion", "comedia", "crimen", "documental", "drama", "familia", "fantasia", "historia", "misterio", "musica", "romance", "suspense", "terror", "western");
                    ArrayList arrayList = new ArrayList(kc0.B(listV, 10));
                    for (String str2 : listV) {
                        String strP = cd2.p("category/", str2, "/");
                        String strQ = k24.q(str2, "-", " ", false);
                        if (strQ.length() > 0) {
                            StringBuilder sb = new StringBuilder();
                            String strValueOf = String.valueOf(strQ.charAt(0));
                            xv1.d(strValueOf, "null cannot be cast to non-null type java.lang.String");
                            sc0.s(strValueOf, Locale.ROOT, "toUpperCase(...)", sb);
                            strQ = sc0.e(strQ, 1, "substring(...)", sb);
                        }
                        arrayList.add(new Genre(strP, strQ, null, 4, null));
                    }
                    return arrayList;
                }
                String str3 = getBaseUrl() + "/?s=" + URLEncoder.encode(str, "UTF-8") + "&paged=" + i;
                c01261.L$0 = this;
                c01261.label = 1;
                document = getDocument(str3, c01261);
                if (document == tk0Var) {
                    return tk0Var;
                }
                cine24hProvider = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cine24hProvider = (Cine24hProvider) c01261.L$0;
                o56.d(document);
            }
            return cine24hProvider.parseShows((bx0) document);
        } catch (Exception unused) {
            return j21.R;
        }
    }
}
