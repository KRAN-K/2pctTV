package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class bl5 {
    public static final Uri a;
    public static final Uri b;

    static {
        Uri uriBuild = new Uri.Builder().scheme("content").appendPath("signals").build();
        a = uriBuild.buildUpon().authority("com.google.android.apps.tv.launcherx.ads.signals.AdsSignalsContentProvider").build();
        b = uriBuild.buildUpon().authority("com.google.android.tvrecommendations.ads.signals.AdsSignalsContentProvider").build();
        fh5.m(2, "atv_atcrc", "atv_atcrc_tva");
    }
}
