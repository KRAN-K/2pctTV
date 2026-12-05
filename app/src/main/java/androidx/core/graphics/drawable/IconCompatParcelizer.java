package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.mx4;
import defpackage.nx4;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(mx4 mx4Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = mx4Var.f(iconCompat.a, 1);
        byte[] bArr = iconCompat.c;
        if (mx4Var.e(2)) {
            Parcel parcel = ((nx4) mx4Var).e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = mx4Var.g(iconCompat.d, 3);
        iconCompat.e = mx4Var.f(iconCompat.e, 4);
        iconCompat.f = mx4Var.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) mx4Var.g(iconCompat.g, 6);
        String string = iconCompat.i;
        if (mx4Var.e(7)) {
            string = ((nx4) mx4Var).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (mx4Var.e(8)) {
            string2 = ((nx4) mx4Var).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable == null) {
                    throw new IllegalArgumentException("Invalid icon");
                }
                iconCompat.b = parcelable;
                return iconCompat;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(":", -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, mx4 mx4Var) {
        mx4Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            mx4Var.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            mx4Var.i(2);
            Parcel parcel = ((nx4) mx4Var).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            mx4Var.k(parcelable, 3);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            mx4Var.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            mx4Var.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            mx4Var.k(colorStateList, 6);
        }
        String str = iconCompat.i;
        if (str != null) {
            mx4Var.i(7);
            ((nx4) mx4Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            mx4Var.i(8);
            ((nx4) mx4Var).e.writeString(str2);
        }
    }
}
