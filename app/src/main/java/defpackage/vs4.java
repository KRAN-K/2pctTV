package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.clipbox.player.R;
import org.clipbox.player.tv.widget.TvPanel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class vs4 extends c {
    public static final fh0 c = new fh0(new ConcurrentHashMap());
    public static final ExecutorService d = Executors.newSingleThreadExecutor();
    public final List a;
    public final y b;

    public vs4(List list, y yVar) {
        xv1.f(list, "tiles");
        this.a = list;
        this.b = yVar;
        setHasStableIds(true);
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.c
    public final long getItemId(int i) {
        hm4 hm4Var = (hm4) this.a.get(i);
        return (((long) hm4Var.a) * ((long) 31)) + ((long) hm4Var.d.hashCode());
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        return 7;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0059  */
    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        Bitmap bitmap;
        us4 us4Var = (us4) gVar;
        xv1.f(us4Var, "h");
        TextView textView = us4Var.c;
        ImageView imageView = us4Var.b;
        final hm4 hm4Var = (hm4) this.a.get(i);
        Context context = us4Var.itemView.getContext();
        View view = us4Var.a;
        TvPanel tvPanel = view instanceof TvPanel ? (TvPanel) view : null;
        String str = hm4Var.b;
        String strA = ua6.a(str);
        fh0 fh0Var = c;
        fh0Var.getClass();
        ConcurrentHashMap concurrentHashMap = fh0Var.a;
        xv1.f(strA, "k");
        boolean zContainsKey = concurrentHashMap.containsKey(strA);
        if (zContainsKey) {
            String strA2 = ua6.a(str);
            xv1.f(strA2, "k");
            Optional optional = (Optional) concurrentHashMap.get(strA2);
            if (optional != null) {
                bitmap = (Bitmap) optional.orElse(null);
            } else {
                bitmap = null;
            }
        } else {
            bitmap = null;
        }
        if (!zContainsKey) {
            xv1.c(context);
            if (context.getResources().getIdentifier(ua6.a(str), "drawable", context.getPackageName()) != 0) {
                imageView.setTag(str);
                imageView.setImageDrawable(null);
                imageView.setVisibility(0);
                textView.setVisibility(8);
                if (tvPanel != null) {
                    tvPanel.setTint(1944972786);
                }
                d.execute(new qh2(context.getApplicationContext(), hm4Var, view.getLayoutParams().width, us4Var, 3));
                final int i2 = 0;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: ts4
                    public final /* synthetic */ vs4 S;

                    {
                        this.S = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i2) {
                            case 0:
                                this.S.b.invoke(hm4Var);
                                break;
                            default:
                                this.S.b.invoke(hm4Var);
                                break;
                        }
                    }
                });
                return;
            }
        }
        if (bitmap != null) {
            imageView.setImageBitmap(bitmap);
            imageView.setVisibility(0);
            textView.setVisibility(8);
            if (tvPanel != null) {
                tvPanel.setTint(1944972786);
            }
        } else {
            imageView.setVisibility(8);
            textView.setText(str);
            textView.setVisibility(0);
            if (tvPanel != null) {
                tvPanel.setTint((hm4Var.c & 16777215) | (-872415232));
            }
        }
        final int i3 = 1;
        view.setOnClickListener(new View.OnClickListener(this) { // from class: ts4
            public final /* synthetic */ vs4 S;

            {
                this.S = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                switch (i3) {
                    case 0:
                        this.S.b.invoke(hm4Var);
                        break;
                    default:
                        this.S.b.invoke(hm4Var);
                        break;
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        xv1.f(viewGroup, "parent");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.tv_tile_cell, viewGroup, false);
        xv1.c(viewInflate);
        us4 us4Var = new us4(viewInflate);
        Context context = viewGroup.getContext();
        float f = context.getResources().getDisplayMetrics().density;
        j93 j93Var = j93.a;
        int iR = j93.R(context, context.getResources().getDimension(R.dimen.tv_tile_width) / f);
        int iR2 = j93.R(context, context.getResources().getDimension(R.dimen.tv_tile_height) / f);
        View view = us4Var.a;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = iR;
        layoutParams.height = iR2;
        view.setLayoutParams(layoutParams);
        boolean z = xn4.a;
        xn4.b(view, 12.0f, true, 8);
        return us4Var;
    }
}
