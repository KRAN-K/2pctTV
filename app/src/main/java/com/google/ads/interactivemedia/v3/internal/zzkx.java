package com.google.ads.interactivemedia.v3.internal;

import android.content.SharedPreferences;
import android.os.Bundle;
import defpackage.tw1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzkx {
    private final int zza;
    private final String zzb;
    private final Object zzc;
    private final Object zzd;

    public /* synthetic */ zzkx(int i, String str, Object obj, Object obj2, zzkw zzkwVar) {
        this.zza = i;
        this.zzb = str;
        this.zzc = obj;
        this.zzd = obj2;
        zzkq.zza().zzb(this);
    }

    public static zzkx zze(int i, String str, float f, float f2) {
        return new zzku(1, str, Float.valueOf(f), Float.valueOf(f2));
    }

    public static zzkx zzf(int i, String str, int i2, int i3) {
        return new zzks(1, str, Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public static zzkx zzg(int i, String str, long j, long j2) {
        return new zzkt(1, str, Long.valueOf(j), Long.valueOf(j2));
    }

    public static zzkx zzh(int i, String str, Boolean bool, Boolean bool2) {
        return new zzkr(i, str, bool, bool2);
    }

    public static zzkx zzi(int i, String str, String str2, String str3) {
        return new zzkv(1, str, str2, str3);
    }

    public static zzkx zzj(int i, String str) {
        zzkx zzkxVarZzi = zzi(1, "gads:sdk_core_constants:experiment_id", null, null);
        zzkq.zza().zza(zzkxVarZzi);
        return zzkxVarZzi;
    }

    public abstract Object zza(tw1 tw1Var);

    public abstract Object zzb(Bundle bundle);

    public abstract Object zzc(SharedPreferences sharedPreferences);

    public final int zzd() {
        return this.zza;
    }

    public final Object zzk() {
        return zzkq.zzc().zzd() ? this.zzd : this.zzc;
    }

    public final String zzl() {
        return this.zzb;
    }
}
