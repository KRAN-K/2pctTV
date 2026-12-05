package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class sj5 implements k31 {
    public static final ay1 R = new ay1(2);

    public static int a(int i, int i2) {
        return ed0.h(i, (Color.alpha(i) * i2) / 255);
    }

    public static int b(int i, View view) {
        Context context = view.getContext();
        TypedValue typedValueD = qj5.d(view.getContext(), i, view.getClass().getCanonicalName());
        int i2 = typedValueD.resourceId;
        return i2 != 0 ? hj0.a(context, i2) : typedValueD.data;
    }

    public static int c(Context context, int i, int i2) {
        Integer numValueOf;
        TypedValue typedValueB = qj5.b(context, i);
        if (typedValueB != null) {
            int i3 = typedValueB.resourceId;
            numValueOf = Integer.valueOf(i3 != 0 ? hj0.a(context, i3) : typedValueB.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i2;
    }

    public static int d(Context context, int i, String str) {
        TypedValue typedValueD = qj5.d(context, i, str);
        int i2 = typedValueD.resourceId;
        return i2 != 0 ? hj0.a(context, i2) : typedValueD.data;
    }

    public static boolean e(int i) {
        return i != 0 && ed0.d(i) > 0.5d;
    }

    public static int f(int i, float f, int i2) {
        return ed0.f(ed0.h(i2, Math.round(Color.alpha(i2) * f)), i);
    }

    public abstract vj5 g();
}
