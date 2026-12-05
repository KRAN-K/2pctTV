package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.api.VersionInfo;
import com.google.ads.interactivemedia.v3.api.signals.SecureSignals;
import com.google.ads.interactivemedia.v3.internal.zzoo;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzau.class)
public abstract class zzcq {
    public static zzcq createBy1stPartyData(SecureSignals secureSignals) {
        return new zzau(null, null, "", secureSignals.getSecureSignal(), Boolean.TRUE);
    }

    public static zzcq createBy3rdPartyData(VersionInfo versionInfo, VersionInfo versionInfo2, String str, String str2) {
        return createBy3rdPartyData(zzcr.create(versionInfo), zzcr.create(versionInfo2), str, str2);
    }

    public abstract zzcr adapterVersion();

    public abstract Boolean isPublisherCreated();

    public abstract String name();

    public abstract zzcr sdkVersion();

    public abstract String signals();

    public static zzcq createBy3rdPartyData(zzcr zzcrVar, zzcr zzcrVar2, String str, String str2) {
        return new zzau(zzcrVar, zzcrVar2, str, str2, Boolean.FALSE);
    }
}
