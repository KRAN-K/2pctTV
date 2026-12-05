package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import defpackage.ft2;
import defpackage.n01;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzoe {
    final zzoh zza;
    final boolean zzb;

    private zzoe(zzoh zzohVar) {
        this.zza = zzohVar;
        this.zzb = zzohVar != null;
    }

    public static zzoe zzb(Context context, String str, String str2) {
        zzoh zzofVar;
        try {
            try {
                try {
                    IBinder iBinderA = n01.b(context, n01.b, "com.google.android.gms.ads.dynamite").a("com.google.android.gms.gass.internal.clearcut.GassDynamiteClearcutLogger");
                    if (iBinderA == null) {
                        zzofVar = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = iBinderA.queryLocalInterface("com.google.android.gms.gass.internal.clearcut.IGassClearcut");
                        zzofVar = iInterfaceQueryLocalInterface instanceof zzoh ? (zzoh) iInterfaceQueryLocalInterface : new zzof(iBinderA);
                    }
                    zzofVar.zze(new ft2(context), str, null);
                    return new zzoe(zzofVar);
                } catch (RemoteException | zzni | NullPointerException | SecurityException unused) {
                    return new zzoe(new zzoi());
                }
            } catch (Exception e) {
                throw new zzni(e);
            }
        } catch (Exception e2) {
            throw new zzni(e2);
        }
    }

    public static zzoe zzc() {
        return new zzoe(new zzoi());
    }

    public final zzod zza(byte[] bArr) {
        return new zzod(this, bArr, null);
    }
}
