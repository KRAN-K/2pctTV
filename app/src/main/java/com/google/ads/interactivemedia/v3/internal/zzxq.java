package com.google.ads.interactivemedia.v3.internal;

import defpackage.sc0;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzxq extends zzuu {
    private static final zzuv zza = zzb(zzur.LAZILY_PARSED_NUMBER);
    private final zzus zzb;

    private zzxq(zzus zzusVar) {
        this.zzb = zzusVar;
    }

    public static zzuv zza(zzus zzusVar) {
        return zzusVar == zzur.LAZILY_PARSED_NUMBER ? zza : zzb(zzusVar);
    }

    private static zzuv zzb(zzus zzusVar) {
        return new zzxp(new zzxq(zzusVar));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ Object read(zzaaq zzaaqVar) throws IOException {
        int iZzr = zzaaqVar.zzr();
        int i = iZzr - 1;
        if (i == 5 || i == 6) {
            return this.zzb.zza(zzaaqVar);
        }
        if (i != 8) {
            throw new zzuk(sc0.g("Expecting number, got: ", zzaar.zza(iZzr), "; at path ", zzaaqVar.zze()));
        }
        zzaaqVar.zzm();
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* synthetic */ void write(zzaas zzaasVar, Object obj) throws IOException {
        zzaasVar.zzk((Number) obj);
    }
}
