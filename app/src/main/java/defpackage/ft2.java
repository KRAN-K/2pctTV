package defpackage;

import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ft2 extends h85 implements zq1 {
    public final Object f;

    public ft2(Object obj) {
        super("com.google.android.gms.dynamic.IObjectWrapper", 2);
        this.f = obj;
    }

    public static zq1 B0(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
        return iInterfaceQueryLocalInterface instanceof zq1 ? (zq1) iInterfaceQueryLocalInterface : new hg5(iBinder, "com.google.android.gms.dynamic.IObjectWrapper", 1);
    }

    public static Object C0(zq1 zq1Var) {
        if (zq1Var instanceof ft2) {
            return ((ft2) zq1Var).f;
        }
        IBinder iBinderAsBinder = zq1Var.asBinder();
        Field[] declaredFields = iBinderAsBinder.getClass().getDeclaredFields();
        Field field = null;
        int i = 0;
        for (Field field2 : declaredFields) {
            if (!field2.isSynthetic()) {
                i++;
                field = field2;
            }
        }
        if (i != 1) {
            throw new IllegalArgumentException(cd2.l(declaredFields.length, "Unexpected number of IObjectWrapper declared fields: "));
        }
        k26.h(field);
        if (field.isAccessible()) {
            throw new IllegalArgumentException("IObjectWrapper declared field not private!");
        }
        field.setAccessible(true);
        try {
            return field.get(iBinderAsBinder);
        } catch (IllegalAccessException e) {
            throw new IllegalArgumentException("Could not access the field in remoteBinder.", e);
        } catch (NullPointerException e2) {
            throw new IllegalArgumentException("Binder object is null.", e2);
        }
    }
}
