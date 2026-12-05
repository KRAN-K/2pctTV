package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.clipbox.player.ui.CategoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class h60 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ CategoryActivity S;

    public /* synthetic */ h60(CategoryActivity categoryActivity, int i) {
        this.R = i;
        this.S = categoryActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.R;
        CategoryActivity categoryActivity = this.S;
        switch (i) {
            case 0:
                ArrayList arrayList = CategoryActivity.Z0;
                xv1.c(view);
                categoryActivity.y(view, ex.e(categoryActivity), categoryActivity.G0.ordinal(), new v60(categoryActivity, 4));
                return;
            default:
                ArrayList arrayList2 = CategoryActivity.Z0;
                RecyclerView recyclerView = categoryActivity.D0;
                if (recyclerView != null) {
                    recyclerView.k0(0, (int) (recyclerView.getHeight() * 0.7f));
                    return;
                } else {
                    xv1.q("rv");
                    throw null;
                }
        }
    }
}
