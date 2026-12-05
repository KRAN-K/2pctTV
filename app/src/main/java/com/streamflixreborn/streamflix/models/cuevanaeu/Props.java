package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.tp0;
import defpackage.xv1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Props {
    public static final Companion Companion = new Companion(null);
    private PageProps pageProps;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Props$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Props() {
        this((PageProps) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Props copy$default(Props props, PageProps pageProps, int i, Object obj) {
        if ((i & 1) != 0) {
            pageProps = props.pageProps;
        }
        return props.copy(pageProps);
    }

    public static final /* synthetic */ void write$Self$app_release(Props props, if0 if0Var, es3 es3Var) {
        if (!if0Var.f()) {
            if (xv1.a(props.pageProps, new PageProps((ArrayList) null, (MediaItem) null, (MediaItem) null, (EpisodeInfo) null, 15, (tp0) null))) {
                return;
            }
        }
        PageProps$$serializer pageProps$$serializer = PageProps$$serializer.INSTANCE;
        PageProps pageProps = props.pageProps;
        if0Var.e();
    }

    public final PageProps component1() {
        return this.pageProps;
    }

    public final Props copy(PageProps pageProps) {
        return new Props(pageProps);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Props) && xv1.a(this.pageProps, ((Props) obj).pageProps);
    }

    public final PageProps getPageProps() {
        return this.pageProps;
    }

    public int hashCode() {
        PageProps pageProps = this.pageProps;
        if (pageProps == null) {
            return 0;
        }
        return pageProps.hashCode();
    }

    public final void setPageProps(PageProps pageProps) {
        this.pageProps = pageProps;
    }

    public String toString() {
        return "Props(pageProps=" + this.pageProps + ")";
    }

    public /* synthetic */ Props(int i, PageProps pageProps, is3 is3Var) {
        if ((i & 1) != 0) {
            this.pageProps = pageProps;
            return;
        }
        this.pageProps = new PageProps((ArrayList) null, (MediaItem) null, (MediaItem) null, (EpisodeInfo) null, 15, (tp0) null);
    }

    public Props(PageProps pageProps) {
        this.pageProps = pageProps;
    }

    public /* synthetic */ Props(PageProps pageProps, int i, tp0 tp0Var) {
        if ((i & 1) != 0) {
            pageProps = new PageProps((ArrayList) null, (MediaItem) null, (MediaItem) null, (EpisodeInfo) null, 15, (tp0) null);
        }
        this(pageProps);
    }

    public static /* synthetic */ void getPageProps$annotations() {
    }
}
