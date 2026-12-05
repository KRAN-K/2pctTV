package com.google.ads.interactivemedia.v3.impl.data;

import com.google.ads.interactivemedia.v3.internal.zzoo;
import defpackage.sc0;
import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@zzoo(zza = zzr.class)
public abstract class zzbk {
    private String companionId;

    private static zzbk create(String str, String str2, String str3, zzbj zzbjVar) {
        return new zzr(str, str2, str3, zzbjVar);
    }

    public abstract String clickThroughUrl();

    public String companionId() {
        return this.companionId;
    }

    public abstract String size();

    public abstract String src();

    public final String toString() {
        String strCompanionId = companionId();
        String size = size();
        String strSrc = src();
        String strClickThroughUrl = clickThroughUrl();
        String strValueOf = String.valueOf(type());
        StringBuilder sbT = t00.t("CompanionData [companionId=", strCompanionId, ", size=", size, ", src=");
        sc0.u(sbT, strSrc, ", clickThroughUrl=", strClickThroughUrl, ", type=");
        return sc0.i(sbT, strValueOf, "]");
    }

    public abstract zzbj type();

    public static zzbk create(String str, String str2, String str3, String str4, zzbj zzbjVar) {
        zzbk zzbkVarCreate = create(str2, str3, str4, zzbjVar);
        zzbkVarCreate.companionId = str;
        return zzbkVarCreate;
    }
}
