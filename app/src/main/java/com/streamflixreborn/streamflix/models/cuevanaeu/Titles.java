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
public final class Titles {
    public static final Companion Companion = new Companion(null);
    private String name;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Titles$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Titles() {
        this((String) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ Titles copy$default(Titles titles, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = titles.name;
        }
        return titles.copy(str);
    }

    public static final /* synthetic */ void write$Self$app_release(Titles titles, if0 if0Var, es3 es3Var) {
        if (!if0Var.f() && titles.name == null) {
            return;
        }
        w14 w14Var = w14.a;
        String str = titles.name;
        if0Var.e();
    }

    public final String component1() {
        return this.name;
    }

    public final Titles copy(String str) {
        return new Titles(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Titles) && xv1.a(this.name, ((Titles) obj).name);
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final void setName(String str) {
        this.name = str;
    }

    public String toString() {
        return cd2.p("Titles(name=", this.name, ")");
    }

    public /* synthetic */ Titles(int i, String str, is3 is3Var) {
        if ((i & 1) == 0) {
            this.name = null;
        } else {
            this.name = str;
        }
    }

    public Titles(String str) {
        this.name = str;
    }

    public /* synthetic */ Titles(String str, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str);
    }

    public static /* synthetic */ void getName$annotations() {
    }
}
