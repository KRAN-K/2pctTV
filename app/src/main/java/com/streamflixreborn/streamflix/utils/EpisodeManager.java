package com.streamflixreborn.streamflix.utils;

import com.streamflixreborn.streamflix.models.Episode;
import defpackage.xv1;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class EpisodeManager {
    private static Episode current;
    public static final EpisodeManager INSTANCE = new EpisodeManager();
    private static final List<Episode> episodes = new ArrayList();

    private EpisodeManager() {
    }

    public final void addEpisodes(List<Episode> list) {
        xv1.f(list, "list");
        episodes.addAll(list);
    }

    public final void clearEpisodes() {
        episodes.clear();
        current = null;
    }

    public final Episode getCurrentEpisode() {
        return current;
    }

    public final void setCurrentEpisode(Episode episode) {
        xv1.f(episode, "episode");
        current = episode;
    }
}
