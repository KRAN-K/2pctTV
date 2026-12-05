package defpackage;

import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class mi6 {
    public static final a72 a = new a72("MediaSessionUtils", null);

    public static ArrayList a(gn5 gn5Var) {
        try {
            Parcel parcelB0 = gn5Var.B0(3, gn5Var.A0());
            ArrayList arrayListCreateTypedArrayList = parcelB0.createTypedArrayList(cr2.CREATOR);
            parcelB0.recycle();
            return arrayListCreateTypedArrayList;
        } catch (RemoteException e) {
            Object[] objArr = {"getNotificationActions", gn5.class.getSimpleName()};
            a72 a72Var = a;
            Log.e(a72Var.a, a72Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }

    public static int[] b(gn5 gn5Var) {
        try {
            Parcel parcelB0 = gn5Var.B0(4, gn5Var.A0());
            int[] iArrCreateIntArray = parcelB0.createIntArray();
            parcelB0.recycle();
            return iArrCreateIntArray;
        } catch (RemoteException e) {
            Object[] objArr = {"getCompactViewActionIndices", gn5.class.getSimpleName()};
            a72 a72Var = a;
            Log.e(a72Var.a, a72Var.d("Unable to call %s on %s.", objArr), e);
            return null;
        }
    }
}
