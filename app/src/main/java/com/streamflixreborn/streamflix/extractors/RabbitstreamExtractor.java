package com.streamflixreborn.streamflix.extractors;

import android.util.Base64;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Video;
import com.streamflixreborn.streamflix.utils.StringConverterFactory;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.bq1;
import defpackage.bz1;
import defpackage.c24;
import defpackage.cd2;
import defpackage.cj1;
import defpackage.cq1;
import defpackage.df1;
import defpackage.dj1;
import defpackage.gy1;
import defpackage.hy1;
import defpackage.ic0;
import defpackage.j21;
import defpackage.jc0;
import defpackage.jj;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ke0;
import defpackage.ky1;
import defpackage.me3;
import defpackage.mg1;
import defpackage.mi3;
import defpackage.mk1;
import defpackage.o56;
import defpackage.p66;
import defpackage.qj0;
import defpackage.qv4;
import defpackage.qw2;
import defpackage.r74;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.tk1;
import defpackage.tp0;
import defpackage.u80;
import defpackage.ux1;
import defpackage.v66;
import defpackage.xj4;
import defpackage.xv1;
import defpackage.y82;
import defpackage.yg;
import defpackage.z82;
import java.lang.reflect.Type;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class RabbitstreamExtractor extends Extractor {
    private final String name = "Rabbitstream";
    private final String mainUrl = "https://rabbitstream.net";
    private final String embed = "ajax/v2/embed-4";
    private final String key = "https://keys4.fun";

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class DokicloudExtractor extends RabbitstreamExtractor {
        private final String name = "Dokicloud";
        private final String mainUrl = "https://dokicloud.one";

        @Override // com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class MegacloudExtractor extends RabbitstreamExtractor {
        private final String name = "Megacloud";
        private final String mainUrl = "https://megacloud.blog";
        private final List<String> aliasUrls = v66.p("https://videostr.net");
        private final String scriptUrl = t00.p(getMainUrl(), "/js/player/a/prod/e1-player.min.js");

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object extractRealKey(String str, qj0<? super qw2> qj0Var) throws Exception {
            RabbitstreamExtractor$MegacloudExtractor$extractRealKey$1 rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1;
            if (qj0Var instanceof RabbitstreamExtractor$MegacloudExtractor$extractRealKey$1) {
                rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1 = (RabbitstreamExtractor$MegacloudExtractor$extractRealKey$1) qj0Var;
                int i = rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1.label = i - Integer.MIN_VALUE;
                } else {
                    rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1 = new RabbitstreamExtractor$MegacloudExtractor$extractRealKey$1(this, qj0Var);
                }
            } else {
                rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1 = new RabbitstreamExtractor$MegacloudExtractor$extractRealKey$1(this, qj0Var);
            }
            Object keys = rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1.result;
            Object obj = tk0.R;
            int i2 = rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1.label;
            if (i2 == 0) {
                o56.d(keys);
                rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1.L$0 = str;
                rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1.label = 1;
                keys = getKeys(rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1);
                if (keys == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) rabbitstreamExtractor$MegacloudExtractor$extractRealKey$1.L$0;
                o56.d(keys);
            }
            char[] charArray = str.toCharArray();
            xv1.e(charArray, "toCharArray(...)");
            int iIntValue = 0;
            String str2 = "";
            for (List list : (List) keys) {
                int iIntValue2 = ((Number) list.get(0)).intValue() + iIntValue;
                int iIntValue3 = ((Number) list.get(1)).intValue() + iIntValue2;
                while (iIntValue2 < iIntValue3) {
                    str2 = str2 + charArray[iIntValue2];
                    charArray[iIntValue2] = ' ';
                    iIntValue2++;
                }
                iIntValue += ((Number) list.get(1)).intValue();
            }
            StringBuilder sb = new StringBuilder();
            sb.append((CharSequence) "");
            int i3 = 0;
            for (char c : charArray) {
                i3++;
                if (i3 > 1) {
                    sb.append((CharSequence) "");
                }
                sb.append(c);
            }
            sb.append((CharSequence) "");
            String string = sb.toString();
            xv1.e(string, "toString(...)");
            return new qw2(str2, k24.q(string, " ", "", false));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public final Object getKeys(qj0<? super List<? extends List<Integer>>> qj0Var) throws Exception {
            RabbitstreamExtractor$MegacloudExtractor$getKeys$1 rabbitstreamExtractor$MegacloudExtractor$getKeys$1;
            List listV;
            if (qj0Var instanceof RabbitstreamExtractor$MegacloudExtractor$getKeys$1) {
                rabbitstreamExtractor$MegacloudExtractor$getKeys$1 = (RabbitstreamExtractor$MegacloudExtractor$getKeys$1) qj0Var;
                int i = rabbitstreamExtractor$MegacloudExtractor$getKeys$1.label;
                if ((i & Integer.MIN_VALUE) != 0) {
                    rabbitstreamExtractor$MegacloudExtractor$getKeys$1.label = i - Integer.MIN_VALUE;
                } else {
                    rabbitstreamExtractor$MegacloudExtractor$getKeys$1 = new RabbitstreamExtractor$MegacloudExtractor$getKeys$1(this, qj0Var);
                }
            } else {
                rabbitstreamExtractor$MegacloudExtractor$getKeys$1 = new RabbitstreamExtractor$MegacloudExtractor$getKeys$1(this, qj0Var);
            }
            Object script = rabbitstreamExtractor$MegacloudExtractor$getKeys$1.result;
            tk0 tk0Var = tk0.R;
            int i2 = rabbitstreamExtractor$MegacloudExtractor$getKeys$1.label;
            if (i2 == 0) {
                o56.d(script);
                Service serviceBuild = Service.Companion.build(getMainUrl());
                String str = this.scriptUrl;
                long time = new Date().getTime() / ((long) 1000);
                rabbitstreamExtractor$MegacloudExtractor$getKeys$1.label = 1;
                script = serviceBuild.getScript(str, time, rabbitstreamExtractor$MegacloudExtractor$getKeys$1);
                if (script == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(script);
            }
            String str2 = (String) script;
            List listO = as3.o(mi3.c(new mi3("case\\s*0x[0-9a-f]+:(?![^;]*=partKey)\\s*\\w+\\s*=\\s*(\\w+)\\s*,\\s*\\w+\\s*=\\s*(\\w+);"), str2));
            ArrayList arrayList = new ArrayList(kc0.B(listO, 10));
            Iterator it = listO.iterator();
            while (it.hasNext()) {
                b92 b92Var = (b92) ((y82) it.next());
                String keys$matchingKey = getKeys$matchingKey(str2, (String) ((z82) b92Var.a()).get(1));
                String keys$matchingKey2 = getKeys$matchingKey(str2, (String) ((z82) b92Var.a()).get(2));
                try {
                    p66.a(16);
                    Integer num = new Integer(Integer.parseInt(keys$matchingKey, 16));
                    p66.a(16);
                    listV = jc0.v(num, new Integer(Integer.parseInt(keys$matchingKey2, 16)));
                } catch (NumberFormatException unused) {
                    listV = j21.R;
                }
                arrayList.add(listV);
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (!((List) obj).isEmpty()) {
                    arrayList2.add(obj);
                }
            }
            return arrayList2;
        }

        private static final String getKeys$matchingKey(String str, String str2) throws Exception {
            String str3;
            String str4 = "," + str2 + "=((?:0x)?([0-9a-fA-F]+))";
            xv1.f(str4, "pattern");
            Pattern patternCompile = Pattern.compile(str4);
            xv1.e(patternCompile, "compile(...)");
            xv1.f(str, "input");
            Matcher matcher = patternCompile.matcher(str);
            xv1.e(matcher, "matcher(...)");
            b92 b92VarA = b56.a(matcher, 0, str);
            if (b92VarA == null || (str3 = (String) ((z82) b92VarA.a()).get(1)) == null) {
                throw new Exception("Failed to match the key");
            }
            return c24.S(str3, "0x");
        }

        private final String getToken(String str) {
            Object obj;
            Matcher matcherY = t00.y("\\w+\\s*=\\s*\\{[^}]*?(\\w+):\\s*\"([^\"]+)\",\\s*(\\w+):\\s*\"([^\"]+)\"(?:,\\s*(\\w+):\\s*\"([^\"]+)\")?", "compile(...)", str, "input", str);
            xv1.e(matcherY, "matcher(...)");
            b92 b92VarA = b56.a(matcherY, 0, str);
            if (b92VarA != null) {
                String str2 = (String) ((z82) b92VarA.a()).get(2);
                String str3 = (String) ((z82) b92VarA.a()).get(4);
                String str4 = (String) ic0.W(6, b92VarA.a());
                return sc0.f(str2, str3, str4 != null ? str4 : "");
            }
            b92 b92VarA2 = b56.a(t00.x("\"([A-Za-z0-9+/=]{10,})\",\\s*\"([A-Za-z0-9+/=]{10,})\"(?:,\\s*\"([A-Za-z0-9+/=]{10,})\")?", "compile(...)", str, "matcher(...)"), 0, str);
            if (b92VarA2 != null) {
                String str5 = (String) ((z82) b92VarA2.a()).get(1);
                String str6 = (String) ((z82) b92VarA2.a()).get(2);
                String str7 = (String) ic0.W(3, b92VarA2.a());
                return sc0.f(str5, str6, str7 != null ? str7 : "");
            }
            xj4 xj4VarK = as3.k(t00.c("[A-Za-z0-9+/=]{30,}", str), RabbitstreamExtractor$MegacloudExtractor$getToken$3.INSTANCE);
            df1 df1Var = xj4VarK.b;
            Iterator it = xj4VarK.a.iterator();
            if (it.hasNext()) {
                Object objInvoke = df1Var.invoke(it.next());
                if (it.hasNext()) {
                    int length = ((String) objInvoke).length();
                    do {
                        Object objInvoke2 = df1Var.invoke(it.next());
                        int length2 = ((String) objInvoke2).length();
                        if (length < length2) {
                            objInvoke = objInvoke2;
                            length = length2;
                        }
                    } while (it.hasNext());
                }
                obj = objInvoke;
            } else {
                obj = null;
            }
            return (String) obj;
        }

        /* JADX WARN: Code duplicated, block: B:29:0x0102  */
        /* JADX WARN: Code duplicated, block: B:30:0x0105  */
        /* JADX WARN: Code duplicated, block: B:32:0x0109  */
        /* JADX WARN: Code duplicated, block: B:35:0x011d  */
        /* JADX WARN: Code duplicated, block: B:40:0x014d A[LOOP:0: B:38:0x0147->B:40:0x014d, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:43:0x0163  */
        /* JADX WARN: Code duplicated, block: B:47:0x017f  */
        /* JADX WARN: Code duplicated, block: B:52:0x01a6 A[LOOP:2: B:51:0x01a4->B:52:0x01a6, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:55:0x01d2  */
        /* JADX WARN: Code duplicated, block: B:58:0x0192 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:61:0x0179 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:8:0x001a  */
        @Override // com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public Object extract(String str, qj0<? super Video> qj0Var) throws Exception {
            RabbitstreamExtractor$MegacloudExtractor$extract$1 rabbitstreamExtractor$MegacloudExtractor$extract$1;
            String str2;
            String str3;
            Service service;
            String str4;
            cq1 cq1Var;
            MegacloudExtractor megacloudExtractor;
            String str5;
            MegacloudExtractor megacloudExtractor2;
            Service.SourcesResponse sourcesResponse;
            Object objExtractRealKey;
            String str6;
            Service.SourcesResponse sourcesResponse2;
            Service.Sources sourcesDecrypt;
            ArrayList arrayList;
            Iterator<T> it;
            String str7;
            ArrayList arrayList2;
            ArrayList arrayList3;
            int size;
            int i;
            if (qj0Var instanceof RabbitstreamExtractor$MegacloudExtractor$extract$1) {
                rabbitstreamExtractor$MegacloudExtractor$extract$1 = (RabbitstreamExtractor$MegacloudExtractor$extract$1) qj0Var;
                int i2 = rabbitstreamExtractor$MegacloudExtractor$extract$1.label;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    rabbitstreamExtractor$MegacloudExtractor$extract$1.label = i2 - Integer.MIN_VALUE;
                } else {
                    rabbitstreamExtractor$MegacloudExtractor$extract$1 = new RabbitstreamExtractor$MegacloudExtractor$extract$1(this, qj0Var);
                }
            } else {
                rabbitstreamExtractor$MegacloudExtractor$extract$1 = new RabbitstreamExtractor$MegacloudExtractor$extract$1(this, qj0Var);
            }
            RabbitstreamExtractor$MegacloudExtractor$extract$1 rabbitstreamExtractor$MegacloudExtractor$extract$2 = rabbitstreamExtractor$MegacloudExtractor$extract$1;
            Object sources = rabbitstreamExtractor$MegacloudExtractor$extract$2.result;
            tk0 tk0Var = tk0.R;
            int i3 = rabbitstreamExtractor$MegacloudExtractor$extract$2.label;
            if (i3 == 0) {
                o56.d(sources);
                xv1.f(str, "<this>");
                bq1 bq1Var = new bq1();
                bq1Var.f(null, str);
                cq1 cq1VarC = bq1Var.c();
                String strQ = cd2.q(cq1VarC.a, "://", cq1VarC.d, "/");
                String strA0 = ic0.a0(ic0.Q(1, cq1VarC.f), "/", null, null, null, 62);
                Service serviceBuild = Service.Companion.build(strQ);
                rabbitstreamExtractor$MegacloudExtractor$extract$2.L$0 = this;
                rabbitstreamExtractor$MegacloudExtractor$extract$2.L$1 = str;
                rabbitstreamExtractor$MegacloudExtractor$extract$2.L$2 = cq1VarC;
                rabbitstreamExtractor$MegacloudExtractor$extract$2.L$3 = strQ;
                rabbitstreamExtractor$MegacloudExtractor$extract$2.L$4 = strA0;
                rabbitstreamExtractor$MegacloudExtractor$extract$2.L$5 = serviceBuild;
                rabbitstreamExtractor$MegacloudExtractor$extract$2.label = 1;
                Object html = serviceBuild.getHtml(str, strQ, rabbitstreamExtractor$MegacloudExtractor$extract$2);
                if (html != tk0Var) {
                    str2 = str;
                    str3 = strA0;
                    service = serviceBuild;
                    str4 = strQ;
                    sources = html;
                    cq1Var = cq1VarC;
                    megacloudExtractor = this;
                }
                return tk0Var;
            }
            if (i3 == 1) {
                Service service2 = (Service) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$5;
                String str8 = (String) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$4;
                String str9 = (String) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$3;
                cq1 cq1Var2 = (cq1) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$2;
                String str10 = (String) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$1;
                megacloudExtractor = (MegacloudExtractor) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$0;
                o56.d(sources);
                service = service2;
                str3 = str8;
                str4 = str9;
                cq1Var = cq1Var2;
                str2 = str10;
            } else {
                if (i3 == 2) {
                    str5 = (String) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$1;
                    megacloudExtractor2 = (MegacloudExtractor) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$0;
                    o56.d(sources);
                    sourcesResponse = (Service.SourcesResponse) sources;
                    if (!(sourcesResponse instanceof Service.Sources)) {
                        if (sourcesResponse instanceof Service.Sources.Encrypted) {
                            throw new ke0();
                        }
                        String sources2 = ((Service.Sources.Encrypted) sourcesResponse).getSources();
                        rabbitstreamExtractor$MegacloudExtractor$extract$2.L$0 = str5;
                        rabbitstreamExtractor$MegacloudExtractor$extract$2.L$1 = sourcesResponse;
                        rabbitstreamExtractor$MegacloudExtractor$extract$2.label = 3;
                        objExtractRealKey = megacloudExtractor2.extractRealKey(sources2, rabbitstreamExtractor$MegacloudExtractor$extract$2);
                        if (objExtractRealKey != tk0Var) {
                            str6 = str5;
                            sourcesResponse2 = sourcesResponse;
                            sources = objExtractRealKey;
                        }
                        return tk0Var;
                    }
                    sourcesDecrypt = (Service.Sources) sourcesResponse;
                    List<Service.Sources.Source> sources3 = sourcesDecrypt.getSources();
                    arrayList = new ArrayList(kc0.B(sources3, 10));
                    it = sources3.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((Service.Sources.Source) it.next()).getFile());
                    }
                    str7 = (String) ic0.V(arrayList);
                    if (str7 == null) {
                        str7 = "";
                    }
                    String str11 = str7;
                    Map mapV = t00.v("Referer", str5);
                    List<Service.Sources.Track> tracks = sourcesDecrypt.getTracks();
                    arrayList2 = new ArrayList();
                    for (Object obj : tracks) {
                        if (xv1.a(((Service.Sources.Track) obj).getKind(), "captions")) {
                            arrayList2.add(obj);
                        }
                    }
                    arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                    size = arrayList2.size();
                    i = 0;
                    while (i < size) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        Service.Sources.Track track = (Service.Sources.Track) obj2;
                        arrayList3.add(new Video.Subtitle(track.getLabel(), track.getFile(), false, false, 12, null));
                    }
                    return new Video(str11, arrayList3, mapV, null, true, false, false, 104, null);
                }
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sourcesResponse2 = (Service.SourcesResponse) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$1;
                str6 = (String) rabbitstreamExtractor$MegacloudExtractor$extract$2.L$0;
                o56.d(sources);
            }
            qw2 qw2Var = (qw2) sources;
            String str12 = (String) qw2Var.R;
            Service.Sources.Encrypted encrypted = (Service.Sources.Encrypted) sourcesResponse2;
            encrypted.setSources((String) qw2Var.S);
            sourcesDecrypt = encrypted.decrypt(str12);
            str5 = str6;
            List<Service.Sources.Source> sources4 = sourcesDecrypt.getSources();
            arrayList = new ArrayList(kc0.B(sources4, 10));
            it = sources4.iterator();
            while (it.hasNext()) {
                arrayList.add(((Service.Sources.Source) it.next()).getFile());
            }
            str7 = (String) ic0.V(arrayList);
            if (str7 == null) {
                str7 = "";
            }
            String str13 = str7;
            Map mapV2 = t00.v("Referer", str5);
            List<Service.Sources.Track> tracks2 = sourcesDecrypt.getTracks();
            arrayList2 = new ArrayList();
            while (r1.hasNext()) {
                if (xv1.a(((Service.Sources.Track) obj).getKind(), "captions")) {
                    arrayList2.add(obj);
                }
            }
            arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
            size = arrayList2.size();
            i = 0;
            while (i < size) {
                Object obj3 = arrayList2.get(i);
                i++;
                Service.Sources.Track track2 = (Service.Sources.Track) obj3;
                arrayList3.add(new Video.Subtitle(track2.getLabel(), track2.getFile(), false, false, 12, null));
            }
            return new Video(str13, arrayList3, mapV2, null, true, false, false, 104, null);
            String token = megacloudExtractor.getToken((String) sources);
            String strF = sc0.f(str4, str3, "/getSources");
            String str14 = (String) ic0.b0(cq1Var.f);
            rabbitstreamExtractor$MegacloudExtractor$extract$2.L$0 = megacloudExtractor;
            rabbitstreamExtractor$MegacloudExtractor$extract$2.L$1 = str4;
            rabbitstreamExtractor$MegacloudExtractor$extract$2.L$2 = null;
            rabbitstreamExtractor$MegacloudExtractor$extract$2.L$3 = null;
            rabbitstreamExtractor$MegacloudExtractor$extract$2.L$4 = null;
            rabbitstreamExtractor$MegacloudExtractor$extract$2.L$5 = null;
            rabbitstreamExtractor$MegacloudExtractor$extract$2.label = 2;
            sources = service.getSources(strF, str14, token, str2, rabbitstreamExtractor$MegacloudExtractor$extract$2);
            if (sources != tk0Var) {
                str5 = str4;
                megacloudExtractor2 = megacloudExtractor;
                sourcesResponse = (Service.SourcesResponse) sources;
                if (!(sourcesResponse instanceof Service.Sources)) {
                    sourcesDecrypt = (Service.Sources) sourcesResponse;
                } else {
                    if (sourcesResponse instanceof Service.Sources.Encrypted) {
                        throw new ke0();
                    }
                    String sources5 = ((Service.Sources.Encrypted) sourcesResponse).getSources();
                    rabbitstreamExtractor$MegacloudExtractor$extract$2.L$0 = str5;
                    rabbitstreamExtractor$MegacloudExtractor$extract$2.L$1 = sourcesResponse;
                    rabbitstreamExtractor$MegacloudExtractor$extract$2.label = 3;
                    objExtractRealKey = megacloudExtractor2.extractRealKey(sources5, rabbitstreamExtractor$MegacloudExtractor$extract$2);
                    if (objExtractRealKey != tk0Var) {
                        str6 = str5;
                        sourcesResponse2 = sourcesResponse;
                        sources = objExtractRealKey;
                        qw2 qw2Var2 = (qw2) sources;
                        String str15 = (String) qw2Var2.R;
                        Service.Sources.Encrypted encrypted2 = (Service.Sources.Encrypted) sourcesResponse2;
                        encrypted2.setSources((String) qw2Var2.S);
                        sourcesDecrypt = encrypted2.decrypt(str15);
                        str5 = str6;
                    }
                }
                List<Service.Sources.Source> sources6 = sourcesDecrypt.getSources();
                arrayList = new ArrayList(kc0.B(sources6, 10));
                it = sources6.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Service.Sources.Source) it.next()).getFile());
                }
                str7 = (String) ic0.V(arrayList);
                if (str7 == null) {
                    str7 = "";
                }
                String str16 = str7;
                Map mapV3 = t00.v("Referer", str5);
                List<Service.Sources.Track> tracks3 = sourcesDecrypt.getTracks();
                arrayList2 = new ArrayList();
                while (r1.hasNext()) {
                    if (xv1.a(((Service.Sources.Track) obj).getKind(), "captions")) {
                        arrayList2.add(obj);
                    }
                }
                arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
                size = arrayList2.size();
                i = 0;
                while (i < size) {
                    Object obj4 = arrayList2.get(i);
                    i++;
                    Service.Sources.Track track3 = (Service.Sources.Track) obj4;
                    arrayList3.add(new Video.Subtitle(track3.getLabel(), track3.getFile(), false, false, 12, null));
                }
                return new Video(str16, arrayList3, mapV3, null, true, false, false, 104, null);
            }
            return tk0Var;
        }

        @Override // com.streamflixreborn.streamflix.extractors.Extractor
        public List<String> getAliasUrls() {
            return this.aliasUrls;
        }

        @Override // com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class PremiumEmbedingExtractor extends RabbitstreamExtractor {
        private final String name = "PremiumEmbeding";
        private final String mainUrl = "https://premiumembeding.cloud";

        @Override // com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getMainUrl() {
            return this.mainUrl;
        }

        @Override // com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor, com.streamflixreborn.streamflix.extractors.Extractor
        public String getName() {
            return this.name;
        }
    }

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
                cj1 cj1Var = new cj1();
                cj1Var.b(SourcesResponse.class, new SourcesResponse.Deserializer());
                r74VarG.p(new dj1(cj1Var.a()));
                Object objB = r74VarG.z().b(Service.class);
                xv1.e(objB, "create(...)");
                return (Service) objB;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class KeysResponse {
            private final MegacloudM megacloud_m;
            private final Rabbitstream rabbitstream;

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class MegacloudM {
                private final List<Integer> keys;
                private final int updated_at;

                public MegacloudM(List<Integer> list, int i) {
                    xv1.f(list, "keys");
                    this.keys = list;
                    this.updated_at = i;
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ MegacloudM copy$default(MegacloudM megacloudM, List list, int i, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        list = megacloudM.keys;
                    }
                    if ((i2 & 2) != 0) {
                        i = megacloudM.updated_at;
                    }
                    return megacloudM.copy(list, i);
                }

                public final List<Integer> component1() {
                    return this.keys;
                }

                public final int component2() {
                    return this.updated_at;
                }

                public final MegacloudM copy(List<Integer> list, int i) {
                    xv1.f(list, "keys");
                    return new MegacloudM(list, i);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof MegacloudM)) {
                        return false;
                    }
                    MegacloudM megacloudM = (MegacloudM) obj;
                    return xv1.a(this.keys, megacloudM.keys) && this.updated_at == megacloudM.updated_at;
                }

                public final List<Integer> getKeys() {
                    return this.keys;
                }

                public final int getUpdated_at() {
                    return this.updated_at;
                }

                public int hashCode() {
                    return Integer.hashCode(this.updated_at) + (this.keys.hashCode() * 31);
                }

                public String toString() {
                    return "MegacloudM(keys=" + this.keys + ", updated_at=" + this.updated_at + ")";
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Rabbitstream {
                private final Keys keys;
                private final int updated_at;

                /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
                public static final class Keys {
                    private final String agent;
                    private final String b;
                    private final String h;
                    private final String key;
                    private final String v;

                    public Keys(String str, String str2, String str3, String str4, String str5) {
                        xv1.f(str, "v");
                        xv1.f(str2, "h");
                        xv1.f(str3, "b");
                        xv1.f(str4, "agent");
                        xv1.f(str5, "key");
                        this.v = str;
                        this.h = str2;
                        this.b = str3;
                        this.agent = str4;
                        this.key = str5;
                    }

                    public static /* synthetic */ Keys copy$default(Keys keys, String str, String str2, String str3, String str4, String str5, int i, Object obj) {
                        if ((i & 1) != 0) {
                            str = keys.v;
                        }
                        if ((i & 2) != 0) {
                            str2 = keys.h;
                        }
                        if ((i & 4) != 0) {
                            str3 = keys.b;
                        }
                        if ((i & 8) != 0) {
                            str4 = keys.agent;
                        }
                        if ((i & 16) != 0) {
                            str5 = keys.key;
                        }
                        String str6 = str5;
                        String str7 = str3;
                        return keys.copy(str, str2, str7, str4, str6);
                    }

                    public final String component1() {
                        return this.v;
                    }

                    public final String component2() {
                        return this.h;
                    }

                    public final String component3() {
                        return this.b;
                    }

                    public final String component4() {
                        return this.agent;
                    }

                    public final String component5() {
                        return this.key;
                    }

                    public final Keys copy(String str, String str2, String str3, String str4, String str5) {
                        xv1.f(str, "v");
                        xv1.f(str2, "h");
                        xv1.f(str3, "b");
                        xv1.f(str4, "agent");
                        xv1.f(str5, "key");
                        return new Keys(str, str2, str3, str4, str5);
                    }

                    public boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof Keys)) {
                            return false;
                        }
                        Keys keys = (Keys) obj;
                        return xv1.a(this.v, keys.v) && xv1.a(this.h, keys.h) && xv1.a(this.b, keys.b) && xv1.a(this.agent, keys.agent) && xv1.a(this.key, keys.key);
                    }

                    public final String getAgent() {
                        return this.agent;
                    }

                    public final String getB() {
                        return this.b;
                    }

                    public final String getH() {
                        return this.h;
                    }

                    public final String getKey() {
                        return this.key;
                    }

                    public final String getV() {
                        return this.v;
                    }

                    public int hashCode() {
                        return this.key.hashCode() + sc0.c(sc0.c(sc0.c(this.v.hashCode() * 31, 31, this.h), 31, this.b), 31, this.agent);
                    }

                    public String toString() {
                        String str = this.v;
                        String str2 = this.h;
                        String str3 = this.b;
                        String str4 = this.agent;
                        String str5 = this.key;
                        StringBuilder sbT = t00.t("Keys(v=", str, ", h=", str2, ", b=");
                        sc0.u(sbT, str3, ", agent=", str4, ", key=");
                        return sc0.i(sbT, str5, ")");
                    }
                }

                public Rabbitstream(Keys keys, int i) {
                    xv1.f(keys, "keys");
                    this.keys = keys;
                    this.updated_at = i;
                }

                public static /* synthetic */ Rabbitstream copy$default(Rabbitstream rabbitstream, Keys keys, int i, int i2, Object obj) {
                    if ((i2 & 1) != 0) {
                        keys = rabbitstream.keys;
                    }
                    if ((i2 & 2) != 0) {
                        i = rabbitstream.updated_at;
                    }
                    return rabbitstream.copy(keys, i);
                }

                public final Keys component1() {
                    return this.keys;
                }

                public final int component2() {
                    return this.updated_at;
                }

                public final Rabbitstream copy(Keys keys, int i) {
                    xv1.f(keys, "keys");
                    return new Rabbitstream(keys, i);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Rabbitstream)) {
                        return false;
                    }
                    Rabbitstream rabbitstream = (Rabbitstream) obj;
                    return xv1.a(this.keys, rabbitstream.keys) && this.updated_at == rabbitstream.updated_at;
                }

                public final Keys getKeys() {
                    return this.keys;
                }

                public final int getUpdated_at() {
                    return this.updated_at;
                }

                public int hashCode() {
                    return Integer.hashCode(this.updated_at) + (this.keys.hashCode() * 31);
                }

                public String toString() {
                    return "Rabbitstream(keys=" + this.keys + ", updated_at=" + this.updated_at + ")";
                }
            }

            public KeysResponse(Rabbitstream rabbitstream, MegacloudM megacloudM) {
                xv1.f(rabbitstream, "rabbitstream");
                xv1.f(megacloudM, "megacloud_m");
                this.rabbitstream = rabbitstream;
                this.megacloud_m = megacloudM;
            }

            public static /* synthetic */ KeysResponse copy$default(KeysResponse keysResponse, Rabbitstream rabbitstream, MegacloudM megacloudM, int i, Object obj) {
                if ((i & 1) != 0) {
                    rabbitstream = keysResponse.rabbitstream;
                }
                if ((i & 2) != 0) {
                    megacloudM = keysResponse.megacloud_m;
                }
                return keysResponse.copy(rabbitstream, megacloudM);
            }

            public final Rabbitstream component1() {
                return this.rabbitstream;
            }

            public final MegacloudM component2() {
                return this.megacloud_m;
            }

            public final KeysResponse copy(Rabbitstream rabbitstream, MegacloudM megacloudM) {
                xv1.f(rabbitstream, "rabbitstream");
                xv1.f(megacloudM, "megacloud_m");
                return new KeysResponse(rabbitstream, megacloudM);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof KeysResponse)) {
                    return false;
                }
                KeysResponse keysResponse = (KeysResponse) obj;
                return xv1.a(this.rabbitstream, keysResponse.rabbitstream) && xv1.a(this.megacloud_m, keysResponse.megacloud_m);
            }

            public final MegacloudM getMegacloud_m() {
                return this.megacloud_m;
            }

            public final Rabbitstream getRabbitstream() {
                return this.rabbitstream;
            }

            public int hashCode() {
                return this.megacloud_m.hashCode() + (this.rabbitstream.hashCode() * 31);
            }

            public String toString() {
                return "KeysResponse(rabbitstream=" + this.rabbitstream + ", megacloud_m=" + this.megacloud_m + ")";
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class Sources extends SourcesResponse {
            private final Integer server;
            private final List<Source> sources;
            private final List<Source> sourcesBackup;
            private final List<Track> tracks;

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Source {
                private final String file;
                private final String type;

                /* JADX WARN: Multi-variable type inference failed */
                public Source() {
                    this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
                }

                public static /* synthetic */ Source copy$default(Source source, String str, String str2, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = source.file;
                    }
                    if ((i & 2) != 0) {
                        str2 = source.type;
                    }
                    return source.copy(str, str2);
                }

                public final String component1() {
                    return this.file;
                }

                public final String component2() {
                    return this.type;
                }

                public final Source copy(String str, String str2) {
                    xv1.f(str, "file");
                    xv1.f(str2, "type");
                    return new Source(str, str2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Source)) {
                        return false;
                    }
                    Source source = (Source) obj;
                    return xv1.a(this.file, source.file) && xv1.a(this.type, source.type);
                }

                public final String getFile() {
                    return this.file;
                }

                public final String getType() {
                    return this.type;
                }

                public int hashCode() {
                    return this.type.hashCode() + (this.file.hashCode() * 31);
                }

                public String toString() {
                    return cd2.B("Source(file=", this.file, ", type=", this.type, ")");
                }

                public Source(String str, String str2) {
                    xv1.f(str, "file");
                    xv1.f(str2, "type");
                    this.file = str;
                    this.type = str2;
                }

                public /* synthetic */ Source(String str, String str2, int i, tp0 tp0Var) {
                    this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
                }
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Track {

                /* JADX INFO: renamed from: default, reason: not valid java name */
                private final boolean f1default;
                private final String file;
                private final String kind;
                private final String label;

                public Track() {
                    this(null, null, null, false, 15, null);
                }

                public static /* synthetic */ Track copy$default(Track track, String str, String str2, String str3, boolean z, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = track.file;
                    }
                    if ((i & 2) != 0) {
                        str2 = track.label;
                    }
                    if ((i & 4) != 0) {
                        str3 = track.kind;
                    }
                    if ((i & 8) != 0) {
                        z = track.f1default;
                    }
                    return track.copy(str, str2, str3, z);
                }

                public final String component1() {
                    return this.file;
                }

                public final String component2() {
                    return this.label;
                }

                public final String component3() {
                    return this.kind;
                }

                public final boolean component4() {
                    return this.f1default;
                }

                public final Track copy(String str, String str2, String str3, boolean z) {
                    xv1.f(str, "file");
                    xv1.f(str2, "label");
                    xv1.f(str3, "kind");
                    return new Track(str, str2, str3, z);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Track)) {
                        return false;
                    }
                    Track track = (Track) obj;
                    return xv1.a(this.file, track.file) && xv1.a(this.label, track.label) && xv1.a(this.kind, track.kind) && this.f1default == track.f1default;
                }

                public final boolean getDefault() {
                    return this.f1default;
                }

                public final String getFile() {
                    return this.file;
                }

                public final String getKind() {
                    return this.kind;
                }

                public final String getLabel() {
                    return this.label;
                }

                public int hashCode() {
                    return Boolean.hashCode(this.f1default) + sc0.c(sc0.c(this.file.hashCode() * 31, 31, this.label), 31, this.kind);
                }

                public String toString() {
                    String str = this.file;
                    String str2 = this.label;
                    String str3 = this.kind;
                    boolean z = this.f1default;
                    StringBuilder sbT = t00.t("Track(file=", str, ", label=", str2, ", kind=");
                    sbT.append(str3);
                    sbT.append(", default=");
                    sbT.append(z);
                    sbT.append(")");
                    return sbT.toString();
                }

                public Track(String str, String str2, String str3, boolean z) {
                    xv1.f(str, "file");
                    xv1.f(str2, "label");
                    xv1.f(str3, "kind");
                    this.file = str;
                    this.label = str2;
                    this.kind = str3;
                    this.f1default = z;
                }

                public /* synthetic */ Track(String str, String str2, String str3, boolean z, int i, tp0 tp0Var) {
                    this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? false : z);
                }
            }

            public Sources() {
                this(null, null, null, null, 15, null);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Sources copy$default(Sources sources, List list, List list2, List list3, Integer num, int i, Object obj) {
                if ((i & 1) != 0) {
                    list = sources.sources;
                }
                if ((i & 2) != 0) {
                    list2 = sources.sourcesBackup;
                }
                if ((i & 4) != 0) {
                    list3 = sources.tracks;
                }
                if ((i & 8) != 0) {
                    num = sources.server;
                }
                return sources.copy(list, list2, list3, num);
            }

            public final List<Source> component1() {
                return this.sources;
            }

            public final List<Source> component2() {
                return this.sourcesBackup;
            }

            public final List<Track> component3() {
                return this.tracks;
            }

            public final Integer component4() {
                return this.server;
            }

            public final Sources copy(List<Source> list, List<Source> list2, List<Track> list3, Integer num) {
                xv1.f(list, "sources");
                xv1.f(list2, "sourcesBackup");
                xv1.f(list3, "tracks");
                return new Sources(list, list2, list3, num);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Sources)) {
                    return false;
                }
                Sources sources = (Sources) obj;
                return xv1.a(this.sources, sources.sources) && xv1.a(this.sourcesBackup, sources.sourcesBackup) && xv1.a(this.tracks, sources.tracks) && xv1.a(this.server, sources.server);
            }

            public final Integer getServer() {
                return this.server;
            }

            public final List<Source> getSources() {
                return this.sources;
            }

            public final List<Source> getSourcesBackup() {
                return this.sourcesBackup;
            }

            public final List<Track> getTracks() {
                return this.tracks;
            }

            public int hashCode() {
                int i = cd2.i(this.tracks, cd2.i(this.sourcesBackup, this.sources.hashCode() * 31, 31), 31);
                Integer num = this.server;
                return i + (num == null ? 0 : num.hashCode());
            }

            public String toString() {
                return "Sources(sources=" + this.sources + ", sourcesBackup=" + this.sourcesBackup + ", tracks=" + this.tracks + ", server=" + this.server + ")";
            }

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Encrypted extends SourcesResponse {
                private final Integer server;
                private String sources;
                private final String sourcesBackup;
                private final List<Track> tracks;

                public /* synthetic */ Encrypted(String str, String str2, List list, Integer num, int i, tp0 tp0Var) {
                    this(str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? j21.R : list, (i & 8) != 0 ? null : num);
                }

                /* JADX WARN: Multi-variable type inference failed */
                public static /* synthetic */ Encrypted copy$default(Encrypted encrypted, String str, String str2, List list, Integer num, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = encrypted.sources;
                    }
                    if ((i & 2) != 0) {
                        str2 = encrypted.sourcesBackup;
                    }
                    if ((i & 4) != 0) {
                        list = encrypted.tracks;
                    }
                    if ((i & 8) != 0) {
                        num = encrypted.server;
                    }
                    return encrypted.copy(str, str2, list, num);
                }

                private static final String decrypt$decryptSourceUrl(byte[] bArr, String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    byte[] bArrDecode = Base64.decode(str, 0);
                    xv1.c(bArrDecode);
                    byte[] bArrS = yg.s(16, bArrDecode, bArrDecode.length);
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    xv1.c(cipher);
                    cipher.init(2, new SecretKeySpec(yg.s(0, bArr, 32), "AES"), new IvParameterSpec(yg.s(32, bArr, bArr.length)));
                    byte[] bArrDoFinal = cipher.doFinal(bArrS);
                    xv1.c(bArrDoFinal);
                    Charset charset = StandardCharsets.UTF_8;
                    xv1.e(charset, "UTF_8");
                    return new String(bArrDoFinal, charset);
                }

                private static final byte[] decrypt$generateKey(byte[] bArr, byte[] bArr2) {
                    byte[] bArrDecrypt$generateKey$md5 = decrypt$generateKey$md5(yg.y(bArr2, bArr));
                    byte[] bArrDecrypt$generateKey$md6 = bArrDecrypt$generateKey$md5;
                    while (bArrDecrypt$generateKey$md5.length < 48) {
                        xv1.c(bArrDecrypt$generateKey$md6);
                        bArrDecrypt$generateKey$md6 = decrypt$generateKey$md5(yg.y(yg.y(bArrDecrypt$generateKey$md6, bArr2), bArr));
                        xv1.c(bArrDecrypt$generateKey$md6);
                        bArrDecrypt$generateKey$md5 = yg.y(bArrDecrypt$generateKey$md5, bArrDecrypt$generateKey$md6);
                    }
                    return bArrDecrypt$generateKey$md5;
                }

                private static final byte[] decrypt$generateKey$md5(byte[] bArr) {
                    return MessageDigest.getInstance("MD5").digest(bArr);
                }

                public final String component1() {
                    return this.sources;
                }

                public final String component2() {
                    return this.sourcesBackup;
                }

                public final List<Track> component3() {
                    return this.tracks;
                }

                public final Integer component4() {
                    return this.server;
                }

                public final Encrypted copy(String str, String str2, List<Track> list, Integer num) {
                    xv1.f(str, "sources");
                    xv1.f(list, "tracks");
                    return new Encrypted(str, str2, list, num);
                }

                public final Sources decrypt(String str) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
                    xv1.f(str, "key");
                    byte[] bArrDecode = Base64.decode(this.sources, 0);
                    xv1.e(bArrDecode, "decode(...)");
                    byte[] bArrS = yg.s(8, bArrDecode, 16);
                    byte[] bytes = str.getBytes(u80.a);
                    xv1.e(bytes, "getBytes(...)");
                    Object objD = new jj().d(Source[].class, decrypt$decryptSourceUrl(decrypt$generateKey(bArrS, bytes), this.sources));
                    xv1.e(objD, "fromJson(...)");
                    return new Sources(yg.C((Object[]) objD), null, this.tracks, null, 10, null);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Encrypted)) {
                        return false;
                    }
                    Encrypted encrypted = (Encrypted) obj;
                    return xv1.a(this.sources, encrypted.sources) && xv1.a(this.sourcesBackup, encrypted.sourcesBackup) && xv1.a(this.tracks, encrypted.tracks) && xv1.a(this.server, encrypted.server);
                }

                public final Integer getServer() {
                    return this.server;
                }

                public final String getSources() {
                    return this.sources;
                }

                public final String getSourcesBackup() {
                    return this.sourcesBackup;
                }

                public final List<Track> getTracks() {
                    return this.tracks;
                }

                public int hashCode() {
                    int iHashCode = this.sources.hashCode() * 31;
                    String str = this.sourcesBackup;
                    int i = cd2.i(this.tracks, (iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31);
                    Integer num = this.server;
                    return i + (num != null ? num.hashCode() : 0);
                }

                public final void setSources(String str) {
                    xv1.f(str, "<set-?>");
                    this.sources = str;
                }

                public String toString() {
                    String str = this.sources;
                    String str2 = this.sourcesBackup;
                    List<Track> list = this.tracks;
                    Integer num = this.server;
                    StringBuilder sbT = t00.t("Encrypted(sources=", str, ", sourcesBackup=", str2, ", tracks=");
                    sbT.append(list);
                    sbT.append(", server=");
                    sbT.append(num);
                    sbT.append(")");
                    return sbT.toString();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Encrypted(String str, String str2, List<Track> list, Integer num) {
                    super(null);
                    xv1.f(str, "sources");
                    xv1.f(list, "tracks");
                    this.sources = str;
                    this.sourcesBackup = str2;
                    this.tracks = list;
                    this.server = num;
                }
            }

            /* JADX WARN: Illegal instructions before constructor call */
            public /* synthetic */ Sources(List list, List list2, List list3, Integer num, int i, tp0 tp0Var) {
                int i2 = i & 1;
                j21 j21Var = j21.R;
                this(i2 != 0 ? j21Var : list, (i & 2) != 0 ? j21Var : list2, (i & 4) != 0 ? j21Var : list3, (i & 8) != 0 ? null : num);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Sources(List<Source> list, List<Source> list2, List<Track> list3, Integer num) {
                super(null);
                xv1.f(list, "sources");
                xv1.f(list2, "sourcesBackup");
                xv1.f(list3, "tracks");
                this.sources = list;
                this.sourcesBackup = list2;
                this.tracks = list3;
                this.server = num;
            }
        }

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static abstract class SourcesResponse {

            /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
            public static final class Deserializer implements hy1 {
                @Override // defpackage.hy1
                public SourcesResponse deserialize(ky1 ky1Var, Type type, gy1 gy1Var) {
                    bz1 bz1VarH = ky1Var != null ? ky1Var.h() : null;
                    if (bz1VarH == null) {
                        bz1VarH = new bz1();
                    }
                    ky1 ky1VarQ = bz1VarH.q("sources");
                    boolean z = ky1VarQ != null ? ky1VarQ instanceof ux1 : false;
                    if (z) {
                        Object objB = new jj().b(ky1Var, Sources.class);
                        xv1.e(objB, "fromJson(...)");
                        return (SourcesResponse) objB;
                    }
                    if (z) {
                        throw new ke0();
                    }
                    Object objB2 = new jj().b(ky1Var, Sources.Encrypted.class);
                    xv1.e(objB2, "fromJson(...)");
                    return (SourcesResponse) objB2;
                }
            }

            public /* synthetic */ SourcesResponse(tp0 tp0Var) {
                this();
            }

            private SourcesResponse() {
            }
        }

        @mg1
        Object getHtml(@qv4 String str, @mk1("Referer") String str2, qj0<? super String> qj0Var);

        @mg1
        Object getScript(@qv4 String str, @me3("v") long j, qj0<? super String> qj0Var);

        @mg1
        Object getSourceEncryptedKey(@qv4 String str, qj0<? super KeysResponse> qj0Var);

        @tk1({"Accept: */*", "Accept-Language: en-US,en;q=0.5", "Connection: keep-alive", "TE: trailers", "X-Requested-With: XMLHttpRequest"})
        @mg1
        Object getSources(@qv4 String str, @me3(TranslateLanguage.INDONESIAN) String str2, @me3("_k") String str3, @mk1("referer") String str4, qj0<? super SourcesResponse> qj0Var);

        @tk1({"Accept: */*", "Accept-Language: en-US,en;q=0.5", "Connection: keep-alive", "TE: trailers", "X-Requested-With: XMLHttpRequest"})
        @mg1
        Object getSources(@qv4 String str, qj0<? super SourcesResponse> qj0Var);
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.extractors.RabbitstreamExtractor", f = "RabbitstreamExtractor.kt", l = {43, AccessibilityNodeInfoCompat.MAX_NUMBER_OF_PREFETCHED_NODES}, m = "extract$suspendImpl")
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
            return RabbitstreamExtractor.extract$suspendImpl(RabbitstreamExtractor.this, null, this);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00bb A[LOOP:0: B:31:0x00b5->B:33:0x00bb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:45:0x010e A[LOOP:2: B:44:0x010c->B:45:0x010e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static Object extract$suspendImpl(RabbitstreamExtractor rabbitstreamExtractor, String str, qj0<? super Video> qj0Var) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        AnonymousClass1 anonymousClass1;
        RabbitstreamExtractor rabbitstreamExtractor2;
        Service service;
        Service.Sources.Encrypted encrypted;
        Service.Sources sourcesDecrypt;
        ArrayList arrayList;
        Iterator<T> it;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int size;
        int i;
        if (qj0Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) qj0Var;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = rabbitstreamExtractor.new AnonymousClass1(qj0Var);
            }
        } else {
            anonymousClass1 = rabbitstreamExtractor.new AnonymousClass1(qj0Var);
        }
        Object obj = anonymousClass1.result;
        tk0 tk0Var = tk0.R;
        int i3 = anonymousClass1.label;
        if (i3 == 0) {
            o56.d(obj);
            Service serviceBuild = Service.Companion.build(rabbitstreamExtractor.getMainUrl());
            String strH0 = c24.h0(str, "/");
            String strI0 = c24.i0(strH0, "?", strH0);
            anonymousClass1.L$0 = rabbitstreamExtractor;
            anonymousClass1.L$1 = serviceBuild;
            anonymousClass1.label = 1;
            Object sources = serviceBuild.getSources(strI0, anonymousClass1);
            if (sources != tk0Var) {
                rabbitstreamExtractor2 = rabbitstreamExtractor;
                service = serviceBuild;
                obj = sources;
            }
            return tk0Var;
        }
        if (i3 == 1) {
            service = (Service) anonymousClass1.L$1;
            rabbitstreamExtractor2 = (RabbitstreamExtractor) anonymousClass1.L$0;
            o56.d(obj);
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            encrypted = (Service.Sources.Encrypted) anonymousClass1.L$0;
            o56.d(obj);
        }
        sourcesDecrypt = encrypted.decrypt(((Service.KeysResponse) obj).getRabbitstream().getKeys().getKey());
        List<Service.Sources.Source> sources2 = sourcesDecrypt.getSources();
        arrayList = new ArrayList(kc0.B(sources2, 10));
        it = sources2.iterator();
        while (it.hasNext()) {
            arrayList.add(((Service.Sources.Source) it.next()).getFile());
        }
        str2 = (String) ic0.V(arrayList);
        if (str2 == null) {
            str2 = "";
        }
        String str3 = str2;
        List<Service.Sources.Track> tracks = sourcesDecrypt.getTracks();
        arrayList2 = new ArrayList();
        for (Object obj2 : tracks) {
            if (xv1.a(((Service.Sources.Track) obj2).getKind(), "captions")) {
                arrayList2.add(obj2);
            }
        }
        arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
        size = arrayList2.size();
        i = 0;
        while (i < size) {
            Object obj3 = arrayList2.get(i);
            i++;
            Service.Sources.Track track = (Service.Sources.Track) obj3;
            arrayList3.add(new Video.Subtitle(track.getLabel(), track.getFile(), false, false, 12, null));
        }
        return new Video(str3, arrayList3, null, null, false, false, false, 124, null);
        Service.SourcesResponse sourcesResponse = (Service.SourcesResponse) obj;
        if (!(sourcesResponse instanceof Service.Sources)) {
            if (!(sourcesResponse instanceof Service.Sources.Encrypted)) {
                throw new ke0();
            }
            Service.Sources.Encrypted encrypted2 = (Service.Sources.Encrypted) sourcesResponse;
            String key = rabbitstreamExtractor2.getKey();
            anonymousClass1.L$0 = encrypted2;
            anonymousClass1.L$1 = null;
            anonymousClass1.label = 2;
            Object sourceEncryptedKey = service.getSourceEncryptedKey(key, anonymousClass1);
            if (sourceEncryptedKey != tk0Var) {
                obj = sourceEncryptedKey;
                encrypted = encrypted2;
                sourcesDecrypt = encrypted.decrypt(((Service.KeysResponse) obj).getRabbitstream().getKeys().getKey());
            }
            return tk0Var;
        }
        sourcesDecrypt = (Service.Sources) sourcesResponse;
        List<Service.Sources.Source> sources3 = sourcesDecrypt.getSources();
        arrayList = new ArrayList(kc0.B(sources3, 10));
        it = sources3.iterator();
        while (it.hasNext()) {
            arrayList.add(((Service.Sources.Source) it.next()).getFile());
        }
        str2 = (String) ic0.V(arrayList);
        if (str2 == null) {
            str2 = "";
        }
        String str4 = str2;
        List<Service.Sources.Track> tracks2 = sourcesDecrypt.getTracks();
        arrayList2 = new ArrayList();
        while (r12.hasNext()) {
            if (xv1.a(((Service.Sources.Track) obj2).getKind(), "captions")) {
                arrayList2.add(obj2);
            }
        }
        arrayList3 = new ArrayList(kc0.B(arrayList2, 10));
        size = arrayList2.size();
        i = 0;
        while (i < size) {
            Object obj4 = arrayList2.get(i);
            i++;
            Service.Sources.Track track2 = (Service.Sources.Track) obj4;
            arrayList3.add(new Video.Subtitle(track2.getLabel(), track2.getFile(), false, false, 12, null));
        }
        return new Video(str4, arrayList3, null, null, false, false, false, 124, null);
    }

    @Override // com.streamflixreborn.streamflix.extractors.Extractor
    public Object extract(String str, qj0<? super Video> qj0Var) {
        return extract$suspendImpl(this, str, qj0Var);
    }

    public String getEmbed() {
        return this.embed;
    }

    public String getKey() {
        return this.key;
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
