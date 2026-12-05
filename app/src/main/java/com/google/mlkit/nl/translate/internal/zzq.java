package com.google.mlkit.nl.translate.internal;

import com.google.android.gms.internal.mlkit_translate.zzte;
import com.google.android.gms.internal.mlkit_translate.zzuy;
import com.google.android.gms.internal.mlkit_translate.zzva;
import com.google.android.gms.internal.mlkit_translate.zzvl;
import com.google.mlkit.common.sdkinternal.MlKitContext;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzq {
    private final zzuy zza;
    private final zzva zzb;

    public zzq() {
        zzuy zzuyVarZzb = zzvl.zzb("translate");
        zzva zzvaVarZza = zzva.zza(MlKitContext.getInstance().getApplicationContext());
        this.zza = zzuyVarZzb;
        this.zzb = zzvaVarZza;
    }

    public final zzs zza(zzte zzteVar) {
        return new zzs(this.zza, this.zzb, zzteVar, null);
    }
}
