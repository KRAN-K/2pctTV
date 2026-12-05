package defpackage;

import android.graphics.SurfaceTexture;
import android.view.TextureView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class sa4 implements TextureView.SurfaceTextureListener {
    public final /* synthetic */ ta4 R;

    public sa4(ta4 ta4Var) {
        this.R = ta4Var;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        ej5.a("TextureViewImpl");
        ta4 ta4Var = this.R;
        ta4Var.f = surfaceTexture;
        if (ta4Var.g == null) {
            ta4Var.j();
            return;
        }
        ta4Var.h.getClass();
        Objects.toString(ta4Var.h);
        ej5.a("TextureViewImpl");
        ta4Var.h.k.a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        ta4 ta4Var = this.R;
        ta4Var.f = null;
        zz zzVar = ta4Var.g;
        if (zzVar == null) {
            ej5.a("TextureViewImpl");
            return true;
        }
        t65 t65Var = new t65(this, surfaceTexture, 16);
        zzVar.a(new lg1(zzVar, t65Var, 0), yf3.c(ta4Var.e.getContext()));
        ta4Var.j = surfaceTexture;
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        ej5.a("TextureViewImpl");
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        wz wzVar = (wz) this.R.k.getAndSet(null);
        if (wzVar != null) {
            wzVar.a(null);
        }
    }
}
