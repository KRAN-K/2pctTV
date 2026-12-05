package com.google.ads.interactivemedia.v3.internal;

import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzod {
    final /* synthetic */ zzoe zza;
    private final byte[] zzb;
    private int zzc;
    private int zzd;

    public /* synthetic */ zzod(zzoe zzoeVar, byte[] bArr, zzoc zzocVar) {
        this.zza = zzoeVar;
        this.zzb = bArr;
    }

    public final zzod zza(int i) {
        this.zzd = i;
        return this;
    }

    public final zzod zzb(int i) {
        this.zzc = i;
        return this;
    }

    public final synchronized void zzc() {
        try {
            zzoe zzoeVar = this.zza;
            if (zzoeVar.zzb) {
                zzoeVar.zza.zzj(this.zzb);
                this.zza.zza.zzi(this.zzc);
                this.zza.zza.zzg(this.zzd);
                this.zza.zza.zzh(null);
                this.zza.zza.zzf();
            }
        } catch (RemoteException unused) {
        }
    }
}
