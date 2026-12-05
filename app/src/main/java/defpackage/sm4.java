package defpackage;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.R;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sm4 extends c {
    public final ArrayList a;
    public final int b;
    public final List c;
    public final List d;
    public final wm4 e;

    public sm4(ArrayList arrayList, int i, ArrayList arrayList2, ArrayList arrayList3, wm4 wm4Var) {
        this.a = arrayList;
        this.b = i;
        this.c = arrayList2;
        this.d = arrayList3;
        this.e = wm4Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, final int i) {
        Integer num;
        rm4 rm4Var = (rm4) gVar;
        xv1.f(rm4Var, "h");
        ImageView imageView = rm4Var.e;
        ImageView imageView2 = rm4Var.d;
        rm4Var.b.setText((CharSequence) this.a.get(i));
        List list = this.c;
        Drawable drawable = list != null ? (Drawable) ic0.W(i, list) : null;
        imageView2.setVisibility(drawable != null ? 0 : 8);
        imageView2.setImageDrawable(drawable);
        List list2 = this.d;
        int iIntValue = (list2 == null || (num = (Integer) ic0.W(i, list2)) == null) ? 0 : num.intValue();
        imageView.setVisibility(iIntValue != 0 ? 0 : 8);
        if (iIntValue != 0) {
            imageView.setImageResource(iIntValue);
        }
        rm4Var.c.setVisibility(i != this.b ? 4 : 0);
        rm4Var.a.setOnClickListener(new View.OnClickListener() { // from class: qm4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.R.e.invoke(Integer.valueOf(i));
            }
        });
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_chooser_row, viewGroup, false);
        xv1.c(viewInflate);
        rm4 rm4Var = new rm4(viewInflate);
        boolean z = xn4.a;
        xn4.b(rm4Var.a, 10.0f, false, 8);
        return rm4Var;
    }
}
