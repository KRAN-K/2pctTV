package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a66;
import defpackage.g2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznt extends g2 {
    public static final Parcelable.Creator<zznt> CREATOR = new zznu();
    public final int zza;
    public final int zzb;
    public final String zzc;
    public final String zzd;
    public final int zze;

    public zznt(int i, int i2, int i3, String str, String str2) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = str;
        this.zzd = str2;
        this.zze = i3;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(i2);
        int i3 = this.zzb;
        a66.r(parcel, 2, 4);
        parcel.writeInt(i3);
        a66.l(parcel, 3, this.zzc);
        a66.l(parcel, 4, this.zzd);
        int i4 = this.zze;
        a66.r(parcel, 5, 4);
        parcel.writeInt(i4);
        a66.q(iP, parcel);
    }

    public zznt(int i, int i2, String str, String str2) {
        this(1, 1, i2 - 1, str, str2);
    }
}
