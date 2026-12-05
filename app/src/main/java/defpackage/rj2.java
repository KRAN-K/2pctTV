package defpackage;

import android.content.Context;
import android.net.Uri;
import com.bumptech.glide.a;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class rj2 implements hm2 {
    public final /* synthetic */ int a;
    public final Context b;

    public rj2(Context context, int i) {
        this.a = i;
        switch (i) {
            case 1:
                this.b = context.getApplicationContext();
                break;
            case 2:
                this.b = context.getApplicationContext();
                break;
            default:
                this.b = context;
                break;
        }
    }

    @Override // defpackage.hm2
    public final boolean a(Object obj) {
        switch (this.a) {
            case 0:
                return nk5.b((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return nk5.b(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return nk5.b(uri2) && uri2.getPathSegments().contains("video");
        }
    }

    @Override // defpackage.hm2
    public final gm2 b(Object obj, int i, int i2, lv2 lv2Var) {
        Long l;
        switch (this.a) {
            case 0:
                Uri uri = (Uri) obj;
                return new gm2(new ct2(uri), new qj2(this.b, uri, 0));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384) {
                    return null;
                }
                ct2 ct2Var = new ct2(uri2);
                Context context = this.b;
                return new gm2(ct2Var, new jn0(2, uri2, new r74(a.b(context).U.e(), new db4(context.getContentResolver()), a.b(context).V, context.getContentResolver())));
            default:
                Uri uri3 = (Uri) obj;
                if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i > 512 || i2 > 384 || (l = (Long) lv2Var.c(fy4.d)) == null || l.longValue() != -1) {
                    return null;
                }
                ct2 ct2Var2 = new ct2(uri3);
                Context context2 = this.b;
                return new gm2(ct2Var2, new jn0(2, uri3, new r74(a.b(context2).U.e(), new eb4(context2.getContentResolver()), a.b(context2).V, context2.getContentResolver())));
        }
    }
}
