package defpackage;

import android.content.DialogInterface;
import android.widget.EditText;
import androidx.recyclerview.widget.RecyclerView;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.ArrayList;
import org.clipbox.player.R;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.PlayerActivity;
import org.clipbox.player.ui.SearchActivity;
import org.clipbox.player.ui.SettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i60 implements DialogInterface.OnClickListener {
    public final /* synthetic */ int R;
    public final /* synthetic */ Object S;

    public /* synthetic */ i60(Object obj, int i) {
        this.R = i;
        this.S = obj;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        int i2 = this.R;
        Object obj = this.S;
        switch (i2) {
            case 0:
                CategoryActivity categoryActivity = (CategoryActivity) obj;
                ArrayList arrayList = CategoryActivity.Z0;
                categoryActivity.G0 = ax.values()[i];
                categoryActivity.H();
                categoryActivity.x();
                dialogInterface.dismiss();
                return;
            case 1:
                DetailActivity detailActivity = (DetailActivity) obj;
                int i3 = DetailActivity.P0;
                xv1.f(detailActivity, "this$0");
                int i4 = i + 1;
                detailActivity.u0 = i4;
                detailActivity.J0 = true;
                a5 a5Var = detailActivity.q0;
                if (a5Var == null) {
                    xv1.q("binding");
                    throw null;
                }
                a5Var.w.setText(detailActivity.getString(R.string.season_fmt, Integer.valueOf(i4)));
                detailActivity.G(detailActivity.getIntent().getIntExtra(TranslateLanguage.INDONESIAN, 0));
                return;
            case 2:
                HistoryActivity historyActivity = (HistoryActivity) obj;
                int i5 = HistoryActivity.C0;
                xv1.f(historyActivity, "this$0");
                historyActivity.w0 = i;
                historyActivity.w();
                RecyclerView recyclerView = historyActivity.q0;
                if (recyclerView == null) {
                    xv1.q("rv");
                    throw null;
                }
                recyclerView.i0(0);
                dialogInterface.dismiss();
                return;
            case 3:
                MyListActivity myListActivity = (MyListActivity) obj;
                int i6 = MyListActivity.G0;
                xv1.f(myListActivity, "this$0");
                myListActivity.y0 = i;
                myListActivity.x();
                dialogInterface.dismiss();
                return;
            case 4:
                mi3 mi3Var = PlayerActivity.b9;
                ((bf1) ((ArrayList) obj).get(i)).invoke();
                dialogInterface.dismiss();
                return;
            case 5:
                SearchActivity searchActivity = (SearchActivity) obj;
                int i7 = SearchActivity.S0;
                searchActivity.getSharedPreferences("clipbox_search_history", 0).edit().remove("queries").apply();
                searchActivity.B("");
                if (c96.c(searchActivity)) {
                    EditText editText = searchActivity.y0;
                    if (editText != null) {
                        editText.requestFocus();
                        return;
                    } else {
                        xv1.q("input");
                        throw null;
                    }
                }
                return;
            default:
                wh3 wh3Var = (wh3) obj;
                int i8 = SettingsActivity.z0;
                xv1.f(wh3Var, "$chosen");
                wh3Var.R = i;
                return;
        }
    }
}
