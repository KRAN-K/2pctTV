package com.google.ads.interactivemedia.pal;

import defpackage.hx5;
import defpackage.q82;
import defpackage.vx5;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzx {
    static final boolean zza;
    private final zzs zzb;
    private final boolean zzc;

    static {
        zza = new Random().nextInt(100) <= 0;
    }

    public zzx(zzs zzsVar, boolean z) {
        this.zzb = zzsVar;
        this.zzc = z;
    }

    public final void zza(int i) {
        if (this.zzc) {
            String strZza = zzu.ERROR_CODE.zza();
            String strValueOf = String.valueOf(i);
            q82.p(strZza, strValueOf);
            this.zzb.zza("pal_native", zzt.ERROR_EVENT.zza(), vx5.b(1, new Object[]{strZza, strValueOf}, null));
        }
    }

    public final void zzb(zzw zzwVar) {
        if (this.zzc) {
            hx5 hx5Var = new hx5();
            hx5Var.a(zzu.NONCE_LOADER_INIT_TIME.zza(), String.valueOf(zzwVar.zzc().R));
            hx5Var.a(zzu.NONCE_REQUESTED_TIME.zza(), String.valueOf(zzwVar.zzd().R));
            hx5Var.a(zzu.NONCE_LOADED_TIME.zza(), String.valueOf(zzwVar.zzb().R));
            hx5Var.a(zzu.SERVICE_START_TIME.zza(), String.valueOf(zzwVar.zzf().R));
            hx5Var.a(zzu.SERVICE_END_TIME.zza(), String.valueOf(zzwVar.zze().R));
            hx5Var.a(zzu.NONCE_LENGTH.zza(), String.valueOf(zzwVar.zza()));
            this.zzb.zza("pal_native", zzt.NONCE_LOADED.zza(), hx5Var.c());
        }
    }
}
