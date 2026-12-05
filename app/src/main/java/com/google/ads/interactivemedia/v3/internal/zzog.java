package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.RemoteException;
import defpackage.ft2;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzog extends zzkf implements zzoh {
    public zzog() {
        super("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkf
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        switch (i) {
            case 2:
                ft2.B0(parcel.readStrongBinder());
                parcel.readString();
                zzkg.zzb(parcel);
                break;
            case 3:
                break;
            case 4:
                parcel.createIntArray();
                zzkg.zzb(parcel);
                break;
            case 5:
                parcel.createByteArray();
                zzkg.zzb(parcel);
                break;
            case 6:
                parcel.readInt();
                zzkg.zzb(parcel);
                break;
            case 7:
                parcel.readInt();
                zzkg.zzb(parcel);
                break;
            case 8:
                ft2.B0(parcel.readStrongBinder());
                parcel.readString();
                parcel.readString();
                zzkg.zzb(parcel);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }
}
