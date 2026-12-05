package com.streamflixreborn.streamflix.models.doramasflix;

import defpackage.cd2;
import defpackage.tp0;
import defpackage.xv1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class VideoToken {
    private final String link;

    /* JADX WARN: Multi-variable type inference failed */
    public VideoToken() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ VideoToken copy$default(VideoToken videoToken, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoToken.link;
        }
        return videoToken.copy(str);
    }

    public final String component1() {
        return this.link;
    }

    public final VideoToken copy(String str) {
        return new VideoToken(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof VideoToken) && xv1.a(this.link, ((VideoToken) obj).link);
    }

    public final String getLink() {
        return this.link;
    }

    public int hashCode() {
        String str = this.link;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public String toString() {
        return cd2.p("VideoToken(link=", this.link, ")");
    }

    public VideoToken(String str) {
        this.link = str;
    }

    public /* synthetic */ VideoToken(String str, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str);
    }
}
