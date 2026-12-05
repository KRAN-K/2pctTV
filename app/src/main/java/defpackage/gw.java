package defpackage;

import android.R;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.g;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class gw extends c {
    public final /* synthetic */ int a = 1;
    public final List b;
    public final Serializable c;
    public final Object d;

    public gw(ArrayList arrayList, oq3 oq3Var, oq3 oq3Var2) {
        xv1.f(arrayList, "items");
        this.b = arrayList;
        this.c = oq3Var;
        this.d = oq3Var2;
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b.size();
    }

    @Override // androidx.recyclerview.widget.c
    public long getItemId(int i) {
        switch (this.a) {
            case 0:
                return ((Number) ((vk4) this.b.get(i)).R).intValue();
            default:
                return super.getItemId(i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public int getItemViewType(int i) {
        switch (this.a) {
            case 0:
                return 30481;
            default:
                return super.getItemViewType(i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(g gVar, int i) {
        switch (this.a) {
            case 0:
                hw hwVar = (hw) gVar;
                xv1.f(hwVar, "holder");
                BrowseActivity browseActivity = (BrowseActivity) this.d;
                r74 r74Var = hwVar.a;
                vk4 vk4Var = (vk4) this.b.get(i);
                String str = (String) this.c;
                int i2 = BrowseActivity.p1;
                browseActivity.F(r74Var, vk4Var, str);
                break;
            default:
                nq3 nq3Var = (nq3) gVar;
                xv1.f(nq3Var, "h");
                ImageView imageView = nq3Var.c;
                final lq3 lq3Var = (lq3) this.b.get(i);
                nq3Var.b.setText(lq3Var.a);
                ImageView imageView2 = nq3Var.a;
                boolean z = lq3Var.b;
                imageView2.setImageResource(z ? R.drawable.ic_menu_recent_history : R.drawable.ic_menu_search);
                final int i3 = 0;
                imageView.setVisibility(z ? 0 : 8);
                nq3Var.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: mq3
                    public final /* synthetic */ gw S;

                    {
                        this.S = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i3) {
                            case 0:
                                ((oq3) this.S.c).invoke(lq3Var);
                                break;
                            default:
                                ((oq3) this.S.d).invoke(lq3Var);
                                break;
                        }
                    }
                });
                final int i4 = 1;
                imageView.setOnClickListener(new View.OnClickListener(this) { // from class: mq3
                    public final /* synthetic */ gw S;

                    {
                        this.S = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        switch (i4) {
                            case 0:
                                ((oq3) this.S.c).invoke(lq3Var);
                                break;
                            default:
                                ((oq3) this.S.d).invoke(lq3Var);
                                break;
                        }
                    }
                });
                Context context = nq3Var.itemView.getContext();
                xv1.c(context);
                if (c96.c(context)) {
                    boolean z2 = xn4.a;
                    View view = nq3Var.itemView;
                    xv1.e(view, "itemView");
                    xn4.b(view, 0.0f, false, 8);
                    xn4.b(imageView, 24.0f, false, 8);
                    if (nq3Var.itemView.getId() == -1) {
                        nq3Var.itemView.setId(View.generateViewId());
                    }
                    if (!z) {
                        nq3Var.itemView.setNextFocusRightId(-1);
                    } else {
                        nq3Var.itemView.setNextFocusRightId(imageView.getId());
                        imageView.setNextFocusLeftId(nq3Var.itemView.getId());
                    }
                    break;
                }
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final g onCreateViewHolder(ViewGroup viewGroup, int i) {
        switch (this.a) {
            case 0:
                xv1.f(viewGroup, "parent");
                BrowseActivity browseActivity = (BrowseActivity) this.d;
                int i2 = BrowseActivity.p1;
                r74 r74VarS = browseActivity.S();
                ((FrameLayout) r74VarS.S).setLayoutParams(new dh3((int) (browseActivity.getResources().getDisplayMetrics().density * 124), -2));
                return new hw(r74VarS);
            default:
                xv1.f(viewGroup, "p");
                View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(org.clipbox.player.R.layout.item_search_suggestion, viewGroup, false);
                xv1.e(viewInflate, "inflate(...)");
                return new nq3(viewInflate);
        }
    }

    public gw(BrowseActivity browseActivity, List list, String str) {
        this.d = browseActivity;
        this.b = list;
        this.c = str;
        setHasStableIds(true);
    }
}
