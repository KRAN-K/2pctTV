package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.j21;
import defpackage.tp0;
import defpackage.xv1;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Pagination {
    private final List<Show> items;
    private final PageInfo pageInfo;

    /* JADX WARN: Multi-variable type inference failed */
    public Pagination() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Pagination copy$default(Pagination pagination, List list, PageInfo pageInfo, int i, Object obj) {
        if ((i & 1) != 0) {
            list = pagination.items;
        }
        if ((i & 2) != 0) {
            pageInfo = pagination.pageInfo;
        }
        return pagination.copy(list, pageInfo);
    }

    public final List<Show> component1() {
        return this.items;
    }

    public final PageInfo component2() {
        return this.pageInfo;
    }

    public final Pagination copy(List<Show> list, PageInfo pageInfo) {
        xv1.f(list, "items");
        return new Pagination(list, pageInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Pagination)) {
            return false;
        }
        Pagination pagination = (Pagination) obj;
        return xv1.a(this.items, pagination.items) && xv1.a(this.pageInfo, pagination.pageInfo);
    }

    public final List<Show> getItems() {
        return this.items;
    }

    public final PageInfo getPageInfo() {
        return this.pageInfo;
    }

    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        PageInfo pageInfo = this.pageInfo;
        return iHashCode + (pageInfo == null ? 0 : pageInfo.hashCode());
    }

    public String toString() {
        return "Pagination(items=" + this.items + ", pageInfo=" + this.pageInfo + ")";
    }

    public Pagination(List<Show> list, PageInfo pageInfo) {
        xv1.f(list, "items");
        this.items = list;
        this.pageInfo = pageInfo;
    }

    public /* synthetic */ Pagination(List list, PageInfo pageInfo, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? j21.R : list, (i & 2) != 0 ? null : pageInfo);
    }
}
