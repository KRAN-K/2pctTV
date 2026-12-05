package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Data {
    private final List<Episode> listEpisodes;
    private final List<Season> listSeasons;
    private final Pagination paginationDorama;
    private final Pagination paginationMovie;
    private final List<Show> searchDorama;
    private final List<Show> searchMovie;

    public Data() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Data copy$default(Data data, Pagination pagination, Pagination pagination2, List list, List list2, List list3, List list4, int i, Object obj) {
        if ((i & 1) != 0) {
            pagination = data.paginationDorama;
        }
        if ((i & 2) != 0) {
            pagination2 = data.paginationMovie;
        }
        if ((i & 4) != 0) {
            list = data.searchDorama;
        }
        if ((i & 8) != 0) {
            list2 = data.searchMovie;
        }
        if ((i & 16) != 0) {
            list3 = data.listSeasons;
        }
        if ((i & 32) != 0) {
            list4 = data.listEpisodes;
        }
        List list5 = list3;
        List list6 = list4;
        return data.copy(pagination, pagination2, list, list2, list5, list6);
    }

    public final Pagination component1() {
        return this.paginationDorama;
    }

    public final Pagination component2() {
        return this.paginationMovie;
    }

    public final List<Show> component3() {
        return this.searchDorama;
    }

    public final List<Show> component4() {
        return this.searchMovie;
    }

    public final List<Season> component5() {
        return this.listSeasons;
    }

    public final List<Episode> component6() {
        return this.listEpisodes;
    }

    public final Data copy(Pagination pagination, Pagination pagination2, List<Show> list, List<Show> list2, List<Season> list3, List<Episode> list4) {
        return new Data(pagination, pagination2, list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Data)) {
            return false;
        }
        Data data = (Data) obj;
        return xv1.a(this.paginationDorama, data.paginationDorama) && xv1.a(this.paginationMovie, data.paginationMovie) && xv1.a(this.searchDorama, data.searchDorama) && xv1.a(this.searchMovie, data.searchMovie) && xv1.a(this.listSeasons, data.listSeasons) && xv1.a(this.listEpisodes, data.listEpisodes);
    }

    public final List<Episode> getListEpisodes() {
        return this.listEpisodes;
    }

    public final List<Season> getListSeasons() {
        return this.listSeasons;
    }

    public final Pagination getPaginationDorama() {
        return this.paginationDorama;
    }

    public final Pagination getPaginationMovie() {
        return this.paginationMovie;
    }

    public final List<Show> getSearchDorama() {
        return this.searchDorama;
    }

    public final List<Show> getSearchMovie() {
        return this.searchMovie;
    }

    public int hashCode() {
        Pagination pagination = this.paginationDorama;
        int iHashCode = (pagination == null ? 0 : pagination.hashCode()) * 31;
        Pagination pagination2 = this.paginationMovie;
        int iHashCode2 = (iHashCode + (pagination2 == null ? 0 : pagination2.hashCode())) * 31;
        List<Show> list = this.searchDorama;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<Show> list2 = this.searchMovie;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Season> list3 = this.listSeasons;
        int iHashCode5 = (iHashCode4 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Episode> list4 = this.listEpisodes;
        return iHashCode5 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        return "Data(paginationDorama=" + this.paginationDorama + ", paginationMovie=" + this.paginationMovie + ", searchDorama=" + this.searchDorama + ", searchMovie=" + this.searchMovie + ", listSeasons=" + this.listSeasons + ", listEpisodes=" + this.listEpisodes + ")";
    }

    public Data(Pagination pagination, Pagination pagination2, List<Show> list, List<Show> list2, List<Season> list3, List<Episode> list4) {
        this.paginationDorama = pagination;
        this.paginationMovie = pagination2;
        this.searchDorama = list;
        this.searchMovie = list2;
        this.listSeasons = list3;
        this.listEpisodes = list4;
    }

    public /* synthetic */ Data(Pagination pagination, Pagination pagination2, List list, List list2, List list3, List list4, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : pagination, (i & 2) != 0 ? null : pagination2, (i & 4) != 0 ? null : list, (i & 8) != 0 ? null : list2, (i & 16) != 0 ? null : list3, (i & 32) != 0 ? null : list4);
    }
}
