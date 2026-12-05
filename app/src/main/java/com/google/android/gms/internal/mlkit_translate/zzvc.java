package com.google.android.gms.internal.mlkit_translate;

import com.google.mlkit.common.sdkinternal.ModelType;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzvc {
    public static zzvb zzh() {
        zzum zzumVar = new zzum();
        zzumVar.zzg("NA");
        zzumVar.zzf(false);
        zzumVar.zze(false);
        zzumVar.zzd(ModelType.UNKNOWN);
        zzumVar.zzb(zzop.NO_ERROR);
        zzumVar.zza(zzov.UNKNOWN_STATUS);
        zzumVar.zzc(0);
        return zzumVar;
    }

    public abstract int zza();

    public abstract ModelType zzb();

    public abstract zzop zzc();

    public abstract zzov zzd();

    public abstract String zze();

    public abstract boolean zzf();

    public abstract boolean zzg();
}
