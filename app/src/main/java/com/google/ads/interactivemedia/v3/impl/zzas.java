package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.AdEvent;
import com.google.ads.interactivemedia.v3.api.AdProgressInfo;
import com.google.ads.interactivemedia.v3.internal.zzagh;
import com.google.ads.interactivemedia.v3.internal.zzagk;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzas {
    public final AdEvent.AdEventType zza;
    public final com.google.ads.interactivemedia.v3.impl.data.zzc zzb;
    public Map zzc;
    public List zzd = new ArrayList();
    AdProgressInfo zze;
    public List zzf;
    public double zzg;

    public zzas(AdEvent.AdEventType adEventType, com.google.ads.interactivemedia.v3.impl.data.zzc zzcVar) {
        this.zza = adEventType;
        this.zzb = zzcVar;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        return zzagh.zzf(this, obj, false, null, false, new String[0]);
    }

    public final int hashCode() {
        return zzagk.zza(this, new String[0]);
    }
}
