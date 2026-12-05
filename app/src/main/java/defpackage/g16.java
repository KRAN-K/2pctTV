package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class g16 {
    public static void a(long j, hx hxVar, int i, ArrayList arrayList, int i2, int i3, ArrayList arrayList2) {
        int i4;
        int i5;
        ArrayList arrayList3;
        long j2;
        int i6;
        int i7 = i;
        ArrayList arrayList4 = arrayList;
        ArrayList arrayList5 = arrayList2;
        if (i2 >= i3) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        for (int i8 = i2; i8 < i3; i8++) {
            if (((uy) arrayList4.get(i8)).c() < i7) {
                throw new IllegalArgumentException("Failed requirement.");
            }
        }
        uy uyVar = (uy) arrayList.get(i2);
        uy uyVar2 = (uy) arrayList4.get(i3 - 1);
        if (i7 == uyVar.c()) {
            int iIntValue = ((Number) arrayList5.get(i2)).intValue();
            int i9 = i2 + 1;
            uy uyVar3 = (uy) arrayList4.get(i9);
            i4 = i9;
            i5 = iIntValue;
            uyVar = uyVar3;
        } else {
            i4 = i2;
            i5 = -1;
        }
        if (uyVar.f(i7) == uyVar2.f(i7)) {
            int iMin = Math.min(uyVar.c(), uyVar2.c());
            int i10 = 0;
            for (int i11 = i7; i11 < iMin && uyVar.f(i11) == uyVar2.f(i11); i11++) {
                i10++;
            }
            long j3 = 4;
            long j4 = (hxVar.S / j3) + j + ((long) 2) + ((long) i10) + 1;
            hxVar.b0(-i10);
            hxVar.b0(i5);
            int i12 = i7 + i10;
            while (i7 < i12) {
                hxVar.b0(uyVar.f(i7) & 255);
                i7++;
            }
            if (i4 + 1 == i3) {
                if (i12 != ((uy) arrayList4.get(i4)).c()) {
                    throw new IllegalStateException("Check failed.");
                }
                hxVar.b0(((Number) arrayList5.get(i4)).intValue());
                return;
            } else {
                hx hxVar2 = new hx();
                hxVar.b0(((int) ((hxVar2.S / j3) + j4)) * (-1));
                a(j4, hxVar2, i12, arrayList4, i4, i3, arrayList5);
                hxVar.X(hxVar2);
                return;
            }
        }
        int i13 = 1;
        for (int i14 = i4 + 1; i14 < i3; i14++) {
            if (((uy) arrayList4.get(i14 - 1)).f(i7) != ((uy) arrayList4.get(i14)).f(i7)) {
                i13++;
            }
        }
        long j5 = 4;
        long j6 = (hxVar.S / j5) + j + ((long) 2) + ((long) (i13 * 2));
        hxVar.b0(i13);
        hxVar.b0(i5);
        for (int i15 = i4; i15 < i3; i15++) {
            int iF = ((uy) arrayList4.get(i15)).f(i7);
            if (i15 == i4 || iF != ((uy) arrayList4.get(i15 - 1)).f(i7)) {
                hxVar.b0(iF & 255);
            }
        }
        hx hxVar3 = new hx();
        int i16 = i4;
        while (i16 < i3) {
            byte bF = ((uy) arrayList4.get(i16)).f(i7);
            int i17 = i16 + 1;
            int i18 = i17;
            while (true) {
                if (i18 >= i3) {
                    i18 = i3;
                    break;
                } else if (bF != ((uy) arrayList4.get(i18)).f(i7)) {
                    break;
                } else {
                    i18++;
                }
            }
            if (i17 == i18 && i7 + 1 == ((uy) arrayList4.get(i16)).c()) {
                hxVar.b0(((Number) arrayList5.get(i16)).intValue());
                arrayList3 = arrayList5;
                j2 = j6;
                i6 = i18;
            } else {
                hxVar.b0(((int) ((hxVar3.S / j5) + j6)) * (-1));
                arrayList3 = arrayList5;
                j2 = j6;
                i6 = i18;
                a(j2, hxVar3, i7 + 1, arrayList, i16, i6, arrayList3);
                arrayList4 = arrayList;
            }
            j6 = j2;
            i16 = i6;
            arrayList5 = arrayList3;
        }
        hxVar.X(hxVar3);
    }

    public static void b(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }
}
