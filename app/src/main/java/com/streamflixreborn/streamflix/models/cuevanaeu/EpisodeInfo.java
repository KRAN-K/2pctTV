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
public final class EpisodeInfo {
    public static final Companion Companion = new Companion(null);
    private Videos videos;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return EpisodeInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EpisodeInfo() {
        this((Videos) null, 1, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ EpisodeInfo copy$default(EpisodeInfo episodeInfo, Videos videos, int i, Object obj) {
        if ((i & 1) != 0) {
            videos = episodeInfo.videos;
        }
        return episodeInfo.copy(videos);
    }

    public static final /* synthetic */ void write$Self$app_release(EpisodeInfo episodeInfo, if0 if0Var, es3 es3Var) {
        if (!if0Var.f() && xv1.a(episodeInfo.videos, new Videos((ArrayList) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (tp0) null))) {
            return;
        }
        Videos$$serializer videos$$serializer = Videos$$serializer.INSTANCE;
        Videos videos = episodeInfo.videos;
        if0Var.e();
    }

    public final Videos component1() {
        return this.videos;
    }

    public final EpisodeInfo copy(Videos videos) {
        return new EpisodeInfo(videos);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof EpisodeInfo) && xv1.a(this.videos, ((EpisodeInfo) obj).videos);
    }

    public final Videos getVideos() {
        return this.videos;
    }

    public int hashCode() {
        Videos videos = this.videos;
        if (videos == null) {
            return 0;
        }
        return videos.hashCode();
    }

    public final void setVideos(Videos videos) {
        this.videos = videos;
    }

    public String toString() {
        return "EpisodeInfo(videos=" + this.videos + ")";
    }

    public /* synthetic */ EpisodeInfo(int i, Videos videos, is3 is3Var) {
        if ((i & 1) == 0) {
            this.videos = new Videos((ArrayList) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (tp0) null);
        } else {
            this.videos = videos;
        }
    }

    public EpisodeInfo(Videos videos) {
        this.videos = videos;
    }

    public /* synthetic */ EpisodeInfo(Videos videos, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? new Videos((ArrayList) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (tp0) null) : videos);
    }

    public static /* synthetic */ void getVideos$annotations() {
    }
}
