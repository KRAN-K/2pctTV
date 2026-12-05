package com.streamflixreborn.streamflix.models.cuevanaeu;

import defpackage.e02;
import defpackage.es3;
import defpackage.if0;
import defpackage.is3;
import defpackage.og;
import defpackage.tp0;
import defpackage.xv1;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class Videos {
    private static final e02[] $childSerializers;
    public static final Companion Companion = new Companion(null);
    private ArrayList<VideoInfo> english;
    private ArrayList<VideoInfo> japanese;
    private ArrayList<VideoInfo> latino;
    private ArrayList<VideoInfo> spanish;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return Videos$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    static {
        VideoInfo$$serializer videoInfo$$serializer = VideoInfo$$serializer.INSTANCE;
        $childSerializers = new e02[]{new og(videoInfo$$serializer), new og(videoInfo$$serializer), new og(videoInfo$$serializer), new og(videoInfo$$serializer)};
    }

    public Videos() {
        this((ArrayList) null, (ArrayList) null, (ArrayList) null, (ArrayList) null, 15, (tp0) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Videos copy$default(Videos videos, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = videos.latino;
        }
        if ((i & 2) != 0) {
            arrayList2 = videos.spanish;
        }
        if ((i & 4) != 0) {
            arrayList3 = videos.english;
        }
        if ((i & 8) != 0) {
            arrayList4 = videos.japanese;
        }
        return videos.copy(arrayList, arrayList2, arrayList3, arrayList4);
    }

    public static final /* synthetic */ void write$Self$app_release(Videos videos, if0 if0Var, es3 es3Var) {
        e02[] e02VarArr = $childSerializers;
        if (if0Var.f() || !xv1.a(videos.latino, new ArrayList())) {
            e02 e02Var = e02VarArr[0];
            ArrayList<VideoInfo> arrayList = videos.latino;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(videos.spanish, new ArrayList())) {
            e02 e02Var2 = e02VarArr[1];
            ArrayList<VideoInfo> arrayList2 = videos.spanish;
            if0Var.e();
        }
        if (if0Var.f() || !xv1.a(videos.english, new ArrayList())) {
            e02 e02Var3 = e02VarArr[2];
            ArrayList<VideoInfo> arrayList3 = videos.english;
            if0Var.e();
        }
        if (!if0Var.f() && xv1.a(videos.japanese, new ArrayList())) {
            return;
        }
        e02 e02Var4 = e02VarArr[3];
        ArrayList<VideoInfo> arrayList4 = videos.japanese;
        if0Var.e();
    }

    public final ArrayList<VideoInfo> component1() {
        return this.latino;
    }

    public final ArrayList<VideoInfo> component2() {
        return this.spanish;
    }

    public final ArrayList<VideoInfo> component3() {
        return this.english;
    }

    public final ArrayList<VideoInfo> component4() {
        return this.japanese;
    }

    public final Videos copy(ArrayList<VideoInfo> arrayList, ArrayList<VideoInfo> arrayList2, ArrayList<VideoInfo> arrayList3, ArrayList<VideoInfo> arrayList4) {
        return new Videos(arrayList, arrayList2, arrayList3, arrayList4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Videos)) {
            return false;
        }
        Videos videos = (Videos) obj;
        return xv1.a(this.latino, videos.latino) && xv1.a(this.spanish, videos.spanish) && xv1.a(this.english, videos.english) && xv1.a(this.japanese, videos.japanese);
    }

    public final ArrayList<VideoInfo> getEnglish() {
        return this.english;
    }

    public final ArrayList<VideoInfo> getJapanese() {
        return this.japanese;
    }

    public final ArrayList<VideoInfo> getLatino() {
        return this.latino;
    }

    public final ArrayList<VideoInfo> getSpanish() {
        return this.spanish;
    }

    public int hashCode() {
        ArrayList<VideoInfo> arrayList = this.latino;
        int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
        ArrayList<VideoInfo> arrayList2 = this.spanish;
        int iHashCode2 = (iHashCode + (arrayList2 == null ? 0 : arrayList2.hashCode())) * 31;
        ArrayList<VideoInfo> arrayList3 = this.english;
        int iHashCode3 = (iHashCode2 + (arrayList3 == null ? 0 : arrayList3.hashCode())) * 31;
        ArrayList<VideoInfo> arrayList4 = this.japanese;
        return iHashCode3 + (arrayList4 != null ? arrayList4.hashCode() : 0);
    }

    public final void setEnglish(ArrayList<VideoInfo> arrayList) {
        this.english = arrayList;
    }

    public final void setJapanese(ArrayList<VideoInfo> arrayList) {
        this.japanese = arrayList;
    }

    public final void setLatino(ArrayList<VideoInfo> arrayList) {
        this.latino = arrayList;
    }

    public final void setSpanish(ArrayList<VideoInfo> arrayList) {
        this.spanish = arrayList;
    }

    public String toString() {
        return "Videos(latino=" + this.latino + ", spanish=" + this.spanish + ", english=" + this.english + ", japanese=" + this.japanese + ")";
    }

    public /* synthetic */ Videos(int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, is3 is3Var) {
        this.latino = (i & 1) == 0 ? new ArrayList() : arrayList;
        if ((i & 2) == 0) {
            this.spanish = new ArrayList<>();
        } else {
            this.spanish = arrayList2;
        }
        if ((i & 4) == 0) {
            this.english = new ArrayList<>();
        } else {
            this.english = arrayList3;
        }
        if ((i & 8) == 0) {
            this.japanese = new ArrayList<>();
        } else {
            this.japanese = arrayList4;
        }
    }

    public Videos(ArrayList<VideoInfo> arrayList, ArrayList<VideoInfo> arrayList2, ArrayList<VideoInfo> arrayList3, ArrayList<VideoInfo> arrayList4) {
        this.latino = arrayList;
        this.spanish = arrayList2;
        this.english = arrayList3;
        this.japanese = arrayList4;
    }

    public /* synthetic */ Videos(ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? new ArrayList() : arrayList, (i & 2) != 0 ? new ArrayList() : arrayList2, (i & 4) != 0 ? new ArrayList() : arrayList3, (i & 8) != 0 ? new ArrayList() : arrayList4);
    }

    public static /* synthetic */ void getEnglish$annotations() {
    }

    public static /* synthetic */ void getJapanese$annotations() {
    }

    public static /* synthetic */ void getLatino$annotations() {
    }

    public static /* synthetic */ void getSpanish$annotations() {
    }
}
