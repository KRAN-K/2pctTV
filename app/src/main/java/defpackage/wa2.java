package defpackage;

import android.graphics.Point;
import android.media.MediaCodecInfo;
import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wa2 {
    public final String a;
    public final String b;
    public final String c;
    public final MediaCodecInfo.CodecCapabilities d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public wa2(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2, boolean z3) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = codecCapabilities;
        this.g = z;
        this.e = z2;
        this.f = z3;
        this.h = nl2.m(str2);
    }

    public static boolean a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        int widthAlignment = videoCapabilities.getWidthAlignment();
        int heightAlignment = videoCapabilities.getHeightAlignment();
        Point point = new Point(lw4.f(i, widthAlignment) * widthAlignment, lw4.f(i2, heightAlignment) * heightAlignment);
        int i3 = point.x;
        int i4 = point.y;
        return (d == -1.0d || d < 1.0d) ? videoCapabilities.isSizeSupported(i3, i4) : videoCapabilities.areSizeAndRateSupported(i3, i4, Math.floor(d));
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0039  */
    public static wa2 h(String str, String str2, String str3, MediaCodecInfo.CodecCapabilities codecCapabilities, boolean z, boolean z2) {
        boolean z3;
        if (codecCapabilities == null || !codecCapabilities.isFeatureSupported("adaptive-playback")) {
            z3 = false;
        } else {
            if (lw4.a <= 22) {
                String str4 = lw4.d;
                if (("ODROID-XU3".equals(str4) || "Nexus 10".equals(str4)) && ("OMX.Exynos.AVC.Decoder".equals(str) || "OMX.Exynos.AVC.Decoder.secure".equals(str))) {
                    z3 = false;
                }
            }
            z3 = true;
        }
        if (codecCapabilities != null && lw4.a >= 21) {
            codecCapabilities.isFeatureSupported("tunneled-playback");
        }
        return new wa2(str, str2, str3, codecCapabilities, z, z3, z2 || (codecCapabilities != null && lw4.a >= 21 && codecCapabilities.isFeatureSupported("secure-playback")));
    }

    public final ko0 b(mc1 mc1Var, mc1 mc1Var2) {
        mc1 mc1Var3;
        mc1 mc1Var4;
        String str = mc1Var.m;
        rc0 rc0Var = mc1Var.z;
        String str2 = mc1Var2.m;
        rc0 rc0Var2 = mc1Var2.z;
        int i = !lw4.a(str, str2) ? 8 : 0;
        if (this.h) {
            if (mc1Var.v != mc1Var2.v) {
                i |= 1024;
            }
            if (!this.e && (mc1Var.s != mc1Var2.s || mc1Var.t != mc1Var2.t)) {
                i |= 512;
            }
            if ((!rc0.e(rc0Var) || !rc0.e(rc0Var2)) && !lw4.a(rc0Var, rc0Var2)) {
                i |= 2048;
            }
            if (lw4.d.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(this.a) && !mc1Var.b(mc1Var2)) {
                i |= 2;
            }
            if (i == 0) {
                return new ko0(this.a, mc1Var, mc1Var2, mc1Var.b(mc1Var2) ? 3 : 2, 0);
            }
            mc1Var3 = mc1Var;
            mc1Var4 = mc1Var2;
        } else {
            mc1Var3 = mc1Var;
            mc1Var4 = mc1Var2;
            if (mc1Var3.A != mc1Var4.A) {
                i |= 4096;
            }
            if (mc1Var3.B != mc1Var4.B) {
                i |= 8192;
            }
            if (mc1Var3.C != mc1Var4.C) {
                i |= 16384;
            }
            String str3 = this.b;
            if (i == 0 && "audio/mp4a-latm".equals(str3)) {
                Pair pairD = jb2.d(mc1Var3);
                Pair pairD2 = jb2.d(mc1Var4);
                if (pairD != null && pairD2 != null) {
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int iIntValue2 = ((Integer) pairD2.first).intValue();
                    if (iIntValue == 42 && iIntValue2 == 42) {
                        return new ko0(this.a, mc1Var3, mc1Var4, 3, 0);
                    }
                }
            }
            if (!mc1Var3.b(mc1Var4)) {
                i |= 32;
            }
            if ("audio/opus".equals(str3)) {
                i |= 2;
            }
            if (i == 0) {
                return new ko0(this.a, mc1Var3, mc1Var4, 1, 0);
            }
        }
        return new ko0(this.a, mc1Var3, mc1Var4, 0, i);
    }

    public final boolean c(mc1 mc1Var, boolean z) {
        MediaCodecInfo.CodecProfileLevel[] codecProfileLevelArr;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        Pair pairD = jb2.d(mc1Var);
        if (pairD != null) {
            int iIntValue = ((Integer) pairD.first).intValue();
            int iIntValue2 = ((Integer) pairD.second).intValue();
            boolean zEquals = "video/dolby-vision".equals(mc1Var.m);
            int i = 8;
            String str = this.b;
            if (zEquals) {
                if ("video/avc".equals(str)) {
                    iIntValue = 8;
                } else if ("video/hevc".equals(str)) {
                    iIntValue = 2;
                }
                iIntValue2 = 0;
            }
            if (this.h || iIntValue == 42) {
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                if (codecCapabilities == null || (codecProfileLevelArr = codecCapabilities.profileLevels) == null) {
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[0];
                }
                if (lw4.a <= 23 && "video/x-vnd.on2.vp9".equals(str) && codecProfileLevelArr.length == 0) {
                    int iIntValue3 = (codecCapabilities == null || (videoCapabilities = codecCapabilities.getVideoCapabilities()) == null) ? 0 : ((Integer) videoCapabilities.getBitrateRange().getUpper()).intValue();
                    if (iIntValue3 >= 180000000) {
                        i = 1024;
                    } else if (iIntValue3 >= 120000000) {
                        i = 512;
                    } else if (iIntValue3 >= 60000000) {
                        i = 256;
                    } else if (iIntValue3 >= 30000000) {
                        i = 128;
                    } else if (iIntValue3 >= 18000000) {
                        i = 64;
                    } else if (iIntValue3 >= 12000000) {
                        i = 32;
                    } else if (iIntValue3 >= 7200000) {
                        i = 16;
                    } else if (iIntValue3 < 3600000) {
                        i = iIntValue3 >= 1800000 ? 4 : iIntValue3 >= 800000 ? 2 : 1;
                    }
                    MediaCodecInfo.CodecProfileLevel codecProfileLevel = new MediaCodecInfo.CodecProfileLevel();
                    codecProfileLevel.profile = 1;
                    codecProfileLevel.level = i;
                    codecProfileLevelArr = new MediaCodecInfo.CodecProfileLevel[]{codecProfileLevel};
                }
                for (MediaCodecInfo.CodecProfileLevel codecProfileLevel2 : codecProfileLevelArr) {
                    if (codecProfileLevel2.profile == iIntValue && (codecProfileLevel2.level >= iIntValue2 || !z)) {
                        if ("video/hevc".equals(str) && 2 == iIntValue) {
                            String str2 = lw4.b;
                            if ("sailfish".equals(str2) || "marlin".equals(str2)) {
                            }
                        }
                    }
                }
                g("codec.profileLevel, " + mc1Var.j + ", " + this.c);
                return false;
            }
        }
        return true;
    }

    public final boolean d(mc1 mc1Var) {
        int i;
        String str = mc1Var.m;
        String str2 = this.b;
        boolean z = str2.equals(str) || str2.equals(jb2.b(mc1Var));
        int i2 = mc1Var.t;
        int i3 = mc1Var.s;
        if (!z || !c(mc1Var, true)) {
            return false;
        }
        if (!this.h) {
            int i4 = lw4.a;
            if (i4 >= 21) {
                int i5 = mc1Var.B;
                MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
                if (i5 != -1) {
                    if (codecCapabilities == null) {
                        g("sampleRate.caps");
                        return false;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities == null) {
                        g("sampleRate.aCaps");
                        return false;
                    }
                    if (!audioCapabilities.isSampleRateSupported(i5)) {
                        g("sampleRate.support, " + i5);
                        return false;
                    }
                }
                int i6 = mc1Var.A;
                if (i6 != -1) {
                    if (codecCapabilities == null) {
                        g("channelCount.caps");
                        return false;
                    }
                    MediaCodecInfo.AudioCapabilities audioCapabilities2 = codecCapabilities.getAudioCapabilities();
                    if (audioCapabilities2 == null) {
                        g("channelCount.aCaps");
                        return false;
                    }
                    int maxInputChannelCount = audioCapabilities2.getMaxInputChannelCount();
                    if (maxInputChannelCount <= 1 && ((i4 < 26 || maxInputChannelCount <= 0) && !"audio/mpeg".equals(str2) && !"audio/3gpp".equals(str2) && !"audio/amr-wb".equals(str2) && !"audio/mp4a-latm".equals(str2) && !"audio/vorbis".equals(str2) && !"audio/opus".equals(str2) && !"audio/raw".equals(str2) && !"audio/flac".equals(str2) && !"audio/g711-alaw".equals(str2) && !"audio/g711-mlaw".equals(str2) && !"audio/gsm".equals(str2))) {
                        if ("audio/ac3".equals(str2)) {
                            i = 6;
                        } else {
                            i = "audio/eac3".equals(str2) ? 16 : 30;
                        }
                        StringBuilder sbM = sc0.m("AssumedMaxChannelAdjustment: ", this.a, ", [", " to ", maxInputChannelCount);
                        sbM.append(i);
                        sbM.append("]");
                        qi5.g(sbM.toString());
                        maxInputChannelCount = i;
                    }
                    if (maxInputChannelCount < i6) {
                        g("channelCount.support, " + i6);
                        return false;
                    }
                }
            }
        } else if (i3 > 0 && i2 > 0) {
            if (lw4.a >= 21) {
                return f(mc1Var.u, i3, i2);
            }
            boolean z2 = i3 * i2 <= jb2.j();
            if (!z2) {
                g("legacyFrameSize, " + i3 + "x" + i2);
            }
            return z2;
        }
        return true;
    }

    public final boolean e(mc1 mc1Var) {
        if (this.h) {
            return this.e;
        }
        Pair pairD = jb2.d(mc1Var);
        return pairD != null && ((Integer) pairD.first).intValue() == 42;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0053 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0055  */
    public final boolean f(double d, int i, int i2) {
        String str;
        Boolean bool;
        MediaCodecInfo.CodecCapabilities codecCapabilities = this.d;
        if (codecCapabilities == null) {
            g("sizeAndRate.caps");
            return false;
        }
        MediaCodecInfo.VideoCapabilities videoCapabilities = codecCapabilities.getVideoCapabilities();
        if (videoCapabilities == null) {
            g("sizeAndRate.vCaps");
            return false;
        }
        int i3 = lw4.a;
        if (i3 >= 29) {
            int iA = (i3 < 29 || ((bool = bk5.b) != null && bool.booleanValue())) ? 0 : xa2.a(videoCapabilities, i, i2, d);
            if (iA != 2) {
                if (iA == 1) {
                    StringBuilder sbK = sc0.k(i, i2, "sizeAndRate.cover, ", "x", "@");
                    sbK.append(d);
                    g(sbK.toString());
                    return false;
                }
                if (!a(videoCapabilities, i, i2, d)) {
                    if (i < i2) {
                        str = this.a;
                        if ("OMX.MTK.VIDEO.DECODER.HEVC".equals(str)) {
                            StringBuilder sbK2 = sc0.k(i, i2, "sizeAndRate.rotated, ", "x", "@");
                            sbK2.append(d);
                            StringBuilder sbT = t00.t("AssumedSupport [", sbK2.toString(), "] [", str, ", ");
                            sbT.append(this.b);
                            sbT.append("] [");
                            sbT.append(lw4.e);
                            sbT.append("]");
                            qi5.c(sbT.toString());
                            return true;
                        }
                        StringBuilder sbK3 = sc0.k(i, i2, "sizeAndRate.rotated, ", "x", "@");
                        sbK3.append(d);
                        StringBuilder sbT2 = t00.t("AssumedSupport [", sbK3.toString(), "] [", str, ", ");
                        sbT2.append(this.b);
                        sbT2.append("] [");
                        sbT2.append(lw4.e);
                        sbT2.append("]");
                        qi5.c(sbT2.toString());
                        return true;
                    }
                    StringBuilder sbK4 = sc0.k(i, i2, "sizeAndRate.support, ", "x", "@");
                    sbK4.append(d);
                    g(sbK4.toString());
                    return false;
                }
            }
        } else if (!a(videoCapabilities, i, i2, d)) {
            if (i < i2) {
                str = this.a;
                if (("OMX.MTK.VIDEO.DECODER.HEVC".equals(str) || !"mcv5a".equals(lw4.b)) && a(videoCapabilities, i2, i, d)) {
                    StringBuilder sbK5 = sc0.k(i, i2, "sizeAndRate.rotated, ", "x", "@");
                    sbK5.append(d);
                    StringBuilder sbT3 = t00.t("AssumedSupport [", sbK5.toString(), "] [", str, ", ");
                    sbT3.append(this.b);
                    sbT3.append("] [");
                    sbT3.append(lw4.e);
                    sbT3.append("]");
                    qi5.c(sbT3.toString());
                    return true;
                }
            }
            StringBuilder sbK6 = sc0.k(i, i2, "sizeAndRate.support, ", "x", "@");
            sbK6.append(d);
            g(sbK6.toString());
            return false;
        }
        return true;
    }

    public final void g(String str) {
        StringBuilder sbS = t00.s("NoSupport [", str, "] [");
        sbS.append(this.a);
        sbS.append(", ");
        sbS.append(this.b);
        sbS.append("] [");
        sbS.append(lw4.e);
        sbS.append("]");
        qi5.c(sbS.toString());
    }

    public final String toString() {
        return this.a;
    }
}
