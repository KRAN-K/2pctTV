package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PropsToken {
    private final PagePropsToken pageProps;

    /* JADX WARN: Multi-variable type inference failed */
    public PropsToken() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ PropsToken copy$default(PropsToken propsToken, PagePropsToken pagePropsToken, int i, Object obj) {
        if ((i & 1) != 0) {
            pagePropsToken = propsToken.pageProps;
        }
        return propsToken.copy(pagePropsToken);
    }

    public final PagePropsToken component1() {
        return this.pageProps;
    }

    public final PropsToken copy(PagePropsToken pagePropsToken) {
        return new PropsToken(pagePropsToken);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof PropsToken) && xv1.a(this.pageProps, ((PropsToken) obj).pageProps);
    }

    public final PagePropsToken getPageProps() {
        return this.pageProps;
    }

    public int hashCode() {
        PagePropsToken pagePropsToken = this.pageProps;
        if (pagePropsToken == null) {
            return 0;
        }
        return pagePropsToken.hashCode();
    }

    public String toString() {
        return "PropsToken(pageProps=" + this.pageProps + ")";
    }

    public PropsToken(PagePropsToken pagePropsToken) {
        this.pageProps = pagePropsToken;
    }

    public /* synthetic */ PropsToken(PagePropsToken pagePropsToken, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : pagePropsToken);
    }
}
