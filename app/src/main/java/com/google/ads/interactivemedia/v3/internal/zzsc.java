package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzsc extends zzrz {
    private zzsc() {
        super(null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzrz
    public final int zza(zzsd zzsdVar) {
        int i;
        synchronized (zzsdVar) {
            i = zzsdVar.remaining - 1;
            zzsdVar.remaining = i;
        }
        return i;
    }

    public /* synthetic */ zzsc(zzsb zzsbVar) {
        super(null);
    }
}
