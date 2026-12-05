package defpackage;

import android.util.Size;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class t54 implements SurfaceHolder.Callback {
    public Size R;
    public r54 S;
    public r54 T;
    public w40 U;
    public Size V;
    public boolean W = false;
    public boolean X = false;
    public final /* synthetic */ u54 Y;

    public t54(u54 u54Var) {
        this.Y = u54Var;
    }

    public final void a() {
        r54 r54Var = this.S;
        if (r54Var != null) {
            Objects.toString(r54Var);
            ej5.a("SurfaceViewImpl");
            this.S.c();
        }
    }

    public final boolean b() {
        u54 u54Var = this.Y;
        Surface surface = u54Var.e.getHolder().getSurface();
        if (this.W || this.S == null || !Objects.equals(this.R, this.V)) {
            return false;
        }
        ej5.a("SurfaceViewImpl");
        w40 w40Var = this.U;
        r54 r54Var = this.S;
        Objects.requireNonNull(r54Var);
        r54Var.a(surface, yf3.c(u54Var.e.getContext()), new s40(w40Var, 2));
        this.W = true;
        u54Var.a = true;
        u54Var.h();
        return true;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        ej5.a("SurfaceViewImpl");
        this.V = new Size(i2, i3);
        b();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder surfaceHolder) {
        r54 r54Var;
        ej5.a("SurfaceViewImpl");
        if (!this.X || (r54Var = this.T) == null) {
            return;
        }
        r54Var.c();
        r54Var.i.a(null);
        this.T = null;
        this.X = false;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ej5.a("SurfaceViewImpl");
        if (this.W) {
            r54 r54Var = this.S;
            if (r54Var != null) {
                Objects.toString(r54Var);
                ej5.a("SurfaceViewImpl");
                this.S.k.a();
            }
        } else {
            a();
        }
        this.X = true;
        r54 r54Var2 = this.S;
        if (r54Var2 != null) {
            this.T = r54Var2;
        }
        this.W = false;
        this.S = null;
        this.U = null;
        this.V = null;
        this.R = null;
    }
}
