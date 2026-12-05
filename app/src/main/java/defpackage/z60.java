package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.MaterialToolbar;
import org.clipbox.player.R;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class z60 extends u02 implements bf1 {
    public final /* synthetic */ CategoryActivity R;
    public final /* synthetic */ View S;
    public final /* synthetic */ MaterialToolbar T;
    public final /* synthetic */ int U;
    public final /* synthetic */ RecyclerView V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z60(CategoryActivity categoryActivity, View view, MaterialToolbar materialToolbar, int i, RecyclerView recyclerView) {
        super(0);
        this.R = categoryActivity;
        this.S = view;
        this.T = materialToolbar;
        this.U = i;
        this.V = recyclerView;
    }

    @Override // defpackage.bf1
    public final Object invoke() {
        CategoryActivity categoryActivity = this.R;
        View viewFindViewById = categoryActivity.findViewById(R.id.shelfScroll);
        if (viewFindViewById == null || viewFindViewById.getVisibility() != 0) {
            viewFindViewById = this.S;
            if (viewFindViewById.getVisibility() != 0) {
                viewFindViewById = this.T;
            }
        }
        int bottom = viewFindViewById.getBottom();
        if (bottom > 0) {
            int i = bottom + this.U;
            RecyclerView recyclerView = this.V;
            if (recyclerView.getPaddingTop() != i) {
                recyclerView.setPadding(recyclerView.getPaddingLeft(), i, recyclerView.getPaddingRight(), recyclerView.getPaddingBottom());
                if (!categoryActivity.O0) {
                    categoryActivity.O0 = true;
                    recyclerView.post(new d3(recyclerView, 21));
                }
            }
        }
        return pu4.a;
    }
}
