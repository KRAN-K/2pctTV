package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.Build;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ke3 implements hm2 {
    public final Context a;
    public final hm2 b;
    public final hm2 c;
    public final Class d;

    public ke3(Context context, hm2 hm2Var, hm2 hm2Var2, Class cls) {
        this.a = context.getApplicationContext();
        this.b = hm2Var;
        this.c = hm2Var2;
        this.d = cls;
    }

    @Override // defpackage.hm2
    public final boolean a(Object obj) {
        return Build.VERSION.SDK_INT >= 29 && nk5.b((Uri) obj);
    }

    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        Uri uri = (Uri) obj;
        return new gm2(new ct2(uri), new je3(this.a, this.b, this.c, uri, i, i2, lv2Var, this.d));
    }
}
