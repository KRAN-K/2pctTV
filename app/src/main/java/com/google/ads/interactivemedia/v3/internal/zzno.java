package com.google.ads.interactivemedia.v3.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzno extends zzke implements IInterface {
    public zzno(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.gass.internal.IGassService");
    }

    public final zznm zze(zznk zznkVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzkg.zzc(parcelZza, zznkVar);
        Parcel parcelZzu = zzu(1, parcelZza);
        zznm zznmVar = (zznm) zzkg.zza(parcelZzu, zznm.CREATOR);
        parcelZzu.recycle();
        return zznmVar;
    }

    public final zznv zzf(zznt zzntVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzkg.zzc(parcelZza, zzntVar);
        Parcel parcelZzu = zzu(3, parcelZza);
        zznv zznvVar = (zznv) zzkg.zza(parcelZzu, zznv.CREATOR);
        parcelZzu.recycle();
        return zznvVar;
    }
}
