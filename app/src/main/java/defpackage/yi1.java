package defpackage;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yi1 extends bh3 {
    public final int a;

    public yi1(int i) {
        this.a = i;
    }

    @Override // defpackage.bh3
    public final void a(Rect rect, View view, RecyclerView recyclerView, mh3 mh3Var) {
        xv1.f(rect, "outRect");
        xv1.f(view, "view");
        xv1.f(mh3Var, "state");
        e layoutManager = recyclerView.getLayoutManager();
        GridLayoutManager gridLayoutManager = layoutManager instanceof GridLayoutManager ? (GridLayoutManager) layoutManager : null;
        if (gridLayoutManager == null) {
            return;
        }
        int i = gridLayoutManager.F;
        if (i < 1) {
            i = 1;
        }
        int iL = RecyclerView.L(view);
        if (iL == -1) {
            return;
        }
        int i2 = iL % i;
        int i3 = this.a;
        int i4 = i3 / 2;
        rect.left = i2 == 0 ? i3 : i4;
        rect.right = i2 == i + (-1) ? i3 : i4;
        if (iL < i) {
            i4 = i3;
        }
        rect.top = i4;
        rect.bottom = i3;
    }
}
