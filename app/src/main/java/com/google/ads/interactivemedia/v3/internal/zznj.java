package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import defpackage.pr;
import defpackage.qr;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznj extends zzkp {
    private final int zze;

    public zznj(Context context, Looper looper, pr prVar, qr qrVar, int i) {
        super(context, looper, 116, prVar, qrVar, null);
        this.zze = i;
    }

    @Override // defpackage.tr
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.gass.internal.IGassService");
        return iInterfaceQueryLocalInterface instanceof zzno ? (zzno) iInterfaceQueryLocalInterface : new zzno(iBinder);
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return this.zze;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.gass.internal.IGassService";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.gass.START";
    }

    public final zzno zzp() throws DeadObjectException {
        return (zzno) getService();
    }
}
