package com.streamflixreborn.streamflix.models;

import com.google.mlkit.nl.translate.TranslateLanguage;
import com.streamflixreborn.streamflix.adapters.AppAdapter;
import com.streamflixreborn.streamflix.utils.ExtensionsKt;
import defpackage.cd2;
import defpackage.j21;
import defpackage.sc0;
import defpackage.tp0;
import defpackage.xv1;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class People implements AppAdapter.Item {
    private final String biography;
    private final Calendar birthday;
    private final Calendar deathday;
    private final List<Show> filmography;
    private final String id;
    private final String image;
    public AppAdapter.Type itemType;
    private final String name;
    private final String placeOfBirth;

    /* JADX WARN: Multi-variable type inference failed */
    public People(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<? extends Show> list) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        xv1.f(list, "filmography");
        this.id = str;
        this.name = str2;
        this.image = str3;
        this.biography = str4;
        this.placeOfBirth = str5;
        this.filmography = list;
        this.birthday = str6 != null ? ExtensionsKt.toCalendar(str6) : null;
        this.deathday = str7 != null ? ExtensionsKt.toCalendar(str7) : null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ People copy$default(People people, String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = people.id;
        }
        if ((i & 2) != 0) {
            str2 = people.name;
        }
        if ((i & 4) != 0) {
            str3 = people.image;
        }
        if ((i & 8) != 0) {
            str4 = people.biography;
        }
        if ((i & 16) != 0) {
            str5 = people.placeOfBirth;
        }
        if ((i & 32) != 0) {
            Calendar calendar = people.birthday;
            str6 = calendar != null ? ExtensionsKt.format(calendar, "yyyy-MM-dd") : null;
        }
        if ((i & 64) != 0) {
            Calendar calendar2 = people.deathday;
            str7 = calendar2 != null ? ExtensionsKt.format(calendar2, "yyyy-MM-dd") : null;
        }
        if ((i & 128) != 0) {
            list = people.filmography;
        }
        String str8 = str7;
        List list2 = list;
        return people.copy(str, str2, str3, str4, str5, str6, str8, list2);
    }

    public final People copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, List<? extends Show> list) {
        xv1.f(str, TranslateLanguage.INDONESIAN);
        xv1.f(str2, "name");
        xv1.f(list, "filmography");
        return new People(str, str2, str3, str4, str5, str6, str7, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!People.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        xv1.d(obj, "null cannot be cast to non-null type com.streamflixreborn.streamflix.models.People");
        People people = (People) obj;
        return xv1.a(this.id, people.id) && xv1.a(this.name, people.name) && xv1.a(this.image, people.image) && xv1.a(this.biography, people.biography) && xv1.a(this.placeOfBirth, people.placeOfBirth) && xv1.a(this.birthday, people.birthday) && xv1.a(this.deathday, people.deathday) && xv1.a(this.filmography, people.filmography) && this.itemType != null && people.itemType != null && getItemType() == people.getItemType();
    }

    public final String getBiography() {
        return this.biography;
    }

    public final Calendar getBirthday() {
        return this.birthday;
    }

    public final Calendar getDeathday() {
        return this.deathday;
    }

    public final List<Show> getFilmography() {
        return this.filmography;
    }

    public final String getId() {
        return this.id;
    }

    public final String getImage() {
        return this.image;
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

    public final String getPlaceOfBirth() {
        return this.placeOfBirth;
    }

    public int hashCode() {
        int iC = sc0.c(this.id.hashCode() * 31, 31, this.name);
        String str = this.image;
        int iHashCode = (iC + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.biography;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.placeOfBirth;
        int iHashCode3 = (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31;
        Calendar calendar = this.birthday;
        int iHashCode4 = (iHashCode3 + (calendar != null ? calendar.hashCode() : 0)) * 31;
        Calendar calendar2 = this.deathday;
        return cd2.i(this.filmography, (iHashCode4 + (calendar2 != null ? calendar2.hashCode() : 0)) * 31, 31) + (this.itemType != null ? getItemType().hashCode() : 0);
    }

    @Override // com.streamflixreborn.streamflix.adapters.AppAdapter.Item
    public void setItemType(AppAdapter.Type type) {
        xv1.f(type, "<set-?>");
        this.itemType = type;
    }

    public /* synthetic */ People(String str, String str2, String str3, String str4, String str5, String str6, String str7, List list, int i, tp0 tp0Var) {
        this(str, str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, (i & 128) != 0 ? j21.R : list);
    }
}
