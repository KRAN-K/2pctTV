package defpackage;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import java.util.Locale;
import org.clipbox.player.scraper.MovieInfo;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class hz2 {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final Integer f;
    public final Integer g;
    public final String h;
    public final String i;
    public final boolean j;
    public final String k;

    public hz2(String str, String str2, String str3, String str4, int i, Integer num, Integer num2, String str5, String str6, boolean z, String str7) {
        xv1.f(str, "title");
        xv1.f(str3, "type");
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = num;
        this.g = num2;
        this.h = str5;
        this.i = str6;
        this.j = z;
        this.k = str7;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0067  */
    public final MovieInfo a() {
        Integer numValueOf;
        Integer numValueOf2;
        String str;
        String string;
        String str2 = this.c;
        String str3 = xv1.a(str2, "tv") ? "tv" : "movie";
        String strValueOf = String.valueOf(this.e);
        if (xv1.a(str2, "tv")) {
            Integer num = this.f;
            numValueOf = Integer.valueOf(num != null ? num.intValue() : 1);
        } else {
            numValueOf = null;
        }
        if (xv1.a(str2, "tv")) {
            Integer num2 = this.g;
            numValueOf2 = Integer.valueOf(num2 != null ? num2.intValue() : 1);
        } else {
            numValueOf2 = null;
        }
        String str4 = this.k;
        if (str4 == null || (string = c24.p0(str4).toString()) == null) {
            str = null;
        } else {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() == 2) {
                str = lowerCase;
            } else {
                str = null;
            }
        }
        return new MovieInfo(this.a, this.b, str3, this.d, strValueOf, numValueOf, numValueOf2, null, str, this.j, 128, null);
    }

    public final void b(Activity activity) {
        String string;
        f74 f74Var = pa.a;
        Intent intent = new Intent(activity, (Class<?>) PlayerActivity.class);
        StringBuilder sb = new StringBuilder("hdoaz://player?title=");
        sb.append(Uri.encode(this.a));
        String str = this.b;
        if (str != null) {
            sb.append("&year=");
            sb.append(str);
        }
        sb.append("&type=");
        String str2 = this.c;
        sb.append(xv1.a(str2, "tv") ? "tv" : "movie");
        String str3 = this.d;
        if (str3 != null) {
            sb.append("&imdb_id=");
            sb.append(str3);
        }
        sb.append("&tmdb_id=");
        sb.append(this.e);
        if (xv1.a(str2, "tv")) {
            sb.append("&season=");
            Integer num = this.f;
            sb.append(num != null ? num.intValue() : 1);
            sb.append("&episode=");
            Integer num2 = this.g;
            sb.append(num2 != null ? num2.intValue() : 1);
        }
        if (this.j) {
            sb.append("&anime=1");
        }
        String str4 = this.k;
        if (str4 != null && (string = c24.p0(str4).toString()) != null) {
            String lowerCase = string.toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
            if (lowerCase.length() != 2) {
                lowerCase = null;
            }
            if (lowerCase != null) {
                sb.append("&original_language=");
                sb.append(lowerCase);
            }
        }
        String str5 = this.h;
        if (str5 != null) {
            sb.append("&poster=");
            sb.append(Uri.encode(str5));
        }
        String str6 = this.i;
        if (str6 != null) {
            sb.append("&backdrop=");
            sb.append(Uri.encode(str6));
        }
        String string2 = sb.toString();
        xv1.e(string2, "toString(...)");
        intent.setData(Uri.parse(string2));
        pa.f(activity, intent);
    }
}
