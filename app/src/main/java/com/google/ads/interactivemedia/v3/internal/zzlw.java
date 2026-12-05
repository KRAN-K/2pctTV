package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a66;
import defpackage.g2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzlw extends g2 {
    public static final Parcelable.Creator<zzlw> CREATOR = new zzlx();
    private final String zza;
    private final int zzb;
    private final String zzc;

    public zzlw(String str, int i, String str2) {
        this.zza = str;
        this.zzb = i;
        this.zzc = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.zza;
        int iP = a66.p(20293, parcel);
        a66.l(parcel, 1, str);
        int i2 = this.zzb;
        a66.r(parcel, 2, 4);
        parcel.writeInt(i2);
        a66.l(parcel, 3, this.zzc);
        a66.q(iP, parcel);
    }
}
