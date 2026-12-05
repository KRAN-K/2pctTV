package defpackage;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.Spatializer;
import android.net.Uri;
import android.opengl.Matrix;
import android.text.TextUtils;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class qa1 {
    public static final pa1 f = new pa1();
    public final /* synthetic */ int a;
    public final Object b;
    public boolean c;
    public Object d;
    public Object e;

    public qa1() {
        this.a = 5;
        this.b = new float[16];
        this.d = new float[16];
        this.e = new di();
    }

    public static void b(ol2[][][] ol2VarArr, int i, ol2 ol2Var) {
        ol2[] ol2VarArr2 = ol2VarArr[i + ol2Var.d][ol2Var.c];
        dm2 dm2Var = ol2Var.a;
        int iOrdinal = dm2Var.ordinal();
        char c = 2;
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                c = 1;
            } else if (iOrdinal == 4) {
                c = 3;
            } else {
                if (iOrdinal != 6) {
                    throw new IllegalStateException("Illegal mode " + dm2Var);
                }
                c = 0;
            }
        }
        ol2 ol2Var2 = ol2VarArr2[c];
        if (ol2Var2 == null || ol2Var2.f > ol2Var.f) {
            ol2VarArr2[c] = ol2Var;
        }
    }

    public static boolean e(dm2 dm2Var, char c) {
        int iOrdinal = dm2Var.ordinal();
        if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                if ((c < '`' ? h31.a[c] : -1) == -1) {
                    return false;
                }
            } else if (iOrdinal != 4) {
                if (iOrdinal != 6) {
                    return false;
                }
                return h31.b(String.valueOf(c));
            }
        } else if (c < '0' || c > '9') {
            return false;
        }
        return true;
    }

    public static float f(int[] iArr, int i) {
        return ((i - iArr[4]) - iArr[3]) - (iArr[2] / 2.0f);
    }

    public static void h(float[] fArr, float[] fArr2) {
        Matrix.setIdentityM(fArr, 0);
        float f2 = fArr2[10];
        float f3 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f3 * f3) + (f2 * f2));
        float f4 = fArr2[10] / fSqrt;
        fArr[0] = f4;
        float f5 = fArr2[8];
        fArr[2] = f5 / fSqrt;
        fArr[8] = (-f5) / fSqrt;
        fArr[10] = f4;
    }

    public static byte[] m(lt2 lt2Var, String str, byte[] bArr, Map map) throws ec2 {
        Map map2;
        List list;
        k04 k04Var = new k04(lt2Var.I());
        Map map3 = Collections.EMPTY_MAP;
        Uri uri = Uri.parse(str);
        r26.i(uri, "The uri must be set.");
        in0 in0Var = new in0(uri, 2, bArr, map, 0L, -1L, null, 1);
        int i = 0;
        int i2 = 0;
        in0 in0VarD = in0Var;
        while (true) {
            try {
                gn0 gn0Var = new gn0(k04Var, in0VarD);
                try {
                    byte[] bArrB = ty.b(gn0Var);
                    int i3 = lw4.a;
                    try {
                        gn0Var.close();
                    } catch (IOException unused) {
                    }
                    return bArrB;
                } catch (rp1 e) {
                    try {
                        int i4 = e.V;
                        String str2 = null;
                        if ((i4 == 307 || i4 == 308) && i2 < 5 && (map2 = e.W) != null && (list = (List) map2.get("Location")) != null && !list.isEmpty()) {
                            str2 = (String) list.get(i);
                        }
                        if (str2 == null) {
                            throw e;
                        }
                        i2++;
                        hn0 hn0VarA = in0VarD.a();
                        hn0VarA.e = Uri.parse(str2);
                        in0VarD = hn0VarA.d();
                        int i5 = lw4.a;
                        try {
                            gn0Var.close();
                        } catch (IOException unused2) {
                        }
                    } catch (Throwable th) {
                        int i6 = lw4.a;
                        try {
                            gn0Var.close();
                            throw th;
                        } catch (IOException unused3) {
                            throw th;
                        }
                    }
                }
            } catch (Exception e2) {
                Uri uri2 = k04Var.T;
                uri2.getClass();
                throw new ec2(in0Var, uri2, k04Var.R.o(), k04Var.S, e2);
            }
        }
    }

    public static boolean o(int[] iArr) {
        int i = 0;
        for (int i2 = 0; i2 < 5; i2++) {
            int i3 = iArr[i2];
            if (i3 == 0) {
                return false;
            }
            i += i3;
        }
        if (i >= 7) {
            float f2 = i / 7.0f;
            float f3 = f2 / 2.0f;
            if (Math.abs(f2 - iArr[0]) < f3 && Math.abs(f2 - iArr[1]) < f3 && Math.abs((f2 * 3.0f) - iArr[2]) < 3.0f * f3 && Math.abs(f2 - iArr[3]) < f3 && Math.abs(f2 - iArr[4]) < f3) {
                return true;
            }
        }
        return false;
    }

    public static lx4 r(int i) {
        int iB = t00.B(i);
        if (iB != 0) {
            return iB != 1 ? lx4.c(40) : lx4.c(26);
        }
        return lx4.c(9);
    }

    public static double y(oa1 oa1Var, oa1 oa1Var2) {
        double d = oa1Var.a - oa1Var2.a;
        double d2 = oa1Var.b - oa1Var2.b;
        return (d2 * d2) + (d * d);
    }

    public void a() {
        switch (this.a) {
            case 3:
                dw0 dw0Var = (dw0) this.e;
                synchronized (dw0Var) {
                    try {
                        if (this.c) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (xv1.a(((zv0) this.b).g, this)) {
                            dw0Var.d(this, false);
                        }
                        this.c = true;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            default:
                ew0.a((ew0) this.e, this, false);
                return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0031  */
    public void c(lx4 lx4Var, ol2[][][] ol2VarArr, int i, ol2 ol2Var) {
        int i2;
        String str = (String) this.b;
        o01 o01Var = (o01) this.d;
        CharsetEncoder[] charsetEncoderArr = o01Var.a;
        CharsetEncoder[] charsetEncoderArr2 = o01Var.a;
        int length = charsetEncoderArr.length;
        int i3 = o01Var.b;
        if (i3 >= 0) {
            char cCharAt = str.charAt(i);
            if (charsetEncoderArr2[i3].canEncode("" + cCharAt)) {
                length = i3 + 1;
            } else {
                i3 = 0;
            }
        } else {
            i3 = 0;
        }
        int i4 = length;
        for (int i5 = i3; i5 < i4; i5++) {
            char cCharAt2 = str.charAt(i);
            if (charsetEncoderArr2[i5].canEncode("" + cCharAt2)) {
                b(ol2VarArr, i, new ol2(this, dm2.BYTE, i, i5, 1, ol2Var, lx4Var));
            }
        }
        char cCharAt3 = str.charAt(i);
        dm2 dm2Var = dm2.KANJI;
        if (e(dm2Var, cCharAt3)) {
            b(ol2VarArr, i, new ol2(this, dm2Var, i, 0, 1, ol2Var, lx4Var));
        }
        int length2 = str.length();
        char cCharAt4 = str.charAt(i);
        dm2 dm2Var2 = dm2.ALPHANUMERIC;
        int i6 = 2;
        if (e(dm2Var2, cCharAt4)) {
            int i7 = i + 1;
            b(ol2VarArr, i, new ol2(this, dm2Var2, i, 0, (i7 >= length2 || !e(dm2Var2, str.charAt(i7))) ? 1 : 2, ol2Var, lx4Var));
        }
        char cCharAt5 = str.charAt(i);
        dm2 dm2Var3 = dm2.NUMERIC;
        if (e(dm2Var3, cCharAt5)) {
            int i8 = i + 1;
            if (i8 >= length2 || !e(dm2Var3, str.charAt(i8))) {
                i2 = 1;
            } else {
                int i9 = i + 2;
                if (i9 < length2 && e(dm2Var3, str.charAt(i9))) {
                    i6 = 3;
                }
                i2 = i6;
            }
            b(ol2VarArr, i, new ol2(this, dm2Var3, i, 0, i2, ol2Var, lx4Var));
        }
    }

    public boolean d(ui uiVar, mc1 mc1Var) {
        String str = mc1Var.m;
        int i = mc1Var.A;
        if ("audio/eac3-joc".equals(str) && i == 16) {
            i = 12;
        }
        int iP = lw4.p(i);
        if (iP == 0) {
            return false;
        }
        AudioFormat.Builder channelMask = new AudioFormat.Builder().setEncoding(2).setChannelMask(iP);
        int i2 = mc1Var.B;
        if (i2 != -1) {
            channelMask.setSampleRate(i2);
        }
        return ((Spatializer) this.b).canBeSpatialized((AudioAttributes) uiVar.b().S, channelMask.build());
    }

    public void g() {
        dw0 dw0Var = (dw0) this.e;
        synchronized (dw0Var) {
            try {
                if (this.c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (xv1.a(((zv0) this.b).g, this)) {
                    dw0Var.d(this, true);
                }
                this.c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int i(int i, int i2, int i3) {
        du duVar = (du) this.b;
        return this.c ? duVar.b(i2, i) : duVar.b(i, i2) ? (i3 << 1) | 1 : i3 << 1;
    }

    public void j() {
        zv0 zv0Var = (zv0) this.b;
        if (xv1.a(zv0Var.g, this)) {
            dw0 dw0Var = (dw0) this.e;
            if (dw0Var.a0) {
                dw0Var.d(this, false);
            } else {
                zv0Var.f = true;
            }
        }
    }

    public l65 k(lx4 lx4Var) throws gk {
        int i;
        String str = (String) this.b;
        int length = str.length();
        o01 o01Var = (o01) this.d;
        CharsetEncoder[] charsetEncoderArr = o01Var.a;
        CharsetEncoder[] charsetEncoderArr2 = o01Var.a;
        ol2[][][] ol2VarArr = (ol2[][][]) Array.newInstance((Class<?>) ol2.class, length + 1, charsetEncoderArr.length, 4);
        c(lx4Var, ol2VarArr, 0, null);
        for (int i2 = 1; i2 <= length; i2++) {
            for (int i3 = 0; i3 < charsetEncoderArr2.length; i3++) {
                for (int i4 = 0; i4 < 4; i4++) {
                    ol2 ol2Var = ol2VarArr[i2][i3][i4];
                    if (ol2Var != null && i2 < length) {
                        c(lx4Var, ol2VarArr, i2, ol2Var);
                    }
                }
            }
        }
        int i5 = -1;
        int i6 = Integer.MAX_VALUE;
        int i7 = -1;
        for (int i8 = 0; i8 < charsetEncoderArr2.length; i8++) {
            for (int i9 = 0; i9 < 4; i9++) {
                ol2 ol2Var2 = ol2VarArr[length][i8][i9];
                if (ol2Var2 != null && (i = ol2Var2.f) < i6) {
                    i5 = i8;
                    i7 = i9;
                    i6 = i;
                }
            }
        }
        if (i5 >= 0) {
            return new l65(this, lx4Var, ol2VarArr[length][i5][i7]);
        }
        throw new gk(cd2.p("Internal error: failed to encode \"", str, "\""));
    }

    public byte[] l(UUID uuid, n61 n61Var) throws ec2 {
        String str;
        String str2 = n61Var.b;
        if (this.c || TextUtils.isEmpty(str2)) {
            str2 = (String) this.d;
        }
        if (TextUtils.isEmpty(str2)) {
            Map map = Collections.EMPTY_MAP;
            Uri uri = Uri.EMPTY;
            r26.i(uri, "The uri must be set.");
            throw new ec2(new in0(uri, 1, null, map, 0L, -1L, null, 0), uri, ij3.X, 0L, new IllegalStateException("No license URL"));
        }
        HashMap map2 = new HashMap();
        UUID uuid2 = wy.e;
        if (uuid2.equals(uuid)) {
            str = "text/xml";
        } else {
            str = wy.c.equals(uuid) ? "application/json" : "application/octet-stream";
        }
        map2.put("Content-Type", str);
        if (uuid2.equals(uuid)) {
            map2.put("SOAPAction", "http://schemas.microsoft.com/DRM/2007/03/protocols/AcquireLicense");
        }
        synchronized (((HashMap) this.e)) {
            map2.putAll((HashMap) this.e);
        }
        return m((lt2) this.b, str2, n61Var.a, map2);
    }

    public byte[] n(o61 o61Var) {
        return m((lt2) this.b, o61Var.b + "&signedRequest=" + lw4.m(o61Var.a), null, Collections.EMPTY_MAP);
    }

    public File p() {
        File file;
        synchronized (((ew0) this.e)) {
            try {
                aw0 aw0Var = (aw0) this.b;
                if (aw0Var.f != this) {
                    throw new IllegalStateException();
                }
                if (!aw0Var.e) {
                    ((boolean[]) this.d)[0] = true;
                }
                file = aw0Var.d[0];
                if (!((ew0) this.e).R.exists()) {
                    ((ew0) this.e).R.mkdirs();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return file;
    }

    public int[] q() {
        synchronized (this) {
            try {
                if (!this.c) {
                    return null;
                }
                long[] jArr = (long[]) this.b;
                int length = jArr.length;
                int i = 0;
                int i2 = 0;
                while (i < length) {
                    int i3 = i2 + 1;
                    int i4 = 1;
                    boolean z = jArr[i] > 0;
                    boolean[] zArr = (boolean[]) this.d;
                    if (z != zArr[i2]) {
                        int[] iArr = (int[]) this.e;
                        if (!z) {
                            i4 = 2;
                        }
                        iArr[i2] = i4;
                    } else {
                        ((int[]) this.e)[i2] = 0;
                    }
                    zArr[i2] = z;
                    i++;
                    i2 = i3;
                }
                this.c = false;
                return (int[]) ((int[]) this.e).clone();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:72:0x0116 A[ADDED_TO_REGION, LOOP:10: B:72:0x0116->B:77:0x0122, LOOP_START, PHI: r12
  0x0116: PHI (r12v5 int) = (r12v4 int), (r12v20 int) binds: [B:70:0x0110, B:77:0x0122] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v4 */
    /* JADX WARN: Type inference failed for: r17v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [int] */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r8v29 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:72:0x0116
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:272)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:237)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:80)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:92)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:111)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:109)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:69)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:49)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public boolean s(int r21, int r22, int[] r23) {
        /*
            Method dump skipped, instruction units count: 814
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qa1.s(int, int, int[]):boolean");
    }

    public boolean t() {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        int size2 = arrayList.size();
        float fAbs = 0.0f;
        int i = 0;
        int i2 = 0;
        float f2 = 0.0f;
        while (i2 < size2) {
            Object obj = arrayList.get(i2);
            i2++;
            oa1 oa1Var = (oa1) obj;
            if (oa1Var.d >= 2) {
                i++;
                f2 += oa1Var.c;
            }
        }
        if (i >= 3) {
            float f3 = f2 / size;
            int size3 = arrayList.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList.get(i3);
                i3++;
                fAbs += Math.abs(((oa1) obj2).c - f3);
            }
            if (fAbs <= f2 * 0.05f) {
                return true;
            }
        }
        return false;
    }

    public kw3 u(int i) {
        mh mhVar;
        dw0 dw0Var = (dw0) this.e;
        synchronized (dw0Var) {
            try {
                if (this.c) {
                    throw new IllegalStateException("Check failed.");
                }
                if (!xv1.a(((zv0) this.b).g, this)) {
                    return new mu();
                }
                int i2 = 1;
                if (!((zv0) this.b).e) {
                    boolean[] zArr = (boolean[]) this.d;
                    xv1.c(zArr);
                    zArr[i] = true;
                }
                File file = (File) ((zv0) this.b).d.get(i);
                try {
                    xv1.f(file, "file");
                    try {
                        Logger logger = wt2.a;
                        mhVar = new mh(new FileOutputStream(file, false), new sb4(), i2);
                    } catch (FileNotFoundException unused) {
                        file.getParentFile().mkdirs();
                        Logger logger2 = wt2.a;
                        mhVar = new mh(new FileOutputStream(file, false), new sb4(), i2);
                    }
                    return new e91(mhVar, new z5(dw0Var, this, 5));
                } catch (FileNotFoundException unused2) {
                    return new mu();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public oc1 v() {
        oc1 oc1Var = (oc1) this.e;
        if (oc1Var != null) {
            return oc1Var;
        }
        int i = 0;
        int i2 = 0;
        for (int i3 = 0; i3 < 6; i3++) {
            i2 = i(i3, 8, i2);
        }
        int i4 = i(8, 7, i(8, 8, i(7, 8, i2)));
        for (int i5 = 5; i5 >= 0; i5--) {
            i4 = i(8, i5, i4);
        }
        int i6 = ((du) this.b).S;
        int i7 = i6 - 7;
        for (int i8 = i6 - 1; i8 >= i7; i8--) {
            i = i(8, i8, i);
        }
        for (int i9 = i6 - 8; i9 < i6; i9++) {
            i = i(i9, 8, i);
        }
        oc1 oc1VarA = oc1.a(i4, i);
        if (oc1VarA == null) {
            oc1VarA = oc1.a(i4 ^ 21522, i ^ 21522);
        }
        this.e = oc1VarA;
        if (oc1VarA != null) {
            return oc1VarA;
        }
        throw nc1.a();
    }

    public lx4 w() {
        lx4 lx4Var = (lx4) this.d;
        if (lx4Var != null) {
            return lx4Var;
        }
        int i = ((du) this.b).S;
        int i2 = (i - 17) / 4;
        if (i2 <= 6) {
            return lx4.c(i2);
        }
        int i3 = i - 11;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 5; i6 >= 0; i6--) {
            for (int i7 = i - 9; i7 >= i3; i7--) {
                i5 = i(i7, i6, i5);
            }
        }
        lx4 lx4VarB = lx4.b(i5);
        if (lx4VarB != null && (lx4VarB.a * 4) + 17 == i) {
            this.d = lx4VarB;
            return lx4VarB;
        }
        for (int i8 = 5; i8 >= 0; i8--) {
            for (int i9 = i - 9; i9 >= i3; i9--) {
                i4 = i(i8, i9, i4);
            }
        }
        lx4 lx4VarB2 = lx4.b(i4);
        if (lx4VarB2 == null || (lx4VarB2.a * 4) + 17 != i) {
            throw nc1.a();
        }
        this.d = lx4VarB2;
        return lx4VarB2;
    }

    public void x() {
        if (((oc1) this.e) == null) {
            return;
        }
        int i = t00.E(8)[((oc1) this.e).b];
        du duVar = (du) this.b;
        int i2 = duVar.S;
        for (int i3 = 0; i3 < i2; i3++) {
            for (int i4 = 0; i4 < i2; i4++) {
                if (sc0.a(i, i3, i4)) {
                    duVar.a(i4, i3);
                }
            }
        }
    }

    public qa1(du duVar, int i) throws nc1 {
        this.a = i;
        switch (i) {
            case 1:
                int i2 = duVar.S;
                if (i2 >= 21 && (i2 & 3) == 1) {
                    this.b = duVar;
                    return;
                }
                throw nc1.a();
            default:
                this.b = duVar;
                this.d = new ArrayList();
                this.e = new int[5];
                return;
        }
    }

    public qa1(String str, boolean z, lt2 lt2Var) {
        this.a = 6;
        r26.c((z && TextUtils.isEmpty(str)) ? false : true);
        this.b = lt2Var;
        this.d = str;
        this.c = z;
        this.e = new HashMap();
    }

    public qa1(String str, Charset charset, boolean z, p41 p41Var) {
        this.a = 8;
        this.b = str;
        this.c = z;
        this.d = new o01(str, charset);
        this.e = p41Var;
    }

    public qa1(int i) {
        this.a = 7;
        this.b = new long[i];
        this.d = new boolean[i];
        this.e = new int[i];
    }

    public qa1(ew0 ew0Var, aw0 aw0Var) {
        this.a = 4;
        this.e = ew0Var;
        this.b = aw0Var;
        this.d = aw0Var.e ? null : new boolean[ew0Var.X];
    }

    public qa1(dw0 dw0Var, zv0 zv0Var) {
        boolean[] zArr;
        this.a = 3;
        this.e = dw0Var;
        this.b = zv0Var;
        if (zv0Var.e) {
            zArr = null;
        } else {
            dw0Var.getClass();
            zArr = new boolean[2];
        }
        this.d = zArr;
    }

    public qa1(Spatializer spatializer) {
        this.a = 2;
        this.b = spatializer;
        this.c = spatializer.getImmersiveAudioLevel() != 0;
    }
}
