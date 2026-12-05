package com.google.ads.interactivemedia.v3.internal;

import defpackage.sc0;
import java.io.IOException;
import java.util.BitSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzzd extends zzuu {
    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ Object read(zzaaq zzaaqVar) throws IOException {
        BitSet bitSet = new BitSet();
        zzaaqVar.zzi();
        int iZzr = zzaaqVar.zzr();
        int i = 0;
        while (iZzr != 2) {
            int i2 = iZzr - 1;
            if (i2 == 5 || i2 == 6) {
                int iZzb = zzaaqVar.zzb();
                if (iZzb != 0) {
                    if (iZzb != 1) {
                        throw new zzuk("Invalid bitset value " + iZzb + ", expected 0 or 1; at path " + zzaaqVar.zzf());
                    }
                    bitSet.set(i);
                } else {
                    continue;
                }
            } else {
                if (i2 != 7) {
                    throw new zzuk(sc0.g("Invalid bitset value type: ", zzaar.zza(iZzr), "; at path ", zzaaqVar.zze()));
                }
                if (zzaaqVar.zzq()) {
                    bitSet.set(i);
                }
            }
            i++;
            iZzr = zzaaqVar.zzr();
        }
        zzaaqVar.zzk();
        return bitSet;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuu
    public final /* bridge */ /* synthetic */ void write(zzaas zzaasVar, Object obj) throws IOException {
        BitSet bitSet = (BitSet) obj;
        zzaasVar.zzb();
        int length = bitSet.length();
        for (int i = 0; i < length; i++) {
            zzaasVar.zzi(bitSet.get(i) ? 1L : 0L);
        }
        zzaasVar.zzd();
    }
}
