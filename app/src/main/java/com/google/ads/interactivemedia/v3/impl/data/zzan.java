package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzqf;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzan extends zzcl {
    private zzqf<zzcn> obstructions;

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzcl
    public zzco build() {
        zzqf<zzcn> zzqfVar = this.obstructions;
        if (zzqfVar != null) {
            return new zzap(zzqfVar);
        }
        throw new IllegalStateException("Missing required properties: obstructions");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzcl
    public zzcl obstructions(List<zzcn> list) {
        this.obstructions = zzqf.zzk(list);
        return this;
    }
}
