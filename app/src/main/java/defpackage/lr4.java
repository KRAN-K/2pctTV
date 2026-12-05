package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.leanback.widget.HorizontalGridView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class lr4 extends c {
    public final List a;
    public final uo4 b;
    public final uo4 c;
    public final uo4 d;
    public final vo4 e;
    public final vo4 f;
    public final hh3 g;
    public q6 h;
    public int i;
    public q6 j;

    public lr4(ArrayList arrayList, uo4 uo4Var, uo4 uo4Var2, uo4 uo4Var3, vo4 vo4Var, vo4 vo4Var2) {
        xv1.f(arrayList, "rows");
        this.a = arrayList;
        this.b = uo4Var;
        this.c = uo4Var2;
        this.d = uo4Var3;
        this.e = vo4Var;
        this.f = vo4Var2;
        hh3 hh3Var = new hh3();
        hh3Var.c(0, 40);
        hh3Var.c(1, 8);
        hh3Var.c(7, 16);
        this.g = hh3Var;
        setHasStableIds(true);
    }

    public final boolean a() {
        return this.j != null && (this.h == null || q46.d(this.i, 0, this.a.size()) > 0);
    }

    public final int b() {
        List list = this.a;
        return (list.size() + 1) - q46.d(this.i, 0, list.size());
    }

    public final boolean c(int i) {
        return a() && i == getItemCount() - 1;
    }

    public final void d(q6 q6Var) {
        q6 q6Var2 = this.h;
        if (q6Var2 == q6Var) {
            return;
        }
        boolean z = q6Var2 != null;
        boolean zA = a();
        if (!z) {
            this.i = this.a.size() / 2;
        }
        this.h = q6Var;
        if (a() != zA) {
            notifyDataSetChanged();
            return;
        }
        if (z && q6Var == null) {
            notifyItemRemoved(b());
        } else if (z || q6Var == null) {
            notifyItemChanged(b());
        } else {
            notifyItemInserted(b());
        }
    }

    public final void e(q6 q6Var) {
        if (this.j == q6Var) {
            return;
        }
        boolean zA = a();
        this.j = q6Var;
        boolean zA2 = a();
        if (zA && !zA2) {
            notifyItemRemoved(getItemCount());
            return;
        }
        if (!zA && zA2) {
            notifyItemInserted(getItemCount() - 1);
        } else if (zA2) {
            notifyItemChanged(getItemCount() - 1);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return (a() ? 1 : 0) + this.a.size() + 1 + (this.h == null ? 0 : 1);
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        if (i == 0) {
            return -1L;
        }
        if (c(i)) {
            return -4L;
        }
        if (this.h != null && i == b()) {
            return -3L;
        }
        gr4 gr4Var = (gr4) this.a.get((this.h == null || i <= b()) ? i - 1 : i - 2);
        return (gr4Var.a + "\u0000" + gr4Var.c).hashCode();
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        if (i == 0) {
            return 0;
        }
        if (c(i)) {
            return 3;
        }
        return (this.h == null || i != b()) ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0  */
    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        float dimension;
        xv1.f(gVar, "holder");
        if (gVar instanceof jr4) {
            View view = gVar.itemView;
            xv1.e(view, "itemView");
            this.c.invoke(view);
            return;
        }
        if (!(gVar instanceof ir4)) {
            kr4 kr4Var = (kr4) gVar;
            HorizontalGridView horizontalGridView = kr4Var.b;
            gr4 gr4Var = (gr4) this.a.get((this.h == null || i <= b()) ? i - 1 : i - 2);
            TextView textView = kr4Var.a;
            String str = gr4Var.a;
            List list = gr4Var.d;
            textView.setText(str);
            int i2 = list != null ? R.dimen.tv_rail_height_tile : R.dimen.tv_rail_height_poster;
            float f = horizontalGridView.getResources().getDisplayMetrics().density;
            if (i2 == R.dimen.tv_rail_height_poster) {
                j93 j93Var = j93.a;
                Context context = horizontalGridView.getContext();
                xv1.e(context, "getContext(...)");
                if (j93.p0(context)) {
                    dimension = (horizontalGridView.getResources().getDimension(R.dimen.tv_poster_height) / f) - 124.0f;
                } else {
                    dimension = 0.0f;
                }
            } else {
                dimension = 0.0f;
            }
            j93 j93Var2 = j93.a;
            Context context2 = horizontalGridView.getContext();
            xv1.e(context2, "getContext(...)");
            int iR = j93.R(context2, (horizontalGridView.getResources().getDimension(i2) / f) - dimension);
            if (horizontalGridView.getLayoutParams().height != iR) {
                ViewGroup.LayoutParams layoutParams = horizontalGridView.getLayoutParams();
                layoutParams.height = iR;
                horizontalGridView.setLayoutParams(layoutParams);
            }
            if (list != null) {
                vs4 vs4Var = gr4Var.j;
                if (vs4Var == null) {
                    vs4Var = new vs4(list, new y(this, 19));
                    gr4Var.j = vs4Var;
                }
                if (horizontalGridView.getAdapter() != vs4Var) {
                    horizontalGridView.setAdapter(vs4Var);
                    return;
                }
                return;
            }
            gm4 gm4Var = gr4Var.b;
            rq4 rq4Var = gr4Var.i;
            if (rq4Var == null) {
                ArrayList arrayList = gr4Var.f;
                Context context3 = horizontalGridView.getContext();
                xv1.e(context3, "getContext(...)");
                rq4 rq4Var2 = new rq4(arrayList, pa6.b(context3), gm4Var != null ? new m3(this, gr4Var, gm4Var, 22) : null, new z5(this, gr4Var, 24), this.b, 4);
                gr4Var.i = rq4Var2;
                rq4Var = rq4Var2;
            }
            if (horizontalGridView.getAdapter() != rq4Var) {
                horizontalGridView.setAdapter(rq4Var);
            }
            this.d.invoke(gr4Var);
            return;
        }
        q6 q6Var = c(i) ? this.j : this.h;
        if (q6Var == null) {
            return;
        }
        j6 j6Var = q6Var.f;
        FrameLayout frameLayout = ((ir4) gVar).a;
        int childCount = frameLayout.getChildCount();
        while (true) {
            childCount--;
            if (-1 >= childCount) {
                q6Var.c(frameLayout);
                xn4.b(j6Var, 8.0f, false, 8);
                j6Var.setFocusable(q6Var.j);
                return;
            } else if (frameLayout.getChildAt(childCount) != q6Var.d) {
                frameLayout.removeViewAt(childCount);
            }
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        if (i == 2 || i == 3) {
            FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
            frameLayout.setLayoutParams(new dh3(-1, -2));
            int dimensionPixelSize = viewGroup.getResources().getDimensionPixelSize(R.dimen.tv_safe_horizontal);
            frameLayout.setPadding(dimensionPixelSize, 0, dimensionPixelSize, 0);
            frameLayout.setClipToPadding(false);
            return new ir4(frameLayout);
        }
        if (i == 0) {
            View viewInflate = layoutInflaterFrom.inflate(R.layout.tv_hero, viewGroup, false);
            xv1.e(viewInflate, "inflate(...)");
            return new jr4(viewInflate);
        }
        View viewInflate2 = layoutInflaterFrom.inflate(R.layout.tv_rail, viewGroup, false);
        xv1.c(viewInflate2);
        kr4 kr4Var = new kr4(viewInflate2);
        hh3 hh3Var = this.g;
        HorizontalGridView horizontalGridView = kr4Var.b;
        horizontalGridView.setRecycledViewPool(hh3Var);
        Resources resources = viewGroup.getResources();
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.tv_focus_room);
        int dimensionPixelSize3 = resources.getDimensionPixelSize(R.dimen.tv_safe_horizontal) - dimensionPixelSize2;
        horizontalGridView.setPadding(dimensionPixelSize3, 0, dimensionPixelSize3, 0);
        horizontalGridView.setHorizontalSpacing(resources.getDimensionPixelSize(R.dimen.tv_rail_spacing) - (dimensionPixelSize2 * 2));
        horizontalGridView.setWindowAlignment(3);
        horizontalGridView.setFocusScrollStrategy(1);
        horizontalGridView.setWindowAlignmentOffsetPercent(-1.0f);
        horizontalGridView.setWindowAlignmentOffset(dimensionPixelSize3);
        horizontalGridView.setItemAlignmentOffsetPercent(0.0f);
        return kr4Var;
    }
}
