package defpackage;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class jd5 {
    public static final a72 a = new a72("CastDynamiteModule", null);

    public static de5 a(Context context, w50 w50Var, zg5 zg5Var, HashMap map) {
        de5 td5Var;
        ae5 ae5VarB = b(context);
        ft2 ft2Var = new ft2(context.getApplicationContext());
        Parcel parcelA0 = ae5VarB.A0();
        bj5.d(parcelA0, ft2Var);
        bj5.c(parcelA0, w50Var);
        bj5.d(parcelA0, zg5Var);
        parcelA0.writeMap(map);
        Parcel parcelB0 = ae5VarB.B0(1, parcelA0);
        IBinder strongBinder = parcelB0.readStrongBinder();
        int i = yd5.f;
        if (strongBinder == null) {
            td5Var = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.cast.framework.ICastContext");
            td5Var = iInterfaceQueryLocalInterface instanceof de5 ? (de5) iInterfaceQueryLocalInterface : new td5(strongBinder, "com.google.android.gms.cast.framework.ICastContext", 2);
        }
        parcelB0.recycle();
        return td5Var;
    }

    public static ae5 b(Context context) {
        try {
            IBinder iBinderA = n01.b(context, n01.b, "com.google.android.gms.cast.framework.dynamite").a("com.google.android.gms.cast.framework.internal.CastDynamiteModuleImpl");
            if (iBinderA == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.cast.framework.internal.ICastDynamiteModule");
            return iInterfaceQueryLocalInterface instanceof ae5 ? (ae5) iInterfaceQueryLocalInterface : new ae5(iBinderA, "com.google.android.gms.cast.framework.internal.ICastDynamiteModule", 2);
        } catch (l01 e) {
            throw new nm2(e);
        }
    }
}
