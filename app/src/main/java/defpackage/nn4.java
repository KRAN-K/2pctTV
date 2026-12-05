package defpackage;

import java.util.Comparator;
import org.clipbox.player.api.TmdbMovie;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class nn4 implements Comparator {
    public final /* synthetic */ int R;

    public /* synthetic */ nn4(int i) {
        this.R = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.R) {
            case 0:
                return d76.b(Boolean.valueOf(((xn) obj2).f), Boolean.valueOf(((xn) obj).f));
            case 1:
                Double dValueOf = Double.valueOf(0.0d);
                TmdbMovie tmdbMovie = (TmdbMovie) obj2;
                Double dValueOf2 = tmdbMovie.getVoteCount() >= 50 ? Double.valueOf(tmdbMovie.getVoteAverage()) : dValueOf;
                TmdbMovie tmdbMovie2 = (TmdbMovie) obj;
                if (tmdbMovie2.getVoteCount() >= 50) {
                    dValueOf = Double.valueOf(tmdbMovie2.getVoteAverage());
                }
                return d76.b(dValueOf2, dValueOf);
            case 2:
                return d76.b(((TmdbMovie) obj2).getReleaseDate(), ((TmdbMovie) obj).getReleaseDate());
            case 3:
                return d76.b(Long.valueOf(((b35) obj2).g), Long.valueOf(((b35) obj).g));
            case 4:
                return d76.b(Long.valueOf(((b35) obj2).g), Long.valueOf(((b35) obj).g));
            default:
                return ((Comparable) obj).compareTo((Comparable) obj2);
        }
    }
}
