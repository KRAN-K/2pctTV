package com.streamflixreborn.streamflix.providers;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.models.Category;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.TvShow;
import com.streamflixreborn.streamflix.models.Video;
import defpackage.q82;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.xv1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public interface Provider {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Map<Provider, ProviderSupport> providers = q82.e(new qw2(SflixProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(FanpelisProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(SerienStreamProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(new StreamingCommunityProvider(TranslateLanguage.ITALIAN), new ProviderSupport(true, true)), new qw2(new StreamingCommunityProvider(TranslateLanguage.ENGLISH), new ProviderSupport(true, true)), new qw2(AnimeWorldProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(MkissaProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(RidomoviesProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(AnikotoProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(WiflixProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(MStreamProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(FrenchAnimeProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(FilmPalastProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(PoseidonHD2Provider.INSTANCE, new ProviderSupport(true, true)), new qw2(CuevanaEuProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(LatanimeProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(DoramasflixProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(CineCalidadProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(SeriesFlixProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(SeriesTurcasProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(FlixLatamProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(LaCartoonsProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(AnimefenixProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(AnimeFlvProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(JKAnimeProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(TioAnimeProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(AnimeAv1Provider.INSTANCE, new ProviderSupport(false, true)), new qw2(AnimeOnlineNinjaProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(SoloLatinoProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(Cine24hProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(PelisflixHdProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(Altadefinizione01Provider.INSTANCE, new ProviderSupport(true, true)), new qw2(CB01Provider.INSTANCE, new ProviderSupport(true, true)), new qw2(AnimeUnityProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(AnimeSaturnProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(FrenchStreamProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(EinschaltenProvider.INSTANCE, new ProviderSupport(true, false)), new qw2(HDFilmeProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(MEGAKinoProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(FilmyOnlineCcProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(ZaluknijProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(FrembedProvider.INSTANCE, new ProviderSupport(true, true)), new qw2(KidrazProvider.INSTANCE, new ProviderSupport(true, false)), new qw2(FrenchMangaProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(CineCityProvider.INSTANCE, new ProviderSupport(false, true)), new qw2(CineHaxProvider.INSTANCE, new ProviderSupport(true, true)));

        /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
        public static final class ProviderSupport {
            private final boolean movies;
            private final boolean tvShows;

            public ProviderSupport(boolean z, boolean z2) {
                this.movies = z;
                this.tvShows = z2;
            }

            public static /* synthetic */ ProviderSupport copy$default(ProviderSupport providerSupport, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = providerSupport.movies;
                }
                if ((i & 2) != 0) {
                    z2 = providerSupport.tvShows;
                }
                return providerSupport.copy(z, z2);
            }

            public final boolean component1() {
                return this.movies;
            }

            public final boolean component2() {
                return this.tvShows;
            }

            public final ProviderSupport copy(boolean z, boolean z2) {
                return new ProviderSupport(z, z2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ProviderSupport)) {
                    return false;
                }
                ProviderSupport providerSupport = (ProviderSupport) obj;
                return this.movies == providerSupport.movies && this.tvShows == providerSupport.tvShows;
            }

            public final boolean getMovies() {
                return this.movies;
            }

            public final boolean getTvShows() {
                return this.tvShows;
            }

            public int hashCode() {
                return Boolean.hashCode(this.tvShows) + (Boolean.hashCode(this.movies) * 31);
            }

            public String toString() {
                return "ProviderSupport(movies=" + this.movies + ", tvShows=" + this.tvShows + ")";
            }
        }

        private Companion() {
        }

        public final Provider findByName(String str) {
            Object next;
            xv1.f(str, "name");
            Iterator<T> it = providers.keySet().iterator();
            while (it.hasNext()) {
                next = it.next();
                if (xv1.a(((Provider) next).getName(), str)) {
                    return (Provider) next;
                }
            }
            next = null;
            return (Provider) next;
        }

        public final Map<Provider, ProviderSupport> getProviders() {
            return providers;
        }

        public final boolean supportsMovies(Provider provider) {
            xv1.f(provider, "provider");
            ProviderSupport providerSupport = providers.get(provider);
            if (providerSupport == null) {
                providerSupport = new ProviderSupport(true, true);
            }
            return providerSupport.getMovies();
        }

        public final boolean supportsTvShows(Provider provider) {
            xv1.f(provider, "provider");
            ProviderSupport providerSupport = providers.get(provider);
            if (providerSupport == null) {
                providerSupport = new ProviderSupport(true, true);
            }
            return providerSupport.getTvShows();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getGenre$default(Provider provider, String str, int i, qj0 qj0Var, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getGenre");
            }
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return provider.getGenre(str, i, qj0Var);
        }

        public static /* synthetic */ Object getMovies$default(Provider provider, int i, qj0 qj0Var, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getMovies");
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return provider.getMovies(i, qj0Var);
        }

        public static /* synthetic */ Object getPeople$default(Provider provider, String str, int i, qj0 qj0Var, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getPeople");
            }
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return provider.getPeople(str, i, qj0Var);
        }

        public static /* synthetic */ Object getTvShows$default(Provider provider, int i, qj0 qj0Var, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTvShows");
            }
            if ((i2 & 1) != 0) {
                i = 1;
            }
            return provider.getTvShows(i, qj0Var);
        }

        public static /* synthetic */ Object search$default(Provider provider, String str, int i, qj0 qj0Var, int i2, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
            }
            if ((i2 & 2) != 0) {
                i = 1;
            }
            return provider.search(str, i, qj0Var);
        }
    }

    String getBaseUrl();

    Object getEpisodesBySeason(String str, qj0<? super List<Episode>> qj0Var);

    Object getGenre(String str, int i, qj0<? super Genre> qj0Var);

    Object getHome(qj0<? super List<Category>> qj0Var);

    String getLanguage();

    String getLogo();

    Object getMovie(String str, qj0<? super Movie> qj0Var);

    Object getMovies(int i, qj0<? super List<Movie>> qj0Var);

    String getName();

    Object getPeople(String str, int i, qj0<? super People> qj0Var);

    Object getServers(String str, Video.Type type, qj0<? super List<Video.Server>> qj0Var);

    Object getTvShow(String str, qj0<? super TvShow> qj0Var);

    Object getTvShows(int i, qj0<? super List<TvShow>> qj0Var);

    Object getVideo(Video.Server server, qj0<? super Video> qj0Var);

    Object search(String str, int i, qj0<? super List<? extends AppAdapter.Item>> qj0Var);
}
