package defpackage;

import androidx.recyclerview.widget.c;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class jv0 {
    public final ArrayList a;
    public final int[] b;
    public final int[] c;
    public final a70 d;
    public final int e;
    public final int f;
    public final boolean g;

    public jv0(a70 a70Var, ArrayList arrayList, int[] iArr, int[] iArr2, boolean z) {
        int i;
        int i2;
        this.a = arrayList;
        this.b = iArr;
        this.c = iArr2;
        Arrays.fill(iArr, 0);
        Arrays.fill(iArr2, 0);
        this.d = a70Var;
        int iE = a70Var.e();
        this.e = iE;
        int iD = a70Var.d();
        this.f = iD;
        this.g = z;
        iv0 iv0Var = arrayList.isEmpty() ? null : (iv0) arrayList.get(0);
        if (iv0Var == null || iv0Var.a != 0 || iv0Var.b != 0) {
            arrayList.add(0, new iv0(0, 0, 0));
        }
        arrayList.add(new iv0(iE, iD, 0));
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            iv0 iv0Var2 = (iv0) obj;
            for (int i4 = 0; i4 < iv0Var2.c; i4++) {
                int i5 = iv0Var2.a + i4;
                int i6 = iv0Var2.b + i4;
                int i7 = a70Var.a(i5, i6) ? 1 : 2;
                iArr[i5] = (i6 << 4) | i7;
                iArr2[i6] = (i5 << 4) | i7;
            }
        }
        if (this.g) {
            int size2 = arrayList.size();
            int i8 = 0;
            int i9 = 0;
            while (i9 < size2) {
                Object obj2 = arrayList.get(i9);
                i9++;
                iv0 iv0Var3 = (iv0) obj2;
                while (true) {
                    i = iv0Var3.a;
                    if (i8 < i) {
                        if (iArr[i8] == 0) {
                            int size3 = arrayList.size();
                            int i10 = 0;
                            for (int i11 = 0; i11 < size3; i11++) {
                                iv0 iv0Var4 = (iv0) arrayList.get(i11);
                                while (true) {
                                    i2 = iv0Var4.b;
                                    if (i10 < i2) {
                                        if (iArr2[i10] == 0 && a70Var.b(i8, i10)) {
                                            int i12 = a70Var.a(i8, i10) ? 8 : 4;
                                            iArr[i8] = (i10 << 4) | i12;
                                            iArr2[i10] = i12 | (i8 << 4);
                                            break;
                                        }
                                        i10++;
                                    }
                                }
                                i10 = iv0Var4.c + i2;
                            }
                        }
                        i8++;
                    }
                }
                i8 = iv0Var3.c + i;
            }
        }
    }

    public static kv0 b(ArrayDeque arrayDeque, int i, boolean z) {
        kv0 kv0Var;
        Iterator it = arrayDeque.iterator();
        while (true) {
            if (!it.hasNext()) {
                kv0Var = null;
                break;
            }
            kv0Var = (kv0) it.next();
            if (kv0Var.a == i && kv0Var.c == z) {
                it.remove();
                break;
            }
        }
        while (it.hasNext()) {
            kv0 kv0Var2 = (kv0) it.next();
            if (z) {
                kv0Var2.b--;
            } else {
                kv0Var2.b++;
            }
        }
        return kv0Var;
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00f6  */
    public final void a(c cVar) {
        int[] iArr;
        a70 a70Var;
        int i;
        ArrayList arrayList;
        int i2;
        mt mtVar = new mt(new qk5(cVar, 4));
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList2 = this.a;
        boolean z = true;
        int size = arrayList2.size() - 1;
        int i3 = this.e;
        int i4 = this.f;
        int i5 = i3;
        while (size >= 0) {
            iv0 iv0Var = (iv0) arrayList2.get(size);
            int i6 = iv0Var.a;
            int i7 = iv0Var.b;
            int i8 = iv0Var.c;
            int i9 = i6 + i8;
            int i10 = i7 + i8;
            while (true) {
                iArr = this.b;
                a70Var = this.d;
                boolean z2 = z;
                if (i5 <= i9) {
                    break;
                }
                i5--;
                int i11 = iArr[i5];
                if ((i11 & 12) != 0) {
                    arrayList = arrayList2;
                    kv0 kv0VarB = b(arrayDeque, i11 >> 4, false);
                    if (kv0VarB != null) {
                        int i12 = (i3 - kv0VarB.b) - 1;
                        mtVar.c(i5, i12);
                        if ((i11 & 4) != 0) {
                            a70Var.getClass();
                            mtVar.b(i12, z2 ? 1 : 0);
                        }
                    } else {
                        arrayDeque.add(new kv0(i5, (i3 - i5) - (z2 ? 1 : 0), z2));
                    }
                } else {
                    arrayList = arrayList2;
                    if (mtVar.b != 2 || (i2 = mtVar.c) < i5 || i2 > i5 + 1) {
                        mtVar.a();
                        mtVar.c = i5;
                        mtVar.d = 1;
                        mtVar.b = 2;
                    } else {
                        mtVar.d++;
                        mtVar.c = i5;
                    }
                    i3--;
                }
                arrayList2 = arrayList;
                z = true;
            }
            ArrayList arrayList3 = arrayList2;
            while (i4 > i10) {
                i4--;
                int i13 = this.c[i4];
                if ((i13 & 12) != 0) {
                    kv0 kv0VarB2 = b(arrayDeque, i13 >> 4, true);
                    if (kv0VarB2 == null) {
                        arrayDeque.add(new kv0(i4, i3 - i5, false));
                    } else {
                        mtVar.c((i3 - kv0VarB2.b) - 1, i5);
                        if ((i13 & 4) != 0) {
                            a70Var.getClass();
                            mtVar.b(i5, 1);
                        }
                    }
                } else {
                    if (mtVar.b != 1 || i5 < (i = mtVar.c)) {
                        mtVar.a();
                        mtVar.c = i5;
                        mtVar.d = 1;
                        mtVar.b = 1;
                    } else {
                        int i14 = mtVar.d;
                        if (i5 <= i + i14) {
                            mtVar.d = i14 + 1;
                            mtVar.c = Math.min(i5, i);
                        } else {
                            mtVar.a();
                            mtVar.c = i5;
                            mtVar.d = 1;
                            mtVar.b = 1;
                        }
                    }
                    i3++;
                }
            }
            int i15 = i6;
            for (int i16 = 0; i16 < i8; i16++) {
                if ((iArr[i15] & 15) == 2) {
                    a70Var.getClass();
                    mtVar.b(i15, 1);
                }
                i15++;
            }
            size--;
            z = true;
            i5 = i6;
            i4 = i7;
            arrayList2 = arrayList3;
        }
        mtVar.a();
    }
}
