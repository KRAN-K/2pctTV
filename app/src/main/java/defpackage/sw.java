package defpackage;

import com.google.mlkit.nl.translate.TranslateLanguage;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.ui.BrowseActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class sw extends u02 implements df1 {
    public final /* synthetic */ int R;
    public final /* synthetic */ BrowseActivity S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sw(BrowseActivity browseActivity, int i) {
        super(1);
        this.R = i;
        this.S = browseActivity;
    }

    @Override // defpackage.df1
    public final Object invoke(Object obj) {
        switch (this.R) {
            case 0:
                ((Boolean) obj).getClass();
                BrowseActivity browseActivity = this.S;
                browseActivity.runOnUiThread(new mv(browseActivity, 9));
                return pu4.a;
            case 1:
                TmdbMovie tmdbMovie = (TmdbMovie) obj;
                xv1.f(tmdbMovie, TranslateLanguage.ITALIAN);
                BrowseActivity.x(this.S, tmdbMovie);
                return pu4.a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                BrowseActivity browseActivity2 = this.S;
                browseActivity2.runOnUiThread(new bk(1, browseActivity2, zBooleanValue));
                return pu4.a;
            default:
                return aa6.a(this.S, ((Number) obj).intValue());
        }
    }
}
