package com.google.android.gms.internal.mlkit_translate;

import defpackage.at2;
import defpackage.bt2;
import defpackage.j91;
import defpackage.t00;
import defpackage.u95;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzmi implements at2 {
    static final zzmi zza = new zzmi();
    private static final j91 zzb;
    private static final j91 zzc;

    static {
        zzbs zzbsVarD = u95.d(1);
        HashMap map = new HashMap();
        map.put(zzbsVarD.annotationType(), zzbsVarD);
        zzb = new j91("sourceLanguage", t00.w(map));
        zzbs zzbsVarD2 = u95.d(2);
        HashMap map2 = new HashMap();
        map2.put(zzbsVarD2.annotationType(), zzbsVarD2);
        zzc = new j91("targetLanguage", t00.w(map2));
    }

    private zzmi() {
    }

    @Override // defpackage.g31
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzte zzteVar = (zzte) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(zzb, zzteVar.zza());
        bt2Var.add(zzc, zzteVar.zzb());
    }
}
