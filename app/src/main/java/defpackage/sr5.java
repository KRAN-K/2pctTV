package defpackage;

import android.content.SharedPreferences;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sr5 extends j11 {
    public final /* synthetic */ int d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sr5(int i, String str, Object obj, int i2) {
        super(obj, str, i);
        this.d = i2;
    }

    @Override // defpackage.j11
    public final Object p(tw1 tw1Var) {
        switch (this.d) {
            case 0:
                return Boolean.valueOf(tw1Var.p((String) this.b, ((Boolean) this.c).booleanValue()));
            case 1:
                return Integer.valueOf(tw1Var.r(((Integer) this.c).intValue(), (String) this.b));
            case 2:
                return Long.valueOf(tw1Var.u(((Long) this.c).longValue(), (String) this.b));
            case 3:
                return Float.valueOf((float) tw1Var.q((String) this.b, ((Float) this.c).floatValue()));
            default:
                return tw1Var.w((String) this.b, (String) this.c);
        }
    }

    @Override // defpackage.j11
    public final Object q(Bundle bundle) {
        switch (this.d) {
            case 0:
                String str = (String) this.b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str)) ? Boolean.valueOf(bundle.getBoolean("com.google.android.gms.ads.flag.".concat(str))) : (Boolean) this.c;
            case 1:
                String str2 = (String) this.b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str2)) ? Integer.valueOf(bundle.getInt("com.google.android.gms.ads.flag.".concat(str2))) : (Integer) this.c;
            case 2:
                String str3 = (String) this.b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str3)) ? Long.valueOf(bundle.getLong("com.google.android.gms.ads.flag.".concat(str3))) : (Long) this.c;
            case 3:
                String str4 = (String) this.b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str4)) ? Float.valueOf(bundle.getFloat("com.google.android.gms.ads.flag.".concat(str4))) : (Float) this.c;
            default:
                String str5 = (String) this.b;
                return bundle.containsKey("com.google.android.gms.ads.flag.".concat(str5)) ? bundle.getString("com.google.android.gms.ads.flag.".concat(str5)) : (String) this.c;
        }
    }

    @Override // defpackage.j11
    public final Object r(SharedPreferences sharedPreferences) {
        switch (this.d) {
            case 0:
                return Boolean.valueOf(sharedPreferences.getBoolean((String) this.b, ((Boolean) this.c).booleanValue()));
            case 1:
                return Integer.valueOf(sharedPreferences.getInt((String) this.b, ((Integer) this.c).intValue()));
            case 2:
                return Long.valueOf(sharedPreferences.getLong((String) this.b, ((Long) this.c).longValue()));
            case 3:
                return Float.valueOf(sharedPreferences.getFloat((String) this.b, ((Float) this.c).floatValue()));
            default:
                return sharedPreferences.getString((String) this.b, (String) this.c);
        }
    }
}
