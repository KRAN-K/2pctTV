package com.google.ads.interactivemedia.v3.internal;

import android.os.AsyncTask;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzdk extends AsyncTask {
    private zzdl zza;
    protected final zzdc zzd;

    public zzdk(zzdc zzdcVar) {
        this.zzd = zzdcVar;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        zzdl zzdlVar = this.zza;
        if (zzdlVar != null) {
            zzdlVar.zza(this);
        }
    }

    public final void zzb(zzdl zzdlVar) {
        this.zza = zzdlVar;
    }
}
