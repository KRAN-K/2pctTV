package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.cd2;
import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.tp0;
import defpackage.w14;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Url {
    public static final Companion Companion = new Companion(null);
    private String slug;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Url$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Url() {
        this((String) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Url copy$default(Url url, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = url.slug;
        }
        return url.copy(str);
    }

    public static final /* synthetic */ void write$Self$app_release(Url url, if0 if0Var, es3 es3Var) {
        if (!if0Var.f() && url.slug == null) {
            return;
        }
        w14 w14Var = w14.a;
        String str = url.slug;
        if0Var.e();
    }

    public final String component1() {
        return this.slug;
    }

    public final Url copy(String str) {
        return new Url(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Url) && xv1.a(this.slug, ((Url) obj).slug);
    }

    public final String getSlug() {
        return this.slug;
    }

    public int hashCode() {
        String str = this.slug;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setSlug(String str) {
        this.slug = str;
    }

    public String toString() {
        return cd2.p("Url(slug=", this.slug, ")");
    }

    public /* synthetic */ Url(int i, String str, is3 is3Var) {
        if ((i & 1) == 0) {
            this.slug = null;
        } else {
            this.slug = str;
        }
    }

    public Url(String str) {
        this.slug = str;
    }

    public /* synthetic */ Url(String str, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ void getSlug$annotations() {
    }
}
