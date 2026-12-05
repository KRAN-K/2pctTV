package com.streamflixreborn.streamflix.adapters;

import defpackage.h41;
import defpackage.oa6;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class AppAdapter {
    public static final AppAdapter INSTANCE = new AppAdapter();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface Item {
        Type getItemType();

        void setItemType(Type type);
    }

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public enum Type {
        CATEGORY_MOBILE_ITEM,
        CATEGORY_TV_ITEM,
        CATEGORY_MOBILE_SWIPER,
        CATEGORY_TV_SWIPER,
        EPISODE_MOBILE_ITEM,
        EPISODE_TV_ITEM,
        EPISODE_CONTINUE_WATCHING_MOBILE_ITEM,
        EPISODE_CONTINUE_WATCHING_TV_ITEM,
        FOOTER,
        GENRE_GRID_MOBILE_ITEM,
        GENRE_GRID_TV_ITEM,
        HEADER,
        LOADING_ITEM,
        MOVIE_MOBILE_ITEM,
        MOVIE_TV_ITEM,
        MOVIE_CONTINUE_WATCHING_MOBILE_ITEM,
        MOVIE_CONTINUE_WATCHING_TV_ITEM,
        MOVIE_GRID_MOBILE_ITEM,
        MOVIE_GRID_TV_ITEM,
        MOVIE_SWIPER_MOBILE_ITEM,
        MOVIE_MOBILE,
        MOVIE_TV,
        MOVIE_CAST_MOBILE,
        MOVIE_CAST_TV,
        MOVIE_DIRECTORS_MOBILE,
        MOVIE_DIRECTORS_TV,
        TV_SHOW_DIRECTORS_MOBILE,
        TV_SHOW_DIRECTORS_TV,
        MOVIE_RECOMMENDATIONS_MOBILE,
        MOVIE_RECOMMENDATIONS_TV,
        PEOPLE_MOBILE_ITEM,
        PEOPLE_TV_ITEM,
        PROVIDER_MOBILE_ITEM,
        PROVIDER_TV_ITEM,
        SEASON_MOBILE_ITEM,
        SEASON_TV_ITEM,
        TV_SHOW_MOBILE_ITEM,
        TV_SHOW_TV_ITEM,
        TV_SHOW_GRID_MOBILE_ITEM,
        TV_SHOW_GRID_TV_ITEM,
        TV_SHOW_SWIPER_MOBILE_ITEM,
        TV_SHOW_MOBILE,
        TV_SHOW_TV,
        TV_SHOW_SEASONS_MOBILE,
        TV_SHOW_SEASONS_TV,
        TV_SHOW_CAST_MOBILE,
        TV_SHOW_CAST_TV,
        TV_SHOW_RECOMMENDATIONS_MOBILE,
        TV_SHOW_RECOMMENDATIONS_TV;

        private static final /* synthetic */ h41 $ENTRIES = oa6.b(values());

        public static h41 getEntries() {
            return $ENTRIES;
        }
    }

    private AppAdapter() {
    }
}
