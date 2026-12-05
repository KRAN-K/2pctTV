package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class w91 implements dl3 {
    public final /* synthetic */ int a;

    public /* synthetic */ w91(int i) {
        this.a = i;
    }

    @Override // defpackage.dl3
    public final /* bridge */ /* synthetic */ boolean a(Object obj, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                break;
            case 1:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // defpackage.dl3
    public final al3 b(Object obj, int i, int i2, lv2 lv2Var) {
        switch (this.a) {
            case 0:
                return new vy((File) obj);
            case 1:
                return new vy((Bitmap) obj);
            default:
                Drawable drawable = (Drawable) obj;
                if (drawable != null) {
                    return new eh1(drawable, 1);
                }
                return null;
        }
    }
}
