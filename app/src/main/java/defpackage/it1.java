package defpackage;

import android.util.Size;
import android.view.Surface;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class it1 extends zs0 {
    public final /* synthetic */ int o = 0;
    public final Object p;

    public it1(Surface surface, Size size, int i) {
        super(size, i);
        this.p = surface;
    }

    @Override // defpackage.zs0
    public final s42 f() {
        switch (this.o) {
            case 0:
                return di5.c((Surface) this.p);
            default:
                return ((r54) this.p).f;
        }
    }

    public it1(Surface surface) {
        super(zs0.k, 0);
        this.p = surface;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it1(r54 r54Var, Size size) {
        super(size, 34);
        this.p = r54Var;
    }
}
