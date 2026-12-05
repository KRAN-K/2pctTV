package defpackage;

import java.io.File;
import java.util.ArrayList;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class b36 {
    public static boolean a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z = true;
        for (File file2 : fileArrListFiles) {
            z = a(file2) && z;
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    public static ArrayList b(jx2 jx2Var) {
        char c;
        ArrayList arrayList;
        boolean z;
        int i;
        Object wc3Var;
        jx2 jx2Var2 = jx2Var;
        ArrayList arrayList2 = null;
        arrayList2 = null;
        arrayList2 = null;
        if (jx2Var2.u() == 0) {
            char c2 = 7;
            jx2Var2.H(7);
            int iG = jx2Var2.g();
            boolean z2 = true;
            if (iG == 1684433976) {
                jx2 jx2Var3 = new jx2();
                Inflater inflater = new Inflater(true);
                try {
                    if (!lw4.K(jx2Var2, jx2Var3, inflater)) {
                        inflater.end();
                        return null;
                    }
                    inflater.end();
                    jx2Var2 = jx2Var3;
                } catch (Throwable th) {
                    inflater.end();
                    throw th;
                }
            } else if (iG == 1918990112) {
            }
            ArrayList arrayList3 = new ArrayList();
            int i2 = jx2Var2.b;
            int i3 = jx2Var2.c;
            while (i2 < i3) {
                int iG2 = jx2Var2.g() + i2;
                if (iG2 > i2 && iG2 <= i3) {
                    if (jx2Var2.g() == 1835365224) {
                        int iG3 = jx2Var2.g();
                        if (iG3 > 10000) {
                            c = c2;
                            ArrayList arrayList4 = arrayList2;
                            arrayList = arrayList4;
                            z = z2;
                            i = i3;
                            wc3Var = arrayList4;
                        } else {
                            float[] fArr = new float[iG3];
                            for (int i4 = 0; i4 < iG3; i4++) {
                                fArr[i4] = Float.intBitsToFloat(jx2Var2.g());
                            }
                            int iG4 = jx2Var2.g();
                            if (iG4 > 32000) {
                                c = c2;
                                ArrayList arrayList5 = arrayList2;
                                arrayList = arrayList5;
                                z = z2;
                                i = i3;
                                wc3Var = arrayList5;
                            } else {
                                double dLog = Math.log(2.0d);
                                c = c2;
                                ArrayList arrayList6 = arrayList2;
                                int iCeil = (int) Math.ceil(Math.log(((double) iG3) * 2.0d) / dLog);
                                z = z2;
                                byte[] bArr = jx2Var2.a;
                                j70 j70Var = new j70(bArr, bArr.length);
                                j70Var.q(jx2Var2.b * 8);
                                float[] fArr2 = new float[iG4 * 5];
                                int i5 = 5;
                                int[] iArr = new int[5];
                                ArrayList arrayList7 = arrayList6;
                                int i6 = 0;
                                int i7 = 0;
                                while (true) {
                                    if (i6 < iG4) {
                                        int i8 = 0;
                                        while (true) {
                                            if (i8 < i5) {
                                                int i9 = iArr[i8];
                                                int i10 = j70Var.i(iCeil);
                                                int i11 = ((i10 >> 1) ^ (-(i10 & 1))) + i9;
                                                if (i11 < iG3 && i11 >= 0) {
                                                    fArr2[i7] = fArr[i11];
                                                    iArr[i8] = i11;
                                                    i8++;
                                                    i7++;
                                                    i5 = 5;
                                                }
                                            } else {
                                                i6++;
                                                i5 = 5;
                                            }
                                        }
                                    } else {
                                        j70Var.q((j70Var.g() + 7) & (-8));
                                        int i12 = 32;
                                        int i13 = j70Var.i(32);
                                        di[] diVarArr = new di[i13];
                                        int i14 = 0;
                                        while (true) {
                                            if (i14 < i13) {
                                                int i15 = j70Var.i(8);
                                                int i16 = j70Var.i(8);
                                                int i17 = j70Var.i(i12);
                                                if (i17 <= 128000) {
                                                    int i18 = i13;
                                                    float[] fArr3 = fArr2;
                                                    int iCeil2 = (int) Math.ceil(Math.log(((double) iG4) * 2.0d) / dLog);
                                                    float[] fArr4 = new float[i17 * 3];
                                                    float[] fArr5 = new float[i17 * 2];
                                                    i = i3;
                                                    int i19 = 0;
                                                    int i20 = 0;
                                                    while (true) {
                                                        if (i19 < i17) {
                                                            int i21 = j70Var.i(iCeil2);
                                                            j70 j70Var2 = j70Var;
                                                            int i22 = ((i21 >> 1) ^ (-(i21 & 1))) + i20;
                                                            if (i22 >= 0 && i22 < iG4) {
                                                                int i23 = i19 * 3;
                                                                int i24 = i22 * 5;
                                                                fArr4[i23] = fArr3[i24];
                                                                fArr4[i23 + 1] = fArr3[i24 + 1];
                                                                fArr4[i23 + 2] = fArr3[i24 + 2];
                                                                int i25 = i19 * 2;
                                                                fArr5[i25] = fArr3[i24 + 3];
                                                                fArr5[i25 + 1] = fArr3[i24 + 4];
                                                                i19++;
                                                                i20 = i22;
                                                                j70Var = j70Var2;
                                                            }
                                                        } else {
                                                            diVarArr[i14] = new di(i15, fArr4, fArr5, i16);
                                                            i14++;
                                                            i13 = i18;
                                                            fArr2 = fArr3;
                                                            i3 = i;
                                                            j70Var = j70Var;
                                                            i12 = 32;
                                                        }
                                                    }
                                                }
                                                wc3Var = arrayList7;
                                                arrayList = arrayList7;
                                            } else {
                                                i = i3;
                                                wc3Var = new wc3(diVarArr);
                                                arrayList = arrayList7;
                                            }
                                        }
                                    }
                                    i = i3;
                                    wc3Var = arrayList7;
                                    arrayList = arrayList7;
                                }
                            }
                        }
                        if (wc3Var == null) {
                            return arrayList;
                        }
                        arrayList3.add(wc3Var);
                    } else {
                        c = c2;
                        arrayList = arrayList2;
                        z = z2;
                        i = i3;
                    }
                    jx2Var2.G(iG2);
                    i2 = iG2;
                    c2 = c;
                    z2 = z;
                    arrayList2 = arrayList;
                    i3 = i;
                }
            }
            return arrayList3;
        }
        return arrayList2;
    }
}
