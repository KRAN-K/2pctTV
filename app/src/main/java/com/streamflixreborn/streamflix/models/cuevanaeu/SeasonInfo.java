package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.nv1;
import defpackage.og;
import defpackage.tp0;
import defpackage.xv1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class SeasonInfo {
    private ArrayList<EpisodeItem> episodes;
    private Integer number;
    public static final Companion Companion = new Companion(null);
    private static final e02[] $childSerializers = {null, new og(EpisodeItem$$serializer.INSTANCE)};

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return SeasonInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SeasonInfo() {
        this((Integer) null, (ArrayList) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SeasonInfo copy$default(SeasonInfo seasonInfo, Integer num, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            num = seasonInfo.number;
        }
        if ((i & 2) != 0) {
            arrayList = seasonInfo.episodes;
        }
        return seasonInfo.copy(num, arrayList);
    }

    public static final /* synthetic */ void write$Self$app_release(SeasonInfo seasonInfo, if0 if0Var, es3 es3Var) {
        e02[] e02VarArr = $childSerializers;
        if (if0Var.f() || seasonInfo.number != null) {
            nv1 nv1Var = nv1.a;
            Integer num = seasonInfo.number;
            if0Var.e();
        }
        if (!if0Var.f() && xv1.a(seasonInfo.episodes, new ArrayList())) {
            return;
        }
        e02 e02Var = e02VarArr[1];
        ArrayList<EpisodeItem> arrayList = seasonInfo.episodes;
        if0Var.a();
    }

    public final Integer component1() {
        return this.number;
    }

    public final ArrayList<EpisodeItem> component2() {
        return this.episodes;
    }

    public final SeasonInfo copy(Integer num, ArrayList<EpisodeItem> arrayList) {
        xv1.f(arrayList, "episodes");
        return new SeasonInfo(num, arrayList);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SeasonInfo)) {
            return false;
        }
        SeasonInfo seasonInfo = (SeasonInfo) obj;
        return xv1.a(this.number, seasonInfo.number) && xv1.a(this.episodes, seasonInfo.episodes);
    }

    public final ArrayList<EpisodeItem> getEpisodes() {
        return this.episodes;
    }

    public final Integer getNumber() {
        return this.number;
    }

    public int hashCode() {
        Integer num = this.number;
        return this.episodes.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
    }

    public final void setEpisodes(ArrayList<EpisodeItem> arrayList) {
        xv1.f(arrayList, "<set-?>");
        this.episodes = arrayList;
    }

    public final void setNumber(Integer num) {
        this.number = num;
    }

    public String toString() {
        return "SeasonInfo(number=" + this.number + ", episodes=" + this.episodes + ")";
    }

    public /* synthetic */ SeasonInfo(int i, Integer num, ArrayList arrayList, is3 is3Var) {
        this.number = (i & 1) == 0 ? null : num;
        if ((i & 2) == 0) {
            this.episodes = new ArrayList<>();
        } else {
            this.episodes = arrayList;
        }
    }

    public SeasonInfo(Integer num, ArrayList<EpisodeItem> arrayList) {
        xv1.f(arrayList, "episodes");
        this.number = num;
        this.episodes = arrayList;
    }

    public /* synthetic */ SeasonInfo(Integer num, ArrayList arrayList, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : num, (i & 2) != 0 ? new ArrayList() : arrayList);
    }

    public static /* synthetic */ void getEpisodes$annotations() {
    }

    public static /* synthetic */ void getNumber$annotations() {
    }
}
