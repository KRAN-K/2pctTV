package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.StringConverterFactory;
import defpackage.cd2;
import defpackage.ke0;
import defpackage.mg1;
import defpackage.mk1;
import defpackage.n14;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.wl3;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class MyFileStorageExtractor extends Extractor {
    private final String name = "MyFileStorage";
    private final String mainUrl = "https://myfilestorage.xyz";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Service {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final Service build(String str) {
                r74 r74VarG = t00.g(str, "baseUrl", str);
                r74VarG.p(StringConverterFactory.Companion.create());
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class DefaultImpls {
            public static /* synthetic */ Object get$default(Service service, String str, String str2, qj0 qj0Var, int i, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: get");
                }
                if ((i & 2) != 0) {
                    str2 = "";
                }
                return service.get(str, str2, qj0Var);
            }
        }

        @mg1
        @n14
        Object get(@qv4 String str, @mk1("referer") String str2, qj0<? super tl3<wl3>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.MyFileStorageExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.MyFileStorageExtractor", f = "MyFileStorageExtractor.kt", l = {51, 54, 56}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MyFileStorageExtractor.this.extract(null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object extract$isSuccess(String str, Service service, qj0<? super Boolean> qj0Var) {
        MyFileStorageExtractor$extract$isSuccess$1 myFileStorageExtractor$extract$isSuccess$1;
        boolean zF;
        if (qj0Var instanceof MyFileStorageExtractor$extract$isSuccess$1) {
            myFileStorageExtractor$extract$isSuccess$1 = (MyFileStorageExtractor$extract$isSuccess$1) qj0Var;
            int i = myFileStorageExtractor$extract$isSuccess$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                myFileStorageExtractor$extract$isSuccess$1.label = i - Integer.MIN_VALUE;
            } else {
                myFileStorageExtractor$extract$isSuccess$1 = new MyFileStorageExtractor$extract$isSuccess$1(qj0Var);
            }
        } else {
            myFileStorageExtractor$extract$isSuccess$1 = new MyFileStorageExtractor$extract$isSuccess$1(qj0Var);
        }
        Object obj = myFileStorageExtractor$extract$isSuccess$1.result;
        Object obj2 = tk0.R;
        int i2 = myFileStorageExtractor$extract$isSuccess$1.label;
        try {
            if (i2 == 0) {
                o56.d(obj);
                myFileStorageExtractor$extract$isSuccess$1.label = 1;
                obj = service.get(str, "https://bflix.gs/", myFileStorageExtractor$extract$isSuccess$1);
                if (obj == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(obj);
            }
            zF = ((tl3) obj).a.f();
        } catch (Exception unused) {
            zF = false;
        }
        return Boolean.valueOf(zF);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00cb A[PHI: r13
  0x00cb: PHI (r13v8 java.lang.String) = (r13v5 java.lang.String), (r13v9 java.lang.String) binds: [B:23:0x0087, B:28:0x00a7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00b6, code lost:
    
        if (r13 == r1) goto L31;
     */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object extract(java.lang.String r12, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r13) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 227
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.MyFileStorageExtractor.extract(java.lang.String, qj0):java.lang.Object");
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getMainUrl() {
        return this.mainUrl;
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public String getName() {
        return this.name;
    }

    public final Video.Server nowTvServer(Video.Type type) {
        String strQ;
        xv1.f(type, "videoType");
        String name = getName();
        String name2 = getName();
        if (type instanceof Video.Type.Episode) {
            Video.Type.Episode episode = (Video.Type.Episode) type;
            String strL = episode.getNumber() < 10 ? cd2.l(episode.getNumber(), "0") : String.valueOf(episode.getNumber());
            strQ = getMainUrl() + "/tv/" + episode.getId() + "/s" + episode.getSeason().getNumber() + "e" + strL + ".mp4";
        } else {
            if (!(type instanceof Video.Type.Movie)) {
                throw new ke0();
            }
            strQ = cd2.q(getMainUrl(), "/", ((Video.Type.Movie) type).getId(), ".mp4");
        }
        return new Video.Server(name, name2, strQ);
    }
}
