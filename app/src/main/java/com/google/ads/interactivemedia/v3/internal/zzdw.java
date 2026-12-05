package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzdw extends zzea {
    private final Integer zza;
    private final long zzb;

    public zzdw(Integer num, long j) {
        this.zza = num;
        this.zzb = j;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzea) {
            zzea zzeaVar = (zzea) obj;
            if (this.zza.equals(zzeaVar.zzb()) && this.zzb == zzeaVar.zza()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        long j = this.zzb;
        return (iHashCode * 1000003) ^ ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EventTimestamp{eventNumber=");
        sb.append(this.zza);
        sb.append(", timestampMs=");
        return cd2.t(sb, this.zzb, "}");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzea
    public final long zza() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzea
    public final Integer zzb() {
        return this.zza;
    }
}
