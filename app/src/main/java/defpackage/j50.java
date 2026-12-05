package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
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
public final class j50 extends c {
    public static final x83 c = x83.a;
    public final List a;
    public final gu0 b;

    public j50(List list, gu0 gu0Var) {
        xv1.f(list, "cast");
        this.a = list;
        this.b = gu0Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        i50 i50Var = (i50) gVar;
        xv1.f(i50Var, "h");
        ImageView imageView = i50Var.a;
        CastMember castMember = (CastMember) this.a.get(i);
        tz3 tz3Var = i50Var.d;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        i50Var.b.setText(castMember.getName());
        TextView textView = i50Var.c;
        List list = x50.a;
        Context context = textView.getContext();
        xv1.e(context, "getContext(...)");
        textView.setText(x50.a(context, castMember.getCharacter()));
        imageView.setImageResource(R.drawable.shimmer_placeholder);
        Drawable drawable = imageView.getDrawable();
        AnimationDrawable animationDrawable = drawable instanceof AnimationDrawable ? (AnimationDrawable) drawable : null;
        if (animationDrawable != null) {
            animationDrawable.start();
        }
        String profilePath = castMember.getProfilePath();
        if (profilePath == null || c24.J(profilePath) || profilePath.equals("null")) {
            profilePath = null;
        }
        if (profilePath == null) {
            imageView.setImageResource(R.drawable.ic_account);
            imageView.setImageTintList(ColorStateList.valueOf(hj0.a(imageView.getContext(), R.color.text_tertiary)));
            return;
        }
        imageView.setImageTintList(null);
        String strUrl = TmdbImages.INSTANCE.url(profilePath, "w185");
        if (strUrl == null) {
            return;
        }
        c.getClass();
        Bitmap bitmapB = x83.b(strUrl);
        if (bitmapB != null) {
            imageView.setImageBitmap(bitmapB);
            return;
        }
        imageView.setTag(strUrl);
        yr0 yr0Var = jw0.a;
        i50Var.d = l46.c(e86.a(r72.a), null, new rq(strUrl, i50Var, (qj0) null, 2), 3);
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "p");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_cast, viewGroup, false);
        xv1.e(viewInflate, "inflate(...)");
        i50 i50Var = new i50(viewInflate);
        if (this.b != null) {
            i50Var.itemView.setClickable(true);
            View view = i50Var.itemView;
            xv1.e(view, "itemView");
            w56.a(view);
            Context context = viewGroup.getContext();
            xv1.e(context, "getContext(...)");
            if (c96.c(context)) {
                int i2 = (int) (viewGroup.getContext().getResources().getDisplayMetrics().density * 6.0f);
                i50Var.itemView.setPadding(i2, i2, i2, i2);
            }
            boolean z = xn4.a;
            View view2 = i50Var.itemView;
            xv1.e(view2, "itemView");
            xn4.b(view2, 12.0f, false, 12);
            i50Var.itemView.setOnClickListener(new v5(i50Var, this, 2));
        }
        return i50Var;
    }

    @Override // androidx.recyclerview.widget.c
    public final void onViewRecycled(g gVar) {
        i50 i50Var = (i50) gVar;
        xv1.f(i50Var, "h");
        tz3 tz3Var = i50Var.d;
        if (tz3Var != null) {
            tz3Var.d(null);
        }
        i50Var.d = null;
    }
}
