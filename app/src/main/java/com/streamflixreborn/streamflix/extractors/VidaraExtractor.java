package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.DnsResolver;
import com.streamflixreborn.streamflix.utils.TMDb3;
import defpackage.ae3;
import defpackage.bz1;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.ew2;
import defpackage.j21;
import defpackage.kh5;
import defpackage.ky1;
import defpackage.ls3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.su;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tt2;
import defpackage.ut2;
import defpackage.ux1;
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
public final class VidaraExtractor extends Extractor {
    private final String name = "Vidara";
    private final String mainUrl = "https://vidara.to";
    private final List<String> aliasUrls = v66.p("https://vidara.so");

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
                r74VarF.p(dj1.a());
                Object objB = r74VarF.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        @ew2("api/stream")
        Object postStream(@su StreamRequest streamRequest, qj0<? super wl3> qj0Var);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class StreamRequest {

        @ls3("device")
        private final String device;

        @ls3("filecode")
        private final String filecode;

        public StreamRequest(String str, String str2) {
            xv1.f(str, "filecode");
            xv1.f(str2, "device");
            this.filecode = str;
            this.device = str2;
        }

        public static /* synthetic */ StreamRequest copy$default(StreamRequest streamRequest, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = streamRequest.filecode;
            }
            if ((i & 2) != 0) {
                str2 = streamRequest.device;
            }
            return streamRequest.copy(str, str2);
        }

        public final String component1() {
            return this.filecode;
        }

        public final String component2() {
            return this.device;
        }

        public final StreamRequest copy(String str, String str2) {
            xv1.f(str, "filecode");
            xv1.f(str2, "device");
            return new StreamRequest(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StreamRequest)) {
                return false;
            }
            StreamRequest streamRequest = (StreamRequest) obj;
            return xv1.a(this.filecode, streamRequest.filecode) && xv1.a(this.device, streamRequest.device);
        }

        public final String getDevice() {
            return this.device;
        }

        public final String getFilecode() {
            return this.filecode;
        }

        public int hashCode() {
            return this.device.hashCode() + (this.filecode.hashCode() * 31);
        }

        public String toString() {
            return cd2.B("StreamRequest(filecode=", this.filecode, ", device=", this.device, ")");
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidaraExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidaraExtractor", f = "VidaraExtractor.kt", l = {32}, m = "extract")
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
            return VidaraExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v9, types: [j21] */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        ?? arrayList;
        boolean z;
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
        Object objPostStream = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            o56.d(objPostStream);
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
            Service serviceBuild = Service.Companion.build(sc0.f(new URL(str).getProtocol(), "://", new URL(str).getHost()));
            StreamRequest streamRequest = new StreamRequest(str2, "web");
            anonymousClass1.label = 1;
            objPostStream = serviceBuild.postStream(streamRequest, anonymousClass1);
            if (objPostStream == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(objPostStream);
        }
        try {
            bz1 bz1VarH = kh5.b(((wl3) objPostStream).q()).h();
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
            ky1 ky1VarQ3 = bz1VarH.q("subtitles");
            if (ky1VarQ3 == null || !(ky1VarQ3 instanceof ux1)) {
                arrayList = j21.R;
            } else {
                ux1 ux1VarR = bz1VarH.r("subtitles");
                xv1.e(ux1VarR, "getAsJsonArray(...)");
                arrayList = new ArrayList();
                ArrayList arrayList2 = ux1VarR.R;
                int size = arrayList2.size();
                boolean z2 = false;
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    bz1 bz1VarH2 = ((ky1) obj).h();
                    ky1 ky1VarQ4 = bz1VarH2.q(TMDb3.Params.Key.LANGUAGE);
                    String strL3 = ky1VarQ4 != null ? ky1VarQ4.l() : null;
                    String str3 = strL3 == null ? "" : strL3;
                    ky1 ky1VarQ5 = bz1VarH2.q("file_path");
                    String strL4 = ky1VarQ5 != null ? ky1VarQ5.l() : null;
                    String str4 = strL4 == null ? "" : strL4;
                    if (z2 || strL2.length() <= 0 || !c24.w(str3, strL2, false)) {
                        z = false;
                    } else {
                        z2 = true;
                        z = true;
                    }
                    arrayList.add(new Video.Subtitle(str3, str4, z, false, 8, null));
                }
            }
            return new Video(strL, arrayList, null, null, false, false, false, 124, null);
        } catch (Exception e) {
            throw new Exception(t00.z("Failed to parse API response: ", e.getMessage()));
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
