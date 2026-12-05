package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
import defpackage.ic0;
import defpackage.kc0;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class UpZurExtractor extends Extractor {
    private final String name = "UpZur";
    private final String mainUrl = "https://upzur.com";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();
            private static final ut2 client;

            static {
                tt2 tt2VarA = ae3.a();
                client = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
            }

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.D(client);
                return (Service) t00.j(JsoupConverterFactory.Companion, r74VarG, Service.class, "create(...)");
            }

            public final ut2 getClient() {
                return client;
            }
        }

        @mg1
        Object get(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.UpZurExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.UpZurExtractor", f = "UpZurExtractor.kt", l = {21}, m = "extract")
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
            return UpZurExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        String str3;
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
            Service serviceBuild = Service.Companion.build(getMainUrl());
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        String strV = ((bx0) obj).V();
        Pattern patternCompile = Pattern.compile("var uHo4sc = \\[(.*?)\\]");
        xv1.e(patternCompile, "compile(...)");
        xv1.c(strV);
        Matcher matcher = patternCompile.matcher(strV);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA = b56.a(matcher, 0, strV);
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("Array not found");
        }
        List listA0 = c24.a0(str2, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(kc0.B(listA0, 10));
        Iterator it = listA0.iterator();
        while (it.hasNext()) {
            arrayList.add(c24.U(c24.U(c24.p0((String) it.next()).toString(), "\""), "'"));
        }
        String strA0 = ic0.a0(ic0.m0(arrayList), "", null, null, UpZurExtractor$extract$decodedString$1.INSTANCE, 30);
        b92 b92VarA2 = b56.a(t00.x("src\\s*=\\s*[\"']([^\"']+)[\"']", "compile(...)", strA0, "matcher(...)"), 0, strA0);
        if (b92VarA2 == null || (str3 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
            throw new Exception("Stream URL not found in decoded script");
        }
        return new Video(str3, null, null, null, false, false, false, 126, null);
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
