package defpackage;

import android.view.MenuItem;
import android.view.View;
import android.widget.LinearLayout;
import com.google.android.material.appbar.MaterialToolbar;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.tv.widget.TvNavBar;
import org.clipbox.player.ui.HistoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hl1 implements View.OnLongClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;
    public final /* synthetic */ Object T;
    public final /* synthetic */ Object U;

    public /* synthetic */ hl1(Object obj, Object obj2, Object obj3, int i) {
        this.R = i;
        this.S = obj;
        this.T = obj2;
        this.U = obj3;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        int i = this.R;
        Object obj = this.U;
        Object obj2 = this.T;
        Object obj3 = this.S;
        switch (i) {
            case 0:
                HistoryActivity historyActivity = (HistoryActivity) obj2;
                jl1 jl1Var = (jl1) obj;
                int bindingAdapterPosition = ((il1) obj3).getBindingAdapterPosition();
                if (bindingAdapterPosition != -1 && !historyActivity.x0) {
                    historyActivity.x0 = true;
                    TmdbMovie tmdbMovie = (TmdbMovie) jl1Var.a.get(bindingAdapterPosition);
                    historyActivity.y0.add(tmdbMovie.getId() + "_" + tmdbMovie.getMediaType());
                    jl1Var.notifyDataSetChanged();
                    MaterialToolbar materialToolbar = (MaterialToolbar) historyActivity.findViewById(R.id.toolbar);
                    MenuItem menuItemFindItem = materialToolbar.getMenu().findItem(R.id.action_select);
                    if (menuItemFindItem != null) {
                        menuItemFindItem.setVisible(false);
                    }
                    MenuItem menuItemFindItem2 = materialToolbar.getMenu().findItem(R.id.action_delete);
                    if (menuItemFindItem2 != null) {
                        menuItemFindItem2.setVisible(true);
                    }
                    MenuItem menuItemFindItem3 = materialToolbar.getMenu().findItem(R.id.action_filter);
                    if (menuItemFindItem3 != null) {
                        menuItemFindItem3.setVisible(false);
                    }
                    MenuItem menuItemFindItem4 = materialToolbar.getMenu().findItem(R.id.action_select_all);
                    if (menuItemFindItem4 != null) {
                        menuItemFindItem4.setVisible(true);
                    }
                    materialToolbar.setTitle(historyActivity.getString(R.string.items_selected_fmt, 1));
                }
                break;
            case 1:
                th3 th3Var = (th3) obj3;
                StringBuilder sb = (StringBuilder) obj2;
                LinearLayout linearLayout = (LinearLayout) obj;
                xv1.f(th3Var, "$locked");
                xv1.f(sb, "$entered");
                if (!th3Var.R) {
                    sb.setLength(0);
                    oi1.A(linearLayout, sb);
                }
                break;
            default:
                df1 df1Var = (df1) obj2;
                int i2 = TvNavBar.C0;
                xv1.f(df1Var, "$handler");
                ((LinearLayout) obj3).performHapticFeedback(0);
                df1Var.invoke(((lp4) obj).a);
                break;
        }
        return true;
    }
}
