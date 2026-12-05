package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sl1 {
    public static final mi3 a = new mi3("#EXT-X-STREAM-INF:([^\\r\\n]*)");
    public static final mi3 b = new mi3("RESOLUTION=(\\d{3,4})x(\\d{3,4})");
    public static final mi3 c = new mi3("CODECS=\"([^\"]*)\"");
    public static final mi3 d = new mi3("FRAME-RATE=([0-9.]+)");
    public static final mi3 e = new mi3("avc[13]\\.6e", ni3.IGNORE_CASE);

    public static boolean a(int i, int i2, String str) {
        Object objA;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        try {
            boolean z = false;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            xv1.e(codecInfos, "getCodecInfos(...)");
            loop0: for (MediaCodecInfo mediaCodecInfo : codecInfos) {
                if (!mediaCodecInfo.isEncoder()) {
                    String[] supportedTypes = mediaCodecInfo.getSupportedTypes();
                    xv1.e(supportedTypes, "getSupportedTypes(...)");
                    for (String str2 : supportedTypes) {
                        if (k24.n(str2, str) && (videoCapabilities = mediaCodecInfo.getCapabilitiesForType(str2).getVideoCapabilities()) != null && videoCapabilities.isSizeSupported(i, i2)) {
                            z = true;
                            break loop0;
                        }
                    }
                }
            }
            objA = Boolean.valueOf(z);
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        Object obj = Boolean.TRUE;
        if (objA instanceof dm3) {
            objA = obj;
        }
        return ((Boolean) objA).booleanValue();
    }

    public static int b(String str) {
        Object obj;
        String strD;
        Object objA;
        boolean z;
        List listO = as3.o(as3.l(mi3.c(a, str), fq.r0));
        boolean z2 = false;
        if (listO.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listO) {
            rl1 rl1Var = (rl1) obj2;
            String str2 = rl1Var.c;
            int i = rl1Var.a;
            int i2 = rl1Var.b;
            float f = rl1Var.d;
            boolean zBooleanValue = true;
            zBooleanValue = true;
            zBooleanValue = true;
            if (!c24.J(str2)) {
                if (e.a(str2)) {
                    zBooleanValue = z2 ? 1 : 0;
                } else {
                    char[] cArr = new char[1];
                    cArr[z2 ? 1 : 0] = ',';
                    List listZ = c24.Z(str2, cArr, 6);
                    ArrayList arrayList2 = new ArrayList(kc0.B(listZ, 10));
                    Iterator it = listZ.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(c24.p0((String) it.next()).toString());
                    }
                    int size = arrayList2.size();
                    int i3 = z2 ? 1 : 0;
                    do {
                        if (i3 >= size) {
                            obj = null;
                            break;
                        }
                        obj = arrayList2.get(i3);
                        i3++;
                    } while (!nl2.m(nl2.d((String) obj)));
                    String str3 = (String) obj;
                    if (str3 != null && (strD = nl2.d(str3)) != null) {
                        try {
                            lc1 lc1Var = new lc1();
                            lc1Var.l = nl2.n(strD);
                            lc1Var.i = str3;
                            lc1Var.r = i;
                            lc1Var.s = i2;
                            if (f > 0.0f) {
                                lc1Var.t = f;
                            }
                            mc1 mc1Var = new mc1(lc1Var);
                            ArrayList arrayList3 = (ArrayList) yg.v(new String[]{strD, jb2.b(mc1Var)});
                            if (!arrayList3.isEmpty()) {
                                int size2 = arrayList3.size();
                                int i4 = z2 ? 1 : 0;
                                while (true) {
                                    if (i4 >= size2) {
                                        z = false;
                                        break;
                                    }
                                    Object obj3 = arrayList3.get(i4);
                                    i4++;
                                    String str4 = (String) obj3;
                                    List<wa2> listE = jb2.e(str4, z2, z2);
                                    xv1.e(listE, "getDecoderInfos(...)");
                                    if (!listE.isEmpty()) {
                                        for (wa2 wa2Var : listE) {
                                            lc1 lc1VarA = mc1Var.a();
                                            lc1VarA.l = nl2.n(str4);
                                            if (wa2Var.d(new mc1(lc1VarA))) {
                                                z = true;
                                                break;
                                            }
                                        }
                                    }
                                    z2 = false;
                                }
                            } else {
                                z = z2 ? 1 : 0;
                            }
                            objA = Boolean.valueOf(z);
                        } catch (Throwable th) {
                            objA = o56.a(th);
                        }
                        Boolean boolValueOf = Boolean.valueOf(a(i, i2, strD));
                        boolean z3 = objA instanceof dm3;
                        Object obj4 = objA;
                        if (z3) {
                            obj4 = boolValueOf;
                        }
                        zBooleanValue = ((Boolean) obj4).booleanValue();
                    }
                }
            }
            if (zBooleanValue) {
                arrayList.add(obj2);
            }
            z2 = false;
        }
        if (!arrayList.isEmpty()) {
            listO = arrayList;
        }
        Iterator it2 = listO.iterator();
        if (!it2.hasNext()) {
            throw new NoSuchElementException();
        }
        rl1 rl1Var2 = (rl1) it2.next();
        int iMax = Math.max(rl1Var2.b, (rl1Var2.a * 9) / 16);
        while (it2.hasNext()) {
            rl1 rl1Var3 = (rl1) it2.next();
            int iMax2 = Math.max(rl1Var3.b, (rl1Var3.a * 9) / 16);
            if (iMax < iMax2) {
                iMax = iMax2;
            }
        }
        return iMax;
    }
}
