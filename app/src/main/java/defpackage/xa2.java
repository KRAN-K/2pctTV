package defpackage;

import android.media.MediaCodecInfo;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xa2 {
    /* JADX WARN: Code duplicated, block: B:20:0x0040 A[EDGE_INSN: B:20:0x0040->B:49:0x00d4 BREAK  A[LOOP:1: B:28:0x0079->B:48:0x00d1]] */
    public static int a(MediaCodecInfo.VideoCapabilities videoCapabilities, int i, int i2, double d) {
        char c;
        boolean z;
        int i3;
        List supportedPerformancePoints;
        List supportedPerformancePoints2 = videoCapabilities.getSupportedPerformancePoints();
        if (supportedPerformancePoints2 != null && !supportedPerformancePoints2.isEmpty()) {
            qx0.q();
            MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointI = qx0.i(i, i2, (int) d);
            int i4 = 0;
            while (true) {
                c = 2;
                z = true;
                if (i4 >= supportedPerformancePoints2.size()) {
                    i3 = 1;
                    break;
                }
                if (qx0.j(supportedPerformancePoints2.get(i4)).covers(performancePointI)) {
                    i3 = 2;
                    break;
                }
                i4++;
            }
            if (i3 == 1 && bk5.b == null) {
                if (lw4.a >= 35) {
                    z = false;
                    break;
                }
                try {
                    lc1 lc1Var = new lc1();
                    lc1Var.l = nl2.n("video/avc");
                    mc1 mc1Var = new mc1(lc1Var);
                    String str = mc1Var.m;
                    if (str != null) {
                        List listE = jb2.e(str, false, false);
                        String strB = jb2.b(mc1Var);
                        Iterable iterableE = strB == null ? dj3.V : jb2.e(strB, false, false);
                        pt1 pt1VarL = st1.l();
                        pt1VarL.c(listE);
                        pt1VarL.c(iterableE);
                        dj3 dj3VarF = pt1VarL.f();
                        for (int i5 = 0; i5 < dj3VarF.U; i5++) {
                            if (((wa2) dj3VarF.get(i5)).d != null && ((wa2) dj3VarF.get(i5)).d.getVideoCapabilities() != null && (supportedPerformancePoints = ((wa2) dj3VarF.get(i5)).d.getVideoCapabilities().getSupportedPerformancePoints()) != null && !supportedPerformancePoints.isEmpty()) {
                                qx0.q();
                                MediaCodecInfo.VideoCapabilities.PerformancePoint performancePointH = qx0.h();
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= supportedPerformancePoints.size()) {
                                        c = 1;
                                        break;
                                    }
                                    if (qx0.j(supportedPerformancePoints.get(i6)).covers(performancePointH)) {
                                        break;
                                    }
                                    i6++;
                                }
                                if (c == 1) {
                                    break;
                                }
                                z = false;
                                break;
                            }
                        }
                    }
                } catch (gb2 unused) {
                }
                bk5.b = Boolean.valueOf(z);
                if (z) {
                }
            }
            return i3;
        }
        return 0;
    }
}
