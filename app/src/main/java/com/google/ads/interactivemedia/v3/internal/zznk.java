package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a66;
import defpackage.g2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznk extends g2 {
    public static final Parcelable.Creator<zznk> CREATOR = new zznl();
    public final int zza;
    public final String zzb;
    public final String zzc;

    public zznk(int i, String str, String str2) {
        this.zza = i;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(i2);
        a66.l(parcel, 2, this.zzb);
        a66.l(parcel, 3, this.zzc);
        a66.q(iP, parcel);
    }

    public zznk(String str, String str2) {
        this(1, str, str2);
    }
}
