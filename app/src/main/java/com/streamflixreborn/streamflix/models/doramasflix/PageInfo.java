package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PageInfo {
    private final Boolean hasNextPage;

    /* JADX WARN: Multi-variable type inference failed */
    public PageInfo() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PageInfo copy$default(PageInfo pageInfo, Boolean bool, int i, Object obj) {
        if ((i & 1) != 0) {
            bool = pageInfo.hasNextPage;
        }
        return pageInfo.copy(bool);
    }

    public final Boolean component1() {
        return this.hasNextPage;
    }

    public final PageInfo copy(Boolean bool) {
        return new PageInfo(bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PageInfo) && xv1.a(this.hasNextPage, ((PageInfo) obj).hasNextPage);
    }

    public final Boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public int hashCode() {
        Boolean bool = this.hasNextPage;
        if (bool == null) {
            return 0;
        }
        return bool.hashCode();
    }

    public String toString() {
        return "PageInfo(hasNextPage=" + this.hasNextPage + ")";
    }

    public PageInfo(Boolean bool) {
        this.hasNextPage = bool;
    }

    public /* synthetic */ PageInfo(Boolean bool, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? Boolean.FALSE : bool);
    }
}
