package defpackage;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class yr4 extends c {
    public final List a;
    public int b;
    public final fp c;
    public as d;
    public final rv e = new rv(this, 3);

    public yr4(List list, int i, fp fpVar) {
        this.a = list;
        this.b = i;
        this.c = fpVar;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        xv1.f(recyclerView, "rv");
        this.d = recyclerView instanceof as ? (as) recyclerView : null;
        recyclerView.getViewTreeObserver().addOnGlobalFocusChangeListener(this.e);
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, final int i) {
        xr4 xr4Var = (xr4) gVar;
        xv1.f(xr4Var, "h");
        final int iIntValue = ((Number) this.a.get(i)).intValue();
        Context context = xr4Var.itemView.getContext();
        TextView textView = xr4Var.a;
        textView.setText(context.getString(R.string.tv_season_fmt, Integer.valueOf(iIntValue)));
        boolean z = iIntValue == this.b;
        textView.setBackgroundResource(z ? R.drawable.tv_chip_selected : R.drawable.tv_chip_idle);
        textView.setTextColor(hj0.a(context, z ? R.color.tv_text_on_light : R.color.tv_text_secondary));
        textView.setOnClickListener(new View.OnClickListener() { // from class: wr4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                yr4 yr4Var = this.R;
                int i2 = yr4Var.b;
                int i3 = iIntValue;
                if (i2 == i3) {
                    return;
                }
                int iIndexOf = yr4Var.a.indexOf(Integer.valueOf(i2));
                yr4Var.b = i3;
                if (iIndexOf >= 0) {
                    yr4Var.notifyItemChanged(iIndexOf);
                }
                yr4Var.notifyItemChanged(i);
                yr4Var.c.invoke(Integer.valueOf(i3));
            }
        });
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_chip_cell, viewGroup, false);
        xv1.c(viewInflate);
        xr4 xr4Var = new xr4(viewInflate);
        boolean z = xn4.a;
        xn4.b(xr4Var.a, 22.0f, false, 8);
        return xr4Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        xv1.f(recyclerView, "rv");
        recyclerView.getViewTreeObserver().removeOnGlobalFocusChangeListener(this.e);
        if (this.d == recyclerView) {
            this.d = null;
        }
    }
}
