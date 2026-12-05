package com.streamflixreborn.streamflix.utils;

import com.streamflixreborn.streamflix.models.Video;
import defpackage.as3;
import defpackage.b92;
import defpackage.bq1;
import defpackage.c24;
import defpackage.cd2;
import defpackage.ck3;
import defpackage.cq1;
import defpackage.d76;
import defpackage.di5;
import defpackage.ic0;
import defpackage.j21;
import defpackage.j24;
import defpackage.k24;
import defpackage.mi3;
import defpackage.t00;
import defpackage.tp0;
import defpackage.ut2;
import defpackage.v66;
import defpackage.wl3;
import defpackage.x12;
import defpackage.xv1;
import defpackage.z82;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes2.dex */
public final class PlaylistUtils {
    private final ut2 client;
    public static final Companion Companion = new Companion(null);
    private static final x12 SUBTITLE_REGEX$delegate = di5.e(PlaylistUtils$Companion$SUBTITLE_REGEX$2.INSTANCE);
    private static final x12 RESOLUTION_REGEX$delegate = di5.e(PlaylistUtils$Companion$RESOLUTION_REGEX$2.INSTANCE);
    private static final x12 BANDWIDTH_REGEX$delegate = di5.e(PlaylistUtils$Companion$BANDWIDTH_REGEX$2.INSTANCE);

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static final class Companion {
        public /* synthetic */ Companion(tp0 tp0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final mi3 getBANDWIDTH_REGEX() {
            return (mi3) PlaylistUtils.BANDWIDTH_REGEX$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final mi3 getRESOLUTION_REGEX() {
            return (mi3) PlaylistUtils.RESOLUTION_REGEX$delegate.getValue();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final mi3 getSUBTITLE_REGEX() {
            return (mi3) PlaylistUtils.SUBTITLE_REGEX$delegate.getValue();
        }

        private Companion() {
        }
    }

    public PlaylistUtils(ut2 ut2Var) {
        xv1.f(ut2Var, "client");
        this.client = ut2Var;
    }

    public static /* synthetic */ List extractFromHls$default(PlaylistUtils playlistUtils, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return playlistUtils.extractFromHls(str, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getAbsoluteUrl(String str, String str2, String str3) {
        if (k24.u(str, "http", false)) {
            return str;
        }
        if (k24.u(str, "//", false)) {
            return "https:".concat(str);
        }
        if (!k24.u(str, "/", false)) {
            return t00.p(str3, str);
        }
        xv1.f(str2, "<this>");
        bq1 bq1Var = new bq1();
        bq1Var.f(null, str2);
        String str4 = bq1Var.c().a;
        bq1 bq1Var2 = new bq1();
        bq1Var2.f(null, str2);
        return cd2.q(str4, "://", bq1Var2.c().d, str);
    }

    private final String getQualityFromBandwidth(String str) {
        String str2;
        Integer numK;
        b92 b92VarB = Companion.getBANDWIDTH_REGEX().b(str);
        if (b92VarB == null || (str2 = (String) ((z82) b92VarB.a()).get(1)) == null || (numK = j24.k(str2)) == null) {
            return "Default";
        }
        int iIntValue = numK.intValue();
        if (iIntValue >= 2000000) {
            return "1080p";
        }
        if (iIntValue >= 1000000) {
            return "720p";
        }
        return iIntValue >= 600000 ? "480p" : "360p";
    }

    public final List<Video> extractFromHls(String str, String str2) {
        j21 j21Var = j21.R;
        xv1.f(str, "playlistUrl");
        try {
            ck3 ck3Var = new ck3();
            ck3Var.h(str);
            if (str2 != null) {
                ck3Var.d("Referer", str2);
            }
            wl3 wl3Var = this.client.b(ck3Var.b()).g().X;
            String strQ = wl3Var != null ? wl3Var.q() : "";
            ArrayList arrayList = new ArrayList();
            if (!c24.w(strQ, "#EXT-X-STREAM-INF", false)) {
                arrayList.add(new Video(str, j21Var, null, "application/x-mpegURL", false, false, false, 116, null));
                return arrayList;
            }
            bq1 bq1Var = new bq1();
            bq1Var.f(null, str);
            cq1 cq1VarC = bq1Var.c();
            String str3 = cq1VarC.i;
            String strConcat = c24.l0(str3, "/").concat("/");
            List listO = as3.o(as3.k(mi3.c(Companion.getSUBTITLE_REGEX(), strQ), new PlaylistUtils$extractFromHls$subtitles$1(this, cq1VarC, strConcat)));
            for (String str4 : c24.a0(c24.f0(strQ, "#EXT-X-STREAM-INF:", strQ), new String[]{"#EXT-X-STREAM-INF:"}, 0, 6)) {
                b92 b92VarB = Companion.getRESOLUTION_REGEX().b(str4);
                String str5 = b92VarB != null ? (String) ((z82) b92VarB.a()).get(1) : null;
                if (str5 == null || str5.concat("p") == null) {
                    getQualityFromBandwidth(str4);
                }
                arrayList.add(new Video(getAbsoluteUrl(c24.p0(c24.f0(str4, "\n", str4)).toString(), str3, strConcat), listO, str2 != null ? t00.v("Referer", str2) : null, "application/x-mpegURL", false, false, false, 112, null));
            }
            return ic0.o0(new Comparator() { // from class: com.streamflixreborn.streamflix.utils.PlaylistUtils$extractFromHls$$inlined$sortedByDescending$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    return d76.b(Boolean.valueOf(c24.w(((Video) t2).getSource(), "1080", false)), Boolean.valueOf(c24.w(((Video) t).getSource(), "1080", false)));
                }
            }, arrayList);
        } catch (Exception unused) {
            return v66.p(new Video(str, j21Var, null, "application/x-mpegURL", false, false, false, 116, null));
        }
    }
}
