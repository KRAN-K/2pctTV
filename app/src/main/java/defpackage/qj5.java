package defpackage;

import android.content.Context;
import android.util.TypedValue;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class qj5 {
    public static final byte[] R = {48, 49, 53, 0};
    public static final byte[] S = {48, 49, 48, 0};
    public static final byte[] T = {48, 48, 57, 0};
    public static final byte[] U = {48, 48, 53, 0};
    public static final byte[] V = {48, 48, 49, 0};
    public static final byte[] W = {48, 48, 49, 0};
    public static final byte[] X = {48, 48, 50, 0};

    public static TypedValue b(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean c(Context context, int i, boolean z) {
        TypedValue typedValueB = b(context, i);
        if (typedValueB == null || typedValueB.type != 18) {
            return z;
        }
        return typedValueB.data != 0;
    }

    public static TypedValue d(Context context, int i, String str) {
        TypedValue typedValueB = b(context, i);
        if (typedValueB != null) {
            return typedValueB;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i)));
    }
}
