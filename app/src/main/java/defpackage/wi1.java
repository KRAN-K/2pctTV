package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.leanback.widget.GridLayoutManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class wi1 extends ti1 {
    public final boolean r;
    public int s;
    public final /* synthetic */ GridLayoutManager t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi1(GridLayoutManager gridLayoutManager, int i, boolean z) {
        super(gridLayoutManager);
        this.t = gridLayoutManager;
        this.s = i;
        this.r = z;
        this.a = -2;
    }

    @Override // defpackage.o32
    public final PointF f(int i) {
        int i2 = this.s;
        if (i2 == 0) {
            return null;
        }
        GridLayoutManager gridLayoutManager = this.t;
        int i3 = ((gridLayoutManager.C & 262144) == 0 ? i2 >= 0 : i2 <= 0) ? 1 : -1;
        return gridLayoutManager.s == 0 ? new PointF(i3, 0.0f) : new PointF(0.0f, i3);
    }

    @Override // defpackage.ti1
    public final void k() {
        super.k();
        this.s = 0;
        View viewS = this.b.h0.s(this.a);
        if (viewS != null) {
            this.t.t1(viewS, viewS.findFocus(), true);
        }
    }
}
