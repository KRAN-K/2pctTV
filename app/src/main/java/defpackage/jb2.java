package defpackage;

import android.media.MediaCodecInfo;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jb2 {
    public static final Pattern a = Pattern.compile("^\\D?(\\d+)$");
    public static final HashMap b = new HashMap();
    public static int c = -1;

    public static void a(String str, ArrayList arrayList) {
        if ("audio/raw".equals(str)) {
            if (lw4.a < 26 && lw4.b.equals("R9") && arrayList.size() == 1 && ((wa2) arrayList.get(0)).a.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
                arrayList.add(wa2.h("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, false));
            }
            Collections.sort(arrayList, new ae0(new y61(11), 1));
        }
        int i = lw4.a;
        if (i < 21 && arrayList.size() > 1) {
            String str2 = ((wa2) arrayList.get(0)).a;
            if ("OMX.SEC.mp3.dec".equals(str2) || "OMX.SEC.MP3.Decoder".equals(str2) || "OMX.brcm.audio.mp3.decoder".equals(str2)) {
                Collections.sort(arrayList, new ae0(new y61(12), 1));
            }
        }
        if (i >= 32 || arrayList.size() <= 1 || !"OMX.qti.audio.decoder.flac".equals(((wa2) arrayList.get(0)).a)) {
            return;
        }
        arrayList.add((wa2) arrayList.remove(0));
    }

    public static String b(mc1 mc1Var) {
        Pair pairD;
        if ("audio/eac3-joc".equals(mc1Var.m)) {
            return "audio/eac3";
        }
        if (!"video/dolby-vision".equals(mc1Var.m) || (pairD = d(mc1Var)) == null) {
            return null;
        }
        int iIntValue = ((Integer) pairD.first).intValue();
        if (iIntValue == 16 || iIntValue == 256) {
            return "video/hevc";
        }
        if (iIntValue == 512) {
            return "video/avc";
        }
        if (iIntValue == 1024) {
            return "video/av01";
        }
        return null;
    }

    public static String c(MediaCodecInfo mediaCodecInfo, String str, String str2) {
        for (String str3 : mediaCodecInfo.getSupportedTypes()) {
            if (str3.equalsIgnoreCase(str2)) {
                return str3;
            }
        }
        if (str2.equals("video/dolby-vision")) {
            if ("OMX.MS.HEVCDV.Decoder".equals(str)) {
                return "video/hevcdv";
            }
            if ("OMX.RTK.video.decoder".equals(str) || "OMX.realtek.video.decoder.tunneled".equals(str)) {
                return "video/dv_hevc";
            }
            return null;
        }
        if (str2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(str)) {
            return "audio/x-lg-alac";
        }
        if (str2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(str)) {
            return "audio/x-lg-flac";
        }
        if (str2.equals("audio/ac3") && "OMX.lge.ac3.decoder".equals(str)) {
            return "audio/lg-ac3";
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:100:0x018a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0193  */
    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:111:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:112:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:115:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:119:0x01be  */
    /* JADX WARN: Code duplicated, block: B:120:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:123:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:124:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:127:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:128:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:131:0x01da  */
    /* JADX WARN: Code duplicated, block: B:132:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:135:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:136:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:139:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:142:0x01f7  */
    /* JADX WARN: Code duplicated, block: B:143:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:144:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:145:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:146:0x0200  */
    /* JADX WARN: Code duplicated, block: B:147:0x0202  */
    /* JADX WARN: Code duplicated, block: B:148:0x0204  */
    /* JADX WARN: Code duplicated, block: B:149:0x0207  */
    /* JADX WARN: Code duplicated, block: B:150:0x020a  */
    /* JADX WARN: Code duplicated, block: B:151:0x020d  */
    /* JADX WARN: Code duplicated, block: B:152:0x0210  */
    /* JADX WARN: Code duplicated, block: B:153:0x0213  */
    /* JADX WARN: Code duplicated, block: B:155:0x0217  */
    /* JADX WARN: Code duplicated, block: B:157:0x021d  */
    /* JADX WARN: Code duplicated, block: B:161:0x0235  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:283:0x0395 A[PHI: r1
  0x0395: PHI (r1v118 int) = (r1v11 int), (r1v119 int), (r1v120 int), (r1v121 int), (r1v122 int) binds: [B:265:0x0370, B:267:0x0374, B:269:0x0378, B:271:0x037c, B:273:0x0380] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:311:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:314:0x03fe  */
    /* JADX WARN: Code duplicated, block: B:80:0x014b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0151  */
    /* JADX WARN: Code duplicated, block: B:84:0x0155  */
    /* JADX WARN: Code duplicated, block: B:85:0x0159  */
    /* JADX WARN: Code duplicated, block: B:87:0x0160  */
    /* JADX WARN: Code duplicated, block: B:88:0x0163  */
    /* JADX WARN: Code duplicated, block: B:91:0x016c  */
    /* JADX WARN: Code duplicated, block: B:92:0x0170  */
    /* JADX WARN: Code duplicated, block: B:95:0x0179  */
    /* JADX WARN: Code duplicated, block: B:96:0x017d  */
    /* JADX WARN: Code duplicated, block: B:99:0x0186  */
    public static Pair d(mc1 mc1Var) {
        byte b2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        Integer numValueOf;
        int i8;
        int i9;
        Integer num;
        Integer num2;
        String str;
        Integer num3 = 2048;
        String str2 = mc1Var.j;
        rc0 rc0Var = mc1Var.z;
        if (str2 != null) {
            String[] strArrSplit = str2.split("\\.");
            boolean zEquals = "video/dolby-vision".equals(mc1Var.m);
            Pattern pattern = a;
            if (zEquals) {
                if (strArrSplit.length < 3) {
                    sc0.q("Ignoring malformed Dolby Vision codec string: ", str2);
                    return null;
                }
                Matcher matcher = pattern.matcher(strArrSplit[1]);
                if (!matcher.matches()) {
                    sc0.q("Ignoring malformed Dolby Vision codec string: ", str2);
                    return null;
                }
                String strGroup = matcher.group(1);
                if (strGroup != null) {
                    num = 1024;
                    switch (strGroup) {
                        case "00":
                            num2 = 1;
                            break;
                        case "01":
                            num2 = 2;
                            break;
                        case "02":
                            num2 = 4;
                            break;
                        case "03":
                            num2 = 8;
                            break;
                        case "04":
                            num2 = 16;
                            break;
                        case "05":
                            num2 = 32;
                            break;
                        case "06":
                            num2 = 64;
                            break;
                        case "07":
                            num2 = 128;
                            break;
                        case "08":
                            num2 = 256;
                            break;
                        case "09":
                            num2 = 512;
                            break;
                        case "10":
                            num2 = 1024;
                            break;
                    }
                    if (num2 == null) {
                        sc0.q("Unknown Dolby Vision profile string: ", strGroup);
                        return null;
                    }
                    str = strArrSplit[2];
                    if (str == null) {
                        switch (str) {
                            case "01":
                                num3 = 1;
                                break;
                            case "02":
                                num3 = 2;
                                break;
                            case "03":
                                num3 = 4;
                                break;
                            case "04":
                                num3 = 8;
                                break;
                            case "05":
                                num3 = 16;
                                break;
                            case "06":
                                num3 = 32;
                                break;
                            case "07":
                                num3 = 64;
                                break;
                            case "08":
                                num3 = 128;
                                break;
                            case "09":
                                num3 = 256;
                                break;
                            case "10":
                                num3 = 512;
                                break;
                            case "11":
                                num3 = num;
                                break;
                            case "12":
                                break;
                            case "13":
                                num3 = 4096;
                                break;
                            default:
                                num3 = null;
                                break;
                        }
                    } else {
                        num3 = null;
                    }
                    if (num3 == null) {
                        return new Pair(num2, num3);
                    }
                    sc0.q("Unknown Dolby Vision level string: ", str);
                    return null;
                }
                num = 1024;
                num2 = null;
                if (num2 == null) {
                    sc0.q("Unknown Dolby Vision profile string: ", strGroup);
                    return null;
                }
                str = strArrSplit[2];
                if (str == null) {
                    switch (str) {
                        case 1537:
                            if (str.equals("01")) {
                            }
                            break;
                        case 1538:
                            if (str.equals("02")) {
                            }
                            break;
                        case 1539:
                            if (str.equals("03")) {
                            }
                            break;
                        case 1540:
                            if (str.equals("04")) {
                            }
                            break;
                        case 1541:
                            if (str.equals("05")) {
                            }
                            break;
                        case 1542:
                            if (str.equals("06")) {
                            }
                            break;
                        case 1543:
                            if (str.equals("07")) {
                            }
                            break;
                        case 1544:
                            if (str.equals("08")) {
                            }
                            break;
                        case 1545:
                            if (str.equals("09")) {
                            }
                            break;
                        case 1567:
                            if (str.equals("10")) {
                            }
                            break;
                        case 1568:
                            if (str.equals("11")) {
                            }
                            break;
                        case 1569:
                            if (str.equals("12")) {
                            }
                            break;
                        case 1570:
                            if (str.equals("13")) {
                            }
                            break;
                        default:
                            break;
                    }
                    /*  JADX ERROR: Method code generation error
                        java.lang.NullPointerException: Switch insn not found in header
                        	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                        	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                        	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                        	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                        	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.dex.regions.Region.generate(Region.java:35)
                        	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                        	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                        	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$2(ClassGen.java:299)
                        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                        */
                    /*
                        Method dump skipped, instruction units count: 2414
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.jb2.d(mc1):android.util.Pair");
                }

                public static synchronized List e(String str, boolean z, boolean z2) {
                    try {
                        fb2 fb2Var = new fb2(str, z, z2);
                        HashMap map = b;
                        List list = (List) map.get(fb2Var);
                        if (list != null) {
                            return list;
                        }
                        int i = lw4.a;
                        ArrayList arrayListF = f(fb2Var, i >= 21 ? new jf4(z, z2) : new gl0(20));
                        if (z && arrayListF.isEmpty() && 21 <= i && i <= 23) {
                            arrayListF = f(fb2Var, new gl0(20));
                            if (!arrayListF.isEmpty()) {
                                qi5.g("MediaCodecList API didn't list secure decoder for: " + str + ". Assuming: " + ((wa2) arrayListF.get(0)).a);
                            }
                        }
                        a(str, arrayListF);
                        st1 st1VarM = st1.m(arrayListF);
                        map.put(fb2Var, st1VarM);
                        return st1VarM;
                    } catch (Throwable th) {
                        throw th;
                    }
                }

                public static ArrayList f(fb2 fb2Var, hb2 hb2Var) throws gb2 {
                    String strC;
                    String str;
                    String str2;
                    fb2 fb2Var2 = fb2Var;
                    boolean z = fb2Var2.b;
                    try {
                        ArrayList arrayList = new ArrayList();
                        String str3 = fb2Var2.a;
                        int iJ = hb2Var.j();
                        boolean zO = hb2Var.o();
                        int i = 0;
                        while (i < iJ) {
                            MediaCodecInfo mediaCodecInfoB = hb2Var.b(i);
                            int i2 = lw4.a;
                            if (i2 < 29 || !mediaCodecInfoB.isAlias()) {
                                String name = mediaCodecInfoB.getName();
                                if (h(mediaCodecInfoB, name, zO, str3) && (strC = c(mediaCodecInfoB, name, str3)) != null) {
                                    try {
                                        MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodecInfoB.getCapabilitiesForType(strC);
                                        boolean zD = hb2Var.d("tunneled-playback", strC, capabilitiesForType);
                                        boolean zI = hb2Var.i("tunneled-playback", capabilitiesForType);
                                        boolean z2 = fb2Var2.c;
                                        if ((z2 || !zI) && (!z2 || zD)) {
                                            boolean zD2 = hb2Var.d("secure-playback", strC, capabilitiesForType);
                                            boolean zI2 = hb2Var.i("secure-playback", capabilitiesForType);
                                            if ((z || !zI2) && (!z || zD2)) {
                                                boolean zIsHardwareAccelerated = i2 >= 29 ? mediaCodecInfoB.isHardwareAccelerated() : !i(mediaCodecInfoB, str3);
                                                i(mediaCodecInfoB, str3);
                                                if (i2 >= 29) {
                                                    mediaCodecInfoB.isVendor();
                                                } else {
                                                    String strB = p26.b(mediaCodecInfoB.getName());
                                                    if (!strB.startsWith("omx.google.") && !strB.startsWith("c2.android.")) {
                                                        strB.startsWith("c2.google.");
                                                    }
                                                }
                                                if (!(zO && z == zD2) && (zO || z)) {
                                                    boolean z3 = zIsHardwareAccelerated;
                                                    str2 = name;
                                                    if (!zO && zD2) {
                                                        str = strC;
                                                        try {
                                                            arrayList.add(wa2.h(str2 + ".secure", str3, str, capabilitiesForType, z3, true));
                                                            break;
                                                        } catch (Exception e) {
                                                            e = e;
                                                            if (lw4.a <= 23 || arrayList.isEmpty()) {
                                                                qi5.d("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                                throw e;
                                                            }
                                                            qi5.d("MediaCodecUtil", "Skipping codec " + str2 + " (failed to query capabilities)");
                                                            i++;
                                                            fb2Var2 = fb2Var;
                                                        }
                                                    }
                                                } else {
                                                    str = strC;
                                                    try {
                                                        wa2 wa2VarH = wa2.h(name, str3, str, capabilitiesForType, zIsHardwareAccelerated, false);
                                                        str2 = name;
                                                        try {
                                                            arrayList.add(wa2VarH);
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            str = str;
                                                            if (lw4.a <= 23) {
                                                            }
                                                            qi5.d("MediaCodecUtil", "Failed to query codec " + str2 + " (" + str + ")");
                                                            throw e;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        str2 = name;
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        str = strC;
                                        str2 = name;
                                    }
                                }
                            }
                            i++;
                            fb2Var2 = fb2Var;
                        }
                        return arrayList;
                    } catch (Exception e5) {
                        throw new gb2("Failed to query underlying media codecs", e5);
                    }
                }

                public static dj3 g(eb2 eb2Var, mc1 mc1Var, boolean z, boolean z2) {
                    List listH = eb2Var.h(mc1Var.m, z, z2);
                    String strB = b(mc1Var);
                    List listH2 = strB == null ? dj3.V : eb2Var.h(strB, z, z2);
                    pt1 pt1VarL = st1.l();
                    pt1VarL.c(listH);
                    pt1VarL.c(listH2);
                    return pt1VarL.f();
                }

                public static boolean h(MediaCodecInfo mediaCodecInfo, String str, boolean z, String str2) {
                    if (mediaCodecInfo.isEncoder()) {
                        return false;
                    }
                    if (!z && str.endsWith(".secure")) {
                        return false;
                    }
                    int i = lw4.a;
                    if (i < 21 && ("CIPAACDecoder".equals(str) || "CIPMP3Decoder".equals(str) || "CIPVorbisDecoder".equals(str) || "CIPAMRNBDecoder".equals(str) || "AACDecoder".equals(str) || "MP3Decoder".equals(str))) {
                        return false;
                    }
                    if (i < 24 && (("OMX.SEC.aac.dec".equals(str) || "OMX.Exynos.AAC.Decoder".equals(str)) && "samsung".equals(lw4.c))) {
                        String str3 = lw4.b;
                        if (str3.startsWith("zeroflte") || str3.startsWith("zerolte") || str3.startsWith("zenlte") || "SC-05G".equals(str3) || "marinelteatt".equals(str3) || "404SC".equals(str3) || "SC-04G".equals(str3) || "SCV31".equals(str3)) {
                            return false;
                        }
                    }
                    if (i == 19 && "OMX.SEC.vp8.dec".equals(str) && "samsung".equals(lw4.c)) {
                        String str4 = lw4.b;
                        if (str4.startsWith("d2") || str4.startsWith("serrano") || str4.startsWith("jflte") || str4.startsWith("santos") || str4.startsWith("t0")) {
                            return false;
                        }
                    }
                    if (i == 19 && lw4.b.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(str)) {
                        return false;
                    }
                    return (i <= 23 && "audio/eac3-joc".equals(str2) && "OMX.MTK.AUDIO.DECODER.DSPAC3".equals(str)) ? false : true;
                }

                public static boolean i(MediaCodecInfo mediaCodecInfo, String str) {
                    if (lw4.a >= 29) {
                        return mediaCodecInfo.isSoftwareOnly();
                    }
                    if (nl2.j(str)) {
                        return true;
                    }
                    String strB = p26.b(mediaCodecInfo.getName());
                    if (strB.startsWith("arc.")) {
                        return false;
                    }
                    if (strB.startsWith("omx.google.") || strB.startsWith("omx.ffmpeg.")) {
                        return true;
                    }
                    if ((strB.startsWith("omx.sec.") && strB.contains(".sw.")) || strB.equals("omx.qcom.video.decoder.hevcswvdec") || strB.startsWith("c2.android.") || strB.startsWith("c2.google.")) {
                        return true;
                    }
                    return (strB.startsWith("omx.") || strB.startsWith("c2.")) ? false : true;
                }

                public static int j() {
                    MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
                    int i;
                    if (c == -1) {
                        int iMax = 0;
                        List listE = e("video/avc", false, false);
                        wa2 wa2Var = listE.isEmpty() ? null : (wa2) listE.get(0);
                        if (wa2Var != null) {
                            MediaCodecInfo.CodecCapabilities codecCapabilities = wa2Var.d;
                            if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                                codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                            }
                            int length = codecProfileLevelArr.length;
                            int iMax2 = 0;
                            while (iMax < length) {
                                int i2 = codecProfileLevelArr[iMax].level;
                                if (i2 != 1 && i2 != 2) {
                                    switch (i2) {
                                        case 8:
                                        case 16:
                                        case 32:
                                            i = 101376;
                                            break;
                                        case 64:
                                            i = 202752;
                                            break;
                                        case 128:
                                        case 256:
                                            i = 414720;
                                            break;
                                        case 512:
                                            i = 921600;
                                            break;
                                        case 1024:
                                            i = 1310720;
                                            break;
                                        case 2048:
                                        case 4096:
                                            i = 2097152;
                                            break;
                                        case 8192:
                                            i = 2228224;
                                            break;
                                        case 16384:
                                            i = 5652480;
                                            break;
                                        case 32768:
                                        case 65536:
                                            i = 9437184;
                                            break;
                                        case 131072:
                                        case 262144:
                                        case 524288:
                                            i = 35651584;
                                            break;
                                        default:
                                            i = -1;
                                            break;
                                    }
                                } else {
                                    i = 25344;
                                }
                                iMax2 = Math.max(i, iMax2);
                                iMax++;
                            }
                            iMax = Math.max(iMax2, lw4.a >= 21 ? 345600 : 172800);
                        }
                        c = iMax;
                    }
                    return c;
                }
            }
