package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import defpackage.rw1;
import defpackage.sw1;
import defpackage.tw1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzct {
    private static WindowManager zzb;
    private static final String[] zzc = {"x", "y", "width", "height"};
    static float zza = Resources.getSystem().getDisplayMetrics().density;

    public static tw1 zza(int i, int i2, int i3, int i4) {
        tw1 tw1Var = new tw1();
        try {
            tw1Var.y(Double.valueOf(i / zza), "x");
            tw1Var.y(Double.valueOf(i2 / zza), "y");
            tw1Var.y(Double.valueOf(i3 / zza), "width");
            tw1Var.y(Double.valueOf(i4 / zza), "height");
            return tw1Var;
        } catch (sw1 e) {
            zzcu.zza("Error with creating viewStateObject", e);
            return tw1Var;
        }
    }

    public static void zzb(tw1 tw1Var, String str) {
        try {
            tw1Var.y(str, "adSessionId");
        } catch (sw1 e) {
            zzcu.zza("Error with setting ad session id", e);
        }
    }

    public static void zzc(tw1 tw1Var, tw1 tw1Var2) {
        try {
            rw1 rw1VarS = tw1Var.s("childViews");
            if (rw1VarS == null) {
                rw1VarS = new rw1();
                tw1Var.y(rw1VarS, "childViews");
            }
            rw1VarS.put(tw1Var2);
        } catch (sw1 e) {
            e.printStackTrace();
        }
    }

    public static void zzd(Context context) {
        if (context != null) {
            zza = context.getResources().getDisplayMetrics().density;
            zzb = (WindowManager) context.getSystemService("window");
        }
    }

    public static void zze(tw1 tw1Var, String str, Object obj) {
        try {
            tw1Var.y(obj, str);
        } catch (NullPointerException | sw1 e) {
            zzcu.zza("JSONException during JSONObject.put for name [" + str + "]", e);
        }
    }

    public static void zzf(tw1 tw1Var) {
        float f;
        float f2;
        if (zzb != null) {
            Point point = new Point(0, 0);
            zzb.getDefaultDisplay().getRealSize(point);
            float f3 = point.x;
            float f4 = zza;
            f = f3 / f4;
            f2 = point.y / f4;
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        try {
            tw1Var.y(Double.valueOf(f), "width");
            tw1Var.y(Double.valueOf(f2), "height");
        } catch (sw1 e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c5 A[LOOP:1: B:42:0x00af->B:46:0x00c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:52:0x00c9 A[SYNTHETIC] */
    public static boolean zzg(tw1 tw1Var, tw1 tw1Var2) {
        rw1 rw1VarS;
        rw1 rw1VarS2;
        int i;
        if (tw1Var == null && tw1Var2 == null) {
            return true;
        }
        if (tw1Var != null && tw1Var2 != null) {
            String[] strArr = zzc;
            for (int i2 = 0; i2 < 4; i2++) {
                String str = strArr[i2];
                if (tw1Var.q(str, Double.NaN) == tw1Var2.q(str, Double.NaN)) {
                }
            }
            if (tw1Var.w("adSessionId", "").equals(tw1Var2.w("adSessionId", "")) && Boolean.valueOf(tw1Var.p("noOutputDevice", false)).equals(Boolean.valueOf(tw1Var2.p("noOutputDevice", false))) && Boolean.valueOf(tw1Var.p("hasWindowFocus", false)).equals(Boolean.valueOf(tw1Var2.p("hasWindowFocus", false)))) {
                rw1 rw1VarS3 = tw1Var.s("isFriendlyObstructionFor");
                rw1 rw1VarS4 = tw1Var2.s("isFriendlyObstructionFor");
                if (rw1VarS3 == null && rw1VarS4 == null) {
                    rw1VarS = tw1Var.s("childViews");
                    rw1VarS2 = tw1Var2.s("childViews");
                    if (rw1VarS == null) {
                    }
                    if (zzh(rw1VarS, rw1VarS2)) {
                        for (i = 0; i < rw1VarS.R.size(); i++) {
                            if (zzg(rw1VarS.j(i), rw1VarS2.j(i))) {
                            }
                        }
                        return true;
                    }
                } else if (zzh(rw1VarS3, rw1VarS4)) {
                    for (int i3 = 0; i3 < rw1VarS3.R.size(); i3++) {
                        if (rw1VarS3.k(i3, "").equals(rw1VarS4.k(i3, ""))) {
                        }
                    }
                    rw1VarS = tw1Var.s("childViews");
                    rw1VarS2 = tw1Var2.s("childViews");
                    if (rw1VarS == null || rw1VarS2 != null) {
                        if (zzh(rw1VarS, rw1VarS2)) {
                            while (i < rw1VarS.R.size()) {
                                if (zzg(rw1VarS.j(i), rw1VarS2.j(i))) {
                                }
                            }
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean zzh(rw1 rw1Var, rw1 rw1Var2) {
        if (rw1Var == null && rw1Var2 == null) {
            return true;
        }
        return (rw1Var == null || rw1Var2 == null || rw1Var.R.size() != rw1Var2.R.size()) ? false : true;
    }
}
