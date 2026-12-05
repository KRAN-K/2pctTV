package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzzm extends zzuu {
    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ Object read(zzaaq zzaaqVar) throws IOException {
        if (zzaaqVar.zzr() == 9) {
            zzaaqVar.zzm();
            return null;
        }
        try {
            int iZzb = zzaaqVar.zzb();
            if (iZzb <= 255 && iZzb >= -128) {
                return Byte.valueOf((byte) iZzb);
            }
            throw new zzuk("Lossy conversion from " + iZzb + " to byte; at path " + zzaaqVar.zzf());
        } catch (NumberFormatException e) {
            throw new zzuk(e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ void write(zzaas zzaasVar, Object obj) throws IOException {
        Number number = (Number) obj;
        if (number == null) {
            zzaasVar.zzg();
        } else {
            zzaasVar.zzi(number.byteValue());
        }
    }
}
