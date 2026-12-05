package com.google.ads.interactivemedia.v3.internal;

import defpackage.g94;
import defpackage.j40;
import defpackage.mu2;
import defpackage.pi6;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzon {
    public static zzta zza(g94 g94Var, j40 j40Var) {
        final zzom zzomVar = new zzom(g94Var, null);
        g94Var.c(zztg.zzb(), new mu2() { // from class: com.google.ads.interactivemedia.v3.internal.zzol
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var2) {
                zzom zzomVar2 = zzomVar;
                if (((pi6) g94Var2).d) {
                    zzomVar2.cancel(false);
                    return;
                }
                if (g94Var2.l()) {
                    zzomVar2.zzc(g94Var2.j());
                    return;
                }
                Exception excI = g94Var2.i();
                if (excI == null) {
                    throw new IllegalStateException();
                }
                zzomVar2.zzd(excI);
            }
        });
        return zzomVar;
    }
}
