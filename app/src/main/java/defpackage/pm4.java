package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class pm4 extends c {
    public String a;
    public final jo4 b;
    public final Set c;
    public final jo4 d;
    public final jo4 e;
    public final ArrayList f;
    public final LinkedHashSet g;
    public int h;

    public pm4(List list, String str, jo4 jo4Var, int i, Set set, jo4 jo4Var2, jo4 jo4Var3) {
        xv1.f(str, "selected");
        xv1.f(set, "actions");
        this.a = str;
        this.b = jo4Var;
        this.c = set;
        this.d = jo4Var2;
        this.e = jo4Var3;
        this.f = ic0.y0(list);
        this.g = new LinkedHashSet();
        this.h = i;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.f.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, final int i) {
        om4 om4Var = (om4) gVar;
        xv1.f(om4Var, "h");
        ArrayList arrayList = this.f;
        qw2 qw2Var = (qw2) arrayList.get(i);
        final String str = (String) qw2Var.R;
        String str2 = (String) qw2Var.S;
        Context context = om4Var.itemView.getContext();
        TextView textView = om4Var.a;
        textView.setText(str2);
        int iIntValue = ((Number) this.b.invoke(str)).intValue();
        Set set = this.c;
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(iIntValue, 0, set.contains(str) ? R.drawable.ic_chevron_down : 0, 0);
        textView.setCompoundDrawablePadding(context.getResources().getDimensionPixelSize(R.dimen.tv_chip_icon_gap));
        textView.setNextFocusRightId((this.h == 0 || i != arrayList.size() + (-1)) ? -1 : this.h);
        boolean zContains = set.contains(str) ? this.g.contains(str) : xv1.a(str, this.a);
        textView.setBackgroundResource(zContains ? R.drawable.tv_chip_selected : R.drawable.tv_chip_idle);
        textView.setTextColor(hj0.a(context, zContains ? R.color.tv_text_on_light : R.color.tv_text_secondary));
        ka4.f(textView, ColorStateList.valueOf(textView.getCurrentTextColor()));
        textView.setOnClickListener(new View.OnClickListener() { // from class: nm4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                String str3 = str;
                xv1.f(str3, "$id");
                pm4 pm4Var = this.R;
                if (pm4Var.c.contains(str3)) {
                    pm4Var.d.invoke(str3);
                    return;
                }
                if (xv1.a(pm4Var.a, str3)) {
                    return;
                }
                ArrayList arrayList2 = pm4Var.f;
                int size = arrayList2.size();
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        i2 = -1;
                        break;
                    }
                    Object obj = arrayList2.get(i3);
                    i3++;
                    if (xv1.a(((qw2) obj).R, pm4Var.a)) {
                        break;
                    } else {
                        i2++;
                    }
                }
                pm4Var.a = str3;
                if (i2 >= 0) {
                    pm4Var.notifyItemChanged(i2);
                }
                pm4Var.notifyItemChanged(i);
                pm4Var.e.invoke(str3);
            }
        });
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_chip_cell, viewGroup, false);
        xv1.c(viewInflate);
        om4 om4Var = new om4(viewInflate);
        boolean z = xn4.a;
        xn4.b(om4Var.a, 22.0f, false, 8);
        return om4Var;
    }
}
