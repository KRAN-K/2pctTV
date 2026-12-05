package com.google.ads.interactivemedia.pal;

import android.app.Activity;
import defpackage.ft2;
import defpackage.g94;
import defpackage.pq5;
import defpackage.rj0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzas implements rj0 {
    final /* synthetic */ NonceManager zza;

    public zzas(NonceManager nonceManager) {
        this.zza = nonceManager;
    }

    @Override // defpackage.rj0
    public final Object then(g94 g94Var) throws Exception {
        Activity activityZza = NonceManager.zza(this.zza);
        return ((pq5) g94Var.j()).a.zzk(new ft2(this.zza.zzd), new ft2(null), new ft2(activityZza));
    }
}
