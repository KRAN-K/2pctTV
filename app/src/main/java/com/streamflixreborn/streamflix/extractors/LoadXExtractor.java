package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.bx0;
import defpackage.c24;
import defpackage.ck3;
import defpackage.ew2;
import defpackage.hk3;
import defpackage.im0;
import defpackage.k24;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.su;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tw1;
import defpackage.ul3;
import defpackage.ut2;
import defpackage.wl3;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class LoadXExtractor extends Extractor {
    private final String name = "LoadX";
    private final String mainUrl = "https://loadx.ws/";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final String DEFAULT_USER_AGENT = "Mozilla/5.0 (Windows NT 10.0; Win64; x64; rv:109.0) Gecko/20100101 Firefox/115.0";

            private Companion() {
            }

            public final Service build(String str) {
                return (Service) t00.j(JsoupConverterFactory.Companion, t00.g(str, "baseUrl", str), Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object getWithHeaders$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getWithHeaders");
                }
                if ((i & 4) != 0) {
                    str3 = VeevExtractor.DEFAULT_USER_AGENT;
                }
                return service.getWithHeaders(str, str2, str3, qj0Var);
            }

            public static /* synthetic */ Object postVideoData$default(Service service, String str, String str2, String str3, String str4, String str5, hk3 hk3Var, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postVideoData");
                }
                if ((i & 2) != 0) {
                    str2 = "getVideo";
                }
                String str6 = str2;
                if ((i & 4) != 0) {
                    str3 = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10.15; rv:139.0) Gecko/20100101 Firefox/139.0";
                }
                String str7 = str3;
                if ((i & 8) != 0) {
                    str4 = "https://loadx.ws";
                }
                String str8 = str4;
                if ((i & 32) != 0) {
                    hk3Var = im0.n("", null);
                }
                return service.postVideoData(str, str6, str7, str8, str5, hk3Var, qj0Var);
            }
        }

        @mg1
        Object getRequest(@qv4 String str, qj0<? super ul3> qj0Var);

        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);

        @mg1
        Object getWithHeaders(@qv4 String str, @mk1("Referer") String str2, @mk1("User-Agent") String str3, qj0<? super bx0> qj0Var);

        @tk1({"Accept: */*", "Accept-Language: de,en-US;q=0.7,en;q=0.3", "Content-Type: application/x-www-form-urlencoded; charset=UTF-8", "X-Requested-With: XMLHttpRequest", "Origin: https://loadx.ws", "Sec-GPC: 1", "Connection: keep-alive", "Sec-Fetch-Dest: empty", "Sec-Fetch-Mode: cors", "Sec-Fetch-Site: same-origin"})
        @ew2("player/index.php")
        Object postVideoData(@me3("data") String str, @me3("do") String str2, @mk1("User-Agent") String str3, @mk1("Referer") String str4, @mk1("Cookie") String str5, @su hk3 hk3Var, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.LoadXExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.LoadXExtractor", f = "LoadXExtractor.kt", l = {51}, m = "extract$suspendImpl")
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
            return LoadXExtractor.extract$suspendImpl(LoadXExtractor.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    public static Object extract$suspendImpl(LoadXExtractor loadXExtractor, String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        Object next;
        String str2;
        LoadXExtractor loadXExtractor2 = loadXExtractor;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = loadXExtractor2.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = loadXExtractor2.new AnonymousClass1(qj0Var);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objPostVideoData$default = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(objPostVideoData$default);
            String strH0 = c24.h0(str, "/");
            ut2 ut2Var = new ut2();
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            ck3Var.d("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10.15; rv:139.0) Gecko/20100101 Firefox/139.0");
            ul3 ul3VarG = ut2Var.b(ck3Var.b()).g();
            Iterator it = ul3VarG.W.i("Set-Cookie").iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!k24.u((String) next, "fireplayer_player=", false));
            String str3 = (String) next;
            if (str3 == null || (str2 = (String) c24.a0(str3, new String[]{";"}, 0, 6).get(0)) == null) {
                throw new Exception("fireplayer_player cookie not found");
            }
            ul3VarG.close();
            Service serviceBuild = Service.Companion.build(loadXExtractor2.getMainUrl());
            anonymousClass2.L$0 = loadXExtractor2;
            anonymousClass2.L$1 = str2;
            anonymousClass2.label = 1;
            objPostVideoData$default = Service.DefaultImpls.postVideoData$default(serviceBuild, strH0, null, null, null, str2, null, anonymousClass2, 46, null);
            if (objPostVideoData$default == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str4 = (String) anonymousClass2.L$1;
            LoadXExtractor loadXExtractor3 = (LoadXExtractor) anonymousClass2.L$0;
            o56.d(objPostVideoData$default);
            str2 = str4;
            loadXExtractor2 = loadXExtractor3;
        }
        String strW = new tw1(((wl3) objPostVideoData$default).q()).w("videoSource", "");
        if (strW != null) {
            return new Video(strW, null, q82.e(new qw2("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10.15; rv:139.0) Gecko/20100101 Firefox/139.0"), new qw2("Referer", loadXExtractor2.getMainUrl()), new qw2("Origin", loadXExtractor2.getMainUrl()), new qw2("Accept", "*/*"), new qw2("Accept-Language", "en-US,en;q=0.5"), new qw2("Connection", "keep-alive"), new qw2("Cookie", str2)), "application/x-mpegURL", false, false, false, 114, null);
        }
        throw new Exception("videoSource not found in response");
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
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
