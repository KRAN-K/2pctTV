package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w04 {
    public static volatile String b;
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final List c = jc0.v("dvh1", "dvhe", "dav1", "dvav", "dva1");

    public static String a(mc1 mc1Var) {
        if (mc1Var == null) {
            return null;
        }
        int i = mc1Var.A;
        String str = mc1Var.m;
        if (xv1.a(str, "audio/eac3-joc")) {
            return "Atmos";
        }
        if (xv1.a(str, "audio/true-hd") && i > 8) {
            return "Atmos";
        }
        String str2 = mc1Var.j;
        if (str2 != null) {
            String lowerCase = str2.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (c24.w(lowerCase, "ec+3", false)) {
                return "Atmos";
            }
        }
        if (i == -1) {
            return null;
        }
        if (i == 6) {
            return "5.1";
        }
        if (i == 8) {
            return "7.1";
        }
        if (i == 1) {
            return "1.0";
        }
        if (i == 2) {
            return "2.0";
        }
        return i + " ch";
    }

    public static a42 b(mc1 mc1Var, mc1 mc1Var2) {
        a42 a42VarD = v66.d();
        if (d(mc1Var)) {
            a42VarD.add("Dolby Vision");
        } else if (xv1.a(e(mc1Var), "HDR10")) {
            a42VarD.add("HDR");
        } else if (xv1.a(e(mc1Var), "HLG")) {
            a42VarD.add("HLG");
        }
        String strA = a(mc1Var2);
        if (strA != null) {
            int iHashCode = strA.hashCode();
            if (iHashCode != 52408) {
                if (iHashCode != 54330) {
                    if (iHashCode == 63592926 && strA.equals("Atmos")) {
                        a42VarD.add("Atmos");
                    }
                } else if (strA.equals("7.1")) {
                    a42VarD.add("7.1");
                }
            } else if (strA.equals("5.1")) {
                a42VarD.add("5.1");
            }
        }
        return v66.a(a42VarD);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x009e  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ed  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String c(mc1 mc1Var) {
        String lowerCase;
        if (mc1Var != null) {
            String str = mc1Var.j;
            if (str != null) {
                lowerCase = str.toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (lowerCase == null) {
                lowerCase = "";
            }
            String str2 = mc1Var.m;
            String str3 = "Dolby Digital+";
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -2123537834:
                        if (!str2.equals("audio/eac3-joc")) {
                            if (!k24.u(lowerCase, "ec-3", false) && !k24.u(lowerCase, "ec+3", false)) {
                                if (k24.u(lowerCase, "ac-3", false)) {
                                    str3 = "Dolby Digital";
                                } else if (!k24.u(lowerCase, "mp4a", false)) {
                                    str3 = null;
                                } else {
                                    str3 = "AAC";
                                }
                            }
                        }
                        break;
                    case -1365340241:
                        if (str2.equals("audio/vnd.dts.hd;profile=lbr")) {
                            str3 = "DTS";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case -1095064472:
                        if (str2.equals("audio/vnd.dts")) {
                            str3 = "DTS";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case -432837259:
                        if (str2.equals("audio/mpeg-L2")) {
                            str3 = "MP3";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case -53558318:
                        if (str2.equals("audio/mp4a-latm")) {
                            str3 = "AAC";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 187078296:
                        if (str2.equals("audio/ac3")) {
                            str3 = "Dolby Digital";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 187078297:
                        if (str2.equals("audio/ac4")) {
                            str3 = "Dolby AC-4";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 550520934:
                        if (str2.equals("audio/vnd.dts.uhd;profile=p2")) {
                            str3 = "DTS";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 1504578661:
                        if (!str2.equals("audio/eac3")) {
                            if (!k24.u(lowerCase, "ec-3", false)) {
                                if (k24.u(lowerCase, "ac-3", false)) {
                                    str3 = "Dolby Digital";
                                } else if (!k24.u(lowerCase, "mp4a", false)) {
                                    str3 = null;
                                } else {
                                    str3 = "AAC";
                                }
                            }
                        }
                        break;
                    case 1504619009:
                        if (str2.equals("audio/flac")) {
                            str3 = "FLAC";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 1504831518:
                        if (str2.equals("audio/mpeg")) {
                            str3 = "MP3";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 1504891608:
                        if (str2.equals("audio/opus")) {
                            str3 = "Opus";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 1505942594:
                        if (str2.equals("audio/vnd.dts.hd")) {
                            str3 = "DTS";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    case 1556697186:
                        if (str2.equals("audio/true-hd")) {
                            str3 = "Dolby TrueHD";
                        } else if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                    default:
                        if (!k24.u(lowerCase, "ec-3", false)) {
                            if (k24.u(lowerCase, "ac-3", false)) {
                                str3 = "Dolby Digital";
                            } else if (!k24.u(lowerCase, "mp4a", false)) {
                                str3 = null;
                            } else {
                                str3 = "AAC";
                            }
                        }
                        break;
                }
            } else if (!k24.u(lowerCase, "ec-3", false)) {
                if (k24.u(lowerCase, "ac-3", false)) {
                    str3 = "Dolby Digital";
                } else if (!k24.u(lowerCase, "mp4a", false)) {
                    str3 = "AAC";
                } else {
                    str3 = null;
                }
            }
            List listV = yg.v(new String[]{str3, a(mc1Var)});
            List list = !((ArrayList) listV).isEmpty() ? listV : null;
            if (list != null) {
                return ic0.a0(list, " · ", null, null, null, 62);
            }
        }
        return null;
    }

    public static boolean d(mc1 mc1Var) {
        if (mc1Var != null) {
            if (xv1.a(mc1Var.m, "video/dolby-vision")) {
                return true;
            }
            String str = mc1Var.j;
            if (str != null) {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                xv1.e(lowerCase, "toLowerCase(...)");
                List list = c;
                if (list == null || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (c24.w(lowerCase, (String) it.next(), false)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static String e(mc1 mc1Var) {
        if (mc1Var != null) {
            if (d(mc1Var)) {
                return "Dolby Vision";
            }
            rc0 rc0Var = mc1Var.z;
            Integer numValueOf = rc0Var != null ? Integer.valueOf(rc0Var.c) : null;
            if (numValueOf != null && numValueOf.intValue() == 6) {
                return "HDR10";
            }
            if (numValueOf != null && numValueOf.intValue() == 7) {
                return "HLG";
            }
        }
        return null;
    }
}
