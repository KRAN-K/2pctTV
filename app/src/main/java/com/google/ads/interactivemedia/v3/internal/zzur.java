package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public enum zzur implements zzus {
    DOUBLE,
    LAZILY_PARSED_NUMBER,
    LONG_OR_DOUBLE,
    BIG_DECIMAL;

    @Override // com.google.ads.interactivemedia.v3.internal.zzus
    public final /* synthetic */ Number zza(zzaaq zzaaqVar) {
        int iOrdinal = ordinal();
        if (iOrdinal == 0) {
            return Double.valueOf(zzaaqVar.zza());
        }
        if (iOrdinal == 1) {
            return new zzwb(zzaaqVar.zzh());
        }
        if (iOrdinal == 2 || iOrdinal != 3) {
            throw null;
        }
        throw null;
    }
}
