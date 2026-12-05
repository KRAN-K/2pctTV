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
final class zzhf implements at2 {
    static final zzhf zza = new zzhf();
    private static final j91 zzb;
    private static final j91 zzc;
    private static final j91 zzd;

    static {
        zzbs zzbsVarD = u95.d(1);
        HashMap map = new HashMap();
        map.put(zzbsVarD.annotationType(), zzbsVarD);
        zzb = new j91("modelType", t00.w(map));
        zzbs zzbsVarD2 = u95.d(2);
        HashMap map2 = new HashMap();
        map2.put(zzbsVarD2.annotationType(), zzbsVarD2);
        zzc = new j91("isSuccessful", t00.w(map2));
        zzbs zzbsVarD3 = u95.d(3);
        HashMap map3 = new HashMap();
        map3.put(zzbsVarD3.annotationType(), zzbsVarD3);
        zzd = new j91("modelName", t00.w(map3));
    }

    private zzhf() {
    }

    @Override // defpackage.g31
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zznj zznjVar = (zznj) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(zzb, zznjVar.zza());
        bt2Var.add(zzc, zznjVar.zzb());
        bt2Var.add(zzd, (Object) null);
    }
}
