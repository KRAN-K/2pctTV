package com.streamflixreborn.streamflix.extractors;

import android.net.Uri;
import android.util.Base64;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.providers.RidomoviesProvider;
import com.streamflixreborn.streamflix.utils.JsUnpacker;
import com.tanasi.retrofit_jsoup.converter.JsoupConverterFactory;
import defpackage.ae3;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bx0;
import defpackage.c24;
import defpackage.cd2;
import defpackage.dj1;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.k24;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.ni3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u80;
import defpackage.ut2;
import defpackage.v66;
import defpackage.xg1;
import defpackage.xv1;
import defpackage.y82;
import defpackage.z82;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class CloseloadExtractor extends Extractor {
    private final String name = "Closeload";
    private final String mainUrl = "https://closeload.top/";
    private final List<String> aliasUrls = v66.p("https://ridorapid.closeload.top/");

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
                r74VarF.p(JsoupConverterFactory.Companion.create());
                r74VarF.p(dj1.a());
                r74VarF.S = ut2Var;
                return (Service) t00.i(r74VarF, Service.class, "create(...)");
            }
        }

        @mg1
        Object get(@qv4 String str, @mk1("referer") String str2, qj0<? super bx0> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.CloseloadExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.CloseloadExtractor", f = "CloseloadExtractor.kt", l = {29}, m = "extract")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CloseloadExtractor.this.extract(null, this);
        }
    }

    private static final byte[] extract$safeB64Decode(String str) {
        String strReplaceAll = t00.y("\\s+", "compile(...)", str, "input", str).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        int length = strReplaceAll.length() % 4;
        if (length > 0) {
            strReplaceAll = t00.p(strReplaceAll, k24.p(4 - length, "="));
        }
        byte[] bArrDecode = Base64.decode(strReplaceAll, 0);
        xv1.e(bArrDecode, "decode(...)");
        return bArrDecode;
    }

    private static final byte[] extract$safeB64DecodeBytes(byte[] bArr) {
        return extract$safeB64Decode(new String(bArr, u80.e));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
        AnonymousClass1 anonymousClass1;
        CloseloadExtractor closeloadExtractor;
        int i;
        String str2;
        boolean z;
        String string;
        byte[] bArrExtract$safeB64Decode;
        char c;
        String strUnpack;
        String str3 = str;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
                closeloadExtractor = this;
            } else {
                closeloadExtractor = this;
                anonymousClass1 = closeloadExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            closeloadExtractor = this;
            anonymousClass1 = closeloadExtractor.new AnonymousClass1(qj0Var);
        }
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass1.label;
        int i4 = 1;
        if (i3 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(closeloadExtractor.getMainUrl());
            anonymousClass1.L$0 = str3;
            anonymousClass1.label = 1;
            obj = serviceBuild.get(str3, RidomoviesProvider.URL, anonymousClass1);
            if (obj == tk0Var) {
                return tk0Var;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) anonymousClass1.L$0;
            o56.d(obj);
        }
        String strV = ((bx0) obj).V();
        xv1.e(strV, "toString(...)");
        xg1 xg1Var = new xg1(mi3.c(new mi3("eval\\s*\\(\\s*function\\s*\\(\\s*p\\s*,\\s*a\\s*,\\s*c\\s*,\\s*k\\s*,\\s*e"), strV));
        String str4 = strV;
        while (xg1Var.hasNext()) {
            b92 b92Var = (b92) ((y82) xg1Var.next());
            int i5 = b92Var.b().R + 5000;
            int length = strV.length();
            if (i5 > length) {
                i5 = length;
            }
            String strSubstring = strV.substring(b92Var.b().R, i5);
            xv1.e(strSubstring, "substring(...)");
            JsUnpacker jsUnpacker = new JsUnpacker(strSubstring);
            if (jsUnpacker.detect() && (strUnpack = jsUnpacker.unpack()) != null) {
                str4 = ((Object) str4) + "\n" + strUnpack;
            }
        }
        ni3 ni3Var = ni3.DOT_MATCHES_ALL;
        Pattern patternCompile = Pattern.compile("function\\s+(dc_[a-zA-Z0-9_]+)\\(value_parts\\)\\s*\\{(.*?return unmix;?)\\s*\\}", hl0.y(32));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str4, "input");
        b92 b92VarD = t00.d(patternCompile, str4, "matcher(...)", 0, str4);
        if (b92VarD == null) {
            throw new Exception("Decryption function not found");
        }
        String str5 = (String) ((z82) b92VarD.a()).get(1);
        String str6 = (String) ((z82) b92VarD.a()).get(2);
        ArrayList arrayList = new ArrayList();
        xg1 xg1Var2 = new xg1(mi3.c(new mi3("(atob\\()|(reverse\\(\\))|(replace\\(\\/\\[a-zA-Z\\]\\/g.*?o\\s*-\\s*base\\s*\\+\\s*(\\d+)\\s*\\)\\s*%\\s*26)", ni3Var), str6));
        while (xg1Var2.hasNext()) {
            b92 b92Var2 = (b92) ((y82) xg1Var2.next());
            if (((CharSequence) ((z82) b92Var2.a()).get(i4)).length() > 0) {
                arrayList.add(new qw2("atob", null));
                c = 2;
            } else {
                c = 2;
                if (((CharSequence) ((z82) b92Var2.a()).get(2)).length() > 0) {
                    arrayList.add(new qw2("reverse", null));
                } else if (((CharSequence) ((z82) b92Var2.a()).get(3)).length() > 0) {
                    arrayList.add(new qw2("rot", new Integer(Integer.parseInt((String) ((z82) b92Var2.a()).get(4)))));
                }
            }
            i4 = 1;
        }
        int i6 = 2;
        b92 b92VarA = b56.a(t00.x("var\\s+acc\\s*=\\s*(\\d+)", "compile(...)", str6, "matcher(...)"), 0, str6);
        if (b92VarA != null) {
            i6 = Integer.parseInt((String) ((z82) b92VarA.a()).get(1));
            i = 1;
        } else {
            i = 1;
        }
        b92 b92VarA2 = b56.a(t00.x("acc\\s*=\\s*\\(\\s*acc\\s*\\+\\s*(\\d+)\\s*\\)\\s*%\\s*256", "compile(...)", str6, "matcher(...)"), 0, str6);
        int i7 = b92VarA2 != null ? Integer.parseInt((String) ((z82) b92VarA2.a()).get(i)) : 9;
        xg1 xg1Var3 = new xg1(mi3.c(new mi3(t00.p(str5, "\\(\\s*\\[\\s*((?:\"[^\"]+\",?\\s*)+)\\s*\\]\\s*\\)")), str4));
        while (true) {
            if (!xg1Var3.hasNext()) {
                str3 = str3;
                str2 = null;
                break;
            }
            String strQ = k24.q(ic0.a0(as3.o(as3.k(t00.c("\"([^\"]+)\"", (String) ((z82) ((b92) ((y82) xg1Var3.next())).a()).get(1)), CloseloadExtractor$extract$parts$1.INSTANCE)), "", null, null, null, 62), "\\/", "/", false);
            int size = arrayList.size();
            int i8 = 0;
            byte[] bytes = null;
            while (i8 < size) {
                Object obj2 = arrayList.get(i8);
                i8++;
                qw2 qw2Var = (qw2) obj2;
                str3 = str3;
                String str7 = (String) qw2Var.R;
                Integer num = (Integer) qw2Var.S;
                i7 = i7;
                int iHashCode = str7.hashCode();
                if (iHashCode != 113111) {
                    if (iHashCode != 3004742) {
                        if (iHashCode == 1099846370 && str7.equals("reverse")) {
                            if (strQ == null || (string = c24.X(strQ).toString()) == null) {
                                xv1.c(bytes);
                                string = c24.X(new String(bytes, u80.e)).toString();
                            }
                            strQ = string;
                            bytes = null;
                        }
                    } else if (str7.equals("atob")) {
                        if (strQ != null) {
                            try {
                                bArrExtract$safeB64Decode = extract$safeB64Decode(strQ);
                            } catch (Exception unused) {
                                z = false;
                            }
                        } else {
                            xv1.c(bytes);
                            bArrExtract$safeB64Decode = extract$safeB64DecodeBytes(bytes);
                        }
                        bytes = bArrExtract$safeB64Decode;
                        strQ = new String(bytes, u80.e);
                        i7 = i7;
                        str3 = str3;
                    }
                } else if (str7.equals("rot")) {
                    xv1.c(num);
                    int iIntValue = num.intValue();
                    if (strQ == null) {
                        xv1.c(bytes);
                        strQ = new String(bytes, u80.e);
                    }
                    StringBuilder sb = new StringBuilder();
                    int length2 = strQ.length();
                    int i9 = 0;
                    while (i9 < length2) {
                        char cCharAt = strQ.charAt(i9);
                        int i10 = iIntValue;
                        if ('a' <= cCharAt && cCharAt < '{') {
                            sb.append((char) ((((cCharAt - 'a') + i10) % 26) + 97));
                        } else if ('A' > cCharAt || cCharAt >= '[') {
                            sb.append(cCharAt);
                        } else {
                            sb.append((char) ((((cCharAt - 'A') + i10) % 26) + 65));
                        }
                        i9++;
                        iIntValue = i10;
                    }
                    strQ = sb.toString();
                    bytes = null;
                }
            }
            str3 = str3;
            i7 = i7;
            z = true;
            if (z) {
                if (bytes == null) {
                    xv1.c(strQ);
                    bytes = strQ.getBytes(u80.e);
                    xv1.e(bytes, "getBytes(...)");
                }
                StringBuilder sb2 = new StringBuilder();
                int i11 = i6;
                for (byte b : bytes) {
                    int i12 = b & 255;
                    int i13 = (i11 + i7) % 256;
                    int i14 = i12 ^ i13;
                    i11 = (i13 + i12) % 256;
                    sb2.append((char) i14);
                }
                String string2 = sb2.toString();
                xv1.e(string2, "toString(...)");
                String string3 = c24.p0(string2).toString();
                if (k24.u(string3, "http", false)) {
                    str2 = string3;
                    break;
                }
            }
            str3 = str3;
            i7 = i7;
        }
        if (str2 == null) {
            throw new Exception("No video found");
        }
        Uri uri = Uri.parse(str3);
        return new Video(str2, null, t00.v("Referer", cd2.q(uri.getScheme(), "://", uri.getHost(), "/")), "application/x-mpegURL", false, false, false, 114, null);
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
