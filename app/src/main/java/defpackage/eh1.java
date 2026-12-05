package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class eh1 implements al3, ju1 {
    public final Drawable R;
    public final /* synthetic */ int S;

    public eh1(Drawable drawable, int i) {
        this.S = i;
        j26.c(drawable, "Argument must not be null");
        this.R = drawable;
    }

    @Override // defpackage.ju1
    public void a() {
        switch (this.S) {
            case 0:
                ((kh1) ((dh1) this.R).R.b).l.prepareToDraw();
                break;
            default:
                Drawable drawable = this.R;
                if (drawable instanceof BitmapDrawable) {
                    ((BitmapDrawable) drawable).getBitmap().prepareToDraw();
                } else if (drawable instanceof dh1) {
                    ((kh1) ((dh1) drawable).R.b).l.prepareToDraw();
                }
                break;
        }
    }

    @Override // defpackage.al3
    public final void b() {
        switch (this.S) {
            case 0:
                dh1 dh1Var = (dh1) this.R;
                dh1Var.stop();
                dh1Var.U = true;
                kh1 kh1Var = (kh1) dh1Var.R.b;
                nk3 nk3Var = kh1Var.d;
                kh1Var.c.clear();
                Bitmap bitmap = kh1Var.l;
                if (bitmap != null) {
                    kh1Var.e.d(bitmap);
                    kh1Var.l = null;
                }
                kh1Var.f = false;
                hh1 hh1Var = kh1Var.i;
                if (hh1Var != null) {
                    nk3Var.k(hh1Var);
                    kh1Var.i = null;
                }
                hh1 hh1Var2 = kh1Var.k;
                if (hh1Var2 != null) {
                    nk3Var.k(hh1Var2);
                    kh1Var.k = null;
                }
                hh1 hh1Var3 = kh1Var.m;
                if (hh1Var3 != null) {
                    nk3Var.k(hh1Var3);
                    kh1Var.m = null;
                }
                vz3 vz3Var = kh1Var.a;
                t65 t65Var = vz3Var.c;
                vz3Var.l = null;
                byte[] bArr = vz3Var.i;
                if (bArr != null) {
                    ((b96) t65Var.T).i(bArr);
                }
                int[] iArr = vz3Var.j;
                if (iArr != null) {
                    ((b96) t65Var.T).i(iArr);
                }
                Bitmap bitmap2 = vz3Var.m;
                if (bitmap2 != null) {
                    ((ju) t65Var.S).d(bitmap2);
                }
                vz3Var.m = null;
                vz3Var.d = null;
                vz3Var.s = null;
                byte[] bArr2 = vz3Var.e;
                if (bArr2 != null) {
                    ((b96) t65Var.T).i(bArr2);
                }
                kh1Var.j = true;
                break;
        }
    }

    @Override // defpackage.al3
    public final int c() {
        switch (this.S) {
            case 0:
                kh1 kh1Var = (kh1) ((dh1) this.R).R.b;
                vz3 vz3Var = kh1Var.a;
                return (vz3Var.j.length * 4) + vz3Var.d.limit() + vz3Var.i.length + kh1Var.n;
            default:
                Drawable drawable = this.R;
                return Math.max(1, drawable.getIntrinsicHeight() * drawable.getIntrinsicWidth() * 4);
        }
    }

    @Override // defpackage.al3
    public final Class d() {
        switch (this.S) {
            case 0:
                return dh1.class;
            default:
                return this.R.getClass();
        }
    }

    @Override // defpackage.al3
    public final Object get() {
        Drawable drawable = this.R;
        Drawable.ConstantState constantState = drawable.getConstantState();
        return constantState == null ? drawable : constantState.newDrawable();
    }

    private final void e() {
    }
}
