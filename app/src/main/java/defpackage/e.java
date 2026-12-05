package defpackage;

import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final byte[] a;

    static {
        byte[] bytes = "0123456789abcdef".getBytes(u80.a);
        xv1.e(bytes, "this as java.lang.String).getBytes(charset)");
        a = bytes;
    }

    public static final String a(hx hxVar, long j) throws EOFException {
        if (j > 0) {
            long j2 = j - 1;
            if (hxVar.z(j2) == 13) {
                String strK = hxVar.K(j2, u80.a);
                hxVar.skip(2L);
                return strK;
            }
        }
        String strK2 = hxVar.K(j, u80.a);
        hxVar.skip(1L);
        return strK2;
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00a3 A[LOOP:0: B:8:0x001e->B:49:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:55:0x00a2 A[SYNTHETIC] */
    public static final int b(hx hxVar, kv2 kv2Var, boolean z) {
        int i;
        int i2;
        int i3;
        cr3 cr3Var;
        int i4;
        xv1.f(kv2Var, "options");
        cr3 cr3Var2 = hxVar.R;
        if (cr3Var2 == null) {
            return z ? -2 : -1;
        }
        byte[] bArr = cr3Var2.a;
        int i5 = cr3Var2.b;
        int i6 = cr3Var2.c;
        int[] iArr = kv2Var.S;
        cr3 cr3Var3 = cr3Var2;
        int i7 = -1;
        int i8 = 0;
        loop0: while (true) {
            int i9 = i8 + 1;
            int i10 = iArr[i8];
            int i11 = i8 + 2;
            int i12 = iArr[i9];
            if (i12 != -1) {
                i7 = i12;
            }
            if (cr3Var3 == null) {
                break;
            }
            if (i10 >= 0) {
                int i13 = i5 + 1;
                int i14 = bArr[i5] & 255;
                int i15 = i11 + i10;
                while (i11 != i15) {
                    if (i14 == iArr[i11]) {
                        i = iArr[i11 + i10];
                        if (i13 == i6) {
                            cr3Var3 = cr3Var3.f;
                            xv1.c(cr3Var3);
                            int i16 = cr3Var3.b;
                            byte[] bArr2 = cr3Var3.a;
                            i2 = cr3Var3.c;
                            if (cr3Var3 == cr3Var2) {
                                i3 = i16;
                                bArr = bArr2;
                                cr3Var3 = null;
                            } else {
                                i3 = i16;
                                bArr = bArr2;
                            }
                        } else {
                            i2 = i6;
                            i3 = i13;
                        }
                        if (i >= 0) {
                            return i;
                        }
                        int i17 = i2;
                        i8 = -i;
                        i5 = i3;
                        i6 = i17;
                    } else {
                        i11++;
                    }
                }
                return i7;
            }
            int i18 = (i10 * (-1)) + i11;
            while (true) {
                int i19 = i5 + 1;
                int i20 = i11 + 1;
                if ((bArr[i5] & 255) == iArr[i11]) {
                    boolean z2 = i20 == i18;
                    if (i19 == i6) {
                        xv1.c(cr3Var3);
                        cr3 cr3Var4 = cr3Var3.f;
                        xv1.c(cr3Var4);
                        i3 = cr3Var4.b;
                        byte[] bArr3 = cr3Var4.a;
                        i4 = cr3Var4.c;
                        if (cr3Var4 != cr3Var2) {
                            cr3Var = cr3Var4;
                            bArr = bArr3;
                        } else {
                            if (!z2) {
                                break loop0;
                            }
                            bArr = bArr3;
                            cr3Var = null;
                        }
                    } else {
                        cr3Var = cr3Var3;
                        i4 = i6;
                        i3 = i19;
                    }
                    if (z2) {
                        i = iArr[i20];
                        int i21 = i4;
                        cr3Var3 = cr3Var;
                        i2 = i21;
                        break;
                    }
                    i5 = i3;
                    i6 = i4;
                    cr3Var3 = cr3Var;
                    i11 = i20;
                }
                return i7;
            }
            if (i >= 0) {
                return i;
            }
            int i110 = i2;
            i8 = -i;
            i5 = i3;
            i6 = i110;
        }
        if (z) {
            return -2;
        }
        return i7;
    }
}
