package com.google.ads.interactivemedia.v3.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzlr extends zzkf implements zzls {
    public zzlr() {
        super("com.google.android.gms.ads.signalsdk.ISignalSdkCallback");
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkf
    public final boolean zza(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        if (i == 1) {
            Bundle bundle = (Bundle) zzkg.zza(parcel, Bundle.CREATOR);
            zzkg.zzb(parcel);
            zzc(bundle);
        } else {
            if (i != 2) {
                return false;
            }
            int i3 = parcel.readInt();
            zzkg.zzb(parcel);
            zzb(i3);
        }
        return true;
    }
}
