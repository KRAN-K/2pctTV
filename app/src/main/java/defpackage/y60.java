package defpackage;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import java.util.Locale;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvSearchActivity;
import org.clipbox.player.ui.CategoryActivity;
import org.clipbox.player.ui.HistoryActivity;
import org.clipbox.player.ui.MyListActivity;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class y60 implements TextWatcher {
    public final /* synthetic */ int R;
    public final /* synthetic */ zc S;

    public /* synthetic */ y60(zc zcVar, int i) {
        this.R = i;
        this.S = zcVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0, types: [qj0] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        String string6;
        int i = this.R;
        ?? r4 = 0;
        lowerCase = null;
        lowerCase = null;
        String lowerCase = null;
        r4 = 0;
        r4 = 0;
        zc zcVar = this.S;
        switch (i) {
            case 0:
                CategoryActivity categoryActivity = (CategoryActivity) zcVar;
                String string7 = (editable == null || (string = editable.toString()) == null) ? null : c24.p0(string).toString();
                ?? r3 = string7 != null ? string7 : "";
                if (r3.equals(categoryActivity.u0)) {
                    return;
                }
                tz3 tz3Var = categoryActivity.w0;
                if (tz3Var != null) {
                    tz3Var.d(null);
                }
                categoryActivity.w0 = l46.c(pi5.a(categoryActivity), null, new rq(4, (qj0) r4, categoryActivity, (String) r3), 3);
                return;
            case 1:
                HistoryActivity historyActivity = (HistoryActivity) zcVar;
                if (editable != null && (string2 = editable.toString()) != null && (string3 = c24.p0(string2).toString()) != null) {
                    String lowerCase2 = string3.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase2, "toLowerCase(...)");
                    r4 = lowerCase2;
                }
                historyActivity.t0 = r4 != 0 ? r4 : "";
                historyActivity.w();
                return;
            case 2:
                MyListActivity myListActivity = (MyListActivity) zcVar;
                if (editable != null && (string4 = editable.toString()) != null && (string5 = c24.p0(string4).toString()) != null) {
                    lowerCase = string5.toLowerCase(Locale.ROOT);
                    xv1.e(lowerCase, "toLowerCase(...)");
                }
                myListActivity.r0 = lowerCase != null ? lowerCase : "";
                myListActivity.x();
                return;
            case 3:
                SearchActivity searchActivity = (SearchActivity) zcVar;
                qj0 qj0Var = null;
                String string8 = (editable == null || (string6 = editable.toString()) == null) ? null : c24.p0(string6).toString();
                String str = string8 == null ? "" : string8;
                View view = searchActivity.z0;
                if (view == null) {
                    xv1.q("clearBtn");
                    throw null;
                }
                view.setVisibility(str.length() == 0 ? 8 : 0);
                if (str.length() == 0) {
                    tz3 tz3Var2 = searchActivity.w0;
                    if (tz3Var2 != null) {
                        tz3Var2.d(null);
                    }
                    tz3 tz3Var3 = searchActivity.x0;
                    if (tz3Var3 != null) {
                        tz3Var3.d(null);
                    }
                    searchActivity.B(str);
                    return;
                }
                RecyclerView recyclerView = searchActivity.A0;
                if (recyclerView == null) {
                    xv1.q("rvResults");
                    throw null;
                }
                recyclerView.setVisibility(8);
                RecyclerView recyclerView2 = searchActivity.B0;
                if (recyclerView2 == null) {
                    xv1.q("rvSuggestions");
                    throw null;
                }
                recyclerView2.setVisibility(0);
                View view2 = searchActivity.E0;
                if (view2 == null) {
                    xv1.q("headerRow");
                    throw null;
                }
                view2.setVisibility(0);
                TextView textView = searchActivity.F0;
                if (textView == null) {
                    xv1.q("headerText");
                    throw null;
                }
                textView.setText(searchActivity.getString(R.string.search_suggestions));
                View view3 = searchActivity.G0;
                if (view3 == null) {
                    xv1.q("clearHistoryBtn");
                    throw null;
                }
                view3.setVisibility(8);
                TextView textView2 = searchActivity.C0;
                if (textView2 == null) {
                    xv1.q("emptyText");
                    throw null;
                }
                textView2.setVisibility(8);
                TextView textView3 = searchActivity.D0;
                if (textView3 == null) {
                    xv1.q("correctedNote");
                    throw null;
                }
                textView3.setVisibility(8);
                tz3 tz3Var4 = searchActivity.x0;
                if (tz3Var4 != null) {
                    tz3Var4.d(null);
                }
                me4 me4Var = me4.a;
                List listO = me4.o(str);
                if (listO == null && (listO = me4.n(str)) == null) {
                    listO = ec4.h(str);
                    if (listO.isEmpty()) {
                        listO = null;
                    }
                }
                List list = listO;
                if (list != null) {
                    SearchActivity.w(searchActivity, str, list);
                }
                searchActivity.x0 = l46.c(pi5.a(searchActivity), null, new q3((Object) list, (Object) searchActivity, str, qj0Var, 19), 3);
                return;
            case 4:
                lo4 lo4Var = (lo4) zcVar;
                String string9 = editable != null ? editable.toString() : null;
                lo4Var.C0 = string9 != null ? string9 : "";
                if (!lo4Var.K()) {
                    lo4Var.x();
                    return;
                }
                tz3 tz3Var5 = lo4Var.D0;
                if (tz3Var5 != null) {
                    tz3Var5.d(null);
                }
                lo4Var.D0 = l46.c(pi5.a(lo4Var), null, new io4(lo4Var, r4, 1), 3);
                return;
            default:
                TvSearchActivity tvSearchActivity = (TvSearchActivity) zcVar;
                int i2 = TvSearchActivity.z1;
                tvSearchActivity.O0();
                if (tvSearchActivity.t1) {
                    return;
                }
                EditText editText = tvSearchActivity.k1;
                if (editText == null) {
                    xv1.q("field");
                    throw null;
                }
                if (editText.hasFocus()) {
                    tvSearchActivity.Q0();
                    return;
                }
                return;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.R;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4 = this.R;
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }
}
