package defpackage;

import android.R;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.TypedArray;
import android.util.AttributeSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class si5 {
    public static final int[] a = {R.attr.theme, org.clipbox.player.R.attr.theme};
    public static final int[] b = {org.clipbox.player.R.attr.materialThemeOverlay};
    public static SharedPreferences c;

    public static final String a(Object[] objArr, int i, int i2, w1 w1Var) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == w1Var) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        String string = sb.toString();
        xv1.e(string, "toString(...)");
        return string;
    }

    public static final void b(Object[] objArr, int i, int i2) {
        xv1.f(objArr, "<this>");
        while (i < i2) {
            objArr[i] = null;
            i++;
        }
    }

    public static Context c(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, b, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        boolean z = (context instanceof oj0) && ((oj0) context).a == resourceId;
        if (resourceId == 0 || z) {
            return context;
        }
        oj0 oj0Var = new oj0(context, resourceId);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, a);
        int resourceId2 = typedArrayObtainStyledAttributes2.getResourceId(0, 0);
        int resourceId3 = typedArrayObtainStyledAttributes2.getResourceId(1, 0);
        typedArrayObtainStyledAttributes2.recycle();
        if (resourceId2 == 0) {
            resourceId2 = resourceId3;
        }
        if (resourceId2 != 0) {
            oj0Var.getTheme().applyStyle(resourceId2, true);
        }
        return oj0Var;
    }

    public static SharedPreferences d(Context context) {
        SharedPreferences sharedPreferences;
        synchronized (SharedPreferences.class) {
            try {
                if (c == null) {
                    c = (SharedPreferences) ki5.d(new wv0(context, 3));
                }
                sharedPreferences = c;
            } catch (Throwable th) {
                throw th;
            }
        }
        return sharedPreferences;
    }
}
