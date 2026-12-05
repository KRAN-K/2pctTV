package defpackage;

import android.content.Intent;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.DetailActivity;
import org.clipbox.player.ui.SearchActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class oq3 extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ SearchActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oq3(SearchActivity searchActivity, int i) {
        super(1);
        this.R = i;
        this.S = searchActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                SearchActivity searchActivity = this.S;
                EditText editText = searchActivity.y0;
                qj0 qj0Var = null;
                if (editText == null) {
                    xv1.q("input");
                    throw null;
                }
                String string = c24.p0(editText.getText().toString()).toString();
                if (!c24.J(string)) {
                    h66.a(searchActivity, string);
                }
                l46.c(pi5.a(searchActivity), jw0.b, new tw(tmdbMovie, qj0Var, 4), 2);
                Intent intent = new Intent(searchActivity, (Class<?>) DetailActivity.class);
                intent.putExtra(TranslateLanguage.INDONESIAN, tmdbMovie.getId());
                intent.putExtra("type", tmdbMovie.getMediaType());
                intent.putExtra("title", tmdbMovie.getTitle());
                String backdropUrl = tmdbMovie.getBackdropUrl();
                if (backdropUrl == null) {
                    backdropUrl = tmdbMovie.getPosterUrl();
                }
                intent.putExtra("backdrop", backdropUrl);
                pa.f(searchActivity, intent);
                return pu4.a;
            case 1:
                lq3 lq3Var = (lq3) obj;
                xv1.f(lq3Var, "suggestion");
                String str = lq3Var.a;
                SearchActivity searchActivity2 = this.S;
                EditText editText2 = searchActivity2.y0;
                if (editText2 == null) {
                    xv1.q("input");
                    throw null;
                }
                editText2.setText(str);
                EditText editText3 = searchActivity2.y0;
                if (editText3 == null) {
                    xv1.q("input");
                    throw null;
                }
                editText3.setSelection(str.length());
                h66.a(searchActivity2, str);
                searchActivity2.C(str);
                Object systemService = searchActivity2.getSystemService("input_method");
                xv1.d(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                InputMethodManager inputMethodManager = (InputMethodManager) systemService;
                EditText editText4 = searchActivity2.y0;
                if (editText4 != null) {
                    inputMethodManager.hideSoftInputFromWindow(editText4.getWindowToken(), 0);
                    return pu4.a;
                }
                xv1.q("input");
                throw null;
            default:
                lq3 lq3Var2 = (lq3) obj;
                xv1.f(lq3Var2, "suggestion");
                if (lq3Var2.b) {
                    String str2 = lq3Var2.a;
                    SearchActivity searchActivity3 = this.S;
                    h66.d(searchActivity3, str2);
                    searchActivity3.B("");
                }
                return pu4.a;
        }
    }
}
