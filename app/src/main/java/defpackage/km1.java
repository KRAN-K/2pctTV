package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class km1 implements ox2 {
    public final hm1 R;
    public final dm1 S;
    public static final Pattern T = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern U = Pattern.compile("VIDEO=\"(.+?)\"");
    public static final Pattern V = Pattern.compile("AUDIO=\"(.+?)\"");
    public static final Pattern W = Pattern.compile("SUBTITLES=\"(.+?)\"");
    public static final Pattern X = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
    public static final Pattern Y = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern Z = Pattern.compile("CHANNELS=\"(.+?)\"");
    public static final Pattern a0 = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern b0 = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern c0 = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
    public static final Pattern d0 = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern e0 = Pattern.compile("DURATION=([\\d\\.]+)\\b");
    public static final Pattern f0 = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
    public static final Pattern g0 = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern h0 = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern i0 = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
    public static final Pattern j0 = a("CAN-SKIP-DATERANGES");
    public static final Pattern k0 = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
    public static final Pattern l0 = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern m0 = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
    public static final Pattern n0 = a("CAN-BLOCK-RELOAD");
    public static final Pattern o0 = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern p0 = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern q0 = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
    public static final Pattern r0 = Pattern.compile("LAST-MSN=(\\d+)\\b");
    public static final Pattern s0 = Pattern.compile("LAST-PART=(\\d+)\\b");
    public static final Pattern t0 = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern u0 = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern v0 = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern w0 = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
    public static final Pattern x0 = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
    public static final Pattern y0 = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
    public static final Pattern z0 = Pattern.compile("KEYFORMAT=\"(.+?)\"");
    public static final Pattern A0 = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
    public static final Pattern B0 = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern C0 = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern D0 = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern E0 = Pattern.compile("TYPE=(PART|MAP)");
    public static final Pattern F0 = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern G0 = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern H0 = Pattern.compile("GROUP-ID=\"(.+?)\"");
    public static final Pattern I0 = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
    public static final Pattern J0 = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern K0 = a("AUTOSELECT");
    public static final Pattern L0 = a("DEFAULT");
    public static final Pattern M0 = a("FORCED");
    public static final Pattern N0 = a("INDEPENDENT");
    public static final Pattern O0 = a("GAP");
    public static final Pattern P0 = a("PRECISE");
    public static final Pattern Q0 = Pattern.compile("VALUE=\"(.+?)\"");
    public static final Pattern R0 = Pattern.compile("IMPORT=\"(.+?)\"");
    public static final Pattern S0 = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");

    public km1(hm1 hm1Var, dm1 dm1Var) {
        this.R = hm1Var;
        this.S = dm1Var;
    }

    public static Pattern a(String str) {
        return Pattern.compile(str.concat("=(NO|YES)"));
    }

    public static ly0 b(String str, ky0[] ky0VarArr) {
        ky0[] ky0VarArr2 = new ky0[ky0VarArr.length];
        for (int i = 0; i < ky0VarArr.length; i++) {
            ky0 ky0Var = ky0VarArr[i];
            ky0VarArr2[i] = new ky0(ky0Var.S, ky0Var.T, ky0Var.U, null);
        }
        return new ly0(str, true, ky0VarArr2);
    }

    public static ky0 c(String str, String str2, HashMap map) throws nx2 {
        String strI = i(str, A0, "1", map);
        boolean zEquals = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(str2);
        Pattern pattern = B0;
        if (zEquals) {
            String strJ = j(str, pattern, map);
            return new ky0(wy.d, null, "video/mp4", Base64.decode(strJ.substring(strJ.indexOf(44)), 0));
        }
        if ("com.widevine".equals(str2)) {
            UUID uuid = wy.d;
            int i = lw4.a;
            return new ky0(uuid, null, "hls", str.getBytes(v80.c));
        }
        if (!"com.microsoft.playready".equals(str2) || !"1".equals(strI)) {
            return null;
        }
        String strJ2 = j(str, pattern, map);
        byte[] bArrDecode = Base64.decode(strJ2.substring(strJ2.indexOf(44)), 0);
        UUID uuid2 = wy.e;
        return new ky0(uuid2, null, "video/mp4", f46.d(uuid2, null, bArrDecode));
    }

    /* JADX WARN: Code duplicated, block: B:275:0x078e  */
    /* JADX WARN: Code duplicated, block: B:277:0x07ab  */
    /* JADX WARN: Code duplicated, block: B:280:0x07c5  */
    /* JADX WARN: Code duplicated, block: B:281:0x07c8  */
    /* JADX WARN: Multi-variable type inference failed */
    public static dm1 d(hm1 hm1Var, dm1 dm1Var, l65 l65Var, String str) throws nx2, jm1 {
        ArrayList arrayList;
        String str2;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i;
        ly0 ly0Var;
        long j;
        ly0 ly0Var2;
        am1 am1Var;
        ly0 ly0Var3;
        String str3;
        ly0 ly0VarB;
        am1 am1Var2;
        long j2;
        long j3;
        int i2;
        hm1 hm1Var2 = hm1Var;
        dm1Var = dm1Var;
        boolean z = hm1Var2.c;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        cm1 cm1Var = new cm1(-9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false);
        TreeMap treeMap = new TreeMap();
        boolean z2 = z;
        String strI = "";
        long j4 = -9223372036854775807L;
        long j5 = 0;
        long jQ = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = 0;
        long jLongValue = 0;
        long j9 = 0;
        long j10 = -1;
        boolean zF = false;
        yl1 yl1Var = null;
        int i3 = 0;
        ly0 ly0Var4 = null;
        am1 am1Var3 = null;
        ly0 ly0Var5 = null;
        int i4 = 0;
        String strJ = null;
        String strI2 = null;
        boolean z3 = false;
        int i5 = 0;
        boolean z4 = false;
        int i6 = 0;
        String str4 = null;
        boolean z5 = false;
        boolean z6 = false;
        long j11 = -9223372036854775807L;
        long j12 = -9223372036854775807L;
        long j13 = 0;
        int i7 = 1;
        while (l65Var.z()) {
            String strC = l65Var.C();
            if (strC.startsWith("#EXT")) {
                arrayList7.add(strC);
            }
            if (strC.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strJ2 = j(strC, h0, map);
                if ("VOD".equals(strJ2)) {
                    i3 = 1;
                } else if ("EVENT".equals(strJ2)) {
                    i3 = 2;
                }
            } else if (strC.equals("#EXT-X-I-FRAMES-ONLY")) {
                z5 = true;
            } else {
                if (strC.startsWith("#EXT-X-START")) {
                    double d = Double.parseDouble(j(strC, t0, Collections.EMPTY_MAP));
                    arrayList = arrayList7;
                    cm1Var = cm1Var;
                    zF = f(strC, P0);
                    j4 = (long) (d * 1000000.0d);
                } else {
                    arrayList = arrayList7;
                    cm1Var = cm1Var;
                    if (strC.startsWith("#EXT-X-SERVER-CONTROL")) {
                        double dG = g(strC, i0);
                        long j14 = dG == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG * 1000000.0d);
                        boolean zF2 = f(strC, j0);
                        double dG2 = g(strC, l0);
                        long j15 = dG2 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG2 * 1000000.0d);
                        double dG3 = g(strC, m0);
                        cm1Var = new cm1(j14, zF2, j15, dG3 == -9.223372036854776E18d ? -9223372036854775807L : (long) (dG3 * 1000000.0d), f(strC, n0));
                    } else if (strC.startsWith("#EXT-X-PART-INF")) {
                        j12 = (long) (Double.parseDouble(j(strC, f0, Collections.EMPTY_MAP)) * 1000000.0d);
                    } else {
                        boolean zStartsWith = strC.startsWith("#EXT-X-MAP");
                        Pattern pattern = v0;
                        zF = zF;
                        Pattern pattern2 = B0;
                        if (zStartsWith) {
                            String strJ3 = j(strC, pattern2, map);
                            String strI3 = i(strC, pattern, null, map);
                            if (strI3 != null) {
                                int i8 = lw4.a;
                                String[] strArrSplit = strI3.split("@", -1);
                                j10 = Long.parseLong(strArrSplit[i5]);
                                if (strArrSplit.length > 1) {
                                    j7 = Long.parseLong(strArrSplit[1]);
                                }
                            }
                            long j16 = j10;
                            if (j16 == -1) {
                                j7 = 0;
                            }
                            if (strJ != null && strI2 == null) {
                                throw nx2.b("The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null);
                            }
                            String str5 = strJ;
                            am1 am1Var4 = new am1(strJ3, j7, j16, str5, strI2);
                            strJ = str5;
                            String str6 = strI2;
                            if (j16 != -1) {
                                j7 += j16;
                            }
                            arrayList7 = arrayList;
                            am1Var3 = am1Var4;
                            j10 = -1;
                            cm1Var = cm1Var;
                            zF = zF;
                            strI2 = str6;
                        } else {
                            arrayList7 = arrayList;
                            strI2 = strI2;
                            ArrayList arrayList8 = arrayList5;
                            ArrayList arrayList9 = arrayList6;
                            if (strC.startsWith("#EXT-X-TARGETDURATION")) {
                                j11 = ((long) Integer.parseInt(j(strC, d0, Collections.EMPTY_MAP))) * 1000000;
                            } else if (strC.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                j6 = Long.parseLong(j(strC, o0, Collections.EMPTY_MAP));
                                j13 = j6;
                            } else if (strC.startsWith("#EXT-X-VERSION")) {
                                i7 = Integer.parseInt(j(strC, g0, Collections.EMPTY_MAP));
                            } else {
                                if (strC.startsWith("#EXT-X-DEFINE")) {
                                    String strI4 = i(strC, R0, null, map);
                                    if (strI4 != null) {
                                        String str7 = (String) hm1Var2.l.get(strI4);
                                        if (str7 != null) {
                                            map.put(strI4, str7);
                                        }
                                    } else {
                                        map.put(j(strC, G0, map), j(strC, Q0, map));
                                    }
                                    str2 = str4;
                                } else if (strC.startsWith("#EXTINF")) {
                                    jLongValue = new BigDecimal(j(strC, p0, Collections.EMPTY_MAP)).multiply(new BigDecimal(1000000L)).longValue();
                                    strI = i(strC, q0, "", map);
                                } else if (strC.startsWith("#EXT-X-SKIP")) {
                                    int i9 = Integer.parseInt(j(strC, k0, Collections.EMPTY_MAP));
                                    r26.g((dm1Var == null || !arrayList4.isEmpty()) ? i5 : 1);
                                    int i10 = lw4.a;
                                    long j17 = dm1Var.k;
                                    st1 st1Var = dm1Var.r;
                                    int i11 = (int) (j13 - j17);
                                    int i12 = i9 + i11;
                                    if (i11 < 0 || i12 > st1Var.size()) {
                                        throw new jm1();
                                    }
                                    long j18 = j8;
                                    strI2 = strI2;
                                    while (i11 < i12) {
                                        am1 am1Var5 = (am1) st1Var.get(i11);
                                        if (j13 != dm1Var.k) {
                                            int i13 = (dm1Var.j - i6) + am1Var5.U;
                                            st1 st1Var2 = am1Var5.d0;
                                            ArrayList arrayList10 = new ArrayList();
                                            int i14 = i5;
                                            long j19 = j18;
                                            while (i14 < st1Var2.size()) {
                                                yl1 yl1Var2 = (yl1) st1Var2.get(i14);
                                                arrayList10.add(new yl1(yl1Var2.R, yl1Var2.S, yl1Var2.T, i13, j19, yl1Var2.W, yl1Var2.X, yl1Var2.Y, yl1Var2.Z, yl1Var2.a0, yl1Var2.b0, yl1Var2.c0, yl1Var2.d0));
                                                j19 += yl1Var2.T;
                                                i14++;
                                                i12 = i12;
                                            }
                                            i2 = i12;
                                            am1Var5 = new am1(am1Var5.R, am1Var5.S, am1Var5.c0, am1Var5.T, i13, j18, am1Var5.W, am1Var5.X, am1Var5.Y, am1Var5.Z, am1Var5.a0, am1Var5.b0, arrayList10);
                                        } else {
                                            i2 = i12;
                                        }
                                        arrayList4.add(am1Var5);
                                        long j20 = am1Var5.T;
                                        String str8 = am1Var5.Y;
                                        j18 += j20;
                                        long j21 = am1Var5.a0;
                                        if (j21 != -1) {
                                            j7 = am1Var5.Z + j21;
                                        }
                                        int i15 = am1Var5.U;
                                        am1 am1Var6 = am1Var5.S;
                                        ly0 ly0Var6 = am1Var5.W;
                                        String str9 = am1Var5.X;
                                        if (str8 == null || !str8.equals(Long.toHexString(j6))) {
                                            strI2 = str8;
                                        }
                                        j6++;
                                        i11++;
                                        i4 = i15;
                                        am1Var3 = am1Var6;
                                        strJ = str9;
                                        ly0Var4 = ly0Var6;
                                        i12 = i2;
                                        j5 = j18;
                                        dm1Var = dm1Var;
                                    }
                                    hm1Var2 = hm1Var;
                                    dm1Var = dm1Var;
                                    cm1Var = cm1Var;
                                    zF = zF;
                                    arrayList7 = arrayList7;
                                    arrayList6 = arrayList9;
                                    arrayList5 = arrayList8;
                                    j8 = j18;
                                } else if (strC.startsWith("#EXT-X-KEY")) {
                                    String strJ4 = j(strC, y0, map);
                                    String strI5 = i(strC, z0, "identity", map);
                                    if ("NONE".equals(strJ4)) {
                                        treeMap.clear();
                                        ly0Var4 = null;
                                        strJ = null;
                                        strI2 = null;
                                    } else {
                                        strI2 = i(strC, C0, null, map);
                                        if (!"identity".equals(strI5)) {
                                            String str10 = str4;
                                            str4 = str10 == null ? ("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs" : str10;
                                            ky0 ky0VarC = c(strC, strI5, map);
                                            if (ky0VarC != null) {
                                                treeMap.put(strI5, ky0VarC);
                                                ly0Var4 = null;
                                            }
                                            strJ = null;
                                        } else if ("AES-128".equals(strJ4)) {
                                            strJ = j(strC, pattern2, map);
                                            strI2 = strI2;
                                        }
                                        strJ = null;
                                    }
                                    hm1Var2 = hm1Var;
                                    dm1Var = dm1Var;
                                    arrayList7 = arrayList7;
                                    arrayList6 = arrayList9;
                                    arrayList5 = arrayList8;
                                } else {
                                    str2 = str4;
                                    if (strC.startsWith("#EXT-X-BYTERANGE")) {
                                        String strJ5 = j(strC, u0, map);
                                        int i16 = lw4.a;
                                        String[] strArrSplit2 = strJ5.split("@", -1);
                                        j10 = Long.parseLong(strArrSplit2[i5]);
                                        if (strArrSplit2.length > 1) {
                                            j7 = Long.parseLong(strArrSplit2[1]);
                                        }
                                    } else if (strC.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                        i6 = Integer.parseInt(strC.substring(strC.indexOf(58) + 1));
                                        hm1Var2 = hm1Var;
                                        dm1Var = dm1Var;
                                        str4 = str2;
                                        cm1Var = cm1Var;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z4 = true;
                                    } else if (strC.equals("#EXT-X-DISCONTINUITY")) {
                                        i4++;
                                    } else if (strC.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                        if (jQ == 0) {
                                            jQ = lw4.Q(lw4.T(strC.substring(strC.indexOf(58) + 1))) - j8;
                                        }
                                    } else if (strC.equals("#EXT-X-GAP")) {
                                        hm1Var2 = hm1Var;
                                        dm1Var = dm1Var;
                                        str4 = str2;
                                        cm1Var = cm1Var;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z6 = true;
                                    } else if (strC.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                        hm1Var2 = hm1Var;
                                        dm1Var = dm1Var;
                                        str4 = str2;
                                        cm1Var = cm1Var;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z2 = true;
                                    } else if (strC.equals("#EXT-X-ENDLIST")) {
                                        hm1Var2 = hm1Var;
                                        dm1Var = dm1Var;
                                        str4 = str2;
                                        cm1Var = cm1Var;
                                        zF = zF;
                                        strI2 = strI2;
                                        arrayList7 = arrayList7;
                                        arrayList6 = arrayList9;
                                        arrayList5 = arrayList8;
                                        z3 = true;
                                    } else {
                                        if (strC.startsWith("#EXT-X-RENDITION-REPORT")) {
                                            long jH = h(strC, r0);
                                            Matcher matcher = s0.matcher(strC);
                                            if (matcher.find()) {
                                                String strGroup = matcher.group(1);
                                                strGroup.getClass();
                                                i = Integer.parseInt(strGroup);
                                            } else {
                                                i = -1;
                                            }
                                            zl1 zl1Var = new zl1(Uri.parse(wb6.f(str, j(strC, pattern2, map))), jH, i);
                                            arrayList2 = arrayList9;
                                            arrayList2.add(zl1Var);
                                        } else {
                                            arrayList2 = arrayList9;
                                            if (!strC.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                ly0 ly0VarB2 = ly0Var5;
                                                am1 am1Var7 = am1Var3;
                                                if (strC.startsWith("#EXT-X-PART")) {
                                                    String hexString = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j6);
                                                    String strJ6 = j(strC, pattern2, map);
                                                    long j22 = (long) (Double.parseDouble(j(strC, e0, Collections.EMPTY_MAP)) * 1000000.0d);
                                                    boolean zF3 = f(strC, N0) | (z2 && arrayList8.isEmpty());
                                                    boolean zF4 = f(strC, O0);
                                                    String strI6 = i(strC, pattern, null, map);
                                                    if (strI6 != null) {
                                                        int i17 = lw4.a;
                                                        String[] strArrSplit3 = strI6.split("@", -1);
                                                        long j23 = Long.parseLong(strArrSplit3[0]);
                                                        if (strArrSplit3.length > 1) {
                                                            j9 = Long.parseLong(strArrSplit3[1]);
                                                        }
                                                        j = j23;
                                                    } else {
                                                        j = -1;
                                                    }
                                                    long j24 = j == -1 ? 0L : j9;
                                                    if (ly0Var4 != null || treeMap.isEmpty()) {
                                                        ly0Var2 = ly0Var4;
                                                    } else {
                                                        ky0[] ky0VarArr = (ky0[]) treeMap.values().toArray(new ky0[0]);
                                                        ly0 ly0Var7 = new ly0(str2, true, ky0VarArr);
                                                        if (ly0VarB2 == null) {
                                                            ly0VarB2 = b(str2, ky0VarArr);
                                                        }
                                                        ly0Var2 = ly0Var7;
                                                    }
                                                    long j25 = j5;
                                                    arrayList8.add(new yl1(strJ6, am1Var7, j22, i4, j25, ly0Var2, strJ, hexString, j24, j, zF4, zF3, false));
                                                    j5 = j25 + j22;
                                                    if (j != -1) {
                                                        j24 += j;
                                                    }
                                                    j9 = j24;
                                                    ly0Var5 = ly0VarB2;
                                                    am1Var3 = am1Var7;
                                                    arrayList5 = arrayList8;
                                                    str4 = str2;
                                                    ly0Var4 = ly0Var2;
                                                    i5 = 0;
                                                    arrayList6 = arrayList2;
                                                    hm1Var2 = hm1Var;
                                                } else {
                                                    am1Var3 = am1Var7;
                                                    j5 = j5;
                                                    arrayList3 = arrayList8;
                                                    if (strC.startsWith("#")) {
                                                        ly0Var5 = ly0VarB2;
                                                        strJ = strJ;
                                                        j10 = j10;
                                                        z6 = z6;
                                                        strI = strI;
                                                        am1Var3 = am1Var3;
                                                        arrayList5 = arrayList3;
                                                        str4 = str2;
                                                        strI = strI;
                                                        j5 = j5;
                                                        strJ = strJ;
                                                        j10 = j10;
                                                        z6 = z6;
                                                        i5 = 0;
                                                        arrayList6 = arrayList2;
                                                        hm1Var2 = hm1Var;
                                                    } else {
                                                        String hexString2 = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j6);
                                                        long j26 = j6 + 1;
                                                        String strL = l(strC, map);
                                                        am1 am1Var8 = (am1) map2.get(strL);
                                                        if (j10 == -1) {
                                                            am1Var = am1Var8;
                                                            j7 = 0;
                                                        } else {
                                                            if (z5 && am1Var3 == null && am1Var8 == null) {
                                                                am1Var8 = new am1(strL, 0L, j7, null, null);
                                                                map2.put(strL, am1Var8);
                                                            }
                                                            am1Var = am1Var8;
                                                        }
                                                        if (ly0Var4 != null || treeMap.isEmpty()) {
                                                            ly0Var3 = ly0VarB2;
                                                            str3 = strL;
                                                        } else {
                                                            ly0Var3 = ly0VarB2;
                                                            str3 = strL;
                                                            ky0[] ky0VarArr2 = (ky0[]) treeMap.values().toArray(new ky0[0]);
                                                            ly0 ly0Var8 = new ly0(str2, true, ky0VarArr2);
                                                            if (ly0Var3 == null) {
                                                                ly0VarB = b(str2, ky0VarArr2);
                                                                ly0Var4 = ly0Var8;
                                                            } else {
                                                                ly0Var4 = ly0Var8;
                                                            }
                                                            if (am1Var3 != null) {
                                                                am1Var2 = am1Var3;
                                                            } else {
                                                                am1Var2 = am1Var;
                                                            }
                                                            int i18 = i4;
                                                            String str11 = strJ;
                                                            j2 = j10;
                                                            j3 = j7;
                                                            long j27 = j8;
                                                            long j28 = jLongValue;
                                                            ly0 ly0Var9 = ly0Var4;
                                                            i4 = i18;
                                                            arrayList4.add(new am1(str3, am1Var2, strI, j28, i18, j27, ly0Var9, str11, hexString2, j3, j2, z6, arrayList3));
                                                            j5 = j27 + j28;
                                                            ArrayList arrayList11 = new ArrayList();
                                                            if (j10 != -1) {
                                                                j7 = j3 + j2;
                                                            } else {
                                                                j7 = j3;
                                                            }
                                                            arrayList6 = arrayList2;
                                                            ly0Var5 = ly0VarB;
                                                            am1Var3 = am1Var3;
                                                            j6 = j26;
                                                            str4 = str2;
                                                            strI = "";
                                                            j8 = j5;
                                                            ly0Var4 = ly0Var9;
                                                            strJ = str11;
                                                            jLongValue = 0;
                                                            j10 = -1;
                                                            cm1Var = cm1Var;
                                                            strI2 = strI2;
                                                            arrayList7 = arrayList7;
                                                            i5 = 0;
                                                            z6 = false;
                                                            hm1Var2 = hm1Var;
                                                            dm1Var = dm1Var;
                                                            arrayList5 = arrayList11;
                                                            zF = zF;
                                                        }
                                                        ly0VarB = ly0Var3;
                                                        if (am1Var3 != null) {
                                                            am1Var2 = am1Var3;
                                                        } else {
                                                            am1Var2 = am1Var;
                                                        }
                                                        int i19 = i4;
                                                        String str12 = strJ;
                                                        j2 = j10;
                                                        j3 = j7;
                                                        long j29 = j8;
                                                        long j210 = jLongValue;
                                                        ly0 ly0Var10 = ly0Var4;
                                                        i4 = i19;
                                                        arrayList4.add(new am1(str3, am1Var2, strI, j210, i19, j29, ly0Var10, str12, hexString2, j3, j2, z6, arrayList3));
                                                        j5 = j29 + j210;
                                                        ArrayList arrayList12 = new ArrayList();
                                                        if (j10 != -1) {
                                                            j7 = j3 + j2;
                                                        } else {
                                                            j7 = j3;
                                                        }
                                                        arrayList6 = arrayList2;
                                                        ly0Var5 = ly0VarB;
                                                        am1Var3 = am1Var3;
                                                        j6 = j26;
                                                        str4 = str2;
                                                        strI = "";
                                                        j8 = j5;
                                                        ly0Var4 = ly0Var10;
                                                        strJ = str12;
                                                        jLongValue = 0;
                                                        j10 = -1;
                                                        cm1Var = cm1Var;
                                                        strI2 = strI2;
                                                        arrayList7 = arrayList7;
                                                        i5 = 0;
                                                        z6 = false;
                                                        hm1Var2 = hm1Var;
                                                        dm1Var = dm1Var;
                                                        arrayList5 = arrayList12;
                                                        zF = zF;
                                                    }
                                                }
                                            } else if (yl1Var == null && "PART".equals(j(strC, E0, map))) {
                                                ly0 ly0VarB3 = ly0Var5;
                                                am1 am1Var9 = am1Var3;
                                                String strJ7 = j(strC, pattern2, map);
                                                long jH2 = h(strC, w0);
                                                long jH3 = h(strC, x0);
                                                String hexString3 = strJ == null ? null : strI2 != null ? strI2 : Long.toHexString(j6);
                                                if (ly0Var4 != null || treeMap.isEmpty()) {
                                                    ly0Var = ly0Var4;
                                                } else {
                                                    ky0[] ky0VarArr3 = (ky0[]) treeMap.values().toArray(new ky0[i5]);
                                                    ly0 ly0Var11 = new ly0(str2, true, ky0VarArr3);
                                                    if (ly0VarB3 == null) {
                                                        ly0VarB3 = b(str2, ky0VarArr3);
                                                    }
                                                    ly0Var = ly0Var11;
                                                }
                                                if (jH2 == -1 || jH3 != -1) {
                                                    long j30 = j5;
                                                    j5 = j30;
                                                    yl1Var = new yl1(strJ7, am1Var9, 0L, i4, j30, ly0Var, strJ, hexString3, jH2 != -1 ? jH2 : 0L, jH3, false, false, true);
                                                }
                                                arrayList6 = arrayList2;
                                                str4 = str2;
                                                am1Var3 = am1Var9;
                                                ly0Var4 = ly0Var;
                                                cm1Var = cm1Var;
                                                zF = zF;
                                                strI2 = strI2;
                                                arrayList7 = arrayList7;
                                                arrayList5 = arrayList8;
                                                i5 = 0;
                                                hm1Var2 = hm1Var;
                                                ly0Var5 = ly0VarB3;
                                                dm1Var = dm1Var;
                                            }
                                        }
                                        am1Var3 = am1Var3;
                                        j5 = j5;
                                        strJ = strJ;
                                        j10 = j10;
                                        arrayList3 = arrayList8;
                                        am1Var3 = am1Var3;
                                        arrayList5 = arrayList3;
                                        str4 = str2;
                                        strI = strI;
                                        j5 = j5;
                                        strJ = strJ;
                                        j10 = j10;
                                        z6 = z6;
                                        i5 = 0;
                                        arrayList6 = arrayList2;
                                        hm1Var2 = hm1Var;
                                    }
                                    hm1Var2 = hm1Var;
                                    dm1Var = dm1Var;
                                    str4 = str2;
                                }
                                arrayList2 = arrayList9;
                                arrayList3 = arrayList8;
                                am1Var3 = am1Var3;
                                arrayList5 = arrayList3;
                                str4 = str2;
                                strI = strI;
                                j5 = j5;
                                strJ = strJ;
                                j10 = j10;
                                z6 = z6;
                                i5 = 0;
                                arrayList6 = arrayList2;
                                hm1Var2 = hm1Var;
                            }
                            strI2 = strI2;
                            arrayList7 = arrayList7;
                            arrayList6 = arrayList9;
                            arrayList5 = arrayList8;
                        }
                    }
                }
                arrayList7 = arrayList;
                cm1Var = cm1Var;
            }
        }
        boolean z7 = zF;
        ArrayList arrayList13 = arrayList6;
        ArrayList arrayList14 = arrayList7;
        cm1 cm1Var2 = cm1Var;
        ArrayList arrayList15 = arrayList5;
        HashMap map3 = new HashMap();
        for (int i20 = 0; i20 < arrayList13.size(); i20++) {
            zl1 zl1Var2 = (zl1) arrayList13.get(i20);
            long size = zl1Var2.b;
            if (size == -1) {
                size = (j13 + ((long) arrayList4.size())) - (arrayList15.isEmpty() ? 1L : 0L);
            }
            int size2 = zl1Var2.c;
            if (size2 == -1 && j12 != -9223372036854775807L) {
                size2 = (arrayList15.isEmpty() ? ((am1) ft4.e(arrayList4)).d0 : arrayList15).size() - 1;
            }
            Uri uri = zl1Var2.a;
            map3.put(uri, new zl1(uri, size, size2));
        }
        if (yl1Var != null) {
            arrayList15.add(yl1Var);
        }
        return new dm1(i3, str, arrayList14, j4, z7, jQ, z4, i6, j13, i7, j11, j12, z2, z3, jQ != 0, ly0Var5, arrayList4, arrayList15, cm1Var2, map3);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:114:0x037c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v21 */
    /* JADX WARN: Type inference failed for: r14v22 */
    /* JADX WARN: Type inference failed for: r14v6 */
    public static hm1 e(l65 l65Var, String str) throws IOException {
        int i;
        int i2;
        ArrayList arrayList;
        gm1 gm1Var;
        String strD;
        int i3;
        String str2;
        gm1 gm1Var2;
        String strD2;
        gm1 gm1Var3;
        int i4;
        int i5;
        int i6;
        Uri uriH;
        int i7;
        String str3 = str;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        boolean z = false;
        boolean z2 = false;
        while (true) {
            boolean z3 = l65Var.z();
            Pattern pattern = B0;
            ArrayList arrayList10 = arrayList6;
            Pattern pattern2 = G0;
            boolean z4 = z;
            if (!z3) {
                ArrayList arrayList11 = arrayList3;
                ArrayList arrayList12 = arrayList4;
                ArrayList arrayList13 = arrayList5;
                ArrayList arrayList14 = arrayList9;
                ArrayList arrayList15 = arrayList8;
                boolean z5 = z2;
                ArrayList arrayList16 = new ArrayList();
                HashSet hashSet = new HashSet();
                for (int i8 = 0; i8 < arrayList2.size(); i8++) {
                    gm1 gm1Var4 = (gm1) arrayList2.get(i8);
                    Uri uri = gm1Var4.a;
                    mc1 mc1Var = gm1Var4.b;
                    if (hashSet.add(uri)) {
                        r26.g(mc1Var.k == null);
                        ArrayList arrayList17 = (ArrayList) map.get(gm1Var4.a);
                        arrayList17.getClass();
                        zk2 zk2Var = new zk2(new cn1(null, null, arrayList17));
                        lc1 lc1VarA = mc1Var.a();
                        lc1VarA.j = zk2Var;
                        arrayList16.add(new gm1(gm1Var4.a, new mc1(lc1VarA), gm1Var4.c, gm1Var4.d, gm1Var4.e, gm1Var4.f));
                    }
                }
                int i9 = 0;
                mc1 mc1Var2 = null;
                List arrayList18 = null;
                while (i9 < arrayList7.size()) {
                    String str4 = (String) arrayList7.get(i9);
                    String strJ = j(str4, H0, map2);
                    String strJ2 = j(str4, pattern2, map2);
                    lc1 lc1Var = new lc1();
                    lc1Var.a = sc0.f(strJ, ":", strJ2);
                    lc1Var.b = strJ2;
                    lc1Var.k = nl2.n("application/x-mpegURL");
                    boolean zF = f(str4, L0);
                    ?? r14 = zF;
                    if (f(str4, M0)) {
                        r14 = (zF ? 1 : 0) | 2;
                    }
                    int i10 = r14;
                    if (f(str4, K0)) {
                        i10 = (r14 == true ? 1 : 0) | 4;
                    }
                    lc1Var.e = i10;
                    String strI = i(str4, I0, null, map2);
                    if (TextUtils.isEmpty(strI)) {
                        i = i9;
                        i2 = 0;
                    } else {
                        int i11 = lw4.a;
                        i = i9;
                        String[] strArrSplit = strI.split(",", -1);
                        i2 = lw4.j(strArrSplit, "public.accessibility.describes-video") ? 512 : 0;
                        if (lw4.j(strArrSplit, "public.accessibility.transcribes-spoken-dialog")) {
                            i2 |= 4096;
                        }
                        if (lw4.j(strArrSplit, "public.accessibility.describes-music-and-sound")) {
                            i2 |= 1024;
                        }
                        if (lw4.j(strArrSplit, "public.easy-to-read")) {
                            i2 |= 8192;
                        }
                    }
                    lc1Var.f = i2;
                    lc1Var.d = i(str4, F0, null, map2);
                    String strI2 = i(str4, pattern, null, map2);
                    Uri uriH2 = strI2 == null ? null : wb6.h(str3, strI2);
                    ArrayList arrayList19 = arrayList7;
                    zk2 zk2Var2 = new zk2(new cn1(strJ, strJ2, Collections.EMPTY_LIST));
                    switch (j(str4, D0, map2)) {
                        case "SUBTITLES":
                            arrayList = arrayList12;
                            int i12 = 0;
                            while (true) {
                                if (i12 < arrayList2.size()) {
                                    gm1Var = (gm1) arrayList2.get(i12);
                                    if (!strJ.equals(gm1Var.e)) {
                                        i12++;
                                    }
                                } else {
                                    gm1Var = null;
                                }
                            }
                            if (gm1Var != null) {
                                String strR = lw4.r(3, gm1Var.b.j);
                                lc1Var.i = strR;
                                strD = nl2.d(strR);
                            } else {
                                strD = null;
                            }
                            if (strD == null) {
                                strD = "text/vtt";
                            }
                            lc1Var.l = nl2.n(strD);
                            lc1Var.j = zk2Var2;
                            if (uriH2 != null) {
                                arrayList13 = arrayList13;
                                arrayList13.add(new fm1(uriH2, new mc1(lc1Var), strJ2));
                                break;
                            } else {
                                arrayList13 = arrayList13;
                                qi5.g("EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                                break;
                            }
                            break;
                        case "CLOSED-CAPTIONS":
                            arrayList = arrayList12;
                            String strJ3 = j(str4, J0, map2);
                            if (strJ3.startsWith("CC")) {
                                i3 = Integer.parseInt(strJ3.substring(2));
                                str2 = "application/cea-608";
                            } else {
                                i3 = Integer.parseInt(strJ3.substring(7));
                                str2 = "application/cea-708";
                            }
                            if (arrayList18 == null) {
                                arrayList18 = new ArrayList();
                            }
                            lc1Var.l = nl2.n(str2);
                            lc1Var.E = i3;
                            arrayList18.add(new mc1(lc1Var));
                            break;
                        case "AUDIO":
                            ArrayList arrayList20 = arrayList11;
                            int i13 = 0;
                            while (true) {
                                if (i13 < arrayList2.size()) {
                                    gm1Var2 = (gm1) arrayList2.get(i13);
                                    int i14 = i13;
                                    if (!strJ.equals(gm1Var2.d)) {
                                        i13 = i14 + 1;
                                    }
                                } else {
                                    gm1Var2 = null;
                                }
                            }
                            if (gm1Var2 != null) {
                                String strR2 = lw4.r(1, gm1Var2.b.j);
                                lc1Var.i = strR2;
                                strD2 = nl2.d(strR2);
                            } else {
                                strD2 = null;
                            }
                            arrayList11 = arrayList20;
                            String strI3 = i(str4, Z, null, map2);
                            if (strI3 != null) {
                                int i15 = lw4.a;
                                lc1Var.z = Integer.parseInt(strI3.split("/", 2)[0]);
                                if ("audio/eac3".equals(strD2) && strI3.endsWith("/JOC")) {
                                    lc1Var.i = "ec+3";
                                    strD2 = "audio/eac3-joc";
                                }
                            }
                            lc1Var.l = nl2.n(strD2);
                            if (uriH2 != null) {
                                lc1Var.j = zk2Var2;
                                arrayList = arrayList12;
                                arrayList.add(new fm1(uriH2, new mc1(lc1Var), strJ2));
                            } else {
                                arrayList = arrayList12;
                                if (gm1Var2 != null) {
                                    mc1Var2 = new mc1(lc1Var);
                                }
                            }
                            break;
                        case "VIDEO":
                            int i16 = 0;
                            while (true) {
                                if (i16 < arrayList2.size()) {
                                    gm1Var3 = (gm1) arrayList2.get(i16);
                                    if (!strJ.equals(gm1Var3.c)) {
                                        i16++;
                                    }
                                } else {
                                    gm1Var3 = null;
                                }
                            }
                            if (gm1Var3 != null) {
                                mc1 mc1Var3 = gm1Var3.b;
                                String strR3 = lw4.r(2, mc1Var3.j);
                                lc1Var.i = strR3;
                                lc1Var.l = nl2.n(nl2.d(strR3));
                                lc1Var.r = mc1Var3.s;
                                lc1Var.s = mc1Var3.t;
                                lc1Var.t = mc1Var3.u;
                            }
                            if (uriH2 != null) {
                                lc1Var.j = zk2Var2;
                                arrayList11.add(new fm1(uriH2, new mc1(lc1Var), strJ2));
                                break;
                            }
                        default:
                            arrayList = arrayList12;
                            break;
                    }
                    i9 = i + 1;
                    str3 = str;
                    arrayList12 = arrayList;
                    arrayList13 = arrayList13;
                    arrayList7 = arrayList19;
                }
                ArrayList arrayList21 = arrayList13;
                ArrayList arrayList22 = arrayList12;
                if (z4) {
                    arrayList18 = Collections.EMPTY_LIST;
                }
                return new hm1(str, arrayList14, arrayList16, arrayList11, arrayList22, arrayList21, arrayList10, mc1Var2, arrayList18, z5, map2, arrayList15);
            }
            String strC = l65Var.C();
            if (strC.startsWith("#EXT")) {
                arrayList9.add(strC);
            }
            boolean zStartsWith = strC.startsWith("#EXT-X-I-FRAME-STREAM-INF");
            ArrayList arrayList23 = arrayList9;
            if (strC.startsWith("#EXT-X-DEFINE")) {
                map2.put(j(strC, pattern2, map2), j(strC, Q0, map2));
            } else {
                if (strC.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                    arrayList5 = arrayList5;
                    arrayList8 = arrayList8;
                    z = z4;
                    z2 = true;
                } else if (strC.startsWith("#EXT-X-MEDIA")) {
                    arrayList7.add(strC);
                } else if (strC.startsWith("#EXT-X-SESSION-KEY")) {
                    ky0 ky0VarC = c(strC, i(strC, z0, "identity", map2), map2);
                    if (ky0VarC != null) {
                        String strJ4 = j(strC, y0, map2);
                        arrayList8.add(new ly0(("SAMPLE-AES-CENC".equals(strJ4) || "SAMPLE-AES-CTR".equals(strJ4)) ? "cenc" : "cbcs", true, ky0VarC));
                    }
                } else if (strC.startsWith("#EXT-X-STREAM-INF") || zStartsWith) {
                    boolean zContains = z4 | strC.contains("CLOSED-CAPTIONS=NONE");
                    int i17 = zStartsWith ? 16384 : 0;
                    int i18 = Integer.parseInt(j(strC, Y, Collections.EMPTY_MAP));
                    Matcher matcher = T.matcher(strC);
                    if (matcher.find()) {
                        String strGroup = matcher.group(1);
                        strGroup.getClass();
                        i4 = Integer.parseInt(strGroup);
                    } else {
                        i4 = -1;
                    }
                    boolean z6 = z2;
                    String strI4 = i(strC, a0, null, map2);
                    String strI5 = i(strC, b0, null, map2);
                    if (strI5 != null) {
                        int i19 = lw4.a;
                        String[] strArrSplit2 = strI5.split("x", -1);
                        int i20 = Integer.parseInt(strArrSplit2[0]);
                        i6 = Integer.parseInt(strArrSplit2[1]);
                        if (i20 <= 0 || i6 <= 0) {
                            i6 = -1;
                            i7 = -1;
                        } else {
                            i7 = i20;
                        }
                        i5 = i7;
                    } else {
                        i5 = -1;
                        i6 = -1;
                    }
                    String strI6 = i(strC, c0, null, map2);
                    float f = strI6 != null ? Float.parseFloat(strI6) : -1.0f;
                    String strI7 = i(strC, U, null, map2);
                    String strI8 = i(strC, V, null, map2);
                    String strI9 = i(strC, W, null, map2);
                    String strI10 = i(strC, X, null, map2);
                    if (zStartsWith) {
                        uriH = wb6.h(str3, j(strC, pattern, map2));
                    } else {
                        if (!l65Var.z()) {
                            throw nx2.b("#EXT-X-STREAM-INF must be followed by another line", null);
                        }
                        uriH = wb6.h(str3, l(l65Var.C(), map2));
                    }
                    Uri uri2 = uriH;
                    lc1 lc1Var2 = new lc1();
                    lc1Var2.a = Integer.toString(arrayList2.size());
                    lc1Var2.k = nl2.n("application/x-mpegURL");
                    lc1Var2.i = strI4;
                    lc1Var2.g = i4;
                    lc1Var2.h = i18;
                    lc1Var2.r = i5;
                    lc1Var2.s = i6;
                    lc1Var2.t = f;
                    lc1Var2.f = i17;
                    arrayList2.add(new gm1(uri2, new mc1(lc1Var2), strI7, strI8, strI9, strI10));
                    ArrayList arrayList24 = (ArrayList) map.get(uri2);
                    if (arrayList24 == null) {
                        arrayList24 = new ArrayList();
                        map.put(uri2, arrayList24);
                    }
                    arrayList24.add(new bn1(i4, strI7, strI8, strI9, strI10, i18));
                    z = zContains;
                    z2 = z6;
                }
                arrayList6 = arrayList10;
                arrayList9 = arrayList23;
                arrayList8 = arrayList8;
                arrayList5 = arrayList5;
                arrayList4 = arrayList4;
                arrayList3 = arrayList3;
            }
            arrayList5 = arrayList5;
            arrayList8 = arrayList8;
            z = z4;
            arrayList6 = arrayList10;
            arrayList9 = arrayList23;
            arrayList8 = arrayList8;
            arrayList5 = arrayList5;
            arrayList4 = arrayList4;
            arrayList3 = arrayList3;
        }
    }

    public static boolean f(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return "YES".equals(matcher.group(1));
        }
        return false;
    }

    public static double g(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -9.223372036854776E18d;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Double.parseDouble(strGroup);
    }

    public static long h(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (!matcher.find()) {
            return -1L;
        }
        String strGroup = matcher.group(1);
        strGroup.getClass();
        return Long.parseLong(strGroup);
    }

    public static String i(String str, Pattern pattern, String str2, Map map) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
            str2.getClass();
        }
        return (map.isEmpty() || str2 == null) ? str2 : l(str2, map);
    }

    public static String j(String str, Pattern pattern, Map map) throws nx2 {
        String strI = i(str, pattern, null, map);
        if (strI != null) {
            return strI;
        }
        throw nx2.b("Couldn't match " + pattern.pattern() + " in " + str, null);
    }

    public static String l(String str, Map map) {
        Matcher matcher = S0.matcher(str);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (map.containsKey(strGroup)) {
                matcher.appendReplacement(stringBuffer, Matcher.quoteReplacement((String) map.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX WARN: Code duplicated, block: B:107:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:0x0047 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x003f A[Catch: all -> 0x0098, TryCatch #2 {all -> 0x0098, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:45:0x009b, B:47:0x00a3, B:49:0x00ab, B:51:0x00b3, B:53:0x00bb, B:55:0x00c3, B:57:0x00cb, B:59:0x00d3, B:62:0x00dc, B:63:0x00e0, B:71:0x0106, B:72:0x010c, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:84:0x000f }] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048 A[Catch: all -> 0x0098, LOOP:2: B:17:0x003c->B:22:0x0048, LOOP_END, TryCatch #2 {all -> 0x0098, blocks: (B:3:0x000f, B:5:0x0018, B:7:0x0020, B:10:0x0029, B:32:0x0069, B:34:0x006f, B:37:0x007a, B:39:0x0082, B:45:0x009b, B:47:0x00a3, B:49:0x00ab, B:51:0x00b3, B:53:0x00bb, B:55:0x00c3, B:57:0x00cb, B:59:0x00d3, B:62:0x00dc, B:63:0x00e0, B:71:0x0106, B:72:0x010c, B:13:0x0030, B:15:0x0036, B:19:0x003f, B:22:0x0048, B:24:0x0051, B:26:0x0057, B:28:0x005d, B:29:0x0062), top: B:84:0x000f }] */
    @Override // defpackage.ox2
    public final Object k(Uri uri, gn0 gn0Var) throws nx2 {
        int i;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(gn0Var));
        ArrayDeque arrayDeque = new ArrayDeque();
        try {
            int i2 = bufferedReader.read();
            boolean zN = false;
            if (i2 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i2 = bufferedReader.read();
                    while (i2 != -1) {
                        i2 = bufferedReader.read();
                    }
                    i = 0;
                    while (true) {
                        if (i < 7) {
                            while (i2 != -1) {
                                i2 = bufferedReader.read();
                            }
                            zN = lw4.N(i2);
                            break;
                        }
                        if (i2 != "#EXTM3U".charAt(i)) {
                            break;
                            break;
                        }
                        i2 = bufferedReader.read();
                        i++;
                    }
                }
            } else {
                while (i2 != -1 && Character.isWhitespace(i2)) {
                    i2 = bufferedReader.read();
                }
                i = 0;
                while (true) {
                    if (i < 7) {
                        while (i2 != -1 && Character.isWhitespace(i2) && !lw4.N(i2)) {
                            i2 = bufferedReader.read();
                        }
                        zN = lw4.N(i2);
                        break;
                    }
                    if (i2 != "#EXTM3U".charAt(i)) {
                        break;
                    }
                    i2 = bufferedReader.read();
                    i++;
                }
            }
            if (!zN) {
                throw nx2.b("Input does not start with the #EXTM3U header.", null);
            }
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    int i3 = lw4.a;
                    try {
                        bufferedReader.close();
                    } catch (IOException unused) {
                    }
                    throw nx2.b("Failed to parse the playlist, could not identify any tags.", null);
                }
                String strTrim = line.trim();
                if (!strTrim.isEmpty()) {
                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                        arrayDeque.add(strTrim);
                        hm1 hm1VarE = e(new l65(arrayDeque, bufferedReader), uri.toString());
                        int i4 = lw4.a;
                        try {
                            bufferedReader.close();
                        } catch (IOException unused2) {
                        }
                        return hm1VarE;
                    }
                    if (!strTrim.startsWith("#EXT-X-TARGETDURATION") && !strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") && !strTrim.startsWith("#EXTINF") && !strTrim.startsWith("#EXT-X-KEY") && !strTrim.startsWith("#EXT-X-BYTERANGE") && !strTrim.equals("#EXT-X-DISCONTINUITY") && !strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") && !strTrim.equals("#EXT-X-ENDLIST")) {
                        arrayDeque.add(strTrim);
                    }
                    arrayDeque.add(strTrim);
                    dm1 dm1VarD = d(this.R, this.S, new l65(arrayDeque, bufferedReader), uri.toString());
                    int i5 = lw4.a;
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                    return dm1VarD;
                }
            }
        } catch (Throwable th) {
            int i6 = lw4.a;
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }
}
