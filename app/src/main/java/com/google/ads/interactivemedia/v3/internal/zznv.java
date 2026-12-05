package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.a66;
import defpackage.g2;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznv extends g2 {
    public static final Parcelable.Creator<zznv> CREATOR = new zznw();
    public final int zza;
    public final byte[] zzb;
    public final int zzc;

    public zznv(int i, byte[] bArr, int i2) {
        this.zza = i;
        this.zzb = bArr == null ? null : Arrays.copyOf(bArr, bArr.length);
        this.zzc = i2;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int i2 = this.zza;
        int iP = a66.p(20293, parcel);
        a66.r(parcel, 1, 4);
        parcel.writeInt(i2);
        a66.g(parcel, 2, this.zzb);
        int i3 = this.zzc;
        a66.r(parcel, 3, 4);
        parcel.writeInt(i3);
        a66.q(iP, parcel);
    }

    public zznv(byte[] bArr, int i) {
        this(1, null, 1);
    }
}
