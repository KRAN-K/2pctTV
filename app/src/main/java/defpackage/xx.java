package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class xx {
    public static final int[] a = {2002, 2000, 1920, 1601, 1600, 1001, 1000, 960, 800, 800, 480, 400, 400, 2048};

    public static Object a(Parcel parcel, Parcelable.Creator creator) {
        if (parcel.readInt() != 0) {
            return creator.createFromParcel(parcel);
        }
        return null;
    }

    public static dj3 b(nf1 nf1Var, List list) {
        pt1 pt1VarL = st1.l();
        for (int i = 0; i < list.size(); i++) {
            Bundle bundle = (Bundle) list.get(i);
            bundle.getClass();
            pt1VarL.a(nf1Var.apply(bundle));
        }
        return pt1VarL.f();
    }

    public static void c(int i, jx2 jx2Var) {
        jx2Var.D(7);
        byte[] bArr = jx2Var.a;
        bArr[0] = -84;
        bArr[1] = 64;
        bArr[2] = -1;
        bArr[3] = -1;
        bArr[4] = (byte) ((i >> 16) & 255);
        bArr[5] = (byte) ((i >> 8) & 255);
        bArr[6] = (byte) (i & 255);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x0083  */
    /* JADX WARN: Code duplicated, block: B:44:0x008b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0090  */
    public static m2 d(j70 j70Var) {
        int i;
        int i2;
        int i3 = j70Var.i(16);
        int i4 = j70Var.i(16);
        if (i4 == 65535) {
            i4 = j70Var.i(24);
            i = 7;
        } else {
            i = 4;
        }
        int i5 = i4 + i;
        if (i3 == 44097) {
            i5 += 2;
        }
        if (j70Var.i(2) == 3) {
            do {
                j70Var.i(2);
            } while (j70Var.h());
        }
        int i6 = j70Var.i(10);
        if (j70Var.h() && j70Var.i(3) > 0) {
            j70Var.t(2);
        }
        int i7 = j70Var.h() ? 48000 : 44100;
        int i8 = j70Var.i(4);
        int[] iArr = a;
        if (i7 == 44100 && i8 == 13) {
            i2 = iArr[i8];
        } else if (i7 != 48000 || i8 >= 14) {
            i2 = 0;
        } else {
            int i9 = iArr[i8];
            int i10 = i6 % 5;
            if (i10 == 1) {
                if (i8 != 3 || i8 == 8) {
                    i2 = i9 + 1;
                } else {
                    i2 = i9;
                }
            } else if (i10 != 2) {
                if (i10 == 3) {
                    if (i8 != 3) {
                    }
                    i2 = i9 + 1;
                } else if (i10 == 4 && (i8 == 3 || i8 == 8 || i8 == 11)) {
                    i2 = i9 + 1;
                } else {
                    i2 = i9;
                }
            } else if (i8 == 8 || i8 == 11) {
                i2 = i9 + 1;
            } else {
                i2 = i9;
            }
        }
        return new m2(i7, i5, i2);
    }

    public static ArrayList e(Collection collection, nf1 nf1Var) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add((Bundle) nf1Var.apply(it.next()));
        }
        return arrayList;
    }

    public static void f(Parcel parcel, Parcelable parcelable) {
        if (parcelable == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcelable.writeToParcel(parcel, 1);
        }
    }
}
