package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import defpackage.a36;
import defpackage.c24;
import defpackage.ic0;
import defpackage.jc0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.u80;
import defpackage.ut2;
import defpackage.ux;
import defpackage.xv1;
import java.nio.charset.Charset;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class VidGuardExtractor extends Extractor {
    private final ut2 client;
    private final VidGuardService service;
    private final String name = "VidGuard";
    private final String mainUrl = "https://vidguard.to";
    private final List<String> aliasUrls = jc0.v("vembed.net", "bembed.cc", "vgfplay.com", "listeamed.net", "vidguard.to");

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface VidGuardService {
        @mg1
        Object get(@qv4 String str, qj0<? super String> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.VidGuardExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.VidGuardExtractor", f = "VidGuardExtractor.kt", l = {36, 39}, m = "extract")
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
            return VidGuardExtractor.this.extract(null, this);
        }
    }

    public VidGuardExtractor() {
        ut2 ut2Var = new ut2();
        this.client = ut2Var;
        r74 r74Var = new r74(21);
        r74Var.w(getMainUrl());
        r74Var.p(new ux(2));
        r74Var.S = ut2Var;
        this.service = (VidGuardService) r74Var.z().b(VidGuardService.class);
    }

    private final String sigDecode(String str) {
        String str2;
        String str3 = (String) c24.a0((CharSequence) c24.a0(str, new String[]{"sig="}, 0, 6).get(1), new String[]{"&"}, 0, 6).get(0);
        String strA0 = ic0.a0(c24.v(2, str3), "", null, null, VidGuardExtractor$sigDecode$decodedSig$1.INSTANCE, 30);
        int length = strA0.length() % 4;
        if (length != 2) {
            str2 = length != 3 ? "" : "=";
        } else {
            str2 = "==";
        }
        String strConcat = strA0.concat(str2);
        Charset charset = u80.a;
        byte[] bytes = strConcat.getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        byte[] bArrDecode = Base64.decode(bytes, 0);
        xv1.e(bArrDecode, "decode(...)");
        char[] charArray = c24.X(c24.A(5, new String(bArrDecode, charset))).toString().toCharArray();
        xv1.e(charArray, "toCharArray(...)");
        int iB = a36.b(0, charArray.length - 1, 2);
        if (iB >= 0) {
            int i = 0;
            while (true) {
                int i2 = i + 1;
                if (i2 < charArray.length) {
                    char c = charArray[i2];
                    charArray[i2] = charArray[i];
                    charArray[i] = c;
                }
                if (i == iB) {
                    break;
                }
                i += 2;
            }
        }
        return k24.q(str, str3, c24.A(5, new String(charArray)), false);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x008f  */
    /* JADX WARN: Code duplicated, block: B:35:0x009a  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (r15 == r1) goto L29;
     */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object extract(java.lang.String r14, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Video> r15) throws java.lang.Exception {
        /*
            Method dump skipped, instruction units count: 210
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.extractors.VidGuardExtractor.extract(java.lang.String, qj0):java.lang.Object");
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
