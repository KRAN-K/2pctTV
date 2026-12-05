package com.streamflixreborn.streamflix.models.sololatino;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.j5;
import defpackage.sc0;
import defpackage.t00;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Embed {
    public static final Companion Companion = new Companion(null);
    private final String link;
    private final String servername;
    private final String type;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Embed$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    public /* synthetic */ Embed(int i, String str, String str2, String str3, is3 is3Var) {
        if (7 != (i & 7)) {
            j5.b(i, 7, Embed$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.servername = str;
        this.link = str2;
        this.type = str3;
    }

    public static /* synthetic */ Embed copy$default(Embed embed, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = embed.servername;
        }
        if ((i & 2) != 0) {
            str2 = embed.link;
        }
        if ((i & 4) != 0) {
            str3 = embed.type;
        }
        return embed.copy(str, str2, str3);
    }

    public static final /* synthetic */ void write$Self$app_release(Embed embed, if0 if0Var, es3 es3Var) {
        String str = embed.servername;
        if0Var.d();
        if0Var.d();
        if0Var.d();
    }

    public final String component1() {
        return this.servername;
    }

    public final String component2() {
        return this.link;
    }

    public final String component3() {
        return this.type;
    }

    public final Embed copy(String str, String str2, String str3) {
        xv1.f(str, "servername");
        xv1.f(str2, "link");
        xv1.f(str3, "type");
        return new Embed(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Embed)) {
            return false;
        }
        Embed embed = (Embed) obj;
        return xv1.a(this.servername, embed.servername) && xv1.a(this.link, embed.link) && xv1.a(this.type, embed.type);
    }

    public final String getLink() {
        return this.link;
    }

    public final String getServername() {
        return this.servername;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + sc0.c(this.servername.hashCode() * 31, 31, this.link);
    }

    public String toString() {
        String str = this.servername;
        String str2 = this.link;
        return sc0.i(t00.t("Embed(servername=", str, ", link=", str2, ", type="), this.type, ")");
    }

    public Embed(String str, String str2, String str3) {
        xv1.f(str, "servername");
        xv1.f(str2, "link");
        xv1.f(str3, "type");
        this.servername = str;
        this.link = str2;
        this.type = str3;
    }
}
