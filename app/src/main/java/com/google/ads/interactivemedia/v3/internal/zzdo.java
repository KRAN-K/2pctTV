package com.google.ads.interactivemedia.v3.internal;

import android.text.TextUtils;
import defpackage.tw1;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzdo extends zzdj {
    public zzdo(zzdc zzdcVar, HashSet hashSet, tw1 tw1Var, long j) {
        super(zzdcVar, hashSet, tw1Var, j);
    }

    @Override // android.os.AsyncTask
    public final /* bridge */ /* synthetic */ Object doInBackground(Object[] objArr) {
        if (zzct.zzg(this.zzb, this.zzd.zza())) {
            return null;
        }
        this.zzd.zze(this.zzb);
        return this.zzb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzdk, android.os.AsyncTask
    /* JADX INFO: renamed from: zza */
    public final void onPostExecute(String str) {
        zzbz zzbzVarZza;
        if (!TextUtils.isEmpty(str) && (zzbzVarZza = zzbz.zza()) != null) {
            for (com.google.ads.interactivemedia.omid.library.adsession.zze zzeVar : zzbzVarZza.zzc()) {
                if (((zzdj) this).zza.contains(zzeVar.zzi())) {
                    zzeVar.zzh().zzh(str, this.zzc);
                }
            }
        }
        super.onPostExecute(str);
    }
}
