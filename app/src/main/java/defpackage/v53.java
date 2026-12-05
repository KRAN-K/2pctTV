package defpackage;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.leanback.widget.VerticalGridView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbApi$TmdbEpisode;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class v53 extends c {
    public final /* synthetic */ List a;
    public final /* synthetic */ PlayerActivity b;
    public final /* synthetic */ LinearLayout c;
    public final /* synthetic */ wh3 d;
    public final /* synthetic */ int e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Integer g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ fq4 i;
    public final /* synthetic */ VerticalGridView j;

    public v53(List list, PlayerActivity playerActivity, LinearLayout linearLayout, wh3 wh3Var, int i, int i2, Integer num, boolean z, fq4 fq4Var, VerticalGridView verticalGridView) {
        this.a = list;
        this.b = playerActivity;
        this.c = linearLayout;
        this.d = wh3Var;
        this.e = i;
        this.f = i2;
        this.g = num;
        this.h = z;
        this.i = fq4Var;
        this.j = verticalGridView;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, final int i) {
        xv1.f(gVar, "h");
        View view = gVar.itemView;
        xv1.e(view, "itemView");
        final List list = this.a;
        TmdbApi$TmdbEpisode tmdbApi$TmdbEpisode = (TmdbApi$TmdbEpisode) list.get(i);
        wh3 wh3Var = this.d;
        PlayerActivity.K4(wh3Var, this.e, this.f, this.g, this.b, this.h, this.i, view, tmdbApi$TmdbEpisode);
        View viewFindViewById = gVar.itemView.findViewById(R.id.episodeMore);
        int i2 = 0;
        Object obj = null;
        if (viewFindViewById != null) {
            viewFindViewById.setTag(R.id.tv_focus_applied, null);
            xn4.b(viewFindViewById, -1.0f, false, 8);
            final VerticalGridView verticalGridView = this.j;
            viewFindViewById.setOnKeyListener(new View.OnKeyListener() { // from class: t53
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i3, KeyEvent keyEvent) {
                    int i4;
                    if (keyEvent.getAction() != 0) {
                        return false;
                    }
                    if (i3 == 19) {
                        i4 = -1;
                    } else {
                        if (i3 != 20) {
                            return false;
                        }
                        i4 = 1;
                    }
                    int i5 = i + i4;
                    if (i5 < 0 || i5 >= list.size()) {
                        return i4 > 0;
                    }
                    VerticalGridView verticalGridView2 = verticalGridView;
                    verticalGridView2.setSelectedPosition(i5);
                    verticalGridView2.post(new u53(verticalGridView2, i5, 0));
                    return true;
                }
            });
        }
        View view2 = gVar.itemView;
        int id = -1;
        if (i == 0) {
            LinearLayout linearLayout = this.c;
            mv1 mv1VarH = q46.h(0, linearLayout.getChildCount());
            ArrayList arrayList = new ArrayList(kc0.B(mv1VarH, 10));
            Iterator it = mv1VarH.iterator();
            while (true) {
                lv1 lv1Var = (lv1) it;
                if (!lv1Var.T) {
                    break;
                } else {
                    arrayList.add(linearLayout.getChildAt(lv1Var.nextInt()));
                }
            }
            int size = arrayList.size();
            while (i2 < size) {
                Object obj2 = arrayList.get(i2);
                i2++;
                Object tag = ((View) obj2).getTag();
                Integer num = tag instanceof Integer ? (Integer) tag : null;
                int i3 = wh3Var.R;
                if (num != null && num.intValue() == i3) {
                    obj = obj2;
                    break;
                }
            }
            View view3 = (View) obj;
            if (view3 != null) {
                id = view3.getId();
            }
        }
        view2.setNextFocusUpId(id);
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        View viewInflate = this.b.getLayoutInflater().inflate(R.layout.item_episode, viewGroup, false);
        boolean z = xn4.a;
        xv1.c(viewInflate);
        xn4.b(viewInflate, 12.0f, false, 8);
        return new ew(viewInflate);
    }
}
