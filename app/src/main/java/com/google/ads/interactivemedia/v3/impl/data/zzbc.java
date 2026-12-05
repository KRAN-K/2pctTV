package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzbc extends zzcy {
    private final Integer downloadBandwidthKbps;
    private final boolean rendersUiNatively;

    public zzbc(Integer num, boolean z) {
        this.downloadBandwidthKbps = num;
        this.rendersUiNatively = z;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzcy
    public Integer downloadBandwidthKbps() {
        return this.downloadBandwidthKbps;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcy) {
            zzcy zzcyVar = (zzcy) obj;
            Integer num = this.downloadBandwidthKbps;
            if (num != null ? num.equals(zzcyVar.downloadBandwidthKbps()) : zzcyVar.downloadBandwidthKbps() == null) {
                if (this.rendersUiNatively == zzcyVar.rendersUiNatively()) {
                    return true;
                }
            }
        }
        return false;
    }

    public int hashCode() {
        Integer num = this.downloadBandwidthKbps;
        return (((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003) ^ (true != this.rendersUiNatively ? 1237 : 1231);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzcy
    public boolean rendersUiNatively() {
        return this.rendersUiNatively;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("VideoEnvironmentData{downloadBandwidthKbps=");
        sb.append(this.downloadBandwidthKbps);
        sb.append(", rendersUiNatively=");
        return t00.q("}", sb, this.rendersUiNatively);
    }
}
