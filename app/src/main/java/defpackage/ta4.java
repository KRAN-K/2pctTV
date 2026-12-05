package defpackage;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.Size;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.widget.FrameLayout;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class ta4 extends ia3 {
    public TextureView e;
    public SurfaceTexture f;
    public zz g;
    public r54 h;
    public boolean i;
    public SurfaceTexture j;
    public AtomicReference k;
    public w40 l;

    @Override // defpackage.ia3
    public final View c() {
        return this.e;
    }

    @Override // defpackage.ia3
    public final Bitmap d() {
        TextureView textureView = this.e;
        if (textureView == null || !textureView.isAvailable()) {
            return null;
        }
        return this.e.getBitmap();
    }

    @Override // defpackage.ia3
    public final void e() {
        if (!this.i || this.j == null) {
            return;
        }
        SurfaceTexture surfaceTexture = this.e.getSurfaceTexture();
        SurfaceTexture surfaceTexture2 = this.j;
        if (surfaceTexture != surfaceTexture2) {
            this.e.setSurfaceTexture(surfaceTexture2);
            this.j = null;
            this.i = false;
        }
    }

    @Override // defpackage.ia3
    public final void f() {
        this.i = true;
    }

    @Override // defpackage.ia3
    public final void g(r54 r54Var, w40 w40Var) {
        Size size = r54Var.b;
        this.b = size;
        this.l = w40Var;
        FrameLayout frameLayout = (FrameLayout) this.c;
        size.getClass();
        TextureView textureView = new TextureView(frameLayout.getContext());
        this.e = textureView;
        textureView.setLayoutParams(new FrameLayout.LayoutParams(((Size) this.b).getWidth(), ((Size) this.b).getHeight()));
        this.e.setSurfaceTextureListener(new sa4(this));
        frameLayout.removeAllViews();
        frameLayout.addView(this.e);
        r54 r54Var2 = this.h;
        if (r54Var2 != null) {
            r54Var2.c();
        }
        this.h = r54Var;
        Executor executorC = yf3.c(this.e.getContext());
        my3 my3Var = new my3(this, r54Var, 4);
        zk3 zk3Var = r54Var.j.c;
        if (zk3Var != null) {
            zk3Var.a(my3Var, executorC);
        }
        j();
    }

    @Override // defpackage.ia3
    public final s42 i() {
        return f56.a(new li2(this, 18));
    }

    public final void j() {
        SurfaceTexture surfaceTexture;
        Size size = (Size) this.b;
        if (size == null || (surfaceTexture = this.f) == null || this.h == null) {
            return;
        }
        surfaceTexture.setDefaultBufferSize(size.getWidth(), ((Size) this.b).getHeight());
        Surface surface = new Surface(this.f);
        r54 r54Var = this.h;
        zz zzVarA = f56.a(new p00(this, surface, 28));
        this.g = zzVarA;
        zzVarA.S.a(new p7(this, surface, zzVarA, r54Var, 16), yf3.c(this.e.getContext()));
        this.a = true;
        h();
    }
}
