package com.google.android.gms.internal.mlkit_translate;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzvk extends LazyInstanceMap {
    private zzvk() {
        throw null;
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        zzus zzusVar = (zzus) obj;
        MlKitContext mlKitContext = MlKitContext.getInstance();
        return new zzuy(mlKitContext.getApplicationContext(), (SharedPrefManager) mlKitContext.get(SharedPrefManager.class), new zzut(MlKitContext.getInstance().getApplicationContext(), zzusVar), zzusVar.zzb());
    }

    public /* synthetic */ zzvk(zzvj zzvjVar) {
    }
}
