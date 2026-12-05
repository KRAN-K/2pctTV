package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class tn3 extends g {
    public final TextView a;
    public final TextView b;
    public final FrameLayout c;
    public final RecyclerView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tn3(View view, hh3 hh3Var) {
        super(view);
        xv1.f(hh3Var, "viewPool");
        this.a = (TextView) view.findViewById(R.id.rowSeeAll);
        View viewFindViewById = view.findViewById(R.id.rowTitle);
        xv1.e(viewFindViewById, "findViewById(...)");
        this.b = (TextView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.rowTileContainer);
        xv1.e(viewFindViewById2, "findViewById(...)");
        this.c = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.rowRecycler);
        xv1.e(viewFindViewById3, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById3;
        this.d = recyclerView;
        recyclerView.setRecycledViewPool(hh3Var);
        recyclerView.getContext();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(0);
        linearLayoutManager.C = 5;
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setHasFixedSize(true);
        recyclerView.setItemAnimator(null);
        Context context = recyclerView.getContext();
        xv1.e(context, "getContext(...)");
        if (c96.c(context)) {
            recyclerView.setFocusable(false);
            recyclerView.setFocusableInTouchMode(false);
            recyclerView.setDescendantFocusability(262144);
        }
    }
}
