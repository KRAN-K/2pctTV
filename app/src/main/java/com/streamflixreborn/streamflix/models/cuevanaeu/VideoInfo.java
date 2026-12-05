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
public final class VideoInfo {
    public static final Companion Companion = new Companion(null);
    private String cyberlocker;
    private String result;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        public final e02 serializer() {
            return VideoInfo$$serializer.INSTANCE;
        }

        private Companion() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoInfo() {
        this((String) null, (String) (0 == true ? 1 : 0), 3, (tp0) (0 == true ? 1 : 0));
    }

    public static /* synthetic */ VideoInfo copy$default(VideoInfo videoInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoInfo.cyberlocker;
        }
        if ((i & 2) != 0) {
            str2 = videoInfo.result;
        }
        return videoInfo.copy(str, str2);
    }

    public static final /* synthetic */ void write$Self$app_release(VideoInfo videoInfo, if0 if0Var, es3 es3Var) {
        if (if0Var.f() || videoInfo.cyberlocker != null) {
            w14 w14Var = w14.a;
            String str = videoInfo.cyberlocker;
            if0Var.e();
        }
        if (!if0Var.f() && videoInfo.result == null) {
            return;
        }
        w14 w14Var2 = w14.a;
        String str2 = videoInfo.result;
        if0Var.e();
    }

    public final String component1() {
        return this.cyberlocker;
    }

    public final String component2() {
        return this.result;
    }

    public final VideoInfo copy(String str, String str2) {
        return new VideoInfo(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoInfo)) {
            return false;
        }
        VideoInfo videoInfo = (VideoInfo) obj;
        return xv1.a(this.cyberlocker, videoInfo.cyberlocker) && xv1.a(this.result, videoInfo.result);
    }

    public final String getCyberlocker() {
        return this.cyberlocker;
    }

    public final String getResult() {
        return this.result;
    }

    public int hashCode() {
        String str = this.cyberlocker;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.result;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setCyberlocker(String str) {
        this.cyberlocker = str;
    }

    public final void setResult(String str) {
        this.result = str;
    }

    public String toString() {
        return cd2.B("VideoInfo(cyberlocker=", this.cyberlocker, ", result=", this.result, ")");
    }

    public /* synthetic */ VideoInfo(int i, String str, String str2, is3 is3Var) {
        if ((i & 1) == 0) {
            this.cyberlocker = null;
        } else {
            this.cyberlocker = str;
        }
        if ((i & 2) == 0) {
            this.result = null;
        } else {
            this.result = str2;
        }
    }

    public VideoInfo(String str, String str2) {
        this.cyberlocker = str;
        this.result = str2;
    }

    public /* synthetic */ VideoInfo(String str, String str2, int i, tp0 tp0Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }

    public static /* synthetic */ void getCyberlocker$annotations() {
    }

    public static /* synthetic */ void getResult$annotations() {
    }
}
