package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class pj5 {
    public static final byte[] a = {112, 114, 111, 0};
    public static final byte[] b = {112, 114, 109, 0};

    public static int a(lt2 lt2Var, boolean z) {
        int i = lt2Var.S;
        int i2 = lt2Var.T;
        int i3 = z ? i2 : i;
        if (!z) {
            i = i2;
        }
        byte[][] bArr = (byte[][]) lt2Var.U;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte b2 = -1;
            int i6 = 0;
            for (int i7 = 0; i7 < i; i7++) {
                byte b3 = z ? bArr[i5][i7] : bArr[i7][i5];
                if (b3 == b2) {
                    i6++;
                } else {
                    if (i6 >= 5) {
                        i4 += i6 - 2;
                    }
                    i6 = 1;
                    b2 = b3;
                }
            }
            if (i6 >= 5) {
                i4 = (i6 - 2) + i4;
            }
        }
        return i4;
    }

    public static byte[] b(xu0[] xu0VarArr, byte[] bArr) throws IOException {
        int i = 0;
        int length = 0;
        for (xu0 xu0Var : xu0VarArr) {
            length += ((((xu0Var.g * 2) + 7) & (-8)) / 8) + (xu0Var.e * 2) + c(bArr, xu0Var.a, xu0Var.b).getBytes(StandardCharsets.UTF_8).length + 16 + xu0Var.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, qj5.T)) {
            int length2 = xu0VarArr.length;
            while (i < length2) {
                xu0 xu0Var2 = xu0VarArr[i];
                l(byteArrayOutputStream, xu0Var2, c(bArr, xu0Var2.a, xu0Var2.b));
                k(byteArrayOutputStream, xu0Var2);
                i++;
            }
        } else {
            for (xu0 xu0Var3 : xu0VarArr) {
                l(byteArrayOutputStream, xu0Var3, c(bArr, xu0Var3.a, xu0Var3.b));
            }
            int length3 = xu0VarArr.length;
            while (i < length3) {
                k(byteArrayOutputStream, xu0VarArr[i]);
                i++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static String c(byte[] bArr, String str, String str2) {
        byte[] bArr2 = qj5.V;
        boolean zEquals = Arrays.equals(bArr, bArr2);
        byte[] bArr3 = qj5.U;
        Object obj = (zEquals || Arrays.equals(bArr, bArr3)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                StringBuilder sb = new StringBuilder();
                sb.append(str);
                return sc0.i(sb, (Arrays.equals(bArr, bArr2) || Arrays.equals(bArr, bArr3)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int[] d(ByteArrayInputStream byteArrayInputStream, int i) {
        int[] iArr = new int[i];
        int iE = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iE += (int) ja6.e(byteArrayInputStream, 2);
            iArr[i2] = iE;
        }
        return iArr;
    }

    public static xu0[] e(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, xu0[] xu0VarArr) throws IOException {
        byte[] bArr3 = qj5.W;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, qj5.X)) {
                throw new IllegalStateException("Unsupported meta version");
            }
            int iE = (int) ja6.e(fileInputStream, 2);
            byte[] bArrD = ja6.d(fileInputStream, (int) ja6.e(fileInputStream, 4), (int) ja6.e(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                throw new IllegalStateException("Content found after the end of file");
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrD);
            try {
                xu0[] xu0VarArrG = g(byteArrayInputStream, bArr2, iE, xu0VarArr);
                byteArrayInputStream.close();
                return xu0VarArrG;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(qj5.R, bArr2)) {
            throw new IllegalStateException("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
        }
        if (!Arrays.equals(bArr, bArr3)) {
            throw new IllegalStateException("Unsupported meta version");
        }
        int iE2 = (int) ja6.e(fileInputStream, 1);
        byte[] bArrD2 = ja6.d(fileInputStream, (int) ja6.e(fileInputStream, 4), (int) ja6.e(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrD2);
        try {
            xu0[] xu0VarArrF = f(byteArrayInputStream2, iE2, xu0VarArr);
            byteArrayInputStream2.close();
            return xu0VarArrF;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static xu0[] f(ByteArrayInputStream byteArrayInputStream, int i, xu0[] xu0VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new xu0[0];
        }
        if (i != xu0VarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i];
        int[] iArr = new int[i];
        for (int i2 = 0; i2 < i; i2++) {
            int iE = (int) ja6.e(byteArrayInputStream, 2);
            iArr[i2] = (int) ja6.e(byteArrayInputStream, 2);
            strArr[i2] = new String(ja6.c(byteArrayInputStream, iE), StandardCharsets.UTF_8);
        }
        for (int i3 = 0; i3 < i; i3++) {
            xu0 xu0Var = xu0VarArr[i3];
            if (!xu0Var.b.equals(strArr[i3])) {
                throw new IllegalStateException("Order of dexfiles in metadata did not match baseline");
            }
            int i4 = iArr[i3];
            xu0Var.e = i4;
            xu0Var.h = d(byteArrayInputStream, i4);
        }
        return xu0VarArr;
    }

    public static xu0[] g(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i, xu0[] xu0VarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new xu0[0];
        }
        if (i != xu0VarArr.length) {
            throw new IllegalStateException("Mismatched number of dex files found in metadata");
        }
        for (int i2 = 0; i2 < i; i2++) {
            ja6.e(byteArrayInputStream, 2);
            String str = new String(ja6.c(byteArrayInputStream, (int) ja6.e(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jE = ja6.e(byteArrayInputStream, 4);
            int iE = (int) ja6.e(byteArrayInputStream, 2);
            xu0 xu0Var = null;
            if (xu0VarArr.length > 0) {
                int iIndexOf = str.indexOf("!");
                if (iIndexOf < 0) {
                    iIndexOf = str.indexOf(":");
                }
                String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
                for (int i3 = 0; i3 < xu0VarArr.length; i3++) {
                    if (xu0VarArr[i3].b.equals(strSubstring)) {
                        xu0Var = xu0VarArr[i3];
                        break;
                    }
                }
            }
            if (xu0Var == null) {
                throw new IllegalStateException("Missing profile key: ".concat(str));
            }
            xu0Var.d = jE;
            int[] iArrD = d(byteArrayInputStream, iE);
            if (Arrays.equals(bArr, qj5.V)) {
                xu0Var.e = iE;
                xu0Var.h = iArrD;
            }
        }
        return xu0VarArr;
    }

    public static xu0[] h(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, qj5.S)) {
            throw new IllegalStateException("Unsupported version");
        }
        int iE = (int) ja6.e(fileInputStream, 1);
        byte[] bArrD = ja6.d(fileInputStream, (int) ja6.e(fileInputStream, 4), (int) ja6.e(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            throw new IllegalStateException("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrD);
        try {
            xu0[] xu0VarArrI = i(byteArrayInputStream, str, iE);
            byteArrayInputStream.close();
            return xu0VarArrI;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static xu0[] i(ByteArrayInputStream byteArrayInputStream, String str, int i) throws IOException {
        int i2 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new xu0[0];
        }
        xu0[] xu0VarArr = new xu0[i];
        for (int i3 = 0; i3 < i; i3++) {
            int iE = (int) ja6.e(byteArrayInputStream, 2);
            int iE2 = (int) ja6.e(byteArrayInputStream, 2);
            xu0VarArr[i3] = new xu0(str, new String(ja6.c(byteArrayInputStream, iE), StandardCharsets.UTF_8), ja6.e(byteArrayInputStream, 4), iE2, (int) ja6.e(byteArrayInputStream, 4), (int) ja6.e(byteArrayInputStream, 4), new int[iE2], new TreeMap());
        }
        int i4 = 0;
        while (i4 < i) {
            xu0 xu0Var = xu0VarArr[i4];
            int iAvailable = byteArrayInputStream.available();
            int i5 = xu0Var.f;
            int i6 = xu0Var.g;
            TreeMap treeMap = xu0Var.i;
            int i7 = iAvailable - i5;
            int iE3 = i2;
            while (byteArrayInputStream.available() > i7) {
                iE3 += (int) ja6.e(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iE3), 1);
                int iE4 = (int) ja6.e(byteArrayInputStream, 2);
                while (iE4 > 0) {
                    ja6.e(byteArrayInputStream, 2);
                    int iE5 = (int) ja6.e(byteArrayInputStream, 1);
                    if (iE5 != 6 && iE5 != 7) {
                        while (iE5 > 0) {
                            ja6.e(byteArrayInputStream, 1);
                            int i8 = i2;
                            int i9 = i4;
                            for (int iE6 = (int) ja6.e(byteArrayInputStream, 1); iE6 > 0; iE6--) {
                                ja6.e(byteArrayInputStream, 2);
                            }
                            iE5--;
                            i2 = i8;
                            i4 = i9;
                        }
                    }
                    iE4--;
                    i2 = i2;
                    i4 = i4;
                }
            }
            int i10 = i2;
            int i11 = i4;
            if (byteArrayInputStream.available() != i7) {
                throw new IllegalStateException("Read too much data during profile line parse");
            }
            xu0Var.h = d(byteArrayInputStream, xu0Var.e);
            BitSet bitSetValueOf = BitSet.valueOf(ja6.c(byteArrayInputStream, (((i6 * 2) + 7) & (-8)) / 8));
            for (int i12 = i10; i12 < i6; i12++) {
                int i13 = bitSetValueOf.get(i12) ? 2 : i10;
                if (bitSetValueOf.get(i12 + i6)) {
                    i13 |= 4;
                }
                if (i13 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i12));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i10);
                    }
                    treeMap.put(Integer.valueOf(i12), Integer.valueOf(i13 | numValueOf.intValue()));
                }
            }
            i4 = i11 + 1;
            i2 = i10;
        }
        return xu0VarArr;
    }

    public static boolean j(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, xu0[] xu0VarArr) throws IOException {
        long j;
        ArrayList arrayList;
        int length;
        byte[] bArr2 = qj5.R;
        int i = 0;
        if (!Arrays.equals(bArr, bArr2)) {
            byte[] bArr3 = qj5.S;
            if (Arrays.equals(bArr, bArr3)) {
                byte[] bArrB = b(xu0VarArr, bArr3);
                ja6.g(byteArrayOutputStream, xu0VarArr.length, 1);
                ja6.g(byteArrayOutputStream, bArrB.length, 4);
                byte[] bArrB2 = ja6.b(bArrB);
                ja6.g(byteArrayOutputStream, bArrB2.length, 4);
                byteArrayOutputStream.write(bArrB2);
                return true;
            }
            byte[] bArr4 = qj5.U;
            if (Arrays.equals(bArr, bArr4)) {
                ja6.g(byteArrayOutputStream, xu0VarArr.length, 1);
                for (xu0 xu0Var : xu0VarArr) {
                    int size = xu0Var.i.size() * 4;
                    String strC = c(bArr4, xu0Var.a, xu0Var.b);
                    Charset charset = StandardCharsets.UTF_8;
                    ja6.h(byteArrayOutputStream, strC.getBytes(charset).length);
                    ja6.h(byteArrayOutputStream, xu0Var.h.length);
                    ja6.g(byteArrayOutputStream, size, 4);
                    ja6.g(byteArrayOutputStream, xu0Var.c, 4);
                    byteArrayOutputStream.write(strC.getBytes(charset));
                    Iterator it = xu0Var.i.keySet().iterator();
                    while (it.hasNext()) {
                        ja6.h(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        ja6.h(byteArrayOutputStream, 0);
                    }
                    for (int i2 : xu0Var.h) {
                        ja6.h(byteArrayOutputStream, i2);
                    }
                }
                return true;
            }
            byte[] bArr5 = qj5.T;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrB3 = b(xu0VarArr, bArr5);
                ja6.g(byteArrayOutputStream, xu0VarArr.length, 1);
                ja6.g(byteArrayOutputStream, bArrB3.length, 4);
                byte[] bArrB4 = ja6.b(bArrB3);
                ja6.g(byteArrayOutputStream, bArrB4.length, 4);
                byteArrayOutputStream.write(bArrB4);
                return true;
            }
            byte[] bArr6 = qj5.V;
            if (!Arrays.equals(bArr, bArr6)) {
                return false;
            }
            ja6.h(byteArrayOutputStream, xu0VarArr.length);
            for (xu0 xu0Var2 : xu0VarArr) {
                String str = xu0Var2.a;
                TreeMap treeMap = xu0Var2.i;
                String strC2 = c(bArr6, str, xu0Var2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                ja6.h(byteArrayOutputStream, strC2.getBytes(charset2).length);
                ja6.h(byteArrayOutputStream, treeMap.size());
                ja6.h(byteArrayOutputStream, xu0Var2.h.length);
                ja6.g(byteArrayOutputStream, xu0Var2.c, 4);
                byteArrayOutputStream.write(strC2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    ja6.h(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i3 : xu0Var2.h) {
                    ja6.h(byteArrayOutputStream, i3);
                }
            }
            return true;
        }
        ArrayList arrayList2 = new ArrayList(3);
        ArrayList arrayList3 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            ja6.h(byteArrayOutputStream2, xu0VarArr.length);
            int i4 = 2;
            int i5 = 2;
            for (xu0 xu0Var3 : xu0VarArr) {
                ja6.g(byteArrayOutputStream2, xu0Var3.c, 4);
                ja6.g(byteArrayOutputStream2, xu0Var3.d, 4);
                ja6.g(byteArrayOutputStream2, xu0Var3.g, 4);
                String strC3 = c(bArr2, xu0Var3.a, xu0Var3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strC3.getBytes(charset3).length;
                ja6.h(byteArrayOutputStream2, length2);
                i5 = i5 + 14 + length2;
                byteArrayOutputStream2.write(strC3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i5 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray.length);
            }
            d75 d75Var = new d75(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList2.add(d75Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i6 = 0;
            int i7 = 0;
            while (i6 < xu0VarArr.length) {
                try {
                    xu0 xu0Var4 = xu0VarArr[i6];
                    ja6.h(byteArrayOutputStream3, i6);
                    ja6.h(byteArrayOutputStream3, xu0Var4.e);
                    i7 = i7 + 4 + (xu0Var4.e * i4);
                    int[] iArr = xu0Var4.h;
                    int length3 = iArr.length;
                    int i8 = i;
                    int i9 = i4;
                    int i10 = i8;
                    while (i10 < length3) {
                        int i11 = iArr[i10];
                        ja6.h(byteArrayOutputStream3, i11 - i8);
                        i10++;
                        i8 = i11;
                    }
                    i6++;
                    i4 = i9;
                    i = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i7 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray2.length);
            }
            d75 d75Var2 = new d75(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList2.add(d75Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i12 = 0;
            int i13 = 0;
            while (i12 < xu0VarArr.length) {
                try {
                    xu0 xu0Var5 = xu0VarArr[i12];
                    Iterator it3 = xu0Var5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        m(byteArrayOutputStream5, iIntValue, xu0Var5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            n(byteArrayOutputStream6, xu0Var5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            ja6.h(byteArrayOutputStream4, i12);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i14 = i13 + 6;
                            ArrayList arrayList4 = arrayList3;
                            ja6.g(byteArrayOutputStream4, length4, 4);
                            ja6.h(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i13 = i14 + length4;
                            i12++;
                            arrayList3 = arrayList4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            ArrayList arrayList5 = arrayList3;
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            d75 d75Var3 = new d75(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList2.add(d75Var3);
            long j2 = 4;
            long size2 = j2 + j2 + 4 + ((long) (arrayList2.size() * 16));
            ja6.g(byteArrayOutputStream, arrayList2.size(), 4);
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                d75 d75Var4 = (d75) arrayList2.get(i15);
                int i16 = d75Var4.a;
                byte[] bArr7 = d75Var4.b;
                if (i16 == 1) {
                    j = 0;
                } else if (i16 == 2) {
                    j = 1;
                } else if (i16 == 3) {
                    j = 2;
                } else if (i16 == 4) {
                    j = 3;
                } else {
                    if (i16 != 5) {
                        throw null;
                    }
                    j = 4;
                }
                ja6.g(byteArrayOutputStream, j, 4);
                ja6.g(byteArrayOutputStream, size2, 4);
                if (d75Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrB5 = ja6.b(bArr7);
                    arrayList = arrayList5;
                    arrayList.add(bArrB5);
                    ja6.g(byteArrayOutputStream, bArrB5.length, 4);
                    ja6.g(byteArrayOutputStream, length5, 4);
                    length = bArrB5.length;
                } else {
                    arrayList = arrayList5;
                    arrayList.add(bArr7);
                    ja6.g(byteArrayOutputStream, bArr7.length, 4);
                    ja6.g(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i15++;
                arrayList5 = arrayList;
            }
            ArrayList arrayList6 = arrayList5;
            for (int i17 = 0; i17 < arrayList6.size(); i17++) {
                byteArrayOutputStream.write((byte[]) arrayList6.get(i17));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static void k(ByteArrayOutputStream byteArrayOutputStream, xu0 xu0Var) throws IOException {
        n(byteArrayOutputStream, xu0Var);
        int i = xu0Var.g;
        int[] iArr = xu0Var.h;
        int length = iArr.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            int i4 = iArr[i2];
            ja6.h(byteArrayOutputStream, i4 - i3);
            i2++;
            i3 = i4;
        }
        byte[] bArr = new byte[(((i * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : xu0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i5 = iIntValue / 8;
                bArr[i5] = (byte) (bArr[i5] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i6 = iIntValue + i;
                int i7 = i6 / 8;
                bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void l(ByteArrayOutputStream byteArrayOutputStream, xu0 xu0Var, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        ja6.h(byteArrayOutputStream, str.getBytes(charset).length);
        ja6.h(byteArrayOutputStream, xu0Var.e);
        ja6.g(byteArrayOutputStream, xu0Var.f, 4);
        ja6.g(byteArrayOutputStream, xu0Var.c, 4);
        ja6.g(byteArrayOutputStream, xu0Var.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void m(ByteArrayOutputStream byteArrayOutputStream, int i, xu0 xu0Var) throws IOException {
        int i2 = xu0Var.g;
        byte[] bArr = new byte[(((Integer.bitCount(i & (-2)) * i2) + 7) & (-8)) / 8];
        for (Map.Entry entry : xu0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i3 = 0;
            for (int i4 = 1; i4 <= 4; i4 <<= 1) {
                if (i4 != 1 && (i4 & i) != 0) {
                    if ((i4 & iIntValue2) == i4) {
                        int i5 = (i3 * i2) + iIntValue;
                        int i6 = i5 / 8;
                        bArr[i6] = (byte) ((1 << (i5 % 8)) | bArr[i6]);
                    }
                    i3++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void n(ByteArrayOutputStream byteArrayOutputStream, xu0 xu0Var) {
        int i = 0;
        for (Map.Entry entry : xu0Var.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ja6.h(byteArrayOutputStream, iIntValue - i);
                ja6.h(byteArrayOutputStream, 0);
                i = iIntValue;
            }
        }
    }

    public abstract cy5 o(jy5 jy5Var);

    public abstract hy5 p(jy5 jy5Var);

    public abstract void q(hy5 hy5Var, hy5 hy5Var2);

    public abstract void r(hy5 hy5Var, Thread thread);

    public abstract boolean s(jy5 jy5Var, Object obj, Object obj2);

    public abstract boolean t(jy5 jy5Var, hy5 hy5Var, hy5 hy5Var2);
}
