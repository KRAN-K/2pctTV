package defpackage;

import android.graphics.SurfaceTexture;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o30 implements si0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ o30(Object obj, Object obj2, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.si0
    public final void accept(Object obj) {
        switch (this.a) {
            case 0:
                Surface surface = (Surface) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                surface.release();
                surfaceTexture.release();
                break;
            case 1:
                hs0 hs0Var = (hs0) this.b;
                l54 l54Var = (l54) this.c;
                l54Var.close();
                Surface surface2 = (Surface) hs0Var.Y.remove(l54Var);
                if (surface2 != null) {
                    av2 av2Var = hs0Var.R;
                    sg1.d(av2Var.a, true);
                    sg1.c(av2Var.c);
                    av2Var.i(surface2, true);
                }
                break;
            default:
                oz0 oz0Var = (oz0) this.b;
                l54 l54Var2 = (l54) this.c;
                l54Var2.close();
                Surface surface3 = (Surface) oz0Var.Y.remove(l54Var2);
                if (surface3 != null) {
                    lz0 lz0Var = oz0Var.R;
                    sg1.d(lz0Var.a, true);
                    sg1.c(lz0Var.c);
                    lz0Var.i(surface3, true);
                }
                break;
        }
    }
}
