package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.ae3;
import defpackage.c24;
import defpackage.ic0;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.o56;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.xv1;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class StreamixExtractor extends Extractor {
    private final String name = "Streamix";
    private final String mainUrl = "https://streamix.so";
    private final List<String> aliasUrls = v66.p("https://stmix.io");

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
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1("ajax/stream")
        Object getStream(@me3("filecode") String str, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.StreamixExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.StreamixExtractor", f = "StreamixExtractor.kt", l = {33}, m = "extract")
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
            return StreamixExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        StreamixExtractor streamixExtractor;
        Object obj;
        String str2;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
                streamixExtractor = this;
            } else {
                streamixExtractor = this;
                anonymousClass1 = streamixExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            streamixExtractor = this;
            anonymousClass1 = streamixExtractor.new AnonymousClass1(qj0Var);
        }
        Object stream = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(stream);
            URL url = new URL(str);
            String host = url.getHost();
            ArrayList arrayListI0 = ic0.i0(streamixExtractor.getAliasUrls(), v66.p(streamixExtractor.getMainUrl()));
            int size = arrayListI0.size();
            int i3 = 0;
            do {
                if (i3 >= size) {
                    obj = null;
                    break;
                }
                obj = arrayListI0.get(i3);
                i3++;
                xv1.c(host);
            } while (!c24.w((String) obj, host, false));
            String strF = (String) obj;
            if (strF == null) {
                strF = sc0.f(url.getProtocol(), "://", host);
            }
            String path = url.getPath();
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
            Service serviceBuild = Service.Companion.build(strF);
            anonymousClass1.label = 1;
            stream = serviceBuild.getStream(str2, anonymousClass1);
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
            ky1 ky1VarQ = kh5.b(((wl3) stream).q()).h().q("streaming_url");
            String strL = ky1VarQ != null ? ky1VarQ.l() : null;
            if (strL != null) {
                return new Video(strL, null, null, null, false, false, false, 126, null);
            }
            throw new Exception("Streaming URL not found in Streamix API response");
        } catch (Exception e) {
            throw new Exception(t00.z("Failed to parse Streamix API response: ", e.getMessage()));
        }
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
