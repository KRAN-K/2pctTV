package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzqf;
import defpackage.cd2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzap extends zzco {
    private final zzqf<zzcn> obstructions;

    private zzap(zzqf<zzcn> zzqfVar) {
        this.obstructions = zzqfVar;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzco) {
            return this.obstructions.equals(((zzco) obj).obstructions());
        }
        return false;
    }

    public int hashCode() {
        return this.obstructions.hashCode() ^ 1000003;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzco
    public zzqf<zzcn> obstructions() {
        return this.obstructions;
    }

    public String toString() {
        return cd2.p("ObstructionListData{obstructions=", String.valueOf(this.obstructions), "}");
    }
}
