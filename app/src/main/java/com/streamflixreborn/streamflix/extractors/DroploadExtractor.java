package com.streamflixreborn.streamflix.extractors;

import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.hl0;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tl3;
import defpackage.ut2;
import defpackage.ux;
import defpackage.xv1;
import defpackage.z82;
import java.net.URI;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class DroploadExtractor extends Extractor {
    private final ut2 client;
    private final DroploadService service;
    private final String name = "Dropload";
    private final String mainUrl = "https://dropload.tv";
    private final List<String> aliasUrls = jc0.v("https://dropload.io", "https://dropload.pro", "https://dr0pstream.com");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface DroploadService {
        @mg1
        Object get(@qv4 String str, qj0<? super tl3<String>> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.DroploadExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.DroploadExtractor", f = "DroploadExtractor.kt", l = {35}, m = "extract")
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
            return DroploadExtractor.this.extract(null, this);
        }
    }

    public DroploadExtractor() {
        ut2 ut2Var = new ut2(ae3.a());
        this.client = ut2Var;
        r74 r74Var = new r74(21);
        r74Var.w(getMainUrl());
        r74Var.p(new ux(2));
        r74Var.S = ut2Var;
        this.service = (DroploadService) r74Var.z().b(DroploadService.class);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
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
            DroploadService droploadService = this.service;
            anonymousClass1.label = 1;
            obj = droploadService.get(str, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            o56.d(obj);
        }
        tl3 tl3Var = (tl3) obj;
        String str4 = (String) tl3Var.b;
        if (str4 == null) {
            throw new Exception("Failed to load page");
        }
        URI uri = new URI(tl3Var.a.R.a.i);
        String strF = sc0.f(uri.getScheme(), "://", uri.getHost());
        String strF0 = c24.f0(str4, "eval(function(p,a,c,k,e,d)", str4);
        String strConcat = "eval(function(p,a,c,k,e,d)".concat(c24.i0(strF0, "</script>", strF0));
        if (!k24.u(strConcat, "eval", false)) {
            throw new Exception("Packed JS not found");
        }
        String strUnpack = new JsUnpacker(strConcat).unpack();
        if (strUnpack == null) {
            throw new Exception("Unpack failed");
        }
        b92 b92VarA = b56.a(t00.x("file\\s*:\\s*[\\\"']([^\\\"']+)[\\\"']", "compile(...)", strUnpack, "matcher(...)"), 0, strUnpack);
        if (b92VarA == null || (str2 = (String) ((z82) b92VarA.a()).get(1)) == null) {
            throw new Exception("Stream URL not found in file field");
        }
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("tracks\\s*:\\s*\\[(.*?)\\]", hl0.y(32));
        xv1.e(patternCompile, "compile(...)");
        Matcher matcher = patternCompile.matcher(strUnpack);
        xv1.e(matcher, "matcher(...)");
        b92 b92VarA2 = b56.a(matcher, 0, strUnpack);
        if (b92VarA2 == null || (str3 = (String) ((z82) b92VarA2.a()).get(1)) == null) {
            str3 = "";
        }
        return new Video(str2, as3.o(as3.k(t00.c("file\\s*:\\s*\\\"(.*?)\\\"\\s*,\\s*label\\s*:\\s*\\\"(.*?)\\\"\\s*,\\s*kind\\s*:\\s*\\\"captions\\\"", str3), DroploadExtractor$extract$subtitles$1.INSTANCE)), t00.v("Referer", strF), null, true, false, false, 104, null);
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
