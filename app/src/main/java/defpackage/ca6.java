package defpackage;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ca6 {
    public static float a(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return u01.b(edgeEffect);
        }
        return 0.0f;
    }

    public static float b(EdgeEffect edgeEffect, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 31) {
            return u01.c(edgeEffect, f, f2);
        }
        t01.a(edgeEffect, f, f2);
        return f;
    }

    public static String c(Context context) {
        Object objA;
        Object objA2;
        Object objA3;
        Object objA4;
        Object objA5;
        Object obj = 0;
        try {
            me4 me4Var = me4.a;
            objA = me4.y();
        } catch (Throwable th) {
            objA = o56.a(th);
        }
        if (objA instanceof dm3) {
            objA = "";
        }
        Object obj2 = objA;
        try {
            j93 j93Var = j93.a;
            objA2 = Boolean.valueOf(j93.h0(context));
        } catch (Throwable th2) {
            objA2 = o56.a(th2);
        }
        Object obj3 = Boolean.FALSE;
        if (!(objA2 instanceof dm3)) {
            obj3 = objA2;
        }
        try {
            j93 j93Var2 = j93.a;
            objA3 = Integer.valueOf(j93.D(context));
        } catch (Throwable th3) {
            objA3 = o56.a(th3);
        }
        Object obj4 = objA3 instanceof dm3 ? obj : objA3;
        try {
            ic3 ic3Var = ic3.a;
            objA4 = Integer.valueOf(ic3.c(context));
        } catch (Throwable th4) {
            objA4 = o56.a(th4);
        }
        obj = objA4 instanceof dm3 ? 0 : objA4;
        try {
            List list = ix2.a;
            objA5 = Integer.valueOf(ix2.a(context));
        } catch (Throwable th5) {
            objA5 = o56.a(th5);
        }
        if (objA5 instanceof dm3) {
            objA5 = -1;
        }
        return ic0.a0(jc0.v(obj2, obj3, obj4, obj, objA5), "|", null, null, null, 62);
    }
}
