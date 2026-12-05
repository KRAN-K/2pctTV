package defpackage;

import android.util.Log;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import fi.iki.elonen.NanoHTTPD;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class rm1 extends NanoHTTPD {
    public static volatile rm1 h = null;
    public static volatile String i = null;
    public static volatile String j = null;
    public static volatile String k = null;
    public static volatile Long l = null;
    public static volatile boolean m = false;
    public static volatile byte[] n = null;
    public static volatile byte[] o = null;
    public static volatile String p = "en";
    public static volatile long q;
    public static volatile boolean r;
    public static volatile boolean s;
    public static volatile int t;
    public static volatile int u;
    public static volatile int v;
    public static volatile List w = j21.R;
    public String a;
    public Map b;
    public final int c;
    public final Set d;
    public final HashMap e;
    public final ArrayList f;
    public final ConcurrentHashMap g;

    public rm1() {
        super(0);
        this.a = "";
        this.b = k21.R;
        this.c = AccessibilityEventCompat.TYPE_WINDOWS_CHANGED;
        this.d = cu3.i("ftyp", "styp", "moof", "sidx", "moov", "emsg", "prft");
        this.e = new HashMap();
        this.f = new ArrayList();
        this.g = new ConcurrentHashMap();
    }

    public static NanoHTTPD.Response b(NanoHTTPD.Response.IStatus iStatus, String str, InputStream inputStream, long j2) {
        NanoHTTPD.Response responseNewFixedLengthResponse = NanoHTTPD.newFixedLengthResponse(iStatus, str, inputStream, j2);
        responseNewFixedLengthResponse.addHeader("transferMode.dlna.org", "Streaming");
        responseNewFixedLengthResponse.addHeader("contentFeatures.dlna.org", "DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000");
        responseNewFixedLengthResponse.addHeader("Access-Control-Allow-Origin", "*");
        return responseNewFixedLengthResponse;
    }

    public static NanoHTTPD.Response c(NanoHTTPD.Response.Status status, String str, String str2) {
        byte[] bytes = str2.getBytes(u80.a);
        xv1.e(bytes, "getBytes(...)");
        if (bytes.length != str2.length() && !c24.w(str, "charset", true)) {
            str = str.concat("; charset=UTF-8");
        }
        return b(status, str, new ByteArrayInputStream(bytes), bytes.length);
    }

    public static NanoHTTPD.Response d(String str) {
        return c(NanoHTTPD.Response.Status.INTERNAL_ERROR, NanoHTTPD.MIME_PLAINTEXT, str);
    }

    public static Long f(byte[] bArr) {
        int i2 = 0;
        while (true) {
            int i3 = i2 + 188;
            if (i3 > bArr.length) {
                return null;
            }
            if (bArr[i2] != 71) {
                i2++;
            } else {
                boolean z = (bArr[i2 + 1] & 64) != 0;
                int i4 = (bArr[i2 + 3] >> 4) & 3;
                if (i4 != 0 && i4 != 2) {
                    int i5 = i2 + 4;
                    if (i4 == 3) {
                        i5 += (bArr[i5] & 255) + 1;
                    }
                    if (z && i5 + 14 <= bArr.length && bArr[i5] == 0 && bArr[i5 + 1] == 0 && bArr[i5 + 2] == 1) {
                        int i6 = bArr[i5 + 3] & 255;
                        boolean z2 = (bArr[i5 + 7] & 128) != 0;
                        if (224 <= i6 && i6 < 240 && z2) {
                            return Long.valueOf(((((long) bArr[i5 + 13]) & 254) >> 1) | ((((long) bArr[i5 + 9]) & 14) << 29) | ((((long) bArr[i5 + 10]) & 255) << 22) | ((((long) bArr[i5 + 11]) & 254) << 14) | ((((long) bArr[i5 + 12]) & 255) << 7));
                        }
                    }
                }
                i2 = i3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00b0 A[PHI: r11
  0x00b0: PHI (r11v14 java.lang.Integer) = (r11v5 java.lang.Integer), (r11v18 java.lang.Integer) binds: [B:34:0x00d5, B:26:0x00ae] A[DONT_GENERATE, DONT_INLINE]] */
    public static String g(String str) {
        Integer numK;
        int iIntValue;
        String str2;
        String str3;
        Long l2;
        String str4;
        List listN = c24.N(str);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Pattern patternCompile = Pattern.compile("RESOLUTION=(\\d+)x(\\d+)");
        xv1.e(patternCompile, "compile(...)");
        Pattern patternCompile2 = Pattern.compile("BANDWIDTH=(\\d+)");
        xv1.e(patternCompile2, "compile(...)");
        Pattern patternCompile3 = Pattern.compile("(\\d{3,4})[pP][^/]*$");
        xv1.e(patternCompile3, "compile(...)");
        int i2 = 0;
        int i3 = 0;
        boolean z = false;
        while (i3 < listN.size()) {
            String str5 = (String) listN.get(i3);
            if (k24.u(str5, "#EXT-X-STREAM-INF", false)) {
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(str5);
                while (true) {
                    i3++;
                    if (i3 >= listN.size() || !(c24.J((CharSequence) listN.get(i3)) || k24.u((String) listN.get(i3), "#", false))) {
                        break;
                    }
                    arrayList4.add(listN.get(i3));
                }
                if (i3 < listN.size()) {
                    arrayList4.add(listN.get(i3));
                    i3++;
                }
                String str6 = (String) ic0.c0(arrayList4);
                if (str6 == null) {
                    str6 = "";
                }
                b92 b92VarD = t00.d(patternCompile, str5, "matcher(...)", 0, str5);
                if (b92VarD == null || (str4 = (String) ((z82) b92VarD.a()).get(2)) == null || (numK = j24.k(str4)) == null) {
                    String strJ0 = c24.j0(str6, '?');
                    b92 b92VarD2 = t00.d(patternCompile3, strJ0, "matcher(...)", 0, strJ0);
                    numK = (b92VarD2 == null || (str2 = (String) ((z82) b92VarD2.a()).get(1)) == null) ? null : j24.k(str2);
                    if (numK != null) {
                        iIntValue = numK.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = numK.intValue();
                }
                b92 b92VarD3 = t00.d(patternCompile2, str5, "matcher(...)", 0, str5);
                arrayList3.add(new vk4(Integer.valueOf(iIntValue), Long.valueOf((b92VarD3 == null || (str3 = (String) ((z82) b92VarD3.a()).get(1)) == null || (l2 = j24.l(str3)) == null) ? 0L : l2.longValue()), arrayList4));
                z = true;
            } else {
                if (z) {
                    arrayList2.add(str5);
                } else {
                    arrayList.add(str5);
                }
                i3++;
            }
        }
        if (arrayList3.size() < 2) {
            return str;
        }
        List listO0 = ic0.o0(new dx(new be2(27), 7), arrayList3);
        StringBuilder sb = new StringBuilder(str.length());
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            sb.append((String) obj);
            sb.append('\n');
        }
        Iterator it = listO0.iterator();
        while (it.hasNext()) {
            Iterator it2 = ((List) ((vk4) it.next()).T).iterator();
            while (it2.hasNext()) {
                sb.append((String) it2.next());
                sb.append('\n');
            }
        }
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            sb.append((String) obj2);
            sb.append('\n');
        }
        ArrayList arrayList5 = new ArrayList(kc0.B(listO0, 10));
        Iterator it3 = listO0.iterator();
        while (it3.hasNext()) {
            arrayList5.add(Integer.valueOf(((Number) ((vk4) it3.next()).R).intValue()));
        }
        arrayList5.toString();
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static final boolean i(String str) {
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile = Pattern.compile("VIDEO-RANGE=(PQ|HLG)", hl0.y(2));
        xv1.e(patternCompile, "compile(...)");
        xv1.f(str, "input");
        return patternCompile.matcher(str).find();
    }

    public static final Integer j(mi3 mi3Var, mi3 mi3Var2, mi3 mi3Var3, String str, String str2) {
        String str3;
        Integer numJ;
        b92 b92VarB;
        String str4;
        String str5;
        Integer numK;
        b92 b92VarB2 = mi3Var.b(str);
        if (b92VarB2 != null && (str5 = (String) ((z82) b92VarB2.a()).get(2)) != null && (numK = j24.k(str5)) != null) {
            return numK;
        }
        Integer numK2 = (str2 == null || (b92VarB = mi3Var2.b(c24.j0(str2, '?'))) == null || (str4 = (String) ((z82) b92VarB.a()).get(1)) == null) ? null : j24.k(str4);
        if (numK2 != null) {
            return numK2;
        }
        b92 b92VarB3 = mi3Var3.b(str);
        return (b92VarB3 == null || (str3 = (String) ((z82) b92VarB3.a()).get(1)) == null || (numJ = j24.j(16, str3)) == null || numJ.intValue() < 50) ? null : 2160;
    }

    public static final boolean k(boolean z, int i2, mi3 mi3Var, mi3 mi3Var2, mi3 mi3Var3, mi3 mi3Var4, String str, String str2) {
        if (z && i(str)) {
            return true;
        }
        Integer numJ = j(mi3Var2, mi3Var3, mi3Var4, str, str2);
        if (numJ == null) {
            return false;
        }
        int iIntValue = numJ.intValue();
        if (z) {
            return i2 > 0 && iIntValue != i2;
        }
        int i3 = t;
        if (i3 > 0 && iIntValue > i3 && !mi3Var.a(str)) {
            return true;
        }
        if (i2 > 0) {
            return iIntValue != i2;
        }
        int i4 = u;
        return i4 > 0 && iIntValue > i4 && !mi3Var.a(str);
    }

    public static final boolean o(byte[] bArr) {
        if (bArr.length < 12) {
            return false;
        }
        String str = new String(bArr, 4, 4, u80.d);
        return str.equals("ftyp") || str.equals("styp") || str.equals("moov") || str.equals("sidx") || str.equals("free");
    }

    public static final String s(URL url, String str, String str2) {
        String string = c24.p0(str2).toString();
        if (k24.u(string, "http", false)) {
            return string;
        }
        return k24.u(string, "/", false) ? cd2.q(url.getProtocol(), "://", url.getHost(), string) : t00.p(str, string);
    }

    public static final void t(boolean z, yh3 yh3Var, yh3 yh3Var2, yh3 yh3Var3, th3 th3Var, mi3 mi3Var, rm1 rm1Var, URL url, String str, String str2) {
        if (z) {
            String strF0 = c24.f0(str2, "#EXT-X-KEY:", "");
            b92 b92VarA = b56.a(t00.x("METHOD=([^,\\s]+)", "compile(...)", strF0, "matcher(...)"), 0, strF0);
            String str3 = b92VarA != null ? (String) ((z82) b92VarA.a()).get(1) : null;
            if (xv1.a(str3, "NONE")) {
                yh3Var.R = null;
                yh3Var2.R = null;
                yh3Var3.R = null;
            } else {
                if (!xv1.a(str3, "AES-128")) {
                    th3Var.R = true;
                    return;
                }
                th3Var.R = true;
                b92 b92VarA2 = b56.a(t00.x("IV=0x([0-9A-Fa-f]+)", "compile(...)", strF0, "matcher(...)"), 0, strF0);
                yh3Var3.R = b92VarA2 != null ? (String) ((z82) b92VarA2.a()).get(1) : null;
                b92 b92VarB = mi3Var.b(strF0);
                String str4 = b92VarB != null ? (String) ((z82) b92VarB.a()).get(1) : null;
                if (str4 != null) {
                    String strS = s(url, str, str4);
                    yh3Var2.R = strS;
                    xv1.c(strS);
                    yh3Var.R = rm1Var.e(strS);
                }
            }
        }
    }

    public static final String u(rm1 rm1Var, URL url, String str, String str2) {
        String strQ;
        String strS = s(url, str, str2);
        String strJ0 = c24.j0(strS, '?');
        int iL = c24.L(strJ0, '/', 0, 6);
        if (!c24.w(strJ0, "://", false) || iL <= c24.H(strJ0, "://", 0, false, 6) + 2) {
            strQ = null;
        } else {
            String strSubstring = strS.substring(0, iL + 1);
            xv1.e(strSubstring, "substring(...)");
            strQ = rm1Var.q(strSubstring);
        }
        if (strQ == null) {
            return t00.z("/seg?url=", URLEncoder.encode(strS, "UTF-8"));
        }
        String strSubstring2 = strS.substring(iL + 1);
        xv1.e(strSubstring2, "substring(...)");
        return sc0.g("/seg?b=", strQ, "&p=", URLEncoder.encode(strSubstring2, "UTF-8"));
    }

    public final dk3 a(String str, String str2) {
        ck3 ck3Var = new ck3();
        ck3Var.h(str);
        for (Map.Entry entry : this.b.entrySet()) {
            ck3Var.d((String) entry.getKey(), (String) entry.getValue());
        }
        if (str2 != null) {
            ck3Var.d("Range", str2);
        }
        return ck3Var.b();
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0059  */
    public final byte[] e(String str) {
        Object objA;
        byte[] bArr;
        ConcurrentHashMap concurrentHashMap = this.g;
        byte[] bArr2 = (byte[]) concurrentHashMap.get(str);
        if (bArr2 != null) {
            return bArr2;
        }
        try {
            ConcurrentHashMap concurrentHashMap2 = v04.a;
            ul3 ul3VarG = v04.c().b(a(str, null)).g();
            try {
                int i2 = ul3VarG.U;
                if (200 > i2 || i2 >= 300) {
                    ul3VarG.close();
                    return null;
                }
                wl3 wl3Var = ul3VarG.X;
                if (wl3Var == null) {
                    ul3VarG.close();
                    return null;
                }
                byte[] bArrD = wl3Var.d();
                if (bArrD.length == 16) {
                    concurrentHashMap.put(str, bArrD);
                    bArr = bArrD;
                } else {
                    bArr = null;
                }
                ul3VarG.close();
                objA = bArr;
                return (byte[]) (objA instanceof dm3 ? null : objA);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(ul3VarG, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        objA = o56.a(th3);
        return (byte[]) (objA instanceof dm3 ? null : objA);
    }

    public final String h(byte[] bArr, String str, String str2) {
        String lowerCase = c24.j0(str, '?').toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        if (!k24.m(lowerCase, ".ts", false)) {
            if (k24.m(lowerCase, ".m4s", false) || k24.m(lowerCase, ".mp4", false) || k24.m(lowerCase, ".m4v", false)) {
                return "video/mp4";
            }
            if (k24.m(lowerCase, ".aac", false)) {
                return "audio/aac";
            }
            if (k24.m(lowerCase, ".vtt", false)) {
                return "text/vtt; charset=utf-8";
            }
            if (bArr != null && bArr.length >= 8) {
                if (this.d.contains(new String(bArr, 4, 4, u80.e))) {
                    return "video/mp4";
                }
            }
            if (str2 != null && (k24.u(str2, "video/", false) || k24.u(str2, "audio/", false))) {
                return str2;
            }
            if (bArr == null || bArr.length == 0) {
                return "video/MP2T";
            }
            byte b = bArr[0];
        }
        return "video/MP2T";
    }

    public final NanoHTTPD.Response l(String str, String str2, String str3) {
        byte[] bArrE;
        if (str3 == null || (bArrE = e(str3)) == null) {
            return d("No key");
        }
        try {
            byte[] bArr = new byte[16];
            String strN0 = c24.n0(32, c24.O(32, c24.S(str2, "0x")));
            for (int i2 = 0; i2 < 16; i2++) {
                int i3 = i2 * 2;
                bArr[i2] = (byte) ((Character.digit(strN0.charAt(i3), 16) << 4) + Character.digit(strN0.charAt(i3 + 1), 16));
            }
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(2, new SecretKeySpec(bArrE, "AES"), new IvParameterSpec(bArr));
            ConcurrentHashMap concurrentHashMap = v04.a;
            ul3 ul3VarG = v04.c().b(a(str, null)).g();
            int i4 = ul3VarG.U;
            wl3 wl3Var = ul3VarG.X;
            if (200 <= i4 && i4 < 300 && wl3Var != null) {
                NanoHTTPD.Response responseNewChunkedResponse = NanoHTTPD.newChunkedResponse(NanoHTTPD.Response.Status.OK, k24.m(c24.j0(str, '?'), ".m4s", false) ? "video/mp4" : "video/MP2T", new CipherInputStream(wl3Var.a(), cipher));
                responseNewChunkedResponse.addHeader("transferMode.dlna.org", "Streaming");
                responseNewChunkedResponse.addHeader("contentFeatures.dlna.org", "DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000");
                responseNewChunkedResponse.addHeader("Access-Control-Allow-Origin", "*");
                return responseNewChunkedResponse;
            }
            c24.m0(48, c24.g0(str, '/'));
            ul3VarG.close();
            return d("Upstream " + i4);
        } catch (Exception e) {
            Log.e("HlsProxyServer", "decrypt failed: " + e.getMessage());
            return d("decrypt");
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final NanoHTTPD.Response m(String str, String str2, boolean z) {
        String str3;
        long j2;
        Object objA;
        NanoHTTPD.Response responseNewChunkedResponse;
        try {
            ConcurrentHashMap concurrentHashMap = v04.a;
            ul3 ul3VarG = v04.c().b(a(str, str2)).g();
            int i2 = ul3VarG.U;
            wl3 wl3Var = ul3VarG.X;
            if (!c24.w(str, ".ts", false) && !c24.w(str, ".m4s", false) && !c24.w(str, ".mp4", false) && !c24.w(str, "key", true)) {
                long jF = wl3Var != null ? wl3Var.f() : -1L;
                if (1 <= jF) {
                    int i3 = (jF > 65L ? 1 : (jF == 65L ? 0 : -1));
                }
            }
            c24.m0(48, c24.g0(str, '/'));
            if ((i2 != 200 && i2 != 206) || wl3Var == null) {
                ul3VarG.close();
                return d("Upstream " + i2);
            }
            tj2 tj2VarK = wl3Var.k();
            String str4 = tj2VarK != null ? tj2VarK.a : null;
            try {
                byte[] bArr = new byte[8];
                cg3 cg3VarPeek = wl3Var.n().peek();
                j2 = 0;
                try {
                    hx hxVar = cg3VarPeek.S;
                    str3 = str4;
                    try {
                        try {
                            cg3VarPeek.O(8);
                            hxVar.J(bArr);
                            objA = bArr;
                        } catch (EOFException e) {
                            int i4 = 0;
                            while (true) {
                                long j3 = hxVar.S;
                                if (j3 <= 0) {
                                    throw e;
                                }
                                int i5 = hxVar.read(bArr, i4, (int) j3);
                                if (i5 == -1) {
                                    throw new AssertionError();
                                }
                                i4 += i5;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        objA = o56.a(th);
                    }
                } catch (Throwable th2) {
                    th = th2;
                    str3 = str4;
                }
            } catch (Throwable th3) {
                th = th3;
                str3 = str4;
                j2 = 0;
            }
            boolean z2 = objA instanceof dm3;
            Object obj = objA;
            if (z2) {
                obj = null;
            }
            byte[] bArr2 = (byte[]) obj;
            if (bArr2 != null && new String(bArr2, 0, 7, u80.e).equals("#EXTM3U")) {
                ul3VarG.close();
                c24.m0(48, c24.g0(str, '/'));
                return p(str, z);
            }
            String str5 = str3;
            String strH = h(bArr2, str, str5);
            if (str5 != null) {
                strH.equals(str5);
            }
            long jF2 = wl3Var.f();
            NanoHTTPD.Response.Status status = i2 == 206 ? NanoHTTPD.Response.Status.PARTIAL_CONTENT : NanoHTTPD.Response.Status.OK;
            if (jF2 > j2) {
                responseNewChunkedResponse = b(status, strH, wl3Var.a(), jF2);
            } else {
                responseNewChunkedResponse = NanoHTTPD.newChunkedResponse(status, strH, wl3Var.a());
                responseNewChunkedResponse.addHeader("transferMode.dlna.org", "Streaming");
                responseNewChunkedResponse.addHeader("contentFeatures.dlna.org", "DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000");
                responseNewChunkedResponse.addHeader("Access-Control-Allow-Origin", "*");
            }
            String strD = ul3VarG.W.d("Content-Range");
            String str6 = strD == null ? null : strD;
            if (str6 != null) {
                responseNewChunkedResponse.addHeader("Content-Range", str6);
            }
            responseNewChunkedResponse.addHeader("Accept-Ranges", "bytes");
            return responseNewChunkedResponse;
        } catch (Exception e2) {
            Log.e("HlsProxyServer", "Direct stream connection failed: " + e2.getMessage());
            String message = e2.getMessage();
            if (message == null) {
                message = "Error";
            }
            return d(message);
        }
    }

    public final NanoHTTPD.Response n(String str, String str2, String str3) {
        Object objA;
        Object objA2;
        wl3 wl3Var;
        byte[] bArr = null;
        bArr = null;
        try {
            ConcurrentHashMap concurrentHashMap = v04.a;
            ul3 ul3VarG = v04.c().b(a(str, null)).g();
            try {
                int i2 = ul3VarG.U;
                byte[] bArrD = (200 > i2 || i2 >= 300 || (wl3Var = ul3VarG.X) == null) ? null : wl3Var.d();
                ul3VarG.close();
                objA = bArrD;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    s66.a(ul3VarG, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            objA = o56.a(th3);
        }
        boolean z = objA instanceof dm3;
        Object obj = objA;
        if (z) {
            obj = null;
        }
        byte[] bArr2 = (byte[]) obj;
        if (bArr2 == null) {
            return d("init fetch failed");
        }
        if (!o(bArr2)) {
            byte[] bArrE = str3 != null ? e(str3) : null;
            if (bArrE != null && str2 != null) {
                try {
                    byte[] bArr3 = new byte[16];
                    String strN0 = c24.n0(32, c24.O(32, c24.S(str2, "0x")));
                    for (int i3 = 0; i3 < 16; i3++) {
                        int i4 = i3 * 2;
                        bArr3[i3] = (byte) ((Character.digit(strN0.charAt(i4), 16) << 4) + Character.digit(strN0.charAt(i4 + 1), 16));
                    }
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(2, new SecretKeySpec(bArrE, "AES"), new IvParameterSpec(bArr3));
                    objA2 = cipher.doFinal(bArr2);
                } catch (Throwable th4) {
                    objA2 = o56.a(th4);
                }
                bArr = (byte[]) (objA2 instanceof dm3 ? null : objA2);
            }
            if (bArr != null && o(bArr)) {
                bArr2 = bArr;
            }
        }
        return b(NanoHTTPD.Response.Status.OK, "video/mp4", new ByteArrayInputStream(bArr2), bArr2.length);
    }

    /* JADX WARN: Code duplicated, block: B:128:0x026f  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:145:0x02e4  */
    /* JADX WARN: Code duplicated, block: B:148:0x0307  */
    /* JADX WARN: Code duplicated, block: B:241:0x0502  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v9 */
    public final NanoHTTPD.Response p(String str, boolean z) {
        nm1 nm1Var;
        byte[] bArr;
        String str2;
        String str3;
        String str4;
        rm1 rm1Var;
        String str5;
        String str6;
        b92 b92VarA;
        int i2;
        Integer num;
        mi3 mi3Var;
        mi3 mi3Var2;
        int i3;
        String str7;
        int i4;
        boolean z2;
        Object next;
        mi3 mi3Var3;
        String str8;
        String str9;
        mi3 mi3Var4;
        mi3 mi3Var5;
        int i5;
        Object next2;
        mi3 mi3Var6;
        String str10;
        Integer numJ;
        b92 b92VarA2;
        b92 b92VarA3;
        b92 b92VarA4;
        int iIntValue;
        Integer numJ2;
        wl3 wl3Var;
        tj2 tj2VarK;
        int iY = hl0.y(2);
        String message = null;
        int i6 = 0;
        while (true) {
            if (i6 >= 3) {
                Log.e("HlsProxyServer", "Fetch error for " + str + ": " + ((Object) message));
                nm1Var = new nm1(-1, null, null);
                break;
            }
            try {
                try {
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    ul3 ul3VarG = v04.c().b(a(str, null)).g();
                    try {
                        int i7 = ul3VarG.U;
                        wl3 wl3Var2 = ul3VarG.X;
                        String str11 = (wl3Var2 == null || (tj2VarK = wl3Var2.k()) == null) ? null : tj2VarK.a;
                        byte[] bArrD = (200 > i7 || i7 >= 300 || (wl3Var = ul3VarG.X) == null) ? null : wl3Var.d();
                        if (200 <= i7 && i7 < 300 && bArrD != null) {
                            nm1Var = new nm1(i7, str11, bArrD);
                            ul3VarG.close();
                            break;
                        }
                        message = "HTTP " + i7;
                        ul3VarG.close();
                        i6++;
                        Thread.sleep(((long) i6) * 250);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Exception e) {
                    message = e.getMessage();
                }
                Thread.sleep(((long) i6) * 250);
            } catch (InterruptedException unused) {
            }
            message = e.getMessage();
            i6++;
        }
        int i8 = nm1Var.a;
        if (i8 != 200 || (bArr = nm1Var.b) == null) {
            return d("Upstream " + i8);
        }
        if (bArr.length <= this.c) {
            int iMin = Math.min(bArr.length, 16);
            Charset charset = u80.a;
            String strU0 = c24.u0(new String(bArr, 0, iMin, charset), 65279, ' ', '\r', '\n');
            String str12 = "#EXTM3U";
            if (k24.u(strU0, "#EXTM3U", false)) {
                String str13 = new String(nm1Var.b, charset);
                String str14 = "TYPE=AUDIO";
                String str15 = "replaceAll(...)";
                if (c24.w(str13, "#EXT-X-STREAM-INF", false)) {
                    List listN = c24.N(str13);
                    String str16 = null;
                    ni3 ni3Var = ni3.IGNORE_CASE;
                    mi3 mi3Var7 = new mi3("CODECS=\"[^\"]*(hvc1|hev1|dvh1|dvhe)", ni3Var);
                    mi3 mi3Var8 = new mi3("RESOLUTION=(\\d+)x(\\d+)", ni3Var);
                    mi3 mi3Var9 = new mi3("(\\d{3,4})[pP][^/]*$");
                    mi3 mi3Var10 = new mi3("avc1\\.[0-9a-fA-F]{4}([0-9a-fA-F]{2})");
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listN) {
                        String str17 = str12;
                        String str18 = str15;
                        if (k24.u((String) obj, "#EXT-X-STREAM-INF", false)) {
                            arrayList.add(obj);
                        }
                        str12 = str17;
                        str15 = str18;
                    }
                    str2 = str12;
                    String str19 = str15;
                    if (arrayList.isEmpty()) {
                        i2 = 0;
                    } else {
                        int size = arrayList.size();
                        i2 = 0;
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj2 = arrayList.get(i9);
                            i9++;
                            if (!i((String) obj2) && (i2 = i2 + 1) < 0) {
                                jc0.z();
                                throw null;
                            }
                        }
                    }
                    boolean z3 = 1 <= i2 && i2 < arrayList.size();
                    if (z3) {
                        arrayList.size();
                    }
                    int i10 = v;
                    Integer numValueOf = Integer.valueOf(i10);
                    if (i10 <= 0 || listN.isEmpty()) {
                        num = null;
                    } else {
                        Iterator it = listN.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String str20 = (String) it.next();
                                Integer num2 = numValueOf;
                                if (!k24.u(str20, "#EXT-X-STREAM-INF", false) || (numJ2 = j(mi3Var8, mi3Var9, mi3Var10, str20, str16)) == null || numJ2.intValue() != i10 || (z3 && i(str20))) {
                                    numValueOf = num2;
                                    str16 = null;
                                } else {
                                    num = num2;
                                }
                            } else {
                                num = null;
                            }
                        }
                    }
                    int iIntValue2 = num != null ? num.intValue() : 0;
                    ArrayList arrayList2 = new ArrayList();
                    mi3 mi3Var11 = mi3Var9;
                    int i11 = 0;
                    int i12 = 0;
                    int i13 = 0;
                    while (true) {
                        mi3Var = mi3Var10;
                        mi3Var2 = mi3Var8;
                        if (i11 >= listN.size()) {
                            break;
                        }
                        String str21 = str14;
                        if (k24.u((String) listN.get(i11), "#EXT-X-STREAM-INF", false)) {
                            int i14 = i12 + 1;
                            Iterator it2 = ic0.P(listN, i11 + 1).iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    i5 = i14;
                                    next2 = null;
                                    break;
                                }
                                next2 = it2.next();
                                Iterator it3 = it2;
                                String str22 = (String) next2;
                                i5 = i14;
                                if (!c24.J(str22) && !k24.u(str22, "#", false)) {
                                    break;
                                }
                                it2 = it3;
                                i14 = i5;
                            }
                            String str23 = (String) next2;
                            if (mi3Var7.a((CharSequence) listN.get(i11))) {
                                mi3Var4 = mi3Var2;
                                mi3Var5 = mi3Var11;
                                mi3Var6 = mi3Var;
                                str10 = str23;
                            } else {
                                mi3Var4 = mi3Var2;
                                mi3Var5 = mi3Var11;
                                mi3Var6 = mi3Var;
                                str10 = str23;
                                if (k(z3, iIntValue2, mi3Var7, mi3Var2, mi3Var11, mi3Var, (String) listN.get(i11), str23)) {
                                }
                                int i15 = i13;
                                numJ = j(mi3Var4, mi3Var5, mi3Var6, (String) listN.get(i11), str10);
                                if (numJ != null) {
                                    iIntValue = numJ.intValue();
                                    if (!mi3Var7.a((CharSequence) listN.get(i11)) && ((!z3 || !i((String) listN.get(i11))) && (z3 || t <= 0 || iIntValue <= t))) {
                                        arrayList2.add(Integer.valueOf(iIntValue));
                                    }
                                }
                                Pattern patternCompile = Pattern.compile("RESOLUTION=[^,]*");
                                xv1.e(patternCompile, "compile(...)");
                                CharSequence charSequence = (CharSequence) listN.get(i11);
                                xv1.f(charSequence, "input");
                                Matcher matcher = patternCompile.matcher(charSequence);
                                xv1.e(matcher, "matcher(...)");
                                b92VarA2 = b56.a(matcher, 0, charSequence);
                                if (b92VarA2 != null) {
                                    b92VarA2.c();
                                }
                                Pattern patternCompile2 = Pattern.compile("CODECS=\"[^\"]*\"");
                                xv1.e(patternCompile2, "compile(...)");
                                CharSequence charSequence2 = (CharSequence) listN.get(i11);
                                xv1.f(charSequence2, "input");
                                Matcher matcher2 = patternCompile2.matcher(charSequence2);
                                xv1.e(matcher2, "matcher(...)");
                                b92VarA3 = b56.a(matcher2, 0, charSequence2);
                                if (b92VarA3 != null) {
                                    b92VarA3.c();
                                }
                                Pattern patternCompile3 = Pattern.compile("VIDEO-RANGE=[^,]*");
                                xv1.e(patternCompile3, "compile(...)");
                                CharSequence charSequence3 = (CharSequence) listN.get(i11);
                                xv1.f(charSequence3, "input");
                                Matcher matcher3 = patternCompile3.matcher(charSequence3);
                                xv1.e(matcher3, "matcher(...)");
                                b92VarA4 = b56.a(matcher3, 0, charSequence3);
                                if (b92VarA4 != null) {
                                    b92VarA4.c();
                                }
                                mi3Var = mi3Var6;
                                i13 = i15;
                                i12 = i5;
                            }
                            i13++;
                            int i16 = i13;
                            numJ = j(mi3Var4, mi3Var5, mi3Var6, (String) listN.get(i11), str10);
                            if (numJ != null) {
                                iIntValue = numJ.intValue();
                                if (!mi3Var7.a((CharSequence) listN.get(i11))) {
                                    arrayList2.add(Integer.valueOf(iIntValue));
                                }
                            }
                            Pattern patternCompile4 = Pattern.compile("RESOLUTION=[^,]*");
                            xv1.e(patternCompile4, "compile(...)");
                            CharSequence charSequence4 = (CharSequence) listN.get(i11);
                            xv1.f(charSequence4, "input");
                            Matcher matcher4 = patternCompile4.matcher(charSequence4);
                            xv1.e(matcher4, "matcher(...)");
                            b92VarA2 = b56.a(matcher4, 0, charSequence4);
                            if (b92VarA2 != null) {
                                b92VarA2.c();
                            }
                            Pattern patternCompile5 = Pattern.compile("CODECS=\"[^\"]*\"");
                            xv1.e(patternCompile5, "compile(...)");
                            CharSequence charSequence5 = (CharSequence) listN.get(i11);
                            xv1.f(charSequence5, "input");
                            Matcher matcher5 = patternCompile5.matcher(charSequence5);
                            xv1.e(matcher5, "matcher(...)");
                            b92VarA3 = b56.a(matcher5, 0, charSequence5);
                            if (b92VarA3 != null) {
                                b92VarA3.c();
                            }
                            Pattern patternCompile6 = Pattern.compile("VIDEO-RANGE=[^,]*");
                            xv1.e(patternCompile6, "compile(...)");
                            CharSequence charSequence6 = (CharSequence) listN.get(i11);
                            xv1.f(charSequence6, "input");
                            Matcher matcher6 = patternCompile6.matcher(charSequence6);
                            xv1.e(matcher6, "matcher(...)");
                            b92VarA4 = b56.a(matcher6, 0, charSequence6);
                            if (b92VarA4 != null) {
                                b92VarA4.c();
                            }
                            mi3Var = mi3Var6;
                            i13 = i16;
                            i12 = i5;
                        } else {
                            mi3Var4 = mi3Var2;
                            mi3Var5 = mi3Var11;
                        }
                        i11++;
                        mi3Var11 = mi3Var5;
                        mi3Var8 = mi3Var4;
                        arrayList2 = arrayList2;
                        mi3Var10 = mi3Var;
                        str14 = str21;
                    }
                    ArrayList arrayList3 = arrayList2;
                    String str24 = str14;
                    if (!arrayList3.isEmpty()) {
                        w = ic0.o0(dp2.T, ic0.O(arrayList3));
                    }
                    Objects.toString(w);
                    String str25 = "#EXT-X-I-FRAME-STREAM-INF";
                    if (listN.isEmpty()) {
                        i3 = 0;
                    } else {
                        Iterator it4 = listN.iterator();
                        int i17 = 0;
                        while (it4.hasNext()) {
                            Iterator it5 = it4;
                            int i18 = i17;
                            if (k24.u((String) it4.next(), "#EXT-X-I-FRAME-STREAM-INF", false)) {
                                i17 = i18 + 1;
                                if (i17 < 0) {
                                    jc0.z();
                                    throw null;
                                }
                            } else {
                                i17 = i18;
                            }
                            it4 = it5;
                        }
                        i3 = i17;
                    }
                    if (i13 == 0 && i3 == 0) {
                        str13 = g(str13);
                    } else if (i13 >= i12 && i3 == 0) {
                        str13 = g(str13);
                    } else {
                        StringBuilder sb = new StringBuilder(str13.length());
                        int i19 = 0;
                        while (i19 < listN.size()) {
                            String string = (String) listN.get(i19);
                            int i20 = i19;
                            if (k24.u(string, str25, false)) {
                                i19 = i20 + 1;
                            } else {
                                int i21 = i20 + 1;
                                Iterator it6 = ic0.P(listN, i21).iterator();
                                while (true) {
                                    if (!it6.hasNext()) {
                                        str7 = str25;
                                        i4 = i21;
                                        z2 = false;
                                        next = null;
                                        break;
                                    }
                                    next = it6.next();
                                    str7 = str25;
                                    String str26 = (String) next;
                                    i4 = i21;
                                    z2 = false;
                                    if (!c24.J(str26) && !k24.u(str26, "#", false)) {
                                        break;
                                    }
                                    i21 = i4;
                                    str25 = str7;
                                }
                                String str27 = (String) next;
                                if (!k24.u(string, "#EXT-X-STREAM-INF", z2) || i13 >= i12) {
                                    mi3Var3 = mi3Var7;
                                } else {
                                    mi3Var3 = mi3Var7;
                                    if (mi3Var7.a(string) || k(z3, iIntValue2, mi3Var3, mi3Var2, mi3Var11, mi3Var, string, str27)) {
                                        int i22 = i4;
                                        while (i22 < listN.size() && (c24.J((CharSequence) listN.get(i22)) || k24.u((String) listN.get(i22), "#", false))) {
                                            i22++;
                                        }
                                        i19 = i22 + 1;
                                        mi3Var7 = mi3Var3;
                                    }
                                    str25 = str7;
                                }
                                k24.u(string, "#EXT-X-STREAM-INF", false);
                                if (k24.u(string, "#EXT-X-STREAM-INF", false)) {
                                    ni3 ni3Var2 = ni3.IGNORE_CASE;
                                    Pattern patternCompile7 = Pattern.compile("VIDEO-RANGE=(PQ|HLG)", iY);
                                    xv1.e(patternCompile7, "compile(...)");
                                    Matcher matcher7 = patternCompile7.matcher(string);
                                    xv1.e(matcher7, "matcher(...)");
                                    b92 b92VarA5 = b56.a(matcher7, 0, string);
                                    if (b92VarA5 != null) {
                                        Pattern patternCompile8 = Pattern.compile("CODECS=\"[^\"]*avc1", iY);
                                        xv1.e(patternCompile8, "compile(...)");
                                        if (patternCompile8.matcher(string).find()) {
                                            Object obj3 = ((z82) b92VarA5.a()).get(1);
                                            b92 b92VarA6 = b56.a(t00.x("RESOLUTION=[^,]*", "compile(...)", string, "matcher(...)"), 0, string);
                                            if (b92VarA6 != null) {
                                                b92VarA6.c();
                                            }
                                            Objects.toString(obj3);
                                            mv1 mv1VarB = b92VarA5.b();
                                            xv1.f(mv1VarB, "range");
                                            string = c24.V(string, mv1VarB.R, mv1VarB.S + 1, "VIDEO-RANGE=SDR").toString();
                                        }
                                    }
                                }
                                sb.append(string);
                                sb.append('\n');
                                mi3Var7 = mi3Var3;
                                i19 = i4;
                                str25 = str7;
                            }
                        }
                        String string2 = sb.toString();
                        xv1.e(string2, "toString(...)");
                        str13 = g(string2);
                    }
                    List listN2 = c24.N(str13);
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj4 : listN2) {
                        String str28 = (String) obj4;
                        if (k24.u(str28, "#EXT-X-MEDIA:", false)) {
                            str9 = str24;
                            if (c24.w(str28, str9, false)) {
                                arrayList4.add(obj4);
                            }
                        } else {
                            str9 = str24;
                        }
                        str24 = str9;
                    }
                    str3 = str24;
                    if (arrayList4.size() < 2) {
                        str4 = str19;
                        break;
                    }
                    fq fqVar = fq.s0;
                    if (arrayList4.isEmpty()) {
                        str4 = str19;
                        break;
                    }
                    int size2 = arrayList4.size();
                    int i23 = 0;
                    while (true) {
                        if (i23 < size2) {
                            Object obj5 = arrayList4.get(i23);
                            i23++;
                            if (((Boolean) fqVar.invoke(obj5)).booleanValue()) {
                                ArrayList arrayList5 = new ArrayList();
                                int size3 = arrayList4.size();
                                int i24 = 0;
                                while (i24 < size3) {
                                    Object obj6 = arrayList4.get(i24);
                                    i24++;
                                    List list = listN2;
                                    if (c24.w((String) obj6, "DEFAULT=YES", false)) {
                                        arrayList5.add(obj6);
                                    }
                                    listN2 = list;
                                }
                                List<String> list2 = listN2;
                                if (!arrayList5.isEmpty()) {
                                    int size4 = arrayList5.size();
                                    int i25 = 0;
                                    while (true) {
                                        if (i25 < size4) {
                                            Object obj7 = arrayList5.get(i25);
                                            i25++;
                                            if (((Boolean) fqVar.invoke(obj7)).booleanValue()) {
                                            }
                                        }
                                    }
                                }
                                StringBuilder sb2 = new StringBuilder(str13.length());
                                for (String strReplaceAll : list2) {
                                    if (k24.u(strReplaceAll, "#EXT-X-MEDIA:", false) && c24.w(strReplaceAll, str3, false)) {
                                        boolean zBooleanValue = ((Boolean) fqVar.invoke(strReplaceAll)).booleanValue();
                                        Pattern patternCompile9 = Pattern.compile("DEFAULT=(YES|NO)");
                                        xv1.e(patternCompile9, "compile(...)");
                                        String strReplaceAll2 = patternCompile9.matcher(strReplaceAll).replaceAll(zBooleanValue ? "DEFAULT=YES" : "DEFAULT=NO");
                                        str8 = str19;
                                        xv1.e(strReplaceAll2, str8);
                                        Pattern patternCompile10 = Pattern.compile("AUTOSELECT=(YES|NO)");
                                        xv1.e(patternCompile10, "compile(...)");
                                        strReplaceAll = patternCompile10.matcher(strReplaceAll2).replaceAll(zBooleanValue ? "AUTOSELECT=YES" : "AUTOSELECT=NO");
                                        xv1.e(strReplaceAll, str8);
                                    } else {
                                        str8 = str19;
                                    }
                                    sb2.append(strReplaceAll);
                                    sb2.append('\n');
                                    str19 = str8;
                                }
                                str4 = str19;
                                str13 = sb2.toString();
                                xv1.e(str13, "toString(...)");
                                break;
                            }
                        }
                        str4 = str19;
                        break;
                    }
                } else {
                    str2 = "#EXTM3U";
                    str3 = "TYPE=AUDIO";
                    str4 = "replaceAll(...)";
                }
                boolean zW = c24.w(str13, "#EXT-X-STREAM-INF", false);
                boolean z4 = !zW && c24.w(str13, "#EXTINF", false);
                if (z && r) {
                    byte[] bArr2 = n;
                }
                ?? r10 = 0;
                m = c24.w(str13, "#EXT-X-MAP", false) || c24.w(str13, ".m4s", false) || c24.w(str13, ".mp4", false);
                if (zW) {
                    s = c24.w(str13, str3, false);
                    List<String> listO = as3.o(as3.k(t00.c("CODECS=\"([^\"]*)\"", str13), om1.R));
                    if (!listO.isEmpty()) {
                        for (String str29 : listO) {
                            if (c24.w(str29, "hvc", true) || c24.w(str29, "hev", true)) {
                                break;
                            }
                        }
                    }
                    r10 = 0;
                    c24.w(str13, "#EXT-X-KEY", false);
                    listO.toString();
                }
                if (z4 && c24.w(str13, "#EXT-X-KEY", r10) && (b92VarA = b56.a(t00.x("#EXT-X-KEY:METHOD=([^,\\s]+)", "compile(...)", str13, "matcher(...)"), r10, str13)) != null) {
                }
                if (!r && zW && c24.w(str13, "TYPE=SUBTITLES", false)) {
                    StringBuilder sb3 = new StringBuilder(str13.length());
                    int i26 = 0;
                    for (String strR : c24.N(str13)) {
                        if (k24.u(strR, "#EXT-X-MEDIA:", false) && c24.w(strR, "TYPE=SUBTITLES", false)) {
                            i26++;
                        } else {
                            if (k24.u(strR, "#EXT-X-STREAM-INF", false)) {
                                strR = cd2.r(",?SUBTITLES=\"[^\"]*\"", "compile(...)", strR, "", str4);
                            }
                            sb3.append(strR);
                            sb3.append('\n');
                        }
                    }
                    if (i26 > 0) {
                        str13 = sb3.toString();
                        xv1.e(str13, "toString(...)");
                    }
                }
                String str30 = str13;
                if (z && r && n != null && (zW || z4)) {
                    try {
                        String str31 = "#EXT-X-MEDIA:TYPE=SUBTITLES,GROUP-ID=\"cbsubs\",NAME=\"Subtitles\",DEFAULT=YES,AUTOSELECT=YES,FORCED=YES,LANGUAGE=\"" + p + "\",URI=\"/subs.m3u8\"";
                        if (z4) {
                            return c(NanoHTTPD.Response.Status.OK, "application/vnd.apple.mpegurl", "#EXTM3U\n#EXT-X-VERSION:3\n" + str31 + "\n#EXT-X-STREAM-INF:BANDWIDTH=4000000,SUBTITLES=\"cbsubs\"\n/variant.m3u8\n");
                        }
                        StringBuilder sb4 = new StringBuilder();
                        Iterator it7 = c24.N(str30).iterator();
                        boolean z5 = false;
                        while (it7.hasNext()) {
                            boolean z6 = false;
                            String strS0 = c24.s0((String) it7.next(), '\r');
                            if (z5) {
                                str6 = str2;
                            } else {
                                str6 = str2;
                                if (k24.u(strS0, str6, false)) {
                                    sb4.append(strS0);
                                    sb4.append('\n');
                                    sb4.append(str31);
                                    sb4.append('\n');
                                    str2 = str6;
                                    z5 = true;
                                } else {
                                    z6 = false;
                                }
                            }
                            if (!k24.u(strS0, "#EXT-X-MEDIA:", z6) || !c24.w(strS0, "TYPE=SUBTITLES", z6)) {
                                if (k24.u(strS0, "#EXT-X-STREAM-INF", z6)) {
                                    if (c24.w(strS0, "SUBTITLES=", z6)) {
                                        Pattern patternCompile11 = Pattern.compile("SUBTITLES=\"[^\"]*\"");
                                        xv1.e(patternCompile11, "compile(...)");
                                        strS0 = patternCompile11.matcher(strS0).replaceAll("SUBTITLES=\"cbsubs\"");
                                        xv1.e(strS0, str4);
                                    } else {
                                        strS0 = strS0 + ",SUBTITLES=\"cbsubs\"";
                                    }
                                }
                                sb4.append(strS0);
                                sb4.append('\n');
                            }
                            str2 = str6;
                        }
                        String string3 = sb4.toString();
                        xv1.e(string3, "toString(...)");
                        rm1Var = this;
                        str5 = str;
                        try {
                            return rm1Var.r(string3, str5);
                        } catch (Throwable th3) {
                            th = th3;
                            Throwable thA = em3.a(o56.a(th));
                            if (thA != null) {
                                thA.getMessage();
                            }
                            return rm1Var.r(str30, str5);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        rm1Var = this;
                        str5 = str;
                    }
                } else {
                    rm1Var = this;
                    str5 = str;
                }
                return rm1Var.r(str30, str5);
            }
        }
        int length = nm1Var.b.length;
        c24.m0(48, c24.g0(str, '/'));
        byte[] bArr3 = nm1Var.b;
        byte[] bArrCopyOf = Arrays.copyOf(bArr3, Math.min(bArr3.length, 8));
        xv1.e(bArrCopyOf, "copyOf(...)");
        return b(NanoHTTPD.Response.Status.OK, h(bArrCopyOf, str, nm1Var.c), new ByteArrayInputStream(nm1Var.b), nm1Var.b.length);
    }

    public final String q(String str) {
        String strValueOf;
        synchronized (this.e) {
            strValueOf = (String) this.e.get(str);
            if (strValueOf == null) {
                if (this.f.size() >= 2048) {
                    strValueOf = null;
                } else {
                    strValueOf = String.valueOf(this.f.size());
                    this.f.add(str);
                    this.e.put(str, strValueOf);
                }
            }
        }
        return strValueOf;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0100  */
    /* JADX WARN: Code duplicated, block: B:38:0x011f  */
    /* JADX WARN: Code duplicated, block: B:42:0x0150  */
    /* JADX WARN: Code duplicated, block: B:44:0x0158  */
    /* JADX WARN: Code duplicated, block: B:46:0x0161  */
    /* JADX WARN: Code duplicated, block: B:47:0x0174  */
    /* JADX WARN: Code duplicated, block: B:50:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:69:0x0204  */
    /* JADX WARN: Code duplicated, block: B:71:0x0210  */
    /* JADX WARN: Code duplicated, block: B:76:0x01b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0139 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x010a A[SYNTHETIC] */
    public final NanoHTTPD.Response r(String str, String str2) {
        yh3 yh3Var;
        yh3 yh3Var2;
        rm1 rm1Var;
        boolean z;
        String strZ;
        String str3;
        mi3 mi3Var;
        String strConcat;
        mi3 mi3Var2;
        xh3 xh3Var;
        String str4;
        yh3 yh3Var3;
        Object objA;
        String strU;
        String strO;
        String strQ;
        int i2;
        String str5;
        Long l2;
        URL url = new URL(str2);
        String strConcat2 = c24.l0(str2, "/").concat("/");
        mi3 mi3Var3 = new mi3("URI=\"([^\"]+)\"");
        boolean z2 = false;
        boolean zW = c24.w(str, "#EXTINF", false);
        xh3 xh3Var2 = new xh3();
        b92 b92VarA = b56.a(t00.x("#EXT-X-MEDIA-SEQUENCE:(\\d+)", "compile(...)", str, "matcher(...)"), 0, str);
        int i3 = 1;
        xh3Var2.R = (b92VarA == null || (str5 = (String) ((z82) b92VarA.a()).get(1)) == null || (l2 = j24.l(str5)) == null) ? 0L : l2.longValue();
        yh3 yh3Var4 = new yh3();
        yh3 yh3Var5 = new yh3();
        yh3 yh3Var6 = new yh3();
        th3 th3Var = new th3();
        b92 b92VarA2 = b56.a(t00.x("#EXT-X-KEY:[^\\n]+", "compile(...)", str, "matcher(...)"), 0, str);
        if (b92VarA2 != null) {
            String strC = b92VarA2.c();
            yh3Var2 = yh3Var5;
            yh3Var = yh3Var6;
            rm1Var = this;
            t(zW, yh3Var4, yh3Var, yh3Var2, th3Var, mi3Var3, rm1Var, url, strConcat2, strC);
        } else {
            yh3Var = yh3Var6;
            yh3Var2 = yh3Var5;
            rm1Var = this;
        }
        StringBuilder sb = new StringBuilder(str.length() + 256);
        xj4 xj4VarM = c24.M(str);
        Iterator it = xj4VarM.a.iterator();
        while (it.hasNext()) {
            boolean z3 = z2;
            String str6 = (String) xj4VarM.b.invoke(it.next());
            char[] cArr = new char[i3];
            cArr[z3 ? 1 : 0] = '\r';
            String strS0 = c24.s0(str6, cArr);
            String str7 = (String) yh3Var.R;
            if (str7 != null) {
                String strQ2 = rm1Var.q(str7);
                z = zW;
                if (strQ2 == null || (strZ = "&ki=".concat(strQ2)) == null) {
                    strZ = t00.z("&k=", URLEncoder.encode(str7, "UTF-8"));
                }
                if (strZ == null) {
                }
                str3 = strZ;
                if (c24.J(strS0)) {
                    sb.append(strS0);
                    sb.append('\n');
                    z2 = z3 ? 1 : 0;
                    zW = z;
                } else if (k24.u(strS0, "#EXT-X-KEY", z3)) {
                    boolean z4 = z;
                    xh3 xh3Var3 = xh3Var2;
                    t(z4, yh3Var4, yh3Var, yh3Var2, th3Var, mi3Var3, rm1Var, url, strConcat2, strS0);
                    yh3 yh3Var7 = yh3Var;
                    th3 th3Var2 = th3Var;
                    mi3Var = mi3Var3;
                    if (yh3Var4.R == null) {
                        sb.append(mi3Var.f(strS0, new qm1(rm1Var, url, strConcat2)));
                        sb.append('\n');
                    }
                    mi3Var3 = mi3Var;
                    xh3Var2 = xh3Var3;
                    zW = z4;
                    yh3Var = yh3Var7;
                    th3Var = th3Var2;
                    z2 = false;
                } else {
                    strConcat = strS0;
                    yh3 yh3Var8 = yh3Var;
                    th3Var = th3Var;
                    mi3Var2 = mi3Var3;
                    boolean z5 = z;
                    xh3Var = xh3Var2;
                    if (k24.u(strConcat, "#", false)) {
                        if (k24.u(strConcat, "#EXT-X-STREAM-INF:", false)) {
                            i2 = 1;
                            if (!c24.w(strConcat, "BANDWIDTH=", true)) {
                                String strSubstring = strConcat.substring(18);
                                xv1.e(strSubstring, "substring(...)");
                                strConcat = "#EXT-X-STREAM-INF:BANDWIDTH=2000000,".concat(strSubstring);
                            }
                        } else {
                            i2 = 1;
                        }
                        String str8 = strConcat2;
                        rm1 rm1Var2 = rm1Var;
                        URL url2 = url;
                        yh3Var3 = yh3Var2;
                        pm1 pm1Var = new pm1(k24.u(strConcat, "#EXT-X-MAP:", false), yh3Var4, yh3Var3, xh3Var, str3, rm1Var2, url2, str8);
                        str4 = str8;
                        url = url2;
                        rm1Var = rm1Var2;
                        sb.append(mi3Var2.f(strConcat, pm1Var));
                        sb.append('\n');
                        i3 = i2;
                        z2 = false;
                        xh3Var2 = xh3Var;
                        mi3Var3 = mi3Var2;
                    } else {
                        str4 = strConcat2;
                        yh3Var3 = yh3Var2;
                        if (xh3Var.R == 0) {
                            try {
                                objA = s(url, str4, strConcat);
                            } catch (Throwable th) {
                                objA = o56.a(th);
                            }
                            if (objA instanceof dm3) {
                                objA = null;
                            }
                            j = (String) objA;
                        }
                        if (yh3Var4.R != null) {
                            strO = (String) yh3Var3.R;
                            if (strO == null) {
                                long j2 = xh3Var.R;
                                p66.a(16);
                                String string = Long.toString(j2, 16);
                                xv1.e(string, "toString(...)");
                                strO = c24.O(32, string);
                            }
                            strQ = cd2.q(u(rm1Var, url, str4, strConcat), "&dec=1&iv=", strO, str3);
                            if (xh3Var.R == 0) {
                                k = strQ;
                            }
                            sb.append(strQ);
                            sb.append('\n');
                        } else {
                            strU = u(rm1Var, url, str4, strConcat);
                            if (xh3Var.R == 0) {
                                k = strU;
                            }
                            sb.append(strU);
                            sb.append('\n');
                        }
                        xh3Var.R++;
                        xh3Var2 = xh3Var;
                        mi3Var3 = mi3Var2;
                        i3 = 1;
                        z2 = false;
                    }
                    strConcat2 = str4;
                    yh3Var2 = yh3Var3;
                    zW = z5;
                    yh3Var = yh3Var8;
                }
                i3 = 1;
            } else {
                z = zW;
            }
            strZ = "";
            str3 = strZ;
            if (c24.J(strS0)) {
                sb.append(strS0);
                sb.append('\n');
                z2 = z3 ? 1 : 0;
                zW = z;
            } else if (k24.u(strS0, "#EXT-X-KEY", z3)) {
                boolean z6 = z;
                xh3 xh3Var4 = xh3Var2;
                t(z6, yh3Var4, yh3Var, yh3Var2, th3Var, mi3Var3, rm1Var, url, strConcat2, strS0);
                yh3 yh3Var9 = yh3Var;
                th3 th3Var3 = th3Var;
                mi3Var = mi3Var3;
                if (yh3Var4.R == null) {
                    sb.append(mi3Var.f(strS0, new qm1(rm1Var, url, strConcat2)));
                    sb.append('\n');
                }
                mi3Var3 = mi3Var;
                xh3Var2 = xh3Var4;
                zW = z6;
                yh3Var = yh3Var9;
                th3Var = th3Var3;
                z2 = false;
            } else {
                strConcat = strS0;
                yh3 yh3Var10 = yh3Var;
                th3Var = th3Var;
                mi3Var2 = mi3Var3;
                boolean z7 = z;
                xh3Var = xh3Var2;
                if (k24.u(strConcat, "#", false)) {
                    if (k24.u(strConcat, "#EXT-X-STREAM-INF:", false)) {
                        i2 = 1;
                        if (!c24.w(strConcat, "BANDWIDTH=", true)) {
                            String strSubstring2 = strConcat.substring(18);
                            xv1.e(strSubstring2, "substring(...)");
                            strConcat = "#EXT-X-STREAM-INF:BANDWIDTH=2000000,".concat(strSubstring2);
                        }
                    } else {
                        i2 = 1;
                    }
                    String str9 = strConcat2;
                    rm1 rm1Var3 = rm1Var;
                    URL url3 = url;
                    yh3Var3 = yh3Var2;
                    pm1 pm1Var2 = new pm1(k24.u(strConcat, "#EXT-X-MAP:", false), yh3Var4, yh3Var3, xh3Var, str3, rm1Var3, url3, str9);
                    str4 = str9;
                    url = url3;
                    rm1Var = rm1Var3;
                    sb.append(mi3Var2.f(strConcat, pm1Var2));
                    sb.append('\n');
                    i3 = i2;
                    z2 = false;
                    xh3Var2 = xh3Var;
                    mi3Var3 = mi3Var2;
                } else {
                    str4 = strConcat2;
                    yh3Var3 = yh3Var2;
                    if (xh3Var.R == 0) {
                        objA = s(url, str4, strConcat);
                        if (objA instanceof dm3) {
                            objA = null;
                        }
                        j = (String) objA;
                    }
                    if (yh3Var4.R != null) {
                        strO = (String) yh3Var3.R;
                        if (strO == null) {
                            long j3 = xh3Var.R;
                            p66.a(16);
                            String string2 = Long.toString(j3, 16);
                            xv1.e(string2, "toString(...)");
                            strO = c24.O(32, string2);
                        }
                        strQ = cd2.q(u(rm1Var, url, str4, strConcat), "&dec=1&iv=", strO, str3);
                        if (xh3Var.R == 0) {
                            k = strQ;
                        }
                        sb.append(strQ);
                        sb.append('\n');
                    } else {
                        strU = u(rm1Var, url, str4, strConcat);
                        if (xh3Var.R == 0) {
                            k = strU;
                        }
                        sb.append(strU);
                        sb.append('\n');
                    }
                    xh3Var.R++;
                    xh3Var2 = xh3Var;
                    mi3Var3 = mi3Var2;
                    i3 = 1;
                    z2 = false;
                }
                strConcat2 = str4;
                yh3Var2 = yh3Var3;
                zW = z7;
                yh3Var = yh3Var10;
            }
            i3 = 1;
        }
        NanoHTTPD.Response.Status status = NanoHTTPD.Response.Status.OK;
        String string3 = sb.toString();
        xv1.e(string3, "toString(...)");
        return c(status, "application/vnd.apple.mpegurl", string3);
    }

    @Override // fi.iki.elonen.NanoHTTPD
    public final NanoHTTPD.Response serve(NanoHTTPD.IHTTPSession iHTTPSession) {
        Object objA;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String strV;
        List<String> list;
        String str6;
        List<String> list2;
        String str7;
        List<String> list3;
        List<String> list4;
        List<String> list5;
        List<String> list6;
        String strV2;
        List<String> list7;
        List<String> list8;
        long jLongValue;
        xv1.f(iHTTPSession, "session");
        String uri = iHTTPSession.getUri();
        String str8 = iHTTPSession.getHeaders().get("range");
        if (str8 == null) {
            str8 = iHTTPSession.getHeaders().get("Range");
        }
        String str9 = str8;
        try {
            objA = (String) iHTTPSession.getHeaders().get("http-client-ip");
            if (objA == null) {
                objA = iHTTPSession.getRemoteIpAddress();
            }
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = null;
        }
        String str10 = iHTTPSession.getHeaders().get("user-agent");
        if (str10 != null) {
            c24.m0(40, str10);
        }
        try {
            if (xv1.a(uri, "/subtitle.vtt")) {
                byte[] bArr = n;
                if (bArr != null) {
                    c24.a0(new String(bArr, u80.a), new String[]{"-->"}, 0, 6).size();
                }
                if (bArr == null) {
                    return d("No subtitle");
                }
                byte[] bArrW = w(bArr);
                return b(NanoHTTPD.Response.Status.OK, "text/vtt; charset=utf-8", new ByteArrayInputStream(bArrW), bArrW.length);
            }
            if (xv1.a(uri, "/external-audio.m3u8")) {
                long j2 = q;
                Long lValueOf = Long.valueOf(j2);
                if (j2 <= 0) {
                    lValueOf = null;
                }
                jLongValue = lValueOf != null ? lValueOf.longValue() : 14400L;
                return c(NanoHTTPD.Response.Status.OK, "application/vnd.apple.mpegurl", "#EXTM3U\n#EXT-X-VERSION:3\n#EXT-X-TARGETDURATION:" + jLongValue + "\n#EXT-X-MEDIA-SEQUENCE:0\n#EXT-X-PLAYLIST-TYPE:VOD\n#EXTINF:" + jLongValue + ".0,\n/external-audio.bin\n#EXT-X-ENDLIST\n");
            }
            if (xv1.a(uri, "/external-audio.bin")) {
                iHTTPSession.getHeaders().get("range");
                return d("No imported audio");
            }
            if (xv1.a(uri, "/subtitle.srt")) {
                byte[] bArr2 = o;
                if (bArr2 != null) {
                    c24.a0(new String(bArr2, u80.a), new String[]{"-->"}, 0, 6).size();
                }
                return bArr2 == null ? d("No subtitle") : b(NanoHTTPD.Response.Status.OK, "application/x-subrip; charset=utf-8", new ByteArrayInputStream(bArr2), bArr2.length);
            }
            if (xv1.a(uri, "/subs.m3u8")) {
                long j3 = q;
                Long lValueOf2 = Long.valueOf(j3);
                if (j3 <= 0) {
                    lValueOf2 = null;
                }
                jLongValue = lValueOf2 != null ? lValueOf2.longValue() : 14400L;
                return c(NanoHTTPD.Response.Status.OK, "application/vnd.apple.mpegurl", "#EXTM3U\n#EXT-X-VERSION:3\n#EXT-X-TARGETDURATION:" + jLongValue + "\n#EXT-X-MEDIA-SEQUENCE:0\n#EXT-X-PLAYLIST-TYPE:VOD\n#EXTINF:" + jLongValue + ".0,\n/subtitle.vtt\n#EXT-X-ENDLIST\n");
            }
            if (xv1.a(uri, "/variant.m3u8")) {
                return p(this.a, false);
            }
            if (!xv1.a(uri, "/stream.m3u8") && !xv1.a(uri, "/stream.mp4")) {
                xv1.c(uri);
                if (!k24.u(uri, "/seg", false)) {
                    return d("Not found");
                }
                Map<String, List<String>> parameters = iHTTPSession.getParameters();
                if (parameters == null || (list8 = parameters.get("b")) == null || (str = (String) ic0.V(list8)) == null) {
                    Map<String, String> parms = iHTTPSession.getParms();
                    str = parms != null ? parms.get("b") : null;
                }
                Map<String, List<String>> parameters2 = iHTTPSession.getParameters();
                if (parameters2 == null || (list7 = parameters2.get("p")) == null || (str2 = (String) ic0.V(list7)) == null) {
                    Map<String, String> parms2 = iHTTPSession.getParms();
                    str2 = parms2 != null ? parms2.get("p") : null;
                }
                String strConcat = (str == null || str2 == null || (strV2 = v(str)) == null) ? null : strV2.concat(str2);
                if (strConcat == null) {
                    Map<String, List<String>> parameters3 = iHTTPSession.getParameters();
                    strConcat = (parameters3 == null || (list6 = parameters3.get("url")) == null) ? null : (String) ic0.V(list6);
                    if (strConcat == null) {
                        Map<String, String> parms3 = iHTTPSession.getParms();
                        strConcat = parms3 != null ? parms3.get("url") : null;
                        if (strConcat == null) {
                            return d("Missing url param");
                        }
                    }
                }
                Map<String, List<String>> parameters4 = iHTTPSession.getParameters();
                if (parameters4 == null || (list5 = parameters4.get("iv")) == null || (str3 = (String) ic0.V(list5)) == null) {
                    Map<String, String> parms4 = iHTTPSession.getParms();
                    str3 = parms4 != null ? parms4.get("iv") : null;
                }
                Map<String, List<String>> parameters5 = iHTTPSession.getParameters();
                if (parameters5 == null || (list4 = parameters5.get("dec")) == null || (str4 = (String) ic0.V(list4)) == null) {
                    Map<String, String> parms5 = iHTTPSession.getParms();
                    str4 = parms5 != null ? parms5.get("dec") : null;
                }
                boolean zA = xv1.a(str4, "1");
                Map<String, List<String>> parameters6 = iHTTPSession.getParameters();
                if (parameters6 == null || (list3 = parameters6.get("ki")) == null || (str5 = (String) ic0.V(list3)) == null) {
                    Map<String, String> parms6 = iHTTPSession.getParms();
                    str5 = parms6 != null ? parms6.get("ki") : null;
                }
                if (str5 == null || (strV = v(str5)) == null) {
                    Map<String, List<String>> parameters7 = iHTTPSession.getParameters();
                    strV = (parameters7 == null || (list = parameters7.get("k")) == null) ? null : (String) ic0.V(list);
                    if (strV == null) {
                        Map<String, String> parms7 = iHTTPSession.getParms();
                        strV = parms7 != null ? parms7.get("k") : null;
                    }
                }
                Map<String, List<String>> parameters8 = iHTTPSession.getParameters();
                if (parameters8 == null || (list2 = parameters8.get("map")) == null || (str7 = (String) ic0.V(list2)) == null) {
                    Map<String, String> parms8 = iHTTPSession.getParms();
                    str6 = parms8 != null ? parms8.get("map") : null;
                } else {
                    str6 = str7;
                }
                boolean zA2 = xv1.a(str6, "1");
                if (k24.m(c24.j0(strConcat, '?'), ".m3u8", true)) {
                    return p(strConcat, false);
                }
                if (zA2) {
                    return n(strConcat, str3, strV);
                }
                return (!zA || str3 == null) ? m(strConcat, str9, false) : l(strConcat, str3, strV);
            }
            if (!c24.w(this.a, ".m3u8", false) && !c24.w(this.a, "/hls/", false) && !c24.w(this.a, "/playlist", false)) {
                return m(this.a, str9, true);
            }
            return p(this.a, true);
        } catch (Exception e) {
            Log.e("HlsProxyServer", "Proxy error: " + e.getMessage());
            String message = e.getMessage();
            if (message == null) {
                message = "Error";
            }
            return d(message);
        }
    }

    public final String v(String str) {
        String str2;
        synchronized (this.e) {
            Integer numK = j24.k(str);
            str2 = numK != null ? (String) ic0.W(numK.intValue(), this.f) : null;
        }
        return str2;
    }

    public final byte[] w(byte[] bArr) {
        Object objA;
        Long lValueOf;
        Long l2 = l;
        if (l2 != null) {
            lValueOf = Long.valueOf(l2.longValue());
        } else {
            String str = k;
            String strO = str != null ? t00.o("http://127.0.0.1:", getListeningPort(), str) : null;
            if (strO == null && (strO = j) == null) {
                lValueOf = null;
            } else {
                try {
                    ConcurrentHashMap concurrentHashMap = v04.a;
                    ul3 ul3VarG = v04.c().b(a(strO, "bytes=0-131071").b().b()).g();
                    try {
                        wl3 wl3Var = ul3VarG.X;
                        byte[] bArrD = wl3Var != null ? wl3Var.d() : null;
                        int i2 = ul3VarG.U;
                        if (200 > i2 || i2 >= 300 || bArrD == null) {
                            c24.n0(48, strO);
                            objA = null;
                        } else {
                            Iterable iterableG = q46.g(q46.h(0, Math.min(bArrD.length, 1880)), 188);
                            if (!(iterableG instanceof Collection) || !((Collection) iterableG).isEmpty()) {
                                Iterator it = iterableG.iterator();
                                int i3 = 0;
                                while (((lv1) it).T) {
                                    if (bArrD[((lv1) it).nextInt()] == 71 && (i3 = i3 + 1) < 0) {
                                        jc0.z();
                                        throw null;
                                    }
                                }
                            }
                            if (bArrD.length > 8) {
                                jc0.v("ftyp", "styp", "moof", "sidx").contains(new String(bArrD, 4, 4, u80.e));
                            }
                            objA = f(bArrD);
                            if (objA == null) {
                                ic0.a0(yg.A(16, bArrD), " ", null, null, fq.t0, 30);
                            }
                        }
                        ul3VarG.close();
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            s66.a(ul3VarG, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    objA = o56.a(th3);
                }
                lValueOf = (Long) (objA instanceof dm3 ? null : objA);
                if (lValueOf != null) {
                    l = lValueOf;
                }
            }
        }
        if (lValueOf == null) {
            return bArr;
        }
        long jLongValue = lValueOf.longValue();
        Charset charset = u80.a;
        String str2 = new String(bArr, charset);
        if (c24.w(str2, "X-TIMESTAMP-MAP", false)) {
            return bArr;
        }
        String strS = c24.S(str2, "\ufeff");
        if (k24.u(strS, "WEBVTT", false)) {
            strS = c24.e0(strS, '\n', strS);
        }
        byte[] bytes = (("WEBVTT\nX-TIMESTAMP-MAP=MPEGTS:" + jLongValue + ",LOCAL:00:00:00.000\n") + strS).getBytes(charset);
        xv1.e(bytes, "getBytes(...)");
        return bytes;
    }
}
