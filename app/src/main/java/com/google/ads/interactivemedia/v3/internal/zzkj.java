package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import defpackage.ft2;
import defpackage.gi1;
import defpackage.oj3;
import defpackage.pj3;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzkj extends pj3 {
    private static final zzkj zza = new zzkj();

    private zzkj() {
    }

    public static zzkm zza(Context context, Executor executor, zzm zzmVar) {
        zzkm zzkmVarZzb = null;
        if (zzmVar.zzh() && gi1.b.c(context, 12800000) == 0) {
            zzkmVarZzb = zza.zzb(context, executor, zzmVar);
        }
        return zzkmVarZzb == null ? new zzki(context, executor, zzmVar) : zzkmVarZzb;
    }

    private final zzkm zzb(Context context, Executor executor, zzm zzmVar) {
        try {
            IBinder iBinderZze = ((zzkn) getRemoteCreatorInstance(context)).zze(new ft2(context), new ft2(executor), zzmVar.zzav());
            if (iBinderZze == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinderZze.queryLocalInterface("com.google.android.gms.ads.adshield.internal.IAdShieldClient");
            return iInterfaceQueryLocalInterface instanceof zzkm ? (zzkm) iInterfaceQueryLocalInterface : new zzkk(iBinderZze);
        } catch (RemoteException | IllegalArgumentException | LinkageError | oj3 unused) {
            return null;
        }
    }

    @Override // defpackage.pj3
    public final /* synthetic */ Object getRemoteCreator(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.adshield.internal.IAdShieldCreator");
        return iInterfaceQueryLocalInterface instanceof zzkn ? (zzkn) iInterfaceQueryLocalInterface : new zzkn(iBinder);
    }
}
