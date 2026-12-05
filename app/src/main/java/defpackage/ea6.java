package defpackage;

import android.app.Activity;
import android.content.Intent;
import com.google.mlkit.nl.translate.TranslateLanguage;
import java.util.List;
import org.clipbox.player.R;
import org.clipbox.player.tv.TvAccountActivity;
import org.clipbox.player.tv.TvHomeActivity;
import org.clipbox.player.tv.TvMyListActivity;
import org.clipbox.player.tv.TvPremiumActivity;
import org.clipbox.player.tv.TvSearchActivity;
import org.clipbox.player.tv.TvSettingsActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class ea6 {
    public static List a() {
        return jc0.v(new lp4(R.string.tab_home, "home", R.drawable.ic_tab_home, R.string.tab_home), new lp4(R.string.tab_movies, "movies", R.drawable.ic_tab_movies, R.string.tab_movies), new lp4(R.string.tab_tv, "shows", R.drawable.ic_tab_tv, R.string.tab_tv), new lp4(R.string.tab_mylist, "mylist", R.drawable.ic_tab_mylist, R.string.tab_mylist), new lp4(R.string.nav_history, "history", R.drawable.ic_history, R.string.nav_history), new lp4(0, "search", R.drawable.ic_search, R.string.tab_search), new lp4(0, "account", R.drawable.ic_account, R.string.settings_account), new lp4(0, "vip", R.drawable.ic_crown, R.string.premium_title), new lp4(0, "settings", R.drawable.ic_settings, R.string.tab_settings));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x0091  */
    public static void d(Activity activity, String str) {
        Intent intent;
        xv1.f(str, TranslateLanguage.INDONESIAN);
        int iHashCode = str.hashCode();
        if (iHashCode == -1068259517 ? str.equals("movies") : iHashCode == 3208415 ? str.equals("home") : iHashCode == 109413654 && str.equals("shows")) {
            activity.startActivity(new Intent(activity, (Class<?>) TvHomeActivity.class).putExtra("tv_home_tab", str).addFlags(603979776));
            activity.finish();
            return;
        }
        switch (str) {
            case "account":
                intent = new Intent(activity, (Class<?>) TvAccountActivity.class);
                break;
            case "mylist":
                intent = new Intent(activity, (Class<?>) TvMyListActivity.class);
                break;
            case "search":
                intent = new Intent(activity, (Class<?>) TvSearchActivity.class);
                break;
            case "vip":
                intent = new Intent(activity, (Class<?>) TvPremiumActivity.class);
                break;
            case "history":
                intent = new Intent(activity, (Class<?>) TvMyListActivity.class).putExtra("tv_mylist_tab", "history");
                xv1.e(intent, "putExtra(...)");
                break;
            default:
                intent = new Intent(activity, (Class<?>) TvSettingsActivity.class);
                break;
        }
        activity.startActivity(intent);
        if (activity instanceof TvHomeActivity) {
            return;
        }
        activity.finish();
    }

    public abstract void b(Throwable th);

    public abstract void c(r74 r74Var);
}
