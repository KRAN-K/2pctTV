package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.ae3;
import defpackage.bz1;
import defpackage.c24;
import defpackage.j21;
import defpackage.kc0;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.ux1;
import defpackage.wl3;
import defpackage.xv1;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamUpExtractor extends Extractor {
    private final String name = "StreamUp";
    private final String mainUrl = "https://strmup.to";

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
                ut2 ut2VarE = t00.e(DnsResolver.INSTANCE, tt2VarA, tt2VarA);
                r74 r74VarF = t00.f(str);
                r74VarF.S = ut2VarE;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1("ajax/stream")
        Object getStream(@me3("filecode") String str, @mk1("Referer") String str2, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.StreamUpExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.StreamUpExtractor", f = "StreamUpExtractor.kt", l = {29}, m = "extract")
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
            return StreamUpExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v6, types: [j21] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.util.List] */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        StreamUpExtractor streamUpExtractor;
        String str2;
        ?? arrayList;
        boolean z;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                streamUpExtractor = this;
            } else {
                streamUpExtractor = this;
                anonymousClass1 = streamUpExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            streamUpExtractor = this;
            anonymousClass1 = streamUpExtractor.new AnonymousClass1(qj0Var);
        }
        Object stream = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(stream);
            String path = new URL(str).getPath();
            xv1.e(path, "getPath(...)");
            List listA0 = c24.a0(path, new String[]{"/"}, 0, 6);
            ListIterator listIterator = listA0.listIterator(listA0.size());
            do {
                if (!listIterator.hasPrevious()) {
                    throw new NoSuchElementException("List contains no element matching the predicate.");
                }
                str2 = (String) listIterator.previous();
            } while (str2.length() <= 0);
            if (str2.length() == 0) {
                throw new Exception("File code not found in URL");
            }
            Service serviceBuild = Service.Companion.build(streamUpExtractor.getMainUrl());
            String strF = sc0.f(streamUpExtractor.getMainUrl(), "/v/", str2);
            anonymousClass1.label = 1;
            stream = serviceBuild.getStream(str2, strF, anonymousClass1);
            if (stream == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(stream);
        }
        try {
            bz1 bz1VarH = kh5.b(((wl3) stream).q()).h();
            ky1 ky1VarQ = bz1VarH.q("streaming_url");
            String strL = ky1VarQ != null ? ky1VarQ.l() : null;
            if (strL == null) {
                throw new Exception("Streaming URL not found in API response");
            }
            ky1 ky1VarQ2 = bz1VarH.q("default_sub_lang");
            String strL2 = ky1VarQ2 != null ? ky1VarQ2.l() : null;
            if (strL2 == null) {
                strL2 = "";
            }
            ux1 ux1VarR = bz1VarH.r("subtitles");
            if (ux1VarR != null) {
                arrayList = new ArrayList(kc0.B(ux1VarR, 10));
                ArrayList arrayList2 = ux1VarR.R;
                int size = arrayList2.size();
                boolean z2 = false;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    bz1 bz1VarH2 = ((ky1) obj).h();
                    ky1 ky1VarQ3 = bz1VarH2.q(TMDb3.Params.Key.LANGUAGE);
                    String strL3 = ky1VarQ3 != null ? ky1VarQ3.l() : null;
                    String str3 = strL3 == null ? "" : strL3;
                    ky1 ky1VarQ4 = bz1VarH2.q("file_path");
                    String strL4 = ky1VarQ4 != null ? ky1VarQ4.l() : null;
                    String str4 = strL4 == null ? "" : strL4;
                    if (z2 || strL2.length() <= 0 || !c24.w(str3, strL2, false)) {
                        z = false;
                    } else {
                        z2 = true;
                        z = true;
                    }
                    arrayList.add(new Video.Subtitle(str3, str4, z, false, 8, null));
                }
            } else {
                arrayList = j21.R;
            }
            return new Video(strL, arrayList, null, null, false, false, false, 124, null);
        } catch (Exception e) {
            throw new Exception(t00.z("Failed to parse API response: ", e.getMessage()));
        }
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
