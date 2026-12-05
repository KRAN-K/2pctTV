package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.d76;
import defpackage.f11;
import defpackage.ic0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamhubExtractor extends Extractor {
    private final String name = "Streamhub";
    private final String mainUrl = "https://streamhub.to";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                return (Service) t00.j(JsoupConverterFactory.Companion, t00.g(str, "baseUrl", str), Service.class, "create(...)");
            }
        }

        @mg1
        Object getSource(@qv4 String str, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.StreamhubExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.StreamhubExtractor", f = "StreamhubExtractor.kt", l = {21}, m = "extract")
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
            return StreamhubExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        StreamhubExtractor streamhubExtractor;
        String str2;
        String str3;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                streamhubExtractor = this;
            } else {
                streamhubExtractor = this;
                anonymousClass1 = streamhubExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            streamhubExtractor = this;
            anonymousClass1 = streamhubExtractor.new AnonymousClass1(qj0Var);
        }
        Object source = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        int i3 = 0;
        if (i2 == 0) {
            o56.d(source);
            Service serviceBuild = Service.Companion.build(streamhubExtractor.getMainUrl());
            String strQ = k24.q(str, "streamhub.to/d/", "streamhub.to/e/", false);
            anonymousClass1.label = 1;
            source = serviceBuild.getSource(strQ, anonymousClass1);
            if (source == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(source);
        }
        bx0 bx0Var = (bx0) source;
        Pattern patternCompile = Pattern.compile("(eval\\(function\\(p,a,c,k,e,d\\)(.|\\n)*?)</script>");
        xv1.e(patternCompile, "compile(...)");
        String strV = bx0Var.V();
        xv1.e(strV, "toString(...)");
        b92 b92VarD = t00.d(patternCompile, strV, "matcher(...)", 0, strV);
        if (b92VarD == null || (str2 = (String) ((z82) b92VarD.a()).get(1)) == null) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(str2).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpacked is null");
        }
        mi3 mi3Var = new mi3("src:\"(.*?)\"");
        b92 b92VarA = b56.a(t00.x("\\{sources:\\[(.*?)]", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA == null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("No sources found");
        }
        String str4 = (String) ic0.V(as3.o(as3.k(mi3.c(mi3Var, str3), StreamhubExtractor$extract$sources$2.INSTANCE)));
        if (str4 == null) {
            str4 = "";
        }
        String str5 = str4;
        f11 f11VarA0 = bx0Var.a0("video > track");
        xv1.e(f11VarA0, "select(...)");
        ArrayList arrayList = new ArrayList(kc0.B(f11VarA0, 10));
        int size = f11VarA0.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = f11VarA0.get(i4);
            i4++;
            c11 c11Var = (c11) obj;
            String strH = c11Var.h("label");
            xv1.e(strH, "attr(...)");
            String strH2 = c11Var.h("src");
            xv1.e(strH2, "attr(...)");
            arrayList.add(new Video.Subtitle(strH, strH2, false, false, 12, null));
        }
        ArrayList arrayList2 = new ArrayList();
        int size2 = arrayList.size();
        while (i3 < size2) {
            Object obj2 = arrayList.get(i3);
            i3++;
            if (!xv1.a(((Video.Subtitle) obj2).getLabel(), "Upload SRT")) {
                arrayList2.add(obj2);
            }
        }
        return new Video(str5, ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.extractors.StreamhubExtractor$extract$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b(((Video.Subtitle) t).getLabel(), ((Video.Subtitle) t2).getLabel());
            }
        }, arrayList2), null, null, false, false, false, 124, null);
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
