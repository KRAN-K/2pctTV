package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.sc0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzav extends zzcr {
    private final int major;
    private final int micro;
    private final int minor;

    public zzav(int i, int i2, int i3) {
        this.major = i;
        this.minor = i2;
        this.micro = i3;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcr) {
            zzcr zzcrVar = (zzcr) obj;
            if (this.major == zzcrVar.major() && this.minor == zzcrVar.minor() && this.micro == zzcrVar.micro()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((this.major ^ 1000003) * 1000003) ^ this.minor) * 1000003) ^ this.micro;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzcr
    public int major() {
        return this.major;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzcr
    public int micro() {
        return this.micro;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzcr
    public int minor() {
        return this.minor;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SecureSignalsVersionData{major=");
        sb.append(this.major);
        sb.append(", minor=");
        sb.append(this.minor);
        sb.append(", micro=");
        return sc0.h(sb, this.micro, "}");
    }
}
