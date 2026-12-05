package com.streamflixreborn.streamflix.models;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import defpackage.cd2;
import defpackage.j21;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Genre implements AppAdapter.Item {
    private final String id;
    public AppAdapter.Type itemType;
    private final String name;
    private final List<Show> shows;

    /* JADX WARN: Multi-variable type inference failed */
    public Genre(String str, String str2, List<? extends Show> list) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        xv1.f(list, "shows");
        this.id = str;
        this.name = str2;
        this.shows = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Genre copy$default(Genre genre, String str, String str2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = genre.id;
        }
        if ((i & 2) != 0) {
            str2 = genre.name;
        }
        if ((i & 4) != 0) {
            list = genre.shows;
        }
        return genre.copy(str, str2, list);
    }

    public final Genre copy(String str, String str2, List<? extends Show> list) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        xv1.f(list, "shows");
        return new Genre(str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Genre.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.Genre");
        Genre genre = (Genre) obj;
        return xv1.a(this.id, genre.id) && xv1.a(this.name, genre.name) && xv1.a(this.shows, genre.shows) && this.itemType != null && genre.itemType != null && getItemType() == genre.getItemType();
    }

    public final String getId() {
        return this.id;
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public AppAdapter.Type getItemType() {
        AppAdapter.Type type = this.itemType;
        if (type != null) {
            return type;
        }
        xv1.q("itemType");
        throw null;
    }

    public final String getName() {
        return this.name;
    }

    public final List<Show> getShows() {
        return this.shows;
    }

    public int hashCode() {
        return cd2.i(this.shows, sc0.c(this.id.hashCode() * 31, 31, this.name), 31) + (this.itemType != null ? getItemType().hashCode() : 0);
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public void setItemType(AppAdapter.Type type) {
        xv1.f(type, "<set-?>");
        this.itemType = type;
    }

    public /* synthetic */ Genre(String str, String str2, List list, int i, tp0 tp0Var) {
        this(str, str2, (i & 4) != 0 ? j21.R : list);
    }
}
