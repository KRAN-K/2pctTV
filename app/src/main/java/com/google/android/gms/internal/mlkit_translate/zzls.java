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
final class zzls implements at2 {
    static final zzls zza = new zzls();
    private static final j91 zzb;
    private static final j91 zzc;
    private static final j91 zzd;
    private static final j91 zze;
    private static final j91 zzf;

    static {
        zzbs zzbsVarD = u95.d(1);
        HashMap map = new HashMap();
        map.put(zzbsVarD.annotationType(), zzbsVarD);
        zzb = new j91("durationMs", t00.w(map));
        zzbs zzbsVarD2 = u95.d(2);
        HashMap map2 = new HashMap();
        map2.put(zzbsVarD2.annotationType(), zzbsVarD2);
        zzc = new j91("handledErrors", t00.w(map2));
        zzbs zzbsVarD3 = u95.d(3);
        HashMap map3 = new HashMap();
        map3.put(zzbsVarD3.annotationType(), zzbsVarD3);
        zzd = new j91("partiallyHandledErrors", t00.w(map3));
        zzbs zzbsVarD4 = u95.d(4);
        HashMap map4 = new HashMap();
        map4.put(zzbsVarD4.annotationType(), zzbsVarD4);
        zze = new j91("unhandledErrors", t00.w(map4));
        zzbs zzbsVarD5 = u95.d(5);
        HashMap map5 = new HashMap();
        map5.put(zzbsVarD5.annotationType(), zzbsVarD5);
        zzf = new j91("httpResponseCode", t00.w(map5));
    }

    private zzls() {
    }

    @Override // defpackage.g31
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzsk zzskVar = (zzsk) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(zzb, zzskVar.zze());
        bt2Var.add(zzc, zzskVar.zza());
        bt2Var.add(zzd, zzskVar.zzb());
        bt2Var.add(zze, zzskVar.zzc());
        bt2Var.add(zzf, zzskVar.zzd());
    }
}
