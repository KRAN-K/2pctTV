package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.cd2;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PagePropsToken {
    private final String token;

    /* JADX WARN: Multi-variable type inference failed */
    public PagePropsToken() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PagePropsToken copy$default(PagePropsToken pagePropsToken, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = pagePropsToken.token;
        }
        return pagePropsToken.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    public final PagePropsToken copy(String str) {
        return new PagePropsToken(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PagePropsToken) && xv1.a(this.token, ((PagePropsToken) obj).token);
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.token;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return cd2.p("PagePropsToken(token=", this.token, ")");
    }

    public PagePropsToken(String str) {
        this.token = str;
    }

    public /* synthetic */ PagePropsToken(String str, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str);
    }
}
