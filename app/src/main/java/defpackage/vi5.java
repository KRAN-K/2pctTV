package defpackage;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class vi5 {
    public static final ah2 S;
    public static ah2 T;
    public final /* synthetic */ int R = 3;

    static {
        Object obj = null;
        S = new ah2(obj, obj, obj);
    }

    public static boolean b(Context context) {
        nj3 nj3VarD = mj3.d(context);
        return nj3VarD.a && context.getSharedPreferences("app_lock", 0).getInt("unlocked_generation", -1) < nj3VarD.b;
    }

    public String toString() {
        switch (this.R) {
            case 3:
                return ((ud6) this).U.toString();
            default:
                return super.toString();
        }
    }
}
