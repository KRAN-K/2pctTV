package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.cd2;
import defpackage.f11;
import defpackage.j21;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.rw1;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tw1;
import defpackage.ut2;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class OnRegardeOuExtractor extends Extractor {
    private final String name = "OnRegardeOu";
    private final String mainUrl = "https://onregardeou.site";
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
                ut2 ut2Var = new ut2(ae3.a());
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2Var;
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarF, Service.class, "create(...)");
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 4) != 0) {
                    str3 = "Mozilla/5.0";
                }
                return service.get(str, str2, str3, qj0Var);
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("Referer") String str2, @mk1("User-agent") String str3, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.OnRegardeOuExtractor$expand$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.OnRegardeOuExtractor", f = "OnRegardeOuExtractor.kt", l = {23}, m = "expand")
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
            return OnRegardeOuExtractor.this.expand(null, null, null, this);
        }
    }

    public static /* synthetic */ Object expand$default(OnRegardeOuExtractor onRegardeOuExtractor, String str, String str2, String str3, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = onRegardeOuExtractor.getMainUrl();
        }
        if ((i & 4) != 0) {
            str3 = "";
        }
        return onRegardeOuExtractor.expand(str, str2, str3, qj0Var);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object expand(String str, String str2, String str3, qj0<? super List<Video.Server>> qj0Var) {
        AnonymousClass1 anonymousClass1;
        OnRegardeOuExtractor onRegardeOuExtractor;
        Object obj;
        String strV;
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
        Object obj2 = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(obj2);
            Service service = this.service;
            anonymousClass2.L$0 = this;
            anonymousClass2.L$1 = str3;
            anonymousClass2.label = 1;
            obj2 = Service.DefaultImpls.get$default(service, str, str2, null, anonymousClass2, 4, null);
            if (obj2 == tk0Var) {
                return tk0Var;
            }
            onRegardeOuExtractor = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) anonymousClass2.L$1;
            onRegardeOuExtractor = (OnRegardeOuExtractor) anonymousClass2.L$0;
            o56.d(obj2);
        }
        f11 f11VarA0 = ((bx0) obj2).a0("script");
        xv1.e(f11VarA0, "select(...)");
        int size = f11VarA0.size();
        int i3 = 0;
        do {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = f11VarA0.get(i3);
            i3++;
            strV = ((c11) obj).V();
            xv1.e(strV, "html(...)");
        } while (!c24.w(strV, "videoData", false));
        c11 c11Var = (c11) obj;
        String strV2 = c11Var != null ? c11Var.V() : null;
        if (strV2 != null) {
            String strF0 = c24.f0(strV2, "const videoData=", strV2);
            try {
                rw1 rw1VarH = new tw1(c24.i0(strF0, "};", strF0).concat("}")).h("servers");
                ArrayList arrayList = new ArrayList();
                int size2 = rw1VarH.R.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    tw1 tw1VarF = rw1VarH.f(i4);
                    String strP = t00.p(str3, tw1VarF.w("name", "Server" + i4));
                    String strW = tw1VarF.w("url", "");
                    xv1.c(strW);
                    if (strW.length() != 0) {
                        arrayList.add(new Video.Server(cd2.m(i4, onRegardeOuExtractor.getName(), "_"), strP, k24.q(strW, "\\/", "/", false)));
                    }
                }
                return arrayList;
            } catch (Exception unused) {
            }
        }
        return j21.R;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        throw new Exception("Use expand() instead");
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
