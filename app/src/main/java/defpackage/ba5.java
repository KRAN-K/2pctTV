package defpackage;

import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ba5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ SharedPreferences b;
    public final /* synthetic */ String c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ba5(SharedPreferences sharedPreferences, String str, Object obj, int i) {
        this.a = i;
        this.b = sharedPreferences;
        this.c = str;
        this.d = obj;
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Object call() {
        switch (this.a) {
            case 0:
                return Boolean.valueOf(this.b.getBoolean(this.c, ((Boolean) this.d).booleanValue()));
            case 1:
                return Integer.valueOf(this.b.getInt(this.c, ((Integer) this.d).intValue()));
            case 2:
                return Long.valueOf(this.b.getLong(this.c, ((Long) this.d).longValue()));
            default:
                return this.b.getString(this.c, (String) this.d);
        }
    }
}
