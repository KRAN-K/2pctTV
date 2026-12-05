package org.clipbox.player.api;

import androidx.annotation.Keep;
import defpackage.sc0;
import defpackage.u95;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class CastMember {
    private final String character;
    private final int id;
    private final String name;
    private final String profilePath;

    public CastMember(int i, String str, String str2, String str3) {
        xv1.f(str, "name");
        xv1.f(str2, "character");
        this.id = i;
        this.name = str;
        this.character = str2;
        this.profilePath = str3;
    }

    public static /* synthetic */ CastMember copy$default(CastMember castMember, int i, String str, String str2, String str3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = castMember.id;
        }
        if ((i2 & 2) != 0) {
            str = castMember.name;
        }
        if ((i2 & 4) != 0) {
            str2 = castMember.character;
        }
        if ((i2 & 8) != 0) {
            str3 = castMember.profilePath;
        }
        return castMember.copy(i, str, str2, str3);
    }

    public final int component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.character;
    }

    public final String component4() {
        return this.profilePath;
    }

    public final CastMember copy(int i, String str, String str2, String str3) {
        xv1.f(str, "name");
        xv1.f(str2, "character");
        return new CastMember(i, str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CastMember)) {
            return false;
        }
        CastMember castMember = (CastMember) obj;
        return this.id == castMember.id && xv1.a(this.name, castMember.name) && xv1.a(this.character, castMember.character) && xv1.a(this.profilePath, castMember.profilePath);
    }

    public final String getCharacter() {
        return this.character;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getProfilePath() {
        return this.profilePath;
    }

    public int hashCode() {
        int iC = sc0.c(sc0.c(Integer.hashCode(this.id) * 31, 31, this.name), 31, this.character);
        String str = this.profilePath;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i = this.id;
        String str = this.name;
        return u95.g(u95.h("CastMember(id=", ", name=", str, ", character=", i), this.character, ", profilePath=", this.profilePath, ")");
    }
}
