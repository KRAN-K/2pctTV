package defpackage;

import android.os.SystemClock;
import java.util.concurrent.ConcurrentHashMap;
import org.clipbox.player.scraper.MovieInfo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ux3 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static void a(int i, String str, MovieInfo movieInfo) {
        xv1.f(str, "provider");
        xv1.f(movieInfo, "info");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ConcurrentHashMap concurrentHashMap = a;
        if (concurrentHashMap.size() > 100) {
            concurrentHashMap.entrySet().removeIf(new m73(2, new n73(1, jElapsedRealtime)));
        }
        concurrentHashMap.put(c(str, movieInfo), new tx3(i, jElapsedRealtime));
    }

    public static void b(String str, MovieInfo movieInfo) {
        xv1.f(str, "provider");
        xv1.f(movieInfo, "info");
        a.remove(c(str, movieInfo));
    }

    public static String c(String str, MovieInfo movieInfo) {
        String tmdbId = movieInfo.getTmdbId();
        if (tmdbId == null && (tmdbId = movieInfo.getImdbId()) == null) {
            tmdbId = movieInfo.getTitle();
        }
        Object season = movieInfo.getSeason();
        if (season == null) {
            season = "";
        }
        Integer episode = movieInfo.getEpisode();
        return str + "|" + tmdbId + "|" + season + "|" + (episode != null ? episode : "");
    }
}
