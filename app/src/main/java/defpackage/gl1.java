package defpackage;

import android.content.Context;
import android.view.View;
import com.google.android.material.appbar.MaterialToolbar;
import java.util.LinkedHashSet;
import org.clipbox.player.R;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.HistoryActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gl1 implements View.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ il1 S;
    public final /* synthetic */ HistoryActivity T;
    public final /* synthetic */ jl1 U;

    public /* synthetic */ gl1(il1 il1Var, jl1 jl1Var, HistoryActivity historyActivity) {
        this.R = 0;
        this.S = il1Var;
        this.U = jl1Var;
        this.T = historyActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.R) {
            case 0:
                HistoryActivity historyActivity = this.T;
                LinkedHashSet linkedHashSet = historyActivity.y0;
                int bindingAdapterPosition = this.S.getBindingAdapterPosition();
                if (bindingAdapterPosition != -1) {
                    jl1 jl1Var = this.U;
                    TmdbMovie tmdbMovie = (TmdbMovie) jl1Var.a.get(bindingAdapterPosition);
                    if (!historyActivity.x0) {
                        historyActivity.z0.invoke(tmdbMovie);
                    } else {
                        String strL = t00.l(tmdbMovie.getId(), "_", tmdbMovie.getMediaType());
                        if (linkedHashSet.contains(strL)) {
                            linkedHashSet.remove(strL);
                        } else {
                            linkedHashSet.add(strL);
                        }
                        jl1Var.notifyItemChanged(bindingAdapterPosition);
                        ((MaterialToolbar) historyActivity.findViewById(R.id.toolbar)).setTitle(linkedHashSet.isEmpty() ? historyActivity.getString(R.string.select_items_to_remove) : historyActivity.getString(R.string.items_selected_fmt, Integer.valueOf(linkedHashSet.size())));
                    }
                    break;
                }
                break;
            case 1:
                il1 il1Var = this.S;
                int bindingAdapterPosition2 = il1Var.getBindingAdapterPosition();
                if (bindingAdapterPosition2 != -1 && !this.T.x0) {
                    TmdbMovie tmdbMovie2 = (TmdbMovie) this.U.a.get(bindingAdapterPosition2);
                    String str = xv1.a(tmdbMovie2.getMediaType(), "tv") ? "tv" : "movie";
                    String str2 = "https://www.themoviedb.org/" + str + "/" + tmdbMovie2.getId();
                    Context context = il1Var.a.getContext();
                    xv1.e(context, "getContext(...)");
                    oi1.G(context, tmdbMovie2.getTitle(), str2);
                    break;
                }
                break;
            default:
                il1 il1Var2 = this.S;
                int bindingAdapterPosition3 = il1Var2.getBindingAdapterPosition();
                if (bindingAdapterPosition3 != -1) {
                    HistoryActivity historyActivity2 = this.T;
                    if (!historyActivity2.x0) {
                        TmdbMovie tmdbMovie3 = (TmdbMovie) this.U.a.get(bindingAdapterPosition3);
                        j9 j9Var = new j9(il1Var2.a.getContext());
                        j9Var.a.f = historyActivity2.getResources().getQuantityString(R.plurals.remove_items_fmt, 1, 1);
                        k9 k9VarCreate = j9Var.setPositiveButton(R.string.dialog_yes, new sx(il1Var2, tmdbMovie3, historyActivity2, 2)).setNegativeButton(R.string.dialog_no, null).create();
                        xv1.c(k9VarCreate);
                        Context context2 = k9VarCreate.getContext();
                        xv1.e(context2, "getContext(...)");
                        if (c96.c(context2)) {
                            k9VarCreate.setOnShowListener(new vg0(k9VarCreate, 1));
                        }
                        k9VarCreate.show();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ gl1(il1 il1Var, HistoryActivity historyActivity, jl1 jl1Var, int i) {
        this.R = i;
        this.S = il1Var;
        this.T = historyActivity;
        this.U = jl1Var;
    }
}
