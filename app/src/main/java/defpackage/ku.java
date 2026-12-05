package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ku implements al3, ju1 {
    public final /* synthetic */ int R = 1;
    public final Object S;
    public final Object T;

    public ku(ju juVar, Bitmap bitmap) {
        j26.c(bitmap, "Bitmap must not be null");
        this.S = bitmap;
        j26.c(juVar, "BitmapPool must not be null");
        this.T = juVar;
    }

    public static ku e(ju juVar, Bitmap bitmap) {
        if (bitmap == null) {
            return null;
        }
        return new ku(juVar, bitmap);
    }

    @Override // defpackage.ju1
    public final void a() {
        switch (this.R) {
            case 0:
                ((Bitmap) this.S).prepareToDraw();
                break;
            default:
                al3 al3Var = (al3) this.T;
                if (al3Var instanceof ju1) {
                    ((ju1) al3Var).a();
                }
                break;
        }
    }

    @Override // defpackage.al3
    public final void b() {
        switch (this.R) {
            case 0:
                ((ju) this.T).d((Bitmap) this.S);
                break;
            default:
                ((al3) this.T).b();
                break;
        }
    }

    @Override // defpackage.al3
    public final int c() {
        switch (this.R) {
            case 0:
                return jw4.c((Bitmap) this.S);
            default:
                return ((al3) this.T).c();
        }
    }

    @Override // defpackage.al3
    public final Class d() {
        switch (this.R) {
            case 0:
                return Bitmap.class;
            default:
                return BitmapDrawable.class;
        }
    }

    @Override // defpackage.al3
    public final Object get() {
        switch (this.R) {
            case 0:
                return (Bitmap) this.S;
            default:
                return new BitmapDrawable((Resources) this.S, (Bitmap) ((al3) this.T).get());
        }
    }

    public ku(Resources resources, al3 al3Var) {
        j26.c(resources, "Argument must not be null");
        this.S = resources;
        j26.c(al3Var, "Argument must not be null");
        this.T = al3Var;
    }
}
