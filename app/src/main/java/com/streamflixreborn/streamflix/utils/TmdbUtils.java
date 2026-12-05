package com.streamflixreborn.streamflix.utils;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.models.Episode;
import com.streamflixreborn.streamflix.models.Genre;
import com.streamflixreborn.streamflix.models.Movie;
import com.streamflixreborn.streamflix.models.People;
import com.streamflixreborn.streamflix.models.Season;
import com.streamflixreborn.streamflix.models.TvShow;
import defpackage.as3;
import defpackage.b56;
import defpackage.b92;
import defpackage.c24;
import defpackage.d76;
import defpackage.df1;
import defpackage.dm3;
import defpackage.hl0;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.jc0;
import defpackage.k24;
import defpackage.kc0;
import defpackage.ni3;
import defpackage.o56;
import defpackage.qj0;
import defpackage.qw2;
import defpackage.rn0;
import defpackage.sc0;
import defpackage.sj0;
import defpackage.t00;
import defpackage.tk0;
import defpackage.u02;
import defpackage.v66;
import defpackage.vr3;
import defpackage.xv1;
import defpackage.yg;
import java.text.Normalizer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class TmdbUtils {
    private static final int MAX_LOCALIZED_DETAIL_CANDIDATES = 5;
    private static final int MIN_ACCEPTABLE_SCORE = 60;
    private static final int UNKNOWN_AGE_RATING = Integer.MIN_VALUE;
    public static final TmdbUtils INSTANCE = new TmdbUtils();
    private static final ConcurrentHashMap<String, Integer> movieAgeCache = new ConcurrentHashMap<>();
    private static final ConcurrentHashMap<String, Integer> tvAgeCache = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$extractMovieAgeRating$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass2 extends u02 implements df1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // defpackage.df1
        public final vr3 invoke(TMDb3.Movie.ReleaseDates releaseDates) {
            xv1.f(releaseDates, TranslateLanguage.ITALIAN);
            return ic0.L(releaseDates.getReleaseDates());
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$extractMovieAgeRating$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class AnonymousClass3 extends u02 implements df1 {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        @Override // defpackage.df1
        public final Integer invoke(TMDb3.Movie.ReleaseDate releaseDate) {
            xv1.f(releaseDate, TranslateLanguage.ITALIAN);
            return TmdbUtils.INSTANCE.parseAgeRating(releaseDate.getCertification());
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$findBestLocalizedMovieCandidate$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {383}, m = "findBestLocalizedMovieCandidate")
    public static final class AnonymousClass1 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(qj0<? super AnonymousClass1> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.findBestLocalizedMovieCandidate(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$findBestLocalizedTvCandidate$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {414}, m = "findBestLocalizedTvCandidate")
    public static final class C04741 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C04741(qj0<? super C04741> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.findBestLocalizedTvCandidate(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$findBestMovieMatch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {279, 294}, m = "findBestMovieMatch")
    public static final class C04751 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04751(qj0<? super C04751> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.findBestMovieMatch(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$findBestTvMatch$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {315, 330}, m = "findBestTvMatch")
    public static final class C04761 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04761(qj0<? super C04761> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.findBestTvMatch(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getEpisodesBySeason$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {108}, m = "getEpisodesBySeason")
    public static final class C04771 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04771(qj0<? super C04771> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getEpisodesBySeason(null, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getMovie$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {28, 30}, m = "getMovie")
    public static final class C04781 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04781(qj0<? super C04781> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getMovie(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getMovieAgeRating$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {134, 135}, m = "getMovieAgeRating")
    public static final class C04791 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04791(qj0<? super C04791> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getMovieAgeRating(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getMovieAgeRatingById$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {MlKitException.CODE_SCANNER_CANCELLED}, m = "getMovieAgeRatingById")
    public static final class C04801 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04801(qj0<? super C04801> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getMovieAgeRatingById(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getMovieById$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {162}, m = "getMovieById")
    public static final class C04811 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04811(qj0<? super C04811> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getMovieById(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getTvShow$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {65, 67}, m = "getTvShow")
    public static final class C04821 extends sj0 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C04821(qj0<? super C04821> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getTvShow(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getTvShowAgeRating$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {151, 152}, m = "getTvShowAgeRating")
    public static final class C04831 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04831(qj0<? super C04831> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getTvShowAgeRating(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getTvShowAgeRatingById$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {262}, m = "getTvShowAgeRatingById")
    public static final class C04841 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C04841(qj0<? super C04841> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getTvShowAgeRatingById(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$getTvShowById$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {216}, m = "getTvShowById")
    public static final class C04851 extends sj0 {
        int label;
        /* synthetic */ Object result;

        public C04851(qj0<? super C04851> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.getTvShowById(0, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$searchMovieCandidates$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {353}, m = "searchMovieCandidates")
    public static final class C04861 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C04861(qj0<? super C04861> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.searchMovieCandidates(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.streamflixreborn.streamflix.utils.TmdbUtils$searchTvCandidates$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    @rn0(c = "com.streamflixreborn.streamflix.utils.TmdbUtils", f = "TmdbUtils.kt", l = {366}, m = "searchTvCandidates")
    public static final class C04871 extends sj0 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        public C04871(qj0<? super C04871> qj0Var) {
            super(qj0Var);
        }

        @Override // defpackage.nr
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= TmdbUtils.UNKNOWN_AGE_RATING;
            return TmdbUtils.this.searchTvCandidates(null, null, this);
        }
    }

    private TmdbUtils() {
    }

    private final String buildLookupCacheKey(String str, String str2, Integer num, String str3) {
        String strNormalizeTitle = normalizeTitle(str2);
        int iIntValue = num != null ? num.intValue() : -1;
        if (str3 == null) {
            str3 = "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("|");
        sb.append(strNormalizeTitle);
        sb.append("|");
        sb.append(iIntValue);
        return sc0.i(sb, "|", str3);
    }

    /* JADX WARN: Code duplicated, block: B:45:0x007e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0080  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x008f  */
    private final List<String> buildPreferredCertificationCountries(String str) {
        String lowerCase;
        String strG0;
        String upperCase = null;
        if (str != null) {
            lowerCase = c24.j0(str, '-').toLowerCase(Locale.ROOT);
            xv1.e(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (lowerCase != null) {
            int iHashCode = lowerCase.hashCode();
            if (iHashCode != 3201) {
                if (iHashCode != 3241) {
                    if (iHashCode != 3246) {
                        if (iHashCode != 3276) {
                            if (iHashCode != 3371) {
                                if (iHashCode == 3588 && lowerCase.equals(TranslateLanguage.PORTUGUESE)) {
                                    upperCase = "PT";
                                } else if (str != null) {
                                    strG0 = c24.g0(str, '-');
                                    if (strG0.length() != 2) {
                                        strG0 = null;
                                    }
                                    if (strG0 != null) {
                                        upperCase = strG0.toUpperCase(Locale.ROOT);
                                        xv1.e(upperCase, "toUpperCase(...)");
                                    }
                                }
                            } else if (lowerCase.equals(TranslateLanguage.ITALIAN)) {
                                upperCase = "IT";
                            } else if (str != null) {
                                strG0 = c24.g0(str, '-');
                                if (strG0.length() != 2) {
                                    strG0 = null;
                                }
                                if (strG0 != null) {
                                    upperCase = strG0.toUpperCase(Locale.ROOT);
                                    xv1.e(upperCase, "toUpperCase(...)");
                                }
                            }
                        } else if (lowerCase.equals(TranslateLanguage.FRENCH)) {
                            upperCase = "FR";
                        } else if (str != null) {
                            strG0 = c24.g0(str, '-');
                            if (strG0.length() != 2) {
                                strG0 = null;
                            }
                            if (strG0 != null) {
                                upperCase = strG0.toUpperCase(Locale.ROOT);
                                xv1.e(upperCase, "toUpperCase(...)");
                            }
                        }
                    } else if (lowerCase.equals(TranslateLanguage.SPANISH)) {
                        upperCase = "ES";
                    } else if (str != null) {
                        strG0 = c24.g0(str, '-');
                        if (strG0.length() != 2) {
                            strG0 = null;
                        }
                        if (strG0 != null) {
                            upperCase = strG0.toUpperCase(Locale.ROOT);
                            xv1.e(upperCase, "toUpperCase(...)");
                        }
                    }
                } else if (lowerCase.equals(TranslateLanguage.ENGLISH)) {
                    upperCase = "US";
                } else if (str != null) {
                    strG0 = c24.g0(str, '-');
                    if (strG0.length() != 2) {
                        strG0 = null;
                    }
                    if (strG0 != null) {
                        upperCase = strG0.toUpperCase(Locale.ROOT);
                        xv1.e(upperCase, "toUpperCase(...)");
                    }
                }
            } else if (lowerCase.equals(TranslateLanguage.GERMAN)) {
                upperCase = "DE";
            } else if (str != null) {
                strG0 = c24.g0(str, '-');
                if (strG0.length() != 2) {
                    strG0 = null;
                }
                if (strG0 != null) {
                    upperCase = strG0.toUpperCase(Locale.ROOT);
                    xv1.e(upperCase, "toUpperCase(...)");
                }
            }
        } else if (str != null) {
            strG0 = c24.g0(str, '-');
            if (strG0.length() != 2) {
                strG0 = null;
            }
            if (strG0 != null) {
                upperCase = strG0.toUpperCase(Locale.ROOT);
                xv1.e(upperCase, "toUpperCase(...)");
            }
        }
        return ic0.O(yg.v(new String[]{upperCase, "US", "GB", "DE", "FR", "ES", "IT", "PT"}));
    }

    private final List<String> buildTitleVariants(String str) {
        String string = c24.p0(str).toString();
        String strReplaceAll = t00.y("\\s*\\((19|20)\\d{2}\\)\\s*$", "compile(...)", string, "input", string).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile = Pattern.compile("\\s*\\[(19|20)\\d{2}]\\s*$");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll2 = patternCompile.matcher(strReplaceAll).replaceAll("");
        xv1.e(strReplaceAll2, "replaceAll(...)");
        String string2 = c24.p0(strReplaceAll2).toString();
        ni3 ni3Var = ni3.IGNORE_CASE;
        Pattern patternCompile2 = Pattern.compile("\\s*[\\-–:]\\s*(sub|dub|ita|ger|de|eng|en)\\s*$", hl0.y(2));
        xv1.e(patternCompile2, "compile(...)");
        xv1.f(string2, "input");
        String strReplaceAll3 = patternCompile2.matcher(string2).replaceAll("");
        xv1.e(strReplaceAll3, "replaceAll(...)");
        List listV = jc0.v(string, string2, c24.p0(strReplaceAll3).toString());
        ArrayList arrayList = new ArrayList();
        for (Object obj : listV) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        return ic0.O(arrayList);
    }

    private final Integer decodeAgeRatingCacheValue(int i) {
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf.intValue() == UNKNOWN_AGE_RATING) {
            return null;
        }
        return numValueOf;
    }

    private final int encodeAgeRatingCacheValue(Integer num) {
        return num != null ? num.intValue() : UNKNOWN_AGE_RATING;
    }

    private final Integer extractMovieAgeRating(TMDb3.Movie.Detail detail, String str) {
        Object next;
        List<TMDb3.Movie.ReleaseDate> releaseDates;
        TMDb3.Result<TMDb3.Movie.ReleaseDates> releaseDates2 = detail.getReleaseDates();
        List<TMDb3.Movie.ReleaseDates> results = releaseDates2 != null ? releaseDates2.getResults() : null;
        if (results == null) {
            results = j21.R;
        }
        for (String str2 : buildPreferredCertificationCountries(str)) {
            Iterator<T> it = results.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!k24.n(((TMDb3.Movie.ReleaseDates) next).getIso3166(), str2));
            TMDb3.Movie.ReleaseDates releaseDates3 = (TMDb3.Movie.ReleaseDates) next;
            if (releaseDates3 != null && (releaseDates = releaseDates3.getReleaseDates()) != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it2 = releaseDates.iterator();
                while (it2.hasNext()) {
                    Integer ageRating = INSTANCE.parseAgeRating(((TMDb3.Movie.ReleaseDate) it2.next()).getCertification());
                    if (ageRating != null) {
                        arrayList.add(ageRating);
                    }
                }
                Integer num = (Integer) ic0.d0(arrayList);
                if (num != null) {
                    return Integer.valueOf(num.intValue());
                }
            }
        }
        return (Integer) as3.m(as3.l(as3.h(ic0.L(results), AnonymousClass2.INSTANCE), AnonymousClass3.INSTANCE));
    }

    private final Integer extractTvShowAgeRating(TMDb3.Tv.Detail detail, String str) {
        TMDb3.Result<TMDb3.Tv.ContentRating> contentRatings = detail.getContentRatings();
        List<TMDb3.Tv.ContentRating> results = contentRatings != null ? contentRatings.getResults() : null;
        if (results == null) {
            results = j21.R;
        }
        for (String str2 : buildPreferredCertificationCountries(str)) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : results) {
                if (k24.n(((TMDb3.Tv.ContentRating) obj).getIso3166(), str2)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                Integer ageRating = INSTANCE.parseAgeRating(((TMDb3.Tv.ContentRating) obj2).getRating());
                if (ageRating != null) {
                    arrayList2.add(ageRating);
                }
            }
            Integer num = (Integer) ic0.d0(arrayList2);
            if (num != null) {
                return Integer.valueOf(num.intValue());
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = results.iterator();
        while (it.hasNext()) {
            Integer ageRating2 = INSTANCE.parseAgeRating(((TMDb3.Tv.ContentRating) it.next()).getRating());
            if (ageRating2 != null) {
                arrayList3.add(ageRating2);
            }
        }
        return (Integer) ic0.d0(arrayList3);
    }

    private final Integer extractYear(String str) {
        if (str != null) {
            b92 b92VarA = b56.a(t00.x("(19|20)\\d{2}", "compile(...)", str, "matcher(...)"), 0, str);
            String strC = b92VarA != null ? b92VarA.c() : null;
            if (strC != null) {
                return j24.k(strC);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009a -> B:34:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object findBestLocalizedMovieCandidate(java.lang.String r11, java.lang.Integer r12, java.lang.String r13, java.util.List<com.streamflixreborn.streamflix.utils.TMDb3.Movie> r14, defpackage.qj0<? super com.streamflixreborn.streamflix.utils.TMDb3.Movie> r15) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.TmdbUtils.findBestLocalizedMovieCandidate(java.lang.String, java.lang.Integer, java.lang.String, java.util.List, qj0):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x0073  */
    /* JADX WARN: Code duplicated, block: B:32:0x0099 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:33:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:44:0x00be  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x009a -> B:34:0x00a0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object findBestLocalizedTvCandidate(java.lang.String r11, java.lang.Integer r12, java.lang.String r13, java.util.List<com.streamflixreborn.streamflix.utils.TMDb3.Tv> r14, defpackage.qj0<? super com.streamflixreborn.streamflix.utils.TMDb3.Tv> r15) {
        /*
            Method dump skipped, instruction units count: 330
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.TmdbUtils.findBestLocalizedTvCandidate(java.lang.String, java.lang.Integer, java.lang.String, java.util.List, qj0):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0158  */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0165  */
    /* JADX WARN: Code duplicated, block: B:60:0x0168  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object findBestMovieMatch(String str, Integer num, String str2, qj0<? super TMDb3.Movie> qj0Var) {
        C04751 c04751;
        String str3;
        Integer num2;
        TmdbUtils tmdbUtils;
        Object next;
        qw2 qw2Var;
        TMDb3.Movie movie;
        String str4 = str;
        if (qj0Var instanceof C04751) {
            c04751 = (C04751) qj0Var;
            int i = c04751.label;
            if ((i & UNKNOWN_AGE_RATING) != 0) {
                c04751.label = i - UNKNOWN_AGE_RATING;
            } else {
                c04751 = new C04751(qj0Var);
            }
        } else {
            c04751 = new C04751(qj0Var);
        }
        C04751 c04752 = c04751;
        Object obj = c04752.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04752.label;
        if (i2 == 0) {
            o56.d(obj);
            c04752.L$0 = this;
            c04752.L$1 = str4;
            c04752.L$2 = num;
            c04752.L$3 = str2;
            c04752.label = 1;
            Object objSearchMovieCandidates = searchMovieCandidates(str4, str2, c04752);
            if (objSearchMovieCandidates != tk0Var) {
                str3 = str2;
                num2 = num;
                obj = objSearchMovieCandidates;
                tmdbUtils = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            String str5 = (String) c04752.L$3;
            Integer num3 = (Integer) c04752.L$2;
            String str6 = (String) c04752.L$1;
            TmdbUtils tmdbUtils2 = (TmdbUtils) c04752.L$0;
            o56.d(obj);
            str3 = str5;
            str4 = str6;
            tmdbUtils = tmdbUtils2;
            num2 = num3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qw2Var = (qw2) c04752.L$0;
            o56.d(obj);
        }
        movie = (TMDb3.Movie) obj;
        if (movie != null) {
            return movie;
        }
        if (qw2Var != null) {
            if (((Number) qw2Var.S).intValue() <= 0) {
                qw2Var = null;
            }
            if (qw2Var != null) {
                return (TMDb3.Movie) qw2Var.R;
            }
        }
        return null;
        List<TMDb3.Movie> list = (List) obj;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        for (TMDb3.Movie movie2 : list) {
            TmdbUtils tmdbUtils3 = INSTANCE;
            arrayList.add(new qw2(movie2, new Integer(tmdbUtils3.scoreCandidate(jc0.v(movie2.getTitle(), movie2.getOriginalTitle()), str4, num2, tmdbUtils3.extractYear(movie2.getReleaseDate())))));
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((qw2) next).S).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((qw2) next2).S).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        qw2 qw2Var2 = (qw2) next;
        if (qw2Var2 != null && ((Number) qw2Var2.S).intValue() >= MIN_ACCEPTABLE_SCORE) {
            return qw2Var2.R;
        }
        List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.utils.TmdbUtils$findBestMovieMatch$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b((Integer) ((qw2) t2).S, (Integer) ((qw2) t).S);
            }
        }, arrayList);
        ArrayList arrayList2 = new ArrayList(kc0.B(listO0, 10));
        Iterator it2 = listO0.iterator();
        while (it2.hasNext()) {
            arrayList2.add((TMDb3.Movie) ((qw2) it2.next()).R);
        }
        List<TMDb3.Movie> listP0 = ic0.p0(arrayList2, 5);
        c04752.L$0 = qw2Var2;
        c04752.L$1 = null;
        c04752.L$2 = null;
        c04752.L$3 = null;
        c04752.label = 2;
        Object objFindBestLocalizedMovieCandidate = tmdbUtils.findBestLocalizedMovieCandidate(str4, num2, str3, listP0, c04752);
        if (objFindBestLocalizedMovieCandidate != tk0Var) {
            obj = objFindBestLocalizedMovieCandidate;
            qw2Var = qw2Var2;
            movie = (TMDb3.Movie) obj;
            if (movie != null) {
                return movie;
            }
            if (qw2Var != null) {
                if (((Number) qw2Var.S).intValue() <= 0) {
                    qw2Var = null;
                }
                if (qw2Var != null) {
                    return (TMDb3.Movie) qw2Var.R;
                }
            }
            return null;
        }
        return tk0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x0157 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x0158  */
    /* JADX WARN: Code duplicated, block: B:55:0x015a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0165  */
    /* JADX WARN: Code duplicated, block: B:60:0x0168  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object findBestTvMatch(String str, Integer num, String str2, qj0<? super TMDb3.Tv> qj0Var) {
        C04761 c04761;
        String str3;
        Integer num2;
        TmdbUtils tmdbUtils;
        Object next;
        qw2 qw2Var;
        TMDb3.Tv tv;
        String str4 = str;
        if (qj0Var instanceof C04761) {
            c04761 = (C04761) qj0Var;
            int i = c04761.label;
            if ((i & UNKNOWN_AGE_RATING) != 0) {
                c04761.label = i - UNKNOWN_AGE_RATING;
            } else {
                c04761 = new C04761(qj0Var);
            }
        } else {
            c04761 = new C04761(qj0Var);
        }
        C04761 c04762 = c04761;
        Object obj = c04762.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04762.label;
        if (i2 == 0) {
            o56.d(obj);
            c04762.L$0 = this;
            c04762.L$1 = str4;
            c04762.L$2 = num;
            c04762.L$3 = str2;
            c04762.label = 1;
            Object objSearchTvCandidates = searchTvCandidates(str4, str2, c04762);
            if (objSearchTvCandidates != tk0Var) {
                str3 = str2;
                num2 = num;
                obj = objSearchTvCandidates;
                tmdbUtils = this;
            }
            return tk0Var;
        }
        if (i2 == 1) {
            String str5 = (String) c04762.L$3;
            Integer num3 = (Integer) c04762.L$2;
            String str6 = (String) c04762.L$1;
            TmdbUtils tmdbUtils2 = (TmdbUtils) c04762.L$0;
            o56.d(obj);
            str3 = str5;
            str4 = str6;
            tmdbUtils = tmdbUtils2;
            num2 = num3;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qw2Var = (qw2) c04762.L$0;
            o56.d(obj);
        }
        tv = (TMDb3.Tv) obj;
        if (tv != null) {
            return tv;
        }
        if (qw2Var != null) {
            if (((Number) qw2Var.S).intValue() <= 0) {
                qw2Var = null;
            }
            if (qw2Var != null) {
                return (TMDb3.Tv) qw2Var.R;
            }
        }
        return null;
        List<TMDb3.Tv> list = (List) obj;
        ArrayList arrayList = new ArrayList(kc0.B(list, 10));
        for (TMDb3.Tv tv2 : list) {
            TmdbUtils tmdbUtils3 = INSTANCE;
            arrayList.add(new qw2(tv2, new Integer(tmdbUtils3.scoreCandidate(jc0.v(tv2.getName(), tv2.getOriginalName()), str4, num2, tmdbUtils3.extractYear(tv2.getFirstAirDate())))));
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                int iIntValue = ((Number) ((qw2) next).S).intValue();
                do {
                    Object next2 = it.next();
                    int iIntValue2 = ((Number) ((qw2) next2).S).intValue();
                    if (iIntValue < iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
        } else {
            next = null;
        }
        qw2 qw2Var2 = (qw2) next;
        if (qw2Var2 != null && ((Number) qw2Var2.S).intValue() >= MIN_ACCEPTABLE_SCORE) {
            return qw2Var2.R;
        }
        List listO0 = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.utils.TmdbUtils$findBestTvMatch$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return d76.b((Integer) ((qw2) t2).S, (Integer) ((qw2) t).S);
            }
        }, arrayList);
        ArrayList arrayList2 = new ArrayList(kc0.B(listO0, 10));
        Iterator it2 = listO0.iterator();
        while (it2.hasNext()) {
            arrayList2.add((TMDb3.Tv) ((qw2) it2.next()).R);
        }
        List<TMDb3.Tv> listP0 = ic0.p0(arrayList2, 5);
        c04762.L$0 = qw2Var2;
        c04762.L$1 = null;
        c04762.L$2 = null;
        c04762.L$3 = null;
        c04762.label = 2;
        Object objFindBestLocalizedTvCandidate = tmdbUtils.findBestLocalizedTvCandidate(str4, num2, str3, listP0, c04762);
        if (objFindBestLocalizedTvCandidate != tk0Var) {
            obj = objFindBestLocalizedTvCandidate;
            qw2Var = qw2Var2;
            tv = (TMDb3.Tv) obj;
            if (tv != null) {
                return tv;
            }
            if (qw2Var != null) {
                if (((Number) qw2Var.S).intValue() <= 0) {
                    qw2Var = null;
                }
                if (qw2Var != null) {
                    return (TMDb3.Tv) qw2Var.R;
                }
            }
            return null;
        }
        return tk0Var;
    }

    public static /* synthetic */ Object getEpisodesBySeason$default(TmdbUtils tmdbUtils, String str, int i, String str2, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        return tmdbUtils.getEpisodesBySeason(str, i, str2, qj0Var);
    }

    public static /* synthetic */ Object getMovie$default(TmdbUtils tmdbUtils, String str, Integer num, String str2, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return tmdbUtils.getMovie(str, num, str2, qj0Var);
    }

    public static /* synthetic */ Object getMovieAgeRating$default(TmdbUtils tmdbUtils, String str, Integer num, String str2, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return tmdbUtils.getMovieAgeRating(str, num, str2, qj0Var);
    }

    public static /* synthetic */ Object getMovieAgeRatingById$default(TmdbUtils tmdbUtils, int i, String str, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return tmdbUtils.getMovieAgeRatingById(i, str, qj0Var);
    }

    public static /* synthetic */ Object getMovieById$default(TmdbUtils tmdbUtils, int i, String str, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return tmdbUtils.getMovieById(i, str, qj0Var);
    }

    public static /* synthetic */ Object getTvShow$default(TmdbUtils tmdbUtils, String str, Integer num, String str2, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return tmdbUtils.getTvShow(str, num, str2, qj0Var);
    }

    public static /* synthetic */ Object getTvShowAgeRating$default(TmdbUtils tmdbUtils, String str, Integer num, String str2, qj0 qj0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            num = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        return tmdbUtils.getTvShowAgeRating(str, num, str2, qj0Var);
    }

    public static /* synthetic */ Object getTvShowAgeRatingById$default(TmdbUtils tmdbUtils, int i, String str, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return tmdbUtils.getTvShowAgeRatingById(i, str, qj0Var);
    }

    public static /* synthetic */ Object getTvShowById$default(TmdbUtils tmdbUtils, int i, String str, qj0 qj0Var, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return tmdbUtils.getTvShowById(i, str, qj0Var);
    }

    private final String normalizeTitle(String str) {
        String strNormalize = Normalizer.normalize(str, Normalizer.Form.NFD);
        xv1.e(strNormalize, "normalize(...)");
        Pattern patternCompile = Pattern.compile("\\p{Mn}+");
        xv1.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(strNormalize).replaceAll("");
        xv1.e(strReplaceAll, "replaceAll(...)");
        String lowerCase = strReplaceAll.toLowerCase(Locale.ROOT);
        xv1.e(lowerCase, "toLowerCase(...)");
        String strQ = k24.q(lowerCase, "&", " and ", false);
        Pattern patternCompile2 = Pattern.compile("[^a-z0-9]+");
        xv1.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strQ).replaceAll(" ");
        xv1.e(strReplaceAll2, "replaceAll(...)");
        String string = c24.p0(strReplaceAll2).toString();
        String strReplaceAll3 = t00.y("\\s+", "compile(...)", string, "input", string).replaceAll(" ");
        xv1.e(strReplaceAll3, "replaceAll(...)");
        return strReplaceAll3;
    }

    private final double overlapScore(String str, String str2) {
        List listA0 = c24.a0(str, new String[]{" "}, 0, 6);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA0) {
            if (!c24.J((String) obj)) {
                arrayList.add(obj);
            }
        }
        Set setB0 = ic0.B0(arrayList);
        List listA1 = c24.a0(str2, new String[]{" "}, 0, 6);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listA1) {
            if (!c24.J((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        Set setB1 = ic0.B0(arrayList2);
        if (setB0.isEmpty() || setB1.isEmpty()) {
            return 0.0d;
        }
        return ((double) ic0.X(setB0, setB1).size()) / ((double) Math.max(setB0.size(), setB1.size()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:111:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:123:0x020a  */
    /* JADX WARN: Code duplicated, block: B:125:0x0210 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:138:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01cb, code lost:
    
        if (r14.equals("C") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01e6, code lost:
    
        if (r14.equals("MATURE") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0211, code lost:
    
        return 18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00cf, code lost:
    
        if (r14.equals("TV-Y7-FV") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00e3, code lost:
    
        if (r14.equals("TV-Y7") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e7, code lost:
    
        return 7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f8, code lost:
    
        if (r14.equals("TV-MA") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0168, code lost:
    
        if (r14.equals("RX") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0182, code lost:
    
        if (r14.equals("MA") == false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0195, code lost:
    
        if (r14.equals("X") == false) goto L111;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Integer parseAgeRating(java.lang.String r14) {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.TmdbUtils.parseAgeRating(java.lang.String):java.lang.Integer");
    }

    private final int scoreCandidate(List<String> list, String str, Integer num, Integer num2) {
        int i;
        Integer numValueOf;
        int i2;
        Integer num3;
        int i3;
        Integer numValueOf2;
        int i4;
        List<String> listBuildTitleVariants = buildTitleVariants(str);
        ArrayList arrayList = new ArrayList(kc0.B(listBuildTitleVariants, 10));
        Iterator<T> it = listBuildTitleVariants.iterator();
        while (it.hasNext()) {
            arrayList.add(normalizeTitle((String) it.next()));
        }
        ArrayList arrayListS = ic0.S(list);
        ArrayList arrayList2 = new ArrayList(kc0.B(arrayListS, 10));
        int size = arrayListS.size();
        int i5 = 0;
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayListS.get(i6);
            i6++;
            arrayList2.add(normalizeTitle((String) obj));
        }
        Iterator it2 = ic0.O(arrayList2).iterator();
        if (it2.hasNext()) {
            String str2 = (String) it2.next();
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                String str3 = (String) it3.next();
                if (xv1.a(str2, str3)) {
                    i = 120;
                } else if (k24.q(str2, " ", "", false).equals(k24.q(str3, " ", "", false))) {
                    i = 110;
                } else if (k24.u(str2, str3, false) || k24.u(str3, str2, false)) {
                    i = 85;
                } else if (c24.w(str2, str3, false) || c24.w(str3, str2, false)) {
                    i = 70;
                } else {
                    i = INSTANCE.overlapScore(str2, str3) >= 0.8d ? 55 : 0;
                }
                numValueOf = Integer.valueOf(i);
                while (it3.hasNext()) {
                    String str4 = (String) it3.next();
                    if (xv1.a(str2, str4)) {
                        i2 = 120;
                    } else if (k24.q(str2, " ", "", false).equals(k24.q(str4, " ", "", false))) {
                        i2 = 110;
                    } else if (k24.u(str2, str4, false) || k24.u(str4, str2, false)) {
                        i2 = 85;
                    } else if (c24.w(str2, str4, false) || c24.w(str4, str2, false)) {
                        i2 = 70;
                    } else {
                        i2 = INSTANCE.overlapScore(str2, str4) >= 0.8d ? 55 : 0;
                    }
                    Integer numValueOf3 = Integer.valueOf(i2);
                    if (numValueOf.compareTo(numValueOf3) < 0) {
                        numValueOf = numValueOf3;
                    }
                }
            } else {
                numValueOf = null;
            }
            Integer numValueOf4 = Integer.valueOf(numValueOf != null ? numValueOf.intValue() : 0);
            while (it2.hasNext()) {
                String str5 = (String) it2.next();
                Iterator it4 = arrayList.iterator();
                if (it4.hasNext()) {
                    String str6 = (String) it4.next();
                    if (xv1.a(str5, str6)) {
                        i3 = 120;
                    } else if (k24.q(str5, " ", "", false).equals(k24.q(str6, " ", "", false))) {
                        i3 = 110;
                    } else if (k24.u(str5, str6, false) || k24.u(str6, str5, false)) {
                        i3 = 85;
                    } else if (c24.w(str5, str6, false) || c24.w(str6, str5, false)) {
                        i3 = 70;
                    } else {
                        i3 = INSTANCE.overlapScore(str5, str6) >= 0.8d ? 55 : 0;
                    }
                    numValueOf2 = Integer.valueOf(i3);
                    while (it4.hasNext()) {
                        String str7 = (String) it4.next();
                        if (xv1.a(str5, str7)) {
                            i4 = 120;
                        } else if (k24.q(str5, " ", "", false).equals(k24.q(str7, " ", "", false))) {
                            i4 = 110;
                        } else if (k24.u(str5, str7, false) || k24.u(str7, str5, false)) {
                            i4 = 85;
                        } else if (c24.w(str5, str7, false) || c24.w(str7, str5, false)) {
                            i4 = 70;
                        } else {
                            i4 = INSTANCE.overlapScore(str5, str7) >= 0.8d ? 55 : 0;
                        }
                        Integer numValueOf5 = Integer.valueOf(i4);
                        if (numValueOf2.compareTo(numValueOf5) < 0) {
                            numValueOf2 = numValueOf5;
                        }
                    }
                } else {
                    numValueOf2 = null;
                }
                Integer numValueOf6 = Integer.valueOf(numValueOf2 != null ? numValueOf2.intValue() : 0);
                if (numValueOf4.compareTo(numValueOf6) < 0) {
                    numValueOf4 = numValueOf6;
                }
            }
            num3 = numValueOf4;
        } else {
            num3 = null;
        }
        int iIntValue = num3 != null ? num3.intValue() : 0;
        if (num != null && num2 != null) {
            if (num.equals(num2)) {
                i5 = 20;
            } else {
                i5 = Math.max(num.intValue(), num2.intValue()) - Math.min(num.intValue(), num2.intValue()) == 1 ? 5 : -25;
            }
        }
        return iIntValue + i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:18:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00b4 -> B:24:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object searchMovieCandidates(java.lang.String r17, java.lang.String r18, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.utils.TMDb3.Movie>> r19) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.TmdbUtils.searchMovieCandidates(java.lang.String, java.lang.String, qj0):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x0076  */
    /* JADX WARN: Code duplicated, block: B:20:0x0091  */
    /* JADX WARN: Code duplicated, block: B:22:0x00b3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0076 -> B:18:0x008b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x00b4 -> B:24:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: StackOverflowError in pass: RegionMakerVisitor
        java.lang.StackOverflowError
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:731)
        	at jadx.core.utils.BlockUtils.traverseSuccessorsUntil(BlockUtils.java:749)
        */
    public final java.lang.Object searchTvCandidates(java.lang.String r17, java.lang.String r18, defpackage.qj0<? super java.util.List<com.streamflixreborn.streamflix.utils.TMDb3.Tv>> r19) {
        /*
            Method dump skipped, instruction units count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.TmdbUtils.searchTvCandidates(java.lang.String, java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object getEpisodesBySeason(String str, int i, String str2, qj0<? super List<Episode>> qj0Var) {
        C04771 c04771;
        if (qj0Var instanceof C04771) {
            c04771 = (C04771) qj0Var;
            int i2 = c04771.label;
            if ((i2 & UNKNOWN_AGE_RATING) != 0) {
                c04771.label = i2 - UNKNOWN_AGE_RATING;
            } else {
                c04771 = new C04771(qj0Var);
            }
        } else {
            c04771 = new C04771(qj0Var);
        }
        C04771 c04772 = c04771;
        Object objDetails$default = c04772.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04772.label;
        j21 j21Var = j21.R;
        try {
            if (i3 == 0) {
                o56.d(objDetails$default);
                if (!UserPreferences.INSTANCE.getEnableTmdb()) {
                    return j21Var;
                }
                TMDb3.TvSeasons tvSeasons = TMDb3.TvSeasons.INSTANCE;
                int i4 = Integer.parseInt(str);
                c04772.label = 1;
                objDetails$default = TMDb3.TvSeasons.details$default(tvSeasons, i4, i, null, str2, c04772, 4, null);
                if (objDetails$default == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objDetails$default);
            }
            List<TMDb3.Episode> episodes = ((TMDb3.Season.Detail) objDetails$default).getEpisodes();
            if (episodes != null) {
                ArrayList arrayList = new ArrayList(kc0.B(episodes, 10));
                for (TMDb3.Episode episode : episodes) {
                    String strValueOf = String.valueOf(episode.getId());
                    int episodeNumber = episode.getEpisodeNumber();
                    String name = episode.getName();
                    if (name == null) {
                        name = "";
                    }
                    String str3 = name;
                    String airDate = episode.getAirDate();
                    String stillPath = episode.getStillPath();
                    arrayList.add(new Episode(strValueOf, episodeNumber, str3, airDate, stillPath != null ? TMDb3.INSTANCE.getW500(stillPath) : null, episode.getOverview(), null, null, 192, null));
                }
                return arrayList;
            }
        } catch (Exception unused) {
        }
        return j21Var;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        if (r2 == r4) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getMovie(java.lang.String r33, java.lang.Integer r34, java.lang.String r35, defpackage.qj0<? super com.streamflixreborn.streamflix.models.Movie> r36) {
        /*
            Method dump skipped, instruction units count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.TmdbUtils.getMovie(java.lang.String, java.lang.Integer, java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMovieAgeRating(String str, Integer num, String str2, qj0<? super Integer> qj0Var) {
        C04791 c04791;
        TmdbUtils tmdbUtils;
        String str3;
        TmdbUtils tmdbUtils2;
        String str4;
        TmdbUtils tmdbUtils3;
        Integer numDecodeAgeRatingCacheValue;
        Object objA;
        if (qj0Var instanceof C04791) {
            c04791 = (C04791) qj0Var;
            int i = c04791.label;
            if ((i & UNKNOWN_AGE_RATING) != 0) {
                c04791.label = i - UNKNOWN_AGE_RATING;
            } else {
                c04791 = new C04791(qj0Var);
            }
        } else {
            c04791 = new C04791(qj0Var);
        }
        Object movieAgeRatingById = c04791.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04791.label;
        if (i2 == 0) {
            o56.d(movieAgeRatingById);
            if (UserPreferences.INSTANCE.getEnableTmdb()) {
                if (num == null) {
                    num = extractYear(str);
                }
                String strBuildLookupCacheKey = buildLookupCacheKey("movie", str, num, str2);
                ConcurrentHashMap<String, Integer> concurrentHashMap = movieAgeCache;
                Integer num2 = concurrentHashMap.get(strBuildLookupCacheKey);
                if (num2 != null && (numDecodeAgeRatingCacheValue = decodeAgeRatingCacheValue(num2.intValue())) != null) {
                    return new Integer(numDecodeAgeRatingCacheValue.intValue());
                }
                if (!concurrentHashMap.containsKey(strBuildLookupCacheKey)) {
                    try {
                        c04791.L$0 = this;
                        c04791.L$1 = str2;
                        c04791.L$2 = strBuildLookupCacheKey;
                        c04791.L$3 = this;
                        c04791.label = 1;
                        Object objFindBestMovieMatch = findBestMovieMatch(str, num, str2, c04791);
                        if (objFindBestMovieMatch != tk0Var) {
                            tmdbUtils2 = this;
                            str4 = strBuildLookupCacheKey;
                            movieAgeRatingById = objFindBestMovieMatch;
                            tmdbUtils3 = tmdbUtils2;
                        }
                        return tk0Var;
                    } catch (Throwable th) {
                        th = th;
                        tmdbUtils = this;
                        str3 = strBuildLookupCacheKey;
                        objA = o56.a(th);
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c04791.L$1;
            tmdbUtils = (TmdbUtils) c04791.L$0;
            try {
                o56.d(movieAgeRatingById);
                objA = (Integer) movieAgeRatingById;
            } catch (Throwable th2) {
                th = th2;
                objA = o56.a(th);
            }
            tmdbUtils2 = tmdbUtils;
            str4 = str3;
            Integer num3 = (Integer) (objA instanceof dm3 ? null : objA);
            movieAgeCache.put(str4, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num3)));
            return num3;
        }
        tmdbUtils3 = (TmdbUtils) c04791.L$3;
        str4 = (String) c04791.L$2;
        str2 = (String) c04791.L$1;
        tmdbUtils2 = (TmdbUtils) c04791.L$0;
        try {
            o56.d(movieAgeRatingById);
        } catch (Throwable th3) {
            th = th3;
            str3 = str4;
            tmdbUtils = tmdbUtils2;
            objA = o56.a(th);
        }
        TMDb3.Movie movie = (TMDb3.Movie) movieAgeRatingById;
        if (movie != null) {
            int id = movie.getId();
            c04791.L$0 = tmdbUtils2;
            c04791.L$1 = str4;
            c04791.L$2 = null;
            c04791.L$3 = null;
            c04791.label = 2;
            movieAgeRatingById = tmdbUtils3.getMovieAgeRatingById(id, str2, c04791);
            if (movieAgeRatingById != tk0Var) {
                str3 = str4;
                tmdbUtils = tmdbUtils2;
                objA = (Integer) movieAgeRatingById;
                tmdbUtils2 = tmdbUtils;
                str4 = str3;
            }
            return tk0Var;
        }
        objA = null;
        Integer num4 = (Integer) (objA instanceof dm3 ? null : objA);
        movieAgeCache.put(str4, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num4)));
        return num4;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getMovieAgeRatingById(int i, String str, qj0<? super Integer> qj0Var) {
        C04801 c04801;
        String str2;
        TmdbUtils tmdbUtils;
        String str3;
        TmdbUtils tmdbUtils2;
        Object obj;
        TmdbUtils tmdbUtils3;
        Integer numDecodeAgeRatingCacheValue;
        Object objA;
        if (qj0Var instanceof C04801) {
            c04801 = (C04801) qj0Var;
            int i2 = c04801.label;
            if ((i2 & UNKNOWN_AGE_RATING) != 0) {
                c04801.label = i2 - UNKNOWN_AGE_RATING;
            } else {
                c04801 = new C04801(qj0Var);
            }
        } else {
            c04801 = new C04801(qj0Var);
        }
        Object obj2 = c04801.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04801.label;
        if (i3 == 0) {
            o56.d(obj2);
            if (UserPreferences.INSTANCE.getEnableTmdb()) {
                str2 = "movie-id|" + i + "|" + (str == null ? "" : str);
                ConcurrentHashMap<String, Integer> concurrentHashMap = movieAgeCache;
                Integer num = concurrentHashMap.get(str2);
                if (num != null && (numDecodeAgeRatingCacheValue = decodeAgeRatingCacheValue(num.intValue())) != null) {
                    return new Integer(numDecodeAgeRatingCacheValue.intValue());
                }
                if (!concurrentHashMap.containsKey(str2)) {
                    try {
                        TMDb3.Movies movies = TMDb3.Movies.INSTANCE;
                        List<? extends TMDb3.Params.AppendToResponse.Movie> listP = v66.p(TMDb3.Params.AppendToResponse.Movie.RELEASES_DATES);
                        c04801.L$0 = this;
                        c04801.L$1 = str;
                        c04801.L$2 = str2;
                        c04801.L$3 = this;
                        c04801.label = 1;
                        Object objDetails = movies.details(i, listP, str, c04801);
                        if (objDetails == tk0Var) {
                            return tk0Var;
                        }
                        tmdbUtils2 = this;
                        obj = objDetails;
                        tmdbUtils3 = tmdbUtils2;
                        objA = tmdbUtils3.extractMovieAgeRating((TMDb3.Movie.Detail) obj, str);
                    } catch (Throwable th) {
                        th = th;
                        tmdbUtils = this;
                        str3 = str2;
                        objA = o56.a(th);
                        str2 = str3;
                        tmdbUtils2 = tmdbUtils;
                        Integer num2 = (Integer) (objA instanceof dm3 ? null : objA);
                        movieAgeCache.put(str2, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num2)));
                        return num2;
                    }
                }
            }
            return null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        tmdbUtils3 = (TmdbUtils) c04801.L$3;
        str3 = (String) c04801.L$2;
        String str4 = (String) c04801.L$1;
        tmdbUtils = (TmdbUtils) c04801.L$0;
        try {
            o56.d(obj2);
            str2 = str3;
            str = str4;
            tmdbUtils2 = tmdbUtils;
            obj = obj2;
            try {
                objA = tmdbUtils3.extractMovieAgeRating((TMDb3.Movie.Detail) obj, str);
            } catch (Throwable th2) {
                th = th2;
                str3 = str2;
                tmdbUtils = tmdbUtils2;
                objA = o56.a(th);
                str2 = str3;
                tmdbUtils2 = tmdbUtils;
            }
        } catch (Throwable th3) {
            th = th3;
            objA = o56.a(th);
            str2 = str3;
            tmdbUtils2 = tmdbUtils;
            Integer num3 = (Integer) (objA instanceof dm3 ? null : objA);
            movieAgeCache.put(str2, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num3)));
            return num3;
        }
        Integer num4 = (Integer) (objA instanceof dm3 ? null : objA);
        movieAgeCache.put(str2, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num4)));
        return num4;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getMovieById(int i, String str, qj0<? super Movie> qj0Var) {
        C04811 c04811;
        String str2;
        List arrayList;
        List<TMDb3.Cast> cast;
        List<TMDb3.Video> results;
        Object next;
        if (qj0Var instanceof C04811) {
            c04811 = (C04811) qj0Var;
            int i2 = c04811.label;
            if ((i2 & UNKNOWN_AGE_RATING) != 0) {
                c04811.label = i2 - UNKNOWN_AGE_RATING;
            } else {
                c04811 = new C04811(qj0Var);
            }
        } else {
            c04811 = new C04811(qj0Var);
        }
        Object objDetails = c04811.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04811.label;
        try {
            if (i3 == 0) {
                o56.d(objDetails);
                if (!UserPreferences.INSTANCE.getEnableTmdb()) {
                    return null;
                }
                TMDb3.Movies movies = TMDb3.Movies.INSTANCE;
                List<? extends TMDb3.Params.AppendToResponse.Movie> listV = jc0.v(TMDb3.Params.AppendToResponse.Movie.CREDITS, TMDb3.Params.AppendToResponse.Movie.RECOMMENDATIONS, TMDb3.Params.AppendToResponse.Movie.VIDEOS, TMDb3.Params.AppendToResponse.Movie.EXTERNAL_IDS);
                c04811.label = 1;
                objDetails = movies.details(i, listV, str, c04811);
                if (objDetails == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objDetails);
            }
            TMDb3.Movie.Detail detail = (TMDb3.Movie.Detail) objDetails;
            String strValueOf = String.valueOf(detail.getId());
            String title = detail.getTitle();
            String overview = detail.getOverview();
            String releaseDate = detail.getReleaseDate();
            Integer runtime = detail.getRuntime();
            TMDb3.Result<TMDb3.Video> videos = detail.getVideos();
            if (videos == null || (results = videos.getResults()) == null) {
                str2 = null;
            } else {
                Iterator it = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.utils.TmdbUtils$getMovieById$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String publishedAt = ((TMDb3.Video) t).getPublishedAt();
                        if (publishedAt == null) {
                            publishedAt = "";
                        }
                        String publishedAt2 = ((TMDb3.Video) t2).getPublishedAt();
                        return d76.b(publishedAt, publishedAt2 != null ? publishedAt2 : "");
                    }
                }, results).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((TMDb3.Video) next).getSite() != TMDb3.Video.VideoSite.YOUTUBE);
                TMDb3.Video video = (TMDb3.Video) next;
                if (video != null) {
                    str2 = "https://www.youtube.com/watch?v=" + video.getKey();
                } else {
                    str2 = null;
                }
            }
            Double d = new Double(detail.getVoteAverage());
            String posterPath = detail.getPosterPath();
            String original = posterPath != null ? TMDb3.INSTANCE.getOriginal(posterPath) : null;
            String backdropPath = detail.getBackdropPath();
            String original2 = backdropPath != null ? TMDb3.INSTANCE.getOriginal(backdropPath) : null;
            TMDb3.ExternalIds externalIds = detail.getExternalIds();
            String imdbId = externalIds != null ? externalIds.getImdbId() : null;
            List<TMDb3.Genre> genres = detail.getGenres();
            ArrayList arrayList2 = new ArrayList(kc0.B(genres, 10));
            for (TMDb3.Genre genre : genres) {
                arrayList2.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
            }
            TMDb3.Credits credits = detail.getCredits();
            if (credits == null || (cast = credits.getCast()) == null) {
                arrayList = j21.R;
            } else {
                arrayList = new ArrayList(kc0.B(cast, 10));
                for (TMDb3.Cast cast2 : cast) {
                    String strValueOf2 = String.valueOf(cast2.getId());
                    String name = cast2.getName();
                    String profilePath = cast2.getProfilePath();
                    arrayList.add(new People(strValueOf2, name, profilePath != null ? TMDb3.INSTANCE.getW500(profilePath) : null, null, null, null, null, null, 248, null));
                }
            }
            return new Movie(strValueOf, title, overview, releaseDate, runtime, str2, null, d, original, original2, imdbId, null, arrayList2, null, arrayList, null, false, 108608, null);
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0086, code lost:
    
        if (r2 == r4) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object getTvShow(java.lang.String r33, java.lang.Integer r34, java.lang.String r35, defpackage.qj0<? super com.streamflixreborn.streamflix.models.TvShow> r36) {
        /*
            Method dump skipped, instruction units count: 581
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.streamflixreborn.streamflix.utils.TmdbUtils.getTvShow(java.lang.String, java.lang.Integer, java.lang.String, qj0):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getTvShowAgeRating(String str, Integer num, String str2, qj0<? super Integer> qj0Var) {
        C04831 c04831;
        TmdbUtils tmdbUtils;
        String str3;
        TmdbUtils tmdbUtils2;
        String str4;
        TmdbUtils tmdbUtils3;
        Integer numDecodeAgeRatingCacheValue;
        Object objA;
        if (qj0Var instanceof C04831) {
            c04831 = (C04831) qj0Var;
            int i = c04831.label;
            if ((i & UNKNOWN_AGE_RATING) != 0) {
                c04831.label = i - UNKNOWN_AGE_RATING;
            } else {
                c04831 = new C04831(qj0Var);
            }
        } else {
            c04831 = new C04831(qj0Var);
        }
        Object tvShowAgeRatingById = c04831.result;
        tk0 tk0Var = tk0.R;
        int i2 = c04831.label;
        if (i2 == 0) {
            o56.d(tvShowAgeRatingById);
            if (UserPreferences.INSTANCE.getEnableTmdb()) {
                if (num == null) {
                    num = extractYear(str);
                }
                String strBuildLookupCacheKey = buildLookupCacheKey("tv", str, num, str2);
                ConcurrentHashMap<String, Integer> concurrentHashMap = tvAgeCache;
                Integer num2 = concurrentHashMap.get(strBuildLookupCacheKey);
                if (num2 != null && (numDecodeAgeRatingCacheValue = decodeAgeRatingCacheValue(num2.intValue())) != null) {
                    return new Integer(numDecodeAgeRatingCacheValue.intValue());
                }
                if (!concurrentHashMap.containsKey(strBuildLookupCacheKey)) {
                    try {
                        c04831.L$0 = this;
                        c04831.L$1 = str2;
                        c04831.L$2 = strBuildLookupCacheKey;
                        c04831.L$3 = this;
                        c04831.label = 1;
                        Object objFindBestTvMatch = findBestTvMatch(str, num, str2, c04831);
                        if (objFindBestTvMatch != tk0Var) {
                            tmdbUtils2 = this;
                            str4 = strBuildLookupCacheKey;
                            tvShowAgeRatingById = objFindBestTvMatch;
                            tmdbUtils3 = tmdbUtils2;
                        }
                        return tk0Var;
                    } catch (Throwable th) {
                        th = th;
                        tmdbUtils = this;
                        str3 = strBuildLookupCacheKey;
                        objA = o56.a(th);
                    }
                }
            }
            return null;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str3 = (String) c04831.L$1;
            tmdbUtils = (TmdbUtils) c04831.L$0;
            try {
                o56.d(tvShowAgeRatingById);
                objA = (Integer) tvShowAgeRatingById;
            } catch (Throwable th2) {
                th = th2;
                objA = o56.a(th);
            }
            tmdbUtils2 = tmdbUtils;
            str4 = str3;
            Integer num3 = (Integer) (objA instanceof dm3 ? null : objA);
            tvAgeCache.put(str4, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num3)));
            return num3;
        }
        tmdbUtils3 = (TmdbUtils) c04831.L$3;
        str4 = (String) c04831.L$2;
        str2 = (String) c04831.L$1;
        tmdbUtils2 = (TmdbUtils) c04831.L$0;
        try {
            o56.d(tvShowAgeRatingById);
        } catch (Throwable th3) {
            th = th3;
            str3 = str4;
            tmdbUtils = tmdbUtils2;
            objA = o56.a(th);
        }
        TMDb3.Tv tv = (TMDb3.Tv) tvShowAgeRatingById;
        if (tv != null) {
            int id = tv.getId();
            c04831.L$0 = tmdbUtils2;
            c04831.L$1 = str4;
            c04831.L$2 = null;
            c04831.L$3 = null;
            c04831.label = 2;
            tvShowAgeRatingById = tmdbUtils3.getTvShowAgeRatingById(id, str2, c04831);
            if (tvShowAgeRatingById != tk0Var) {
                str3 = str4;
                tmdbUtils = tmdbUtils2;
                objA = (Integer) tvShowAgeRatingById;
                tmdbUtils2 = tmdbUtils;
                str4 = str3;
            }
            return tk0Var;
        }
        objA = null;
        Integer num4 = (Integer) (objA instanceof dm3 ? null : objA);
        tvAgeCache.put(str4, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num4)));
        return num4;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getTvShowAgeRatingById(int i, String str, qj0<? super Integer> qj0Var) {
        C04841 c04841;
        String str2;
        TmdbUtils tmdbUtils;
        String str3;
        TmdbUtils tmdbUtils2;
        Object obj;
        TmdbUtils tmdbUtils3;
        Integer numDecodeAgeRatingCacheValue;
        Object objA;
        if (qj0Var instanceof C04841) {
            c04841 = (C04841) qj0Var;
            int i2 = c04841.label;
            if ((i2 & UNKNOWN_AGE_RATING) != 0) {
                c04841.label = i2 - UNKNOWN_AGE_RATING;
            } else {
                c04841 = new C04841(qj0Var);
            }
        } else {
            c04841 = new C04841(qj0Var);
        }
        Object obj2 = c04841.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04841.label;
        if (i3 == 0) {
            o56.d(obj2);
            if (UserPreferences.INSTANCE.getEnableTmdb()) {
                str2 = "tv-id|" + i + "|" + (str == null ? "" : str);
                ConcurrentHashMap<String, Integer> concurrentHashMap = tvAgeCache;
                Integer num = concurrentHashMap.get(str2);
                if (num != null && (numDecodeAgeRatingCacheValue = decodeAgeRatingCacheValue(num.intValue())) != null) {
                    return new Integer(numDecodeAgeRatingCacheValue.intValue());
                }
                if (!concurrentHashMap.containsKey(str2)) {
                    try {
                        TMDb3.TvSeries tvSeries = TMDb3.TvSeries.INSTANCE;
                        List<? extends TMDb3.Params.AppendToResponse.Tv> listP = v66.p(TMDb3.Params.AppendToResponse.Tv.CONTENT_RATING);
                        c04841.L$0 = this;
                        c04841.L$1 = str;
                        c04841.L$2 = str2;
                        c04841.L$3 = this;
                        c04841.label = 1;
                        Object objDetails = tvSeries.details(i, listP, str, c04841);
                        if (objDetails == tk0Var) {
                            return tk0Var;
                        }
                        tmdbUtils2 = this;
                        obj = objDetails;
                        tmdbUtils3 = tmdbUtils2;
                        objA = tmdbUtils3.extractTvShowAgeRating((TMDb3.Tv.Detail) obj, str);
                    } catch (Throwable th) {
                        th = th;
                        tmdbUtils = this;
                        str3 = str2;
                        objA = o56.a(th);
                        str2 = str3;
                        tmdbUtils2 = tmdbUtils;
                        Integer num2 = (Integer) (objA instanceof dm3 ? null : objA);
                        tvAgeCache.put(str2, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num2)));
                        return num2;
                    }
                }
            }
            return null;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        tmdbUtils3 = (TmdbUtils) c04841.L$3;
        str3 = (String) c04841.L$2;
        String str4 = (String) c04841.L$1;
        tmdbUtils = (TmdbUtils) c04841.L$0;
        try {
            o56.d(obj2);
            str2 = str3;
            str = str4;
            tmdbUtils2 = tmdbUtils;
            obj = obj2;
            try {
                objA = tmdbUtils3.extractTvShowAgeRating((TMDb3.Tv.Detail) obj, str);
            } catch (Throwable th2) {
                th = th2;
                str3 = str2;
                tmdbUtils = tmdbUtils2;
                objA = o56.a(th);
                str2 = str3;
                tmdbUtils2 = tmdbUtils;
            }
        } catch (Throwable th3) {
            th = th3;
            objA = o56.a(th);
            str2 = str3;
            tmdbUtils2 = tmdbUtils;
            Integer num3 = (Integer) (objA instanceof dm3 ? null : objA);
            tvAgeCache.put(str2, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num3)));
            return num3;
        }
        Integer num4 = (Integer) (objA instanceof dm3 ? null : objA);
        tvAgeCache.put(str2, new Integer(tmdbUtils2.encodeAgeRatingCacheValue(num4)));
        return num4;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object getTvShowById(int i, String str, qj0<? super TvShow> qj0Var) {
        C04851 c04851;
        String str2;
        List arrayList;
        List<TMDb3.Cast> cast;
        List<TMDb3.Video> results;
        Object next;
        if (qj0Var instanceof C04851) {
            c04851 = (C04851) qj0Var;
            int i2 = c04851.label;
            if ((i2 & UNKNOWN_AGE_RATING) != 0) {
                c04851.label = i2 - UNKNOWN_AGE_RATING;
            } else {
                c04851 = new C04851(qj0Var);
            }
        } else {
            c04851 = new C04851(qj0Var);
        }
        Object objDetails = c04851.result;
        tk0 tk0Var = tk0.R;
        int i3 = c04851.label;
        try {
            if (i3 == 0) {
                o56.d(objDetails);
                if (!UserPreferences.INSTANCE.getEnableTmdb()) {
                    return null;
                }
                TMDb3.TvSeries tvSeries = TMDb3.TvSeries.INSTANCE;
                List<? extends TMDb3.Params.AppendToResponse.Tv> listV = jc0.v(TMDb3.Params.AppendToResponse.Tv.CREDITS, TMDb3.Params.AppendToResponse.Tv.RECOMMENDATIONS, TMDb3.Params.AppendToResponse.Tv.VIDEOS, TMDb3.Params.AppendToResponse.Tv.EXTERNAL_IDS);
                c04851.label = 1;
                objDetails = tvSeries.details(i, listV, str, c04851);
                if (objDetails == tk0Var) {
                    return tk0Var;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                o56.d(objDetails);
            }
            TMDb3.Tv.Detail detail = (TMDb3.Tv.Detail) objDetails;
            String strValueOf = String.valueOf(detail.getId());
            String name = detail.getName();
            String overview = detail.getOverview();
            String firstAirDate = detail.getFirstAirDate();
            TMDb3.Result<TMDb3.Video> videos = detail.getVideos();
            if (videos == null || (results = videos.getResults()) == null) {
                str2 = null;
            } else {
                Iterator it = ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.utils.TmdbUtils$getTvShowById$$inlined$sortedBy$1
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.util.Comparator
                    public final int compare(T t, T t2) {
                        String publishedAt = ((TMDb3.Video) t).getPublishedAt();
                        if (publishedAt == null) {
                            publishedAt = "";
                        }
                        String publishedAt2 = ((TMDb3.Video) t2).getPublishedAt();
                        return d76.b(publishedAt, publishedAt2 != null ? publishedAt2 : "");
                    }
                }, results).iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (((TMDb3.Video) next).getSite() != TMDb3.Video.VideoSite.YOUTUBE);
                TMDb3.Video video = (TMDb3.Video) next;
                if (video != null) {
                    str2 = "https://www.youtube.com/watch?v=" + video.getKey();
                } else {
                    str2 = null;
                }
            }
            Double d = new Double(detail.getVoteAverage());
            String posterPath = detail.getPosterPath();
            String original = posterPath != null ? TMDb3.INSTANCE.getOriginal(posterPath) : null;
            String backdropPath = detail.getBackdropPath();
            String original2 = backdropPath != null ? TMDb3.INSTANCE.getOriginal(backdropPath) : null;
            TMDb3.ExternalIds externalIds = detail.getExternalIds();
            String imdbId = externalIds != null ? externalIds.getImdbId() : null;
            List<TMDb3.Season> seasons = detail.getSeasons();
            ArrayList arrayList2 = new ArrayList(kc0.B(seasons, 10));
            for (TMDb3.Season season : seasons) {
                String str3 = detail.getId() + "-" + season.getSeasonNumber();
                int seasonNumber = season.getSeasonNumber();
                String name2 = season.getName();
                String posterPath2 = season.getPosterPath();
                arrayList2.add(new Season(str3, seasonNumber, name2, posterPath2 != null ? TMDb3.INSTANCE.getW500(posterPath2) : null, null, null, 48, null));
            }
            List<TMDb3.Genre> genres = detail.getGenres();
            ArrayList arrayList3 = new ArrayList(kc0.B(genres, 10));
            for (TMDb3.Genre genre : genres) {
                arrayList3.add(new Genre(String.valueOf(genre.getId()), genre.getName(), null, 4, null));
            }
            TMDb3.Credits credits = detail.getCredits();
            if (credits == null || (cast = credits.getCast()) == null) {
                arrayList = j21.R;
            } else {
                arrayList = new ArrayList(kc0.B(cast, 10));
                for (TMDb3.Cast cast2 : cast) {
                    String strValueOf2 = String.valueOf(cast2.getId());
                    String name3 = cast2.getName();
                    String profilePath = cast2.getProfilePath();
                    arrayList.add(new People(strValueOf2, name3, profilePath != null ? TMDb3.INSTANCE.getW500(profilePath) : null, null, null, null, null, null, 248, null));
                }
            }
            return new TvShow(strValueOf, name, overview, firstAirDate, null, str2, null, d, original, original2, imdbId, null, arrayList2, arrayList3, null, arrayList, null, false, 215120, null);
        } catch (Exception unused) {
            return null;
        }
    }
}
