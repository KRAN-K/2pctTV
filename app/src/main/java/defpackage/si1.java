package defpackage;

import android.graphics.PointF;
import androidx.leanback.widget.GridLayoutManager;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class si1 extends ti1 {
    public final /* synthetic */ GridLayoutManager r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si1(GridLayoutManager gridLayoutManager) {
        super(gridLayoutManager);
        this.r = gridLayoutManager;
    }

    @Override // defpackage.o32
    public final PointF f(int i) {
        if (this.b.h0.x() == 0) {
            return null;
        }
        GridLayoutManager gridLayoutManager = this.r;
        int iN = e.N(gridLayoutManager.w(0));
        int i2 = ((gridLayoutManager.C & 262144) == 0 ? i >= iN : i <= iN) ? 1 : -1;
        return gridLayoutManager.s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }
}
