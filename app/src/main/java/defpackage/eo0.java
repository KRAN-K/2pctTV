package defpackage;

import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import com.google.ads.interactivemedia.v3.impl.data.zzck;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eo0 {
    public static final List a = jc0.v("video/avc", "video/hevc", "video/x-vnd.on2.vp9", "video/av01");
    public static final int[] b = {2160, 1440, 1080, 720, 480};
    public static volatile List c;

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[Catch: all -> 0x00fa, TRY_LEAVE, TryCatch #2 {all -> 0x00fa, blocks: (B:4:0x0004, B:6:0x001c, B:8:0x0024, B:11:0x002e, B:19:0x0057, B:21:0x0064, B:27:0x0088, B:30:0x008d, B:33:0x0097, B:35:0x009f, B:41:0x00bb, B:44:0x00c2, B:49:0x00d5, B:47:0x00cb, B:40:0x00b7, B:26:0x0084, B:13:0x0034, B:15:0x004c, B:23:0x007a, B:37:0x00ad), top: B:68:0x0004, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0092  */
    /* JADX WARN: Code duplicated, block: B:33:0x0097 A[Catch: all -> 0x00fa, TryCatch #2 {all -> 0x00fa, blocks: (B:4:0x0004, B:6:0x001c, B:8:0x0024, B:11:0x002e, B:19:0x0057, B:21:0x0064, B:27:0x0088, B:30:0x008d, B:33:0x0097, B:35:0x009f, B:41:0x00bb, B:44:0x00c2, B:49:0x00d5, B:47:0x00cb, B:40:0x00b7, B:26:0x0084, B:13:0x0034, B:15:0x004c, B:23:0x007a, B:37:0x00ad), top: B:68:0x0004, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x009f A[Catch: all -> 0x00fa, TRY_LEAVE, TryCatch #2 {all -> 0x00fa, blocks: (B:4:0x0004, B:6:0x001c, B:8:0x0024, B:11:0x002e, B:19:0x0057, B:21:0x0064, B:27:0x0088, B:30:0x008d, B:33:0x0097, B:35:0x009f, B:41:0x00bb, B:44:0x00c2, B:49:0x00d5, B:47:0x00cb, B:40:0x00b7, B:26:0x0084, B:13:0x0034, B:15:0x004c, B:23:0x007a, B:37:0x00ad), top: B:68:0x0004, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cb A[Catch: all -> 0x00fa, LOOP:2: B:34:0x009d->B:47:0x00cb, LOOP_END, TryCatch #2 {all -> 0x00fa, blocks: (B:4:0x0004, B:6:0x001c, B:8:0x0024, B:11:0x002e, B:19:0x0057, B:21:0x0064, B:27:0x0088, B:30:0x008d, B:33:0x0097, B:35:0x009f, B:41:0x00bb, B:44:0x00c2, B:49:0x00d5, B:47:0x00cb, B:40:0x00b7, B:26:0x0084, B:13:0x0034, B:15:0x004c, B:23:0x007a, B:37:0x00ad), top: B:68:0x0004, inners: #0, #1 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x007a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ca A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r1v0, types: [dm3] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r1v6 */
    public static List a() {
        ?? A;
        boolean z;
        boolean zIsHardwareAccelerated;
        String[] supportedTypes;
        int length;
        ?? r12;
        String str;
        String lowerCase;
        Object objA;
        MediaCodecInfo.VideoCapabilities videoCapabilities;
        int[] iArr;
        int length2;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        Object objA2;
        Object obj;
        List list = c;
        if (list != null) {
            return list;
        }
        try {
            A = new ArrayList();
            boolean z2 = false;
            MediaCodecInfo[] codecInfos = new MediaCodecList(0).getCodecInfos();
            xv1.e(codecInfos, "getCodecInfos(...)");
            int length3 = codecInfos.length;
            int i6 = 0;
            while (i6 < length3) {
                MediaCodecInfo mediaCodecInfo = codecInfos[i6];
                if (!mediaCodecInfo.isEncoder()) {
                    if (Build.VERSION.SDK_INT >= 29) {
                        zIsHardwareAccelerated = mediaCodecInfo.isHardwareAccelerated();
                    } else {
                        String name = mediaCodecInfo.getName();
                        xv1.e(name, "getName(...)");
                        String lowerCase2 = name.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase2, "toLowerCase(...)");
                        if (k24.u(lowerCase2, "omx.google.", z2) || k24.u(lowerCase2, "c2.android.", z2)) {
                            z = z2;
                        } else {
                            zIsHardwareAccelerated = true;
                        }
                        supportedTypes = mediaCodecInfo.getSupportedTypes();
                        xv1.e(supportedTypes, "getSupportedTypes(...)");
                        length = supportedTypes.length;
                        for (r12 = z2; r12 < length; r12++) {
                            str = supportedTypes[r12];
                            xv1.c(str);
                            lowerCase = str.toLowerCase(Locale.ROOT);
                            xv1.e(lowerCase, "toLowerCase(...)");
                            if (a.contains(lowerCase)) {
                                try {
                                    objA = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                                } catch (Throwable th) {
                                    objA = o56.a(th);
                                }
                                if (objA instanceof dm3) {
                                    objA = null;
                                }
                                videoCapabilities = (MediaCodecInfo.VideoCapabilities) objA;
                                if (videoCapabilities == null) {
                                    i2 = length3;
                                } else {
                                    iArr = b;
                                    length2 = iArr.length;
                                    i = 0;
                                    while (true) {
                                        if (i < length2) {
                                            i2 = length3;
                                            i3 = 0;
                                            break;
                                        }
                                        i4 = length2;
                                        i3 = iArr[i];
                                        i5 = i;
                                        i2 = length3;
                                        try {
                                            objA2 = Boolean.valueOf(videoCapabilities.areSizeAndRateSupported((i3 * 16) / 9, i3, 30.0d));
                                        } catch (Throwable th2) {
                                            objA2 = o56.a(th2);
                                        }
                                        obj = Boolean.FALSE;
                                        if (objA2 instanceof dm3) {
                                            objA2 = obj;
                                        }
                                        if (((Boolean) objA2).booleanValue()) {
                                            break;
                                        }
                                        i = i5 + 1;
                                        length2 = i4;
                                        length3 = i2;
                                    }
                                    String name2 = mediaCodecInfo.getName();
                                    xv1.e(name2, "getName(...)");
                                    A.add(new do0(name2, i3, lowerCase, z));
                                }
                            } else {
                                i2 = length3;
                            }
                            codecInfos = codecInfos;
                            length3 = i2;
                        }
                    }
                    z = zIsHardwareAccelerated;
                    supportedTypes = mediaCodecInfo.getSupportedTypes();
                    xv1.e(supportedTypes, "getSupportedTypes(...)");
                    length = supportedTypes.length;
                    while (r12 < length) {
                        str = supportedTypes[r12];
                        xv1.c(str);
                        lowerCase = str.toLowerCase(Locale.ROOT);
                        xv1.e(lowerCase, "toLowerCase(...)");
                        if (a.contains(lowerCase)) {
                            objA = mediaCodecInfo.getCapabilitiesForType(str).getVideoCapabilities();
                            if (objA instanceof dm3) {
                                objA = null;
                            }
                            videoCapabilities = (MediaCodecInfo.VideoCapabilities) objA;
                            if (videoCapabilities == null) {
                                i2 = length3;
                            } else {
                                iArr = b;
                                length2 = iArr.length;
                                i = 0;
                                while (true) {
                                    if (i < length2) {
                                        i2 = length3;
                                        i3 = 0;
                                        break;
                                    }
                                    i4 = length2;
                                    i3 = iArr[i];
                                    i5 = i;
                                    i2 = length3;
                                    objA2 = Boolean.valueOf(videoCapabilities.areSizeAndRateSupported((i3 * 16) / 9, i3, 30.0d));
                                    obj = Boolean.FALSE;
                                    if (objA2 instanceof dm3) {
                                        objA2 = obj;
                                    }
                                    if (((Boolean) objA2).booleanValue()) {
                                        break;
                                        break;
                                    }
                                    i = i5 + 1;
                                    length2 = i4;
                                    length3 = i2;
                                }
                                String name3 = mediaCodecInfo.getName();
                                xv1.e(name3, "getName(...)");
                                A.add(new do0(name3, i3, lowerCase, z));
                            }
                        } else {
                            i2 = length3;
                        }
                        codecInfos = codecInfos;
                        length3 = i2;
                    }
                }
                i6++;
                codecInfos = codecInfos;
                length3 = length3;
                z2 = false;
            }
        } catch (Throwable th3) {
            A = o56.a(th3);
        }
        j21 j21Var = j21.R;
        boolean z3 = A instanceof dm3;
        ?? r1 = A;
        if (z3) {
            r1 = j21Var;
        }
        List list2 = (List) r1;
        c = list2;
        try {
            c();
        } catch (Throwable th4) {
            o56.a(th4);
        }
        return list2;
    }

    public static int b() {
        Integer num;
        List listA = a();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((do0) obj).c) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Integer numValueOf = Integer.valueOf(((do0) it.next()).d);
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((do0) it.next()).d);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0075  */
    public static String c() {
        String str;
        List listA = a();
        if (listA.isEmpty()) {
            return "No video decoders reported.";
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((do0) obj).c) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listA) {
            if (!((do0) obj2).c) {
                arrayList2.add(obj2);
            }
        }
        StringBuilder sb = new StringBuilder("Hardware ceiling: ");
        int iB = b();
        Integer numValueOf = Integer.valueOf(iB);
        if (iB <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            str = numValueOf.intValue() + "p";
            if (str == null) {
                str = zzck.UNKNOWN_CONTENT_TYPE;
            }
        } else {
            str = zzck.UNKNOWN_CONTENT_TYPE;
        }
        sb.append(str);
        sb.append('\n');
        if (!arrayList.isEmpty()) {
            sb.append("Hardware decoders:\n");
            for (do0 do0Var : ic0.o0(new be2(15), arrayList)) {
                String strD = d(do0Var.b);
                int i = do0Var.d;
                String str2 = do0Var.a;
                StringBuilder sbM = sc0.m("  ", strD, "  ", "p  ", i);
                sbM.append(str2);
                sbM.append("\n");
                sb.append(sbM.toString());
            }
        }
        if (!arrayList2.isEmpty()) {
            sb.append("Software decoders (avoided):\n");
            for (do0 do0Var2 : ic0.o0(new be2(16), arrayList2)) {
                String strD2 = d(do0Var2.b);
                int i2 = do0Var2.d;
                String str3 = do0Var2.a;
                StringBuilder sbM2 = sc0.m("  ", strD2, "  ", "p  ", i2);
                sbM2.append(str3);
                sbM2.append("\n");
                sb.append(sbM2.toString());
            }
        }
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return c24.r0(string).toString();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x0034 A[RETURN] */
    public static String d(String str) {
        switch (str) {
            case "video/av01":
                return "AV1";
            case "video/hevc":
                return "H.265";
            case "video/avc":
                return "H.264";
            case "video/x-vnd.on2.vp9":
                return "VP9";
            default:
                return str;
        }
    }
}
