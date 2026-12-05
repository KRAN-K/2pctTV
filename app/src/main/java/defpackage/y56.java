package defpackage;

import android.hardware.camera2.CameraCharacteristics;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class y56 {
    public static Bundle a(int i, Parcel parcel) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iR);
        return bundle;
    }

    public static byte[] b(int i, Parcel parcel) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iR);
        return bArrCreateByteArray;
    }

    public static int[] c(int i, Parcel parcel) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iR);
        return iArrCreateIntArray;
    }

    public static long[] d(int i, Parcel parcel) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        long[] jArrCreateLongArray = parcel.createLongArray();
        parcel.setDataPosition(iDataPosition + iR);
        return jArrCreateLongArray;
    }

    public static Parcelable e(Parcel parcel, int i, Parcelable.Creator creator) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iR);
        return parcelable;
    }

    public static String f(int i, Parcel parcel) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iR);
        return string;
    }

    public static ArrayList g(int i, Parcel parcel) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iR);
        return arrayListCreateStringArrayList;
    }

    public static Object[] h(Parcel parcel, int i, Parcelable.Creator creator) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iR);
        return objArrCreateTypedArray;
    }

    public static ArrayList i(Parcel parcel, int i, Parcelable.Creator creator) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iR);
        return arrayListCreateTypedArrayList;
    }

    public static String j(a30 a30Var, Integer num, List list) {
        if (num != null && list.contains("0") && list.contains("1")) {
            if (num.intValue() == 1) {
                if (((Integer) a30Var.b("0").a(CameraCharacteristics.LENS_FACING)).intValue() == 1) {
                    return "1";
                }
            } else if (num.intValue() == 0 && ((Integer) a30Var.b("1").a(CameraCharacteristics.LENS_FACING)).intValue() == 0) {
                return "0";
            }
        }
        return null;
    }

    public static void k(int i, Parcel parcel) {
        if (parcel.dataPosition() != i) {
            throw new ke0(cd2.l(i, "Overread allowed size end="), parcel);
        }
    }

    public static boolean l(int i, Parcel parcel) {
        v(parcel, i, 4);
        return parcel.readInt() != 0;
    }

    public static Boolean m(int i, Parcel parcel) {
        int iR = r(i, parcel);
        if (iR == 0) {
            return null;
        }
        u(parcel, iR, 4);
        return Boolean.valueOf(parcel.readInt() != 0);
    }

    public static double n(int i, Parcel parcel) {
        v(parcel, i, 8);
        return parcel.readDouble();
    }

    public static IBinder o(int i, Parcel parcel) {
        int iR = r(i, parcel);
        int iDataPosition = parcel.dataPosition();
        if (iR == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iR);
        return strongBinder;
    }

    public static int p(int i, Parcel parcel) {
        v(parcel, i, 4);
        return parcel.readInt();
    }

    public static long q(int i, Parcel parcel) {
        v(parcel, i, 8);
        return parcel.readLong();
    }

    public static int r(int i, Parcel parcel) {
        return (i & (-65536)) != -65536 ? (char) (i >> 16) : parcel.readInt();
    }

    public static void s(int i, Parcel parcel) {
        parcel.setDataPosition(parcel.dataPosition() + r(i, parcel));
    }

    public static int t(Parcel parcel) {
        int i = parcel.readInt();
        int iR = r(i, parcel);
        char c = (char) i;
        int iDataPosition = parcel.dataPosition();
        if (c != 20293) {
            throw new ke0("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i))), parcel);
        }
        int i2 = iR + iDataPosition;
        if (i2 < iDataPosition || i2 > parcel.dataSize()) {
            throw new ke0(t00.k(iDataPosition, i2, "Size read is invalid start=", " end="), parcel);
        }
        return i2;
    }

    public static void u(Parcel parcel, int i, int i2) {
        if (i == i2) {
            return;
        }
        throw new ke0(sc0.i(sc0.k(i2, i, "Expected size ", " got ", " (0x"), Integer.toHexString(i), ")"), parcel);
    }

    public static void v(Parcel parcel, int i, int i2) {
        int iR = r(i, parcel);
        if (iR == i2) {
            return;
        }
        throw new ke0(sc0.i(sc0.k(i2, iR, "Expected size ", " got ", " (0x"), Integer.toHexString(iR), ")"), parcel);
    }
}
