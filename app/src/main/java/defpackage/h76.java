package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class h76 {
    public static Constructor a;
    public static Method b;
    public static Method c;

    public static Long a(int i, byte[] bArr) {
        if (i < 0 || i + 4 > bArr.length) {
            return null;
        }
        long j = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            j = (j << 8) | (((long) bArr[i + i2]) & 255);
        }
        return Long.valueOf(j);
    }

    public static Double b(byte[] bArr) {
        long jLongValue;
        long jLongValue2;
        double d;
        Long lValueOf;
        int iE = e(bArr, new byte[]{109, 118, 104, 100});
        if (iE >= 0) {
            int i = iE + 4;
            Byte bValueOf = (i < 0 || i >= bArr.length) ? null : Byte.valueOf(bArr[i]);
            if (bValueOf != null) {
                if ((bValueOf.byteValue() & 255) == 1) {
                    Long lA = a(iE + 24, bArr);
                    if (lA != null) {
                        jLongValue = lA.longValue();
                        int i2 = iE + 28;
                        if (i2 < 0 || iE + 36 > bArr.length) {
                            lValueOf = null;
                        } else {
                            long j = 0;
                            for (int i3 = 0; i3 < 8; i3++) {
                                j = (j << 8) | (((long) bArr[i2 + i3]) & 255);
                            }
                            lValueOf = Long.valueOf(j);
                        }
                        if (lValueOf != null) {
                            jLongValue2 = lValueOf.longValue();
                            if (jLongValue > 0 && jLongValue2 > 0) {
                                d = jLongValue2 / jLongValue;
                                Double dValueOf = Double.valueOf(d);
                                if (d <= 0.0d && d < 86400.0d) {
                                    return dValueOf;
                                }
                            }
                        }
                    }
                } else {
                    Long lA2 = a(iE + 16, bArr);
                    if (lA2 != null) {
                        jLongValue = lA2.longValue();
                        Long lA3 = a(iE + 20, bArr);
                        if (lA3 != null) {
                            jLongValue2 = lA3.longValue();
                            if (jLongValue > 0) {
                                d = jLongValue2 / jLongValue;
                                Double dValueOf2 = Double.valueOf(d);
                                if (d <= 0.0d) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0060  */
    public static String c(String str) {
        Object objA;
        try {
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            ck3Var.d("Range", "bytes=0-65536");
            dk3 dk3VarB = ck3Var.b();
            tt2 tt2VarA = ae3.a();
            tt2VarA.a(6000L, TimeUnit.MILLISECONDS);
            tt2VarA.h = true;
            ul3 ul3VarG = new ut2(tt2VarA).b(dk3VarB).g();
            try {
                if (!ul3VarG.f() && ul3VarG.U != 206) {
                    ul3VarG.close();
                    return null;
                }
                wl3 wl3Var = ul3VarG.X;
                objA = wl3Var != null ? wl3Var.q() : null;
                ul3VarG.close();
                return (String) (objA instanceof dm3 ? null : objA);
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
        return (String) (objA instanceof dm3 ? null : objA);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    public static byte[] d(String str, String str2) {
        Object objA;
        try {
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            ck3Var.d("Range", str2);
            dk3 dk3VarB = ck3Var.b();
            tt2 tt2VarA = ae3.a();
            tt2VarA.a(6000L, TimeUnit.MILLISECONDS);
            tt2VarA.h = true;
            ul3 ul3VarG = new ut2(tt2VarA).b(dk3VarB).g();
            try {
                if (!ul3VarG.f() && ul3VarG.U != 206) {
                    ul3VarG.close();
                    return null;
                }
                wl3 wl3Var = ul3VarG.X;
                objA = wl3Var != null ? wl3Var.d() : null;
                ul3VarG.close();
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

    public static int e(byte[] bArr, byte[] bArr2) {
        int length = bArr.length - bArr2.length;
        if (length < 0) {
            return -1;
        }
        int i = 0;
        while (true) {
            int length2 = bArr2.length;
            for (int i2 = 0; i2 < length2; i2++) {
                if (bArr[i + i2] != bArr2[i2]) {
                    if (i == length) {
                        return -1;
                    }
                    i++;
                }
            }
            return i;
        }
    }

    /* JADX WARN: Code duplicated, block: B:119:0x026d  */
    /* JADX WARN: Code duplicated, block: B:127:0x027f  */
    /* JADX WARN: Code duplicated, block: B:173:0x01c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x01b1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:53:0x0126  */
    /* JADX WARN: Code duplicated, block: B:54:0x012c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0134  */
    /* JADX WARN: Code duplicated, block: B:69:0x0177  */
    /* JADX WARN: Code duplicated, block: B:72:0x017e  */
    /* JADX WARN: Code duplicated, block: B:75:0x0188  */
    /* JADX WARN: Code duplicated, block: B:80:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:86:0x01b7  */
    public static g14 f(String str) {
        Object objA;
        Double dB;
        String strD;
        Long l;
        Long l2;
        String string;
        Iterator it;
        Integer numK;
        Iterator it2;
        Integer numK2;
        String strC;
        Object objA2;
        p93 p93Var = p93.q0;
        xv1.f(str, "url");
        String strC2 = c(str);
        String str2 = null;
        if (strC2 == null || !c24.w(strC2, "#EXTM3U", false)) {
            byte[] bArrD = d(str, "bytes=0-65535");
            if (bArrD != null) {
                Double dB2 = b(bArrD);
                if (dB2 != null) {
                    return new g14(Double.valueOf(dB2.doubleValue()));
                }
                if (e(yg.s(0, bArrD, Math.min(bArrD.length, 64)), new byte[]{102, 116, 121, 112}) >= 0) {
                    try {
                        ck3 ck3Var = new ck3();
                        ck3Var.h(str);
                        ck3Var.d("Range", "bytes=0-0");
                        dk3 dk3VarB = ck3Var.b();
                        tt2 tt2VarA = ae3.a();
                        tt2VarA.a(6000L, TimeUnit.MILLISECONDS);
                        tt2VarA.h = true;
                        ul3 ul3VarG = new ut2(tt2VarA).b(dk3VarB).g();
                        try {
                            sk1 sk1Var = ul3VarG.W;
                            String strD2 = sk1Var.d("Content-Range");
                            if (strD2 == null) {
                                strD2 = null;
                            }
                            if (strD2 == null || (string = c24.p0(c24.e0(strD2, '/', strD2)).toString()) == null) {
                                strD = sk1Var.d("Content-Length");
                                if (strD == null) {
                                    strD = null;
                                }
                                if (strD != null || (l2 = j24.l(strD)) == null) {
                                    l = null;
                                } else {
                                    long jLongValue = l2.longValue();
                                    l = l2;
                                    if (jLongValue <= 1) {
                                        l = null;
                                    }
                                }
                            } else {
                                Long l3 = j24.l(string);
                                l = l3;
                                if (l3 == null) {
                                    strD = sk1Var.d("Content-Length");
                                    if (strD == null) {
                                        strD = null;
                                    }
                                    if (strD != null) {
                                        l = null;
                                    } else {
                                        l = null;
                                    }
                                }
                            }
                            ul3VarG.close();
                            objA = l;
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
                    Long l4 = (Long) obj;
                    if (l4 == null) {
                        return null;
                    }
                    long jLongValue2 = l4.longValue();
                    if (jLongValue2 <= 65536) {
                        return null;
                    }
                    StringBuilder sbR = t00.r("bytes=", jLongValue2 - 65536, "-");
                    sbR.append(jLongValue2 - 1);
                    byte[] bArrD2 = d(str, sbR.toString());
                    if (bArrD2 == null || (dB = b(bArrD2)) == null) {
                        return null;
                    }
                    return new g14(Double.valueOf(dB.doubleValue()));
                }
            }
            return null;
        }
        Set setA0 = ic0.A0(as3.q(as3.k(mi3.c(new mi3("#EXT-X-MEDIA:[^\\n]*LANGUAGE=\"([A-Za-z-]{2,5})\""), strC2), p93Var)));
        Double dG = g(strC2);
        if (dG == null && c24.w(strC2, "#EXT-X-STREAM-INF", false)) {
            List listN = c24.N(strC2);
            int size = listN.size();
            for (int i = 0; i < size; i++) {
                if (k24.u((String) listN.get(i), "#EXT-X-STREAM-INF", false)) {
                    String str3 = (String) ic0.W(i + 1, listN);
                    String string2 = str3 != null ? c24.p0(str3).toString() : null;
                    if (string2 == null) {
                        string2 = "";
                    }
                    if (!c24.J(string2) && !k24.u(string2, "#", false)) {
                        try {
                            objA2 = new URL(new URL(str), string2).toString();
                        } catch (Throwable th4) {
                            objA2 = o56.a(th4);
                        }
                        str2 = (String) (objA2 instanceof dm3 ? null : objA2);
                        break;
                    }
                }
            }
            if (str2 != null && (strC = c(str2)) != null) {
                dG = g(strC);
                oc0.F(as3.q(as3.k(mi3.c(new mi3("#EXT-X-MEDIA:[^\\n]*LANGUAGE=\"([A-Za-z-]{2,5})\""), strC), p93Var)), setA0);
            }
        }
        ConcurrentHashMap concurrentHashMap = w04.a;
        String lowerCase = strC2.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        a42 a42VarD = v66.d();
        List list = w04.c;
        if (list == null || !list.isEmpty()) {
            Iterator it3 = list.iterator();
            while (true) {
                if (it3.hasNext()) {
                    String str4 = (String) it3.next();
                    xv1.f(str4, "literal");
                    String strQuote = Pattern.quote(str4);
                    xv1.e(strQuote, "quote(...)");
                    String strConcat = "codecs=\"[^\"]*".concat(strQuote);
                    xv1.f(strConcat, "pattern");
                    Pattern patternCompile = Pattern.compile(strConcat);
                    xv1.e(patternCompile, "compile(...)");
                    if (patternCompile.matcher(lowerCase).find()) {
                        a42VarD.add("Dolby Vision");
                    }
                } else if (c24.w(lowerCase, "video-range=pq", false)) {
                    a42VarD.add("HDR");
                } else if (c24.w(lowerCase, "video-range=hlg", false)) {
                    a42VarD.add("HLG");
                }
            }
        } else if (c24.w(lowerCase, "video-range=pq", false)) {
            a42VarD.add("HDR");
        } else if (c24.w(lowerCase, "video-range=hlg", false)) {
            a42VarD.add("HLG");
        }
        List listO = as3.o(as3.k(t00.c("channels=\"([^\"]+)\"", lowerCase), p93.m0));
        if (listO.isEmpty()) {
            if (c24.w(lowerCase, "ec+3", false)) {
                if (listO.isEmpty()) {
                    if (!listO.isEmpty()) {
                        it = listO.iterator();
                        while (it.hasNext()) {
                            numK = j24.k(c24.j0((String) it.next(), '/'));
                            if (numK != null && numK.intValue() == 6) {
                                a42VarD.add("5.1");
                                break;
                            }
                        }
                    }
                } else {
                    it2 = listO.iterator();
                    while (it2.hasNext()) {
                        numK2 = j24.k(c24.j0((String) it2.next(), '/'));
                        if (numK2 == null && numK2.intValue() >= 8) {
                            a42VarD.add("7.1");
                        }
                    }
                    if (!listO.isEmpty()) {
                        it = listO.iterator();
                        while (it.hasNext()) {
                            numK = j24.k(c24.j0((String) it.next(), '/'));
                            if (numK != null) {
                                a42VarD.add("5.1");
                                break;
                            }
                        }
                    }
                }
            } else {
                a42VarD.add("Atmos");
            }
        } else {
            Iterator it4 = listO.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    if (c24.w(lowerCase, "ec+3", false)) {
                        if (listO.isEmpty()) {
                            if (!listO.isEmpty()) {
                                it = listO.iterator();
                                while (it.hasNext()) {
                                    numK = j24.k(c24.j0((String) it.next(), '/'));
                                    if (numK != null) {
                                        a42VarD.add("5.1");
                                        break;
                                    }
                                }
                            }
                        } else {
                            it2 = listO.iterator();
                            while (it2.hasNext()) {
                                numK2 = j24.k(c24.j0((String) it2.next(), '/'));
                                if (numK2 == null) {
                                }
                            }
                            if (!listO.isEmpty()) {
                                it = listO.iterator();
                                while (it.hasNext()) {
                                    numK = j24.k(c24.j0((String) it.next(), '/'));
                                    if (numK != null) {
                                        a42VarD.add("5.1");
                                        break;
                                    }
                                }
                            }
                        }
                    }
                } else if (c24.w((String) it4.next(), "joc", false)) {
                }
                a42VarD.add("Atmos");
            }
        }
        return new g14(setA0, dG, v66.a(a42VarD));
    }

    public static Double g(String str) {
        List listO = as3.o(as3.l(t00.c("#EXTINF:\\s*([0-9.]+)", str), p93.p0));
        if (listO.isEmpty()) {
            return null;
        }
        Iterator it = listO.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
        }
        return Double.valueOf(dDoubleValue);
    }

    public static void h() {
        if (a == null || b == null || c == null) {
            Class<?> cls = Class.forName("androidx.media3.effect.ScaleAndRotateTransformation$Builder");
            a = cls.getConstructor(null);
            b = cls.getMethod("setRotationDegrees", Float.TYPE);
            c = cls.getMethod("build", null);
        }
    }
}
