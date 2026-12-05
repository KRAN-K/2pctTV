package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c11;
import defpackage.c24;
import defpackage.f11;
import defpackage.ic0;
import defpackage.j21;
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
import defpackage.v66;
import defpackage.xv1;
import defpackage.z82;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class SaveFilesExtractor extends Extractor {
    private final String name = "Savefiles";
    private final String mainUrl = "https://savefiles.com/";
    private final List<String> aliasUrls = v66.p("https://streamhls.to");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface SaveFilesExtractorService {
        public static final Companion Companion = Companion.$$INSTANCE;

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Companion {
            static final /* synthetic */ Companion $$INSTANCE = new Companion();

            private Companion() {
            }

            public final SaveFilesExtractorService build(String str) {
                xv1.f(str, "baseUrl");
                r74 r74Var = new r74(21);
                r74Var.w(str.concat("/"));
                return (SaveFilesExtractorService) t00.j(JsoupConverterFactory.Companion, r74Var, SaveFilesExtractorService.class, "create(...)");
            }
        }

        @mg1("dl")
        Object getDl(@me3("op") String str, @me3("file_code") String str2, @me3("auto") String str3, @me3("referer") String str4, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.SaveFilesExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.SaveFilesExtractor", f = "SaveFilesExtractor.kt", l = {33}, m = "extract")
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
            return SaveFilesExtractor.this.extract(null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        String str2;
        b92 b92VarA;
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
        Object dl = anonymousClass2.result;
        tk0 tk0Var = tk0.R;
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            o56.d(dl);
            URL url = new URL(str);
            String path = url.getPath();
            xv1.e(path, "getPath(...)");
            List listA0 = c24.a0(path, new String[]{"/"}, 0, 6);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listA0) {
                if (((String) obj).length() > 0) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.isEmpty()) {
                throw new Exception("File code not found in URL");
            }
            String string = c24.p0((String) c24.a0((CharSequence) ic0.b0(arrayList), new String[]{"?"}, 0, 6).get(0)).toString();
            if (string.length() == 0) {
                throw new Exception("File code not found in URL");
            }
            SaveFilesExtractorService saveFilesExtractorServiceBuild = SaveFilesExtractorService.Companion.build(sc0.f(url.getProtocol(), "://", url.getHost()));
            anonymousClass2.label = 1;
            dl = saveFilesExtractorServiceBuild.getDl("embed", string, "0", "", anonymousClass2);
            if (dl == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(dl);
        }
        f11 f11VarA0 = ((bx0) dl).a0("script[type=text/javascript]");
        int size = f11VarA0.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                str2 = null;
                break;
            }
            Object obj2 = f11VarA0.get(i3);
            i3++;
            String strR = ((c11) obj2).R();
            xv1.c(strR);
            if (c24.w(strR, "jwplayer", false) && c24.w(strR, "sources", false) && c24.w(strR, "file", false) && (b92VarA = b56.a(t00.x("file\\s*:\\s*[\"']([^\"']+)[\"']", "compile(...)", strR, "matcher(...)"), 0, strR)) != null) {
                str2 = (String) ((z82) b92VarA.a()).get(1);
                break;
            }
        }
        String str3 = str2;
        if (str3 != null) {
            return new Video(str3, j21.R, null, null, false, false, false, 124, null);
        }
        throw new Exception("Stream URL not found in script tags");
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
