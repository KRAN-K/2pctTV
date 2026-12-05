package com.google.ads.interactivemedia.v3.impl;

import defpackage.sc0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class AutoValue_AdsLoaderImpl_MarketAppInfo extends zzs {
    private final int appVersion;
    private final String packageName;

    public AutoValue_AdsLoaderImpl_MarketAppInfo(int i, String str) {
        this.appVersion = i;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.packageName = str;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzs
    public int appVersion() {
        return this.appVersion;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzs) {
            zzs zzsVar = (zzs) obj;
            if (this.appVersion == zzsVar.appVersion() && this.packageName.equals(zzsVar.packageName())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.appVersion ^ 1000003) * 1000003) ^ this.packageName.hashCode();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzs
    public String packageName() {
        return this.packageName;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MarketAppInfo{appVersion=");
        sb.append(this.appVersion);
        sb.append(", packageName=");
        return sc0.i(sb, this.packageName, "}");
    }
}
