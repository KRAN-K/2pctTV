package com.streamflixreborn.streamflix.models.flixlatam;

import defpackage.cd2;
import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PlayerResponse {
    public static final Companion Companion = new Companion(null);
    private final String embed_url;
    private final String type;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return PlayerResponse$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerResponse() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ PlayerResponse copy$default(PlayerResponse playerResponse, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = playerResponse.embed_url;
        }
        if ((i & 2) != 0) {
            str2 = playerResponse.type;
        }
        return playerResponse.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app_release(PlayerResponse playerResponse, if0 if0Var, es3 es3Var) {
        if (if0Var.f() || !xv1.a(playerResponse.embed_url, "")) {
            String str = playerResponse.embed_url;
            if0Var.d();
        }
        if (!if0Var.f() && xv1.a(playerResponse.type, "")) {
            return;
        }
        String str2 = playerResponse.type;
        if0Var.d();
    }

    public final String component1() {
        return this.embed_url;
    }

    public final String component2() {
        return this.type;
    }

    public final PlayerResponse copy(String str, String str2) {
        xv1.f(str, "embed_url");
        xv1.f(str2, "type");
        return new PlayerResponse(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayerResponse)) {
            return false;
        }
        PlayerResponse playerResponse = (PlayerResponse) obj;
        return xv1.a(this.embed_url, playerResponse.embed_url) && xv1.a(this.type, playerResponse.type);
    }

    public final String getEmbed_url() {
        return this.embed_url;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        return this.type.hashCode() + (this.embed_url.hashCode() * 31);
    }

    public String toString() {
        return cd2.B("PlayerResponse(embed_url=", this.embed_url, ", type=", this.type, ")");
    }

    public /* synthetic */ PlayerResponse(int i, String str, String str2, is3 is3Var) {
        if ((i & 1) == 0) {
            this.embed_url = "";
        } else {
            this.embed_url = str;
        }
        if ((i & 2) == 0) {
            this.type = "";
        } else {
            this.type = str2;
        }
    }

    public PlayerResponse(String str, String str2) {
        xv1.f(str, "embed_url");
        xv1.f(str2, "type");
        this.embed_url = str;
        this.type = str2;
    }

    public /* synthetic */ PlayerResponse(String str, String str2, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2);
    }
}
