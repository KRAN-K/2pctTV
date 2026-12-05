package com.google.ads.interactivemedia.v3.impl.data;

import defpackage.sc0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzq extends zzbh {
    private final int height;
    private final int left;
    private final int top;
    private final int width;

    private zzq(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.height = i3;
        this.width = i4;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbh) {
            zzbh zzbhVar = (zzbh) obj;
            if (this.left == zzbhVar.left() && this.top == zzbhVar.top() && this.height == zzbhVar.height() && this.width == zzbhVar.width()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((this.left ^ 1000003) * 1000003) ^ this.top) * 1000003) ^ this.height) * 1000003) ^ this.width;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbh
    public int height() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbh
    public int left() {
        return this.left;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BoundingRectData{left=");
        sb.append(this.left);
        sb.append(", top=");
        sb.append(this.top);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        return sc0.h(sb, this.width, "}");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbh
    public int top() {
        return this.top;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.zzbh
    public int width() {
        return this.width;
    }
}
