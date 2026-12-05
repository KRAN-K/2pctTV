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
public final class Images {
    public static final Companion Companion = new Companion(null);
    private String backdrop;
    private String poster;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Images$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Images() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Images copy$default(Images images, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = images.poster;
        }
        if ((i & 2) != 0) {
            str2 = images.backdrop;
        }
        return images.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app_release(Images images, if0 if0Var, es3 es3Var) {
        if (if0Var.f() || images.poster != null) {
            w14 w14Var = w14.a;
            String str = images.poster;
            if0Var.e();
        }
        if (!if0Var.f() && images.backdrop == null) {
            return;
        }
        w14 w14Var2 = w14.a;
        String str2 = images.backdrop;
        if0Var.e();
    }

    public final String component1() {
        return this.poster;
    }

    public final String component2() {
        return this.backdrop;
    }

    public final Images copy(String str, String str2) {
        return new Images(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Images)) {
            return false;
        }
        Images images = (Images) obj;
        return xv1.a(this.poster, images.poster) && xv1.a(this.backdrop, images.backdrop);
    }

    public final String getBackdrop() {
        return this.backdrop;
    }

    public final String getPoster() {
        return this.poster;
    }

    public int hashCode() {
        String str = this.poster;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.backdrop;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setBackdrop(String str) {
        this.backdrop = str;
    }

    public final void setPoster(String str) {
        this.poster = str;
    }

    public String toString() {
        return cd2.B("Images(poster=", this.poster, ", backdrop=", this.backdrop, ")");
    }

    public /* synthetic */ Images(int i, String str, String str2, is3 is3Var) {
        if ((i & 1) == 0) {
            this.poster = null;
        } else {
            this.poster = str;
        }
        if ((i & 2) == 0) {
            this.backdrop = null;
        } else {
            this.backdrop = str2;
        }
    }

    public Images(String str, String str2) {
        this.poster = str;
        this.backdrop = str2;
    }

    public /* synthetic */ Images(String str, String str2, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ void getBackdrop$annotations() {
    }

    public static /* synthetic */ void getPoster$annotations() {
    }
}
