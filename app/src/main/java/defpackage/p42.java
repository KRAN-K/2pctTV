package defpackage;

import android.view.View;
import androidx.media3.ui.DefaultTimeBar;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.util.Comparator;
import java.util.Locale;
import java.util.Map;
import org.clipbox.player.api.TmdbMovie;
import org.clipbox.player.scraper.StreamSource;
import org.clipbox.player.ui.PlayerActivity;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class p42 implements Comparator {
    public final /* synthetic */ int R;

    public /* synthetic */ p42(int i) {
        this.R = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        Integer numK;
        Integer numK2;
        switch (this.R) {
            case 0:
                return d76.b(Long.valueOf(((mo2) obj2).h), Long.valueOf(((mo2) obj).h));
            case 1:
                return d76.b(Long.valueOf(((mo2) obj2).h), Long.valueOf(((mo2) obj).h));
            case 2:
                String title = ((TmdbMovie) obj).getTitle();
                Locale locale = Locale.ROOT;
                String lowerCase = title.toLowerCase(locale);
                xv1.e(lowerCase, "toLowerCase(...)");
                String lowerCase2 = ((TmdbMovie) obj2).getTitle().toLowerCase(locale);
                xv1.e(lowerCase2, "toLowerCase(...)");
                return d76.b(lowerCase, lowerCase2);
            case 3:
                return d76.b(Double.valueOf(((TmdbMovie) obj2).getVoteAverage()), Double.valueOf(((TmdbMovie) obj).getVoteAverage()));
            case 4:
                return d76.b(((TmdbMovie) obj2).getReleaseDate(), ((TmdbMovie) obj).getReleaseDate());
            case 5:
                String title2 = ((TmdbMovie) obj2).getTitle();
                Locale locale2 = Locale.ROOT;
                String lowerCase3 = title2.toLowerCase(locale2);
                xv1.e(lowerCase3, "toLowerCase(...)");
                String lowerCase4 = ((TmdbMovie) obj).getTitle().toLowerCase(locale2);
                xv1.e(lowerCase4, "toLowerCase(...)");
                return d76.b(lowerCase3, lowerCase4);
            case 6:
                return d76.b(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
            case 7:
                z81 z81Var = z81.a;
                return d76.b(Integer.valueOf(z81.F(PlayerActivity.J1((h81) ((du1) obj2).b))), Integer.valueOf(z81.F(PlayerActivity.J1((h81) ((du1) obj).b))));
            case 8:
                String quality = ((StreamSource) obj2).getQuality();
                int iIntValue = 0;
                Integer numValueOf = Integer.valueOf((quality == null || (numK2 = j24.k(quality)) == null) ? 0 : numK2.intValue());
                String quality2 = ((StreamSource) obj).getQuality();
                if (quality2 != null && (numK = j24.k(quality2)) != null) {
                    iIntValue = numK.intValue();
                }
                return d76.b(numValueOf, Integer.valueOf(iIntValue));
            case 9:
                z81 z81Var2 = z81.a;
                return d76.b(Integer.valueOf(z81.k(((hd3) ((qw2) obj2).S).d)), Integer.valueOf(z81.k(((hd3) ((qw2) obj).S).d)));
            case 10:
                return d76.b((Integer) ((qw2) obj2).R, (Integer) ((qw2) obj).R);
            case 11:
                y73 y73Var = y73.a;
                return d76.b(Integer.valueOf(y73.a(((t73) obj2).c.getQuality())), Integer.valueOf(y73.a(((t73) obj).c.getQuality())));
            case 12:
                return ((ox3) obj).S - ((ox3) obj2).S;
            case 13:
                return d76.b(Double.valueOf(((qg3) obj2).c), Double.valueOf(((qg3) obj).c));
            case 14:
                return d76.b((Double) ((Map.Entry) obj2).getValue(), (Double) ((Map.Entry) obj).getValue());
            case 15:
                return d76.b((Double) ((qw2) obj2).S, (Double) ((qw2) obj).S);
            case 16:
                TmdbMovie tmdbMovie = (TmdbMovie) obj2;
                Double dValueOf = Double.valueOf(tmdbMovie.getVoteAverage());
                if (tmdbMovie.getVoteCount() < 150) {
                    dValueOf = null;
                }
                Double dValueOf2 = Double.valueOf(dValueOf != null ? dValueOf.doubleValue() : 0.0d);
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                Double dValueOf3 = tmdbMovie2.getVoteCount() >= 150 ? Double.valueOf(tmdbMovie2.getVoteAverage()) : null;
                return d76.b(dValueOf2, Double.valueOf(dValueOf3 != null ? dValueOf3.doubleValue() : 0.0d));
            case 17:
                Double dValueOf4 = Double.valueOf(0.0d);
                TmdbMovie tmdbMovie3 = (TmdbMovie) obj2;
                Double dValueOf5 = tmdbMovie3.getVoteCount() >= 50 ? Double.valueOf(tmdbMovie3.getVoteAverage()) : dValueOf4;
                TmdbMovie tmdbMovie4 = (TmdbMovie) obj;
                if (tmdbMovie4.getVoteCount() >= 50) {
                    dValueOf4 = Double.valueOf(tmdbMovie4.getVoteAverage());
                }
                return d76.b(dValueOf5, dValueOf4);
            case 18:
                return d76.b(((TmdbMovie) obj2).getReleaseDate(), ((TmdbMovie) obj).getReleaseDate());
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return d76.b(Long.valueOf(((zx3) obj).a), Long.valueOf(((zx3) obj2).a));
            case 20:
                return d76.b(Boolean.valueOf(((InetAddress) obj) instanceof Inet6Address), Boolean.valueOf(((InetAddress) obj2) instanceof Inet6Address));
            case 21:
                return d76.b(Long.valueOf(((a34) obj).a), Long.valueOf(((a34) obj2).a));
            case 22:
                return d76.b(Long.valueOf(((a34) obj).a), Long.valueOf(((a34) obj2).a));
            case 23:
                return d76.b((Double) ((qw2) obj).S, (Double) ((qw2) obj2).S);
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                qw2 qw2Var = (qw2) obj2;
                cc4 cc4Var = (cc4) qw2Var.R;
                double dDoubleValue = ((Number) qw2Var.S).doubleValue();
                ec4 ec4Var = ec4.a;
                qw2 qw2Var2 = (qw2) obj;
                return d76.b(Double.valueOf(ec4.f(cc4Var.d, dDoubleValue)), Double.valueOf(ec4.f(((cc4) qw2Var2.R).d, ((Number) qw2Var2.S).doubleValue())));
            case 25:
                return d76.b(Integer.valueOf(((cc4) obj).d), Integer.valueOf(((cc4) obj2).d));
            case DefaultTimeBar.DEFAULT_TOUCH_TARGET_HEIGHT_DP /* 26 */:
                return d76.b(Integer.valueOf(((cc4) obj2).d), Integer.valueOf(((cc4) obj).d));
            case 27:
                return d76.b(Integer.valueOf(((cc4) obj2).d), Integer.valueOf(((cc4) obj).d));
            case 28:
                return d76.b((Double) ((qw2) obj2).R, (Double) ((qw2) obj).R);
            default:
                return ((View) obj).getTop() - ((View) obj2).getTop();
        }
    }

    public p42(PlayerActivity playerActivity) {
        this.R = 7;
    }
}
