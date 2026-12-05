package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzaaq;
import com.google.ads.interactivemedia.v3.internal.zzaas;
import com.google.ads.interactivemedia.v3.internal.zzuu;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzcv extends zzuu {
    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public zzcw read(zzaaq zzaaqVar) throws IOException {
        if (zzaaqVar.zzr() != 9) {
            return new zzcw(zzaaqVar.zzh());
        }
        zzaaqVar.zzm();
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public void write(zzaas zzaasVar, zzcw zzcwVar) throws IOException {
        if (zzcwVar == null) {
            zzaasVar.zzg();
        } else {
            zzaasVar.zzl(zzcwVar.getName());
        }
    }
}
