package defpackage;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.api.CastMember;
import org.clipbox.player.api.TmdbImages;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class em4 extends c {
    public static final nj0 c;
    public final List a;
    public final dn4 b;

    static {
        yr0 yr0Var = jw0.a;
        c = e86.a(r72.a.V);
    }

    public em4(List list, dn4 dn4Var) {
        xv1.f(list, "cast");
        this.a = list;
        this.b = dn4Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        dm4 dm4Var = (dm4) gVar;
        xv1.f(dm4Var, "h");
        ImageView imageView = dm4Var.b;
        CastMember castMember = (CastMember) this.a.get(i);
        dm4Var.c.setText(castMember.getName());
        TextView textView = dm4Var.d;
        textView.setText(castMember.getCharacter());
        textView.setVisibility(c24.J(castMember.getCharacter()) ? 8 : 0);
        tz3 tz3Var = dm4Var.e;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        imageView.setImageDrawable(null);
        imageView.setAlpha(0.0f);
        String strUrl = TmdbImages.INSTANCE.url(castMember.getProfilePath(), "w185");
        imageView.setTag(strUrl);
        if (strUrl == null) {
            imageView.setImageResource(R.drawable.ic_account);
            imageView.setImageTintList(ColorStateList.valueOf(hj0.a(imageView.getContext(), R.color.tv_text_muted)));
            imageView.setAlpha(1.0f);
        } else {
            imageView.setImageTintList(null);
            dm4Var.e = l46.c(c, null, new ul4(strUrl, dm4Var, null, 2), 3);
        }
        dm4Var.a.setOnClickListener(new v5(this, castMember));
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_cast_cell, viewGroup, false);
        xv1.c(viewInflate);
        dm4 dm4Var = new dm4(viewInflate);
        boolean z = xn4.a;
        xn4.b(dm4Var.a, 62.0f, true, 8);
        return dm4Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        dm4 dm4Var = (dm4) gVar;
        xv1.f(dm4Var, "h");
        tz3 tz3Var = dm4Var.e;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
    }
}
