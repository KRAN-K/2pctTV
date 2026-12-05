package com.google.ads.interactivemedia.pal;

import defpackage.hx5;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzax {
    private final zzs zza;
    private final String zzb;

    public zzax(zzs zzsVar, String str) {
        this.zza = zzsVar;
        this.zzb = str;
    }

    public final void zza(int i, String str) {
        if (str == null) {
            str = "null";
        }
        hx5 hx5Var = new hx5();
        hx5Var.a(zzaw.DEVICE_TYPE.zza(), String.valueOf(4));
        hx5Var.a(zzaw.EVENT_TYPE.zza(), String.valueOf(i - 1));
        hx5Var.a(zzaw.SPAM_CORRELATOR.zza(), this.zzb);
        hx5Var.a(zzaw.SPAM_SIGNAL.zza(), str);
        this.zza.zza("asscs", "116", hx5Var.c());
    }
}
