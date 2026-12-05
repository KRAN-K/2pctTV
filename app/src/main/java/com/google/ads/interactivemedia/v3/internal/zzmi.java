package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import com.google.mlkit.common.MlKitException;
import defpackage.ai1;
import defpackage.g91;
import defpackage.hi1;
import defpackage.ii1;
import defpackage.mb0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzmi extends ai1 {
    public zzmi(Context context, Looper looper, mb0 mb0Var, hi1 hi1Var, ii1 ii1Var) {
        super(context, looper, MlKitException.CODE_SCANNER_APP_NAME_UNAVAILABLE, mb0Var, hi1Var, ii1Var);
    }

    @Override // defpackage.tr
    public final /* synthetic */ IInterface createServiceInterface(IBinder iBinder) {
        return zzlu.zzb(iBinder);
    }

    @Override // defpackage.tr
    public final g91[] getApiFeatures() {
        return zzoj.zzc;
    }

    @Override // defpackage.tr, defpackage.hc
    public final int getMinApkVersion() {
        return 17108000;
    }

    @Override // defpackage.tr
    public final String getServiceDescriptor() {
        return "com.google.android.gms.ads.signalsdk.ISignalSdkService";
    }

    @Override // defpackage.tr
    public final String getStartServiceAction() {
        return "com.google.android.gms.ads.service.SDK_SIGNAL";
    }
}
