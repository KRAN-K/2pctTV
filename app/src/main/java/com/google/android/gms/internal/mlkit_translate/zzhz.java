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
final class zzhz implements at2 {
    static final zzhz zza = new zzhz();
    private static final j91 zzb;
    private static final j91 zzc;
    private static final j91 zzd;
    private static final j91 zze;
    private static final j91 zzf;
    private static final j91 zzg;
    private static final j91 zzh;
    private static final j91 zzi;
    private static final j91 zzj;
    private static final j91 zzk;

    static {
        zzbs zzbsVarD = u95.d(1);
        HashMap map = new HashMap();
        map.put(zzbsVarD.annotationType(), zzbsVarD);
        zzb = new j91("durationMs", t00.w(map));
        zzbs zzbsVarD2 = u95.d(2);
        HashMap map2 = new HashMap();
        map2.put(zzbsVarD2.annotationType(), zzbsVarD2);
        zzc = new j91("errorCode", t00.w(map2));
        zzbs zzbsVarD3 = u95.d(3);
        HashMap map3 = new HashMap();
        map3.put(zzbsVarD3.annotationType(), zzbsVarD3);
        zzd = new j91("isColdCall", t00.w(map3));
        zzbs zzbsVarD4 = u95.d(4);
        HashMap map4 = new HashMap();
        map4.put(zzbsVarD4.annotationType(), zzbsVarD4);
        zze = new j91("autoManageModelOnBackground", t00.w(map4));
        zzbs zzbsVarD5 = u95.d(5);
        HashMap map5 = new HashMap();
        map5.put(zzbsVarD5.annotationType(), zzbsVarD5);
        zzf = new j91("autoManageModelOnLowMemory", t00.w(map5));
        zzbs zzbsVarD6 = u95.d(6);
        HashMap map6 = new HashMap();
        map6.put(zzbsVarD6.annotationType(), zzbsVarD6);
        zzg = new j91("isNnApiEnabled", t00.w(map6));
        zzbs zzbsVarD7 = u95.d(7);
        HashMap map7 = new HashMap();
        map7.put(zzbsVarD7.annotationType(), zzbsVarD7);
        zzh = new j91("eventsCount", t00.w(map7));
        zzbs zzbsVarD8 = u95.d(8);
        HashMap map8 = new HashMap();
        map8.put(zzbsVarD8.annotationType(), zzbsVarD8);
        zzi = new j91("otherErrors", t00.w(map8));
        zzbs zzbsVarD9 = u95.d(9);
        HashMap map9 = new HashMap();
        map9.put(zzbsVarD9.annotationType(), zzbsVarD9);
        zzj = new j91("remoteConfigValueForAcceleration", t00.w(map9));
        zzbs zzbsVarD10 = u95.d(10);
        HashMap map10 = new HashMap();
        map10.put(zzbsVarD10.annotationType(), zzbsVarD10);
        zzk = new j91("isAccelerated", t00.w(map10));
    }

    private zzhz() {
    }

    @Override // defpackage.g31
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzoc zzocVar = (zzoc) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(zzb, zzocVar.zzc());
        bt2Var.add(zzc, zzocVar.zza());
        bt2Var.add(zzd, zzocVar.zzb());
        bt2Var.add(zze, (Object) null);
        bt2Var.add(zzf, (Object) null);
        bt2Var.add(zzg, (Object) null);
        bt2Var.add(zzh, (Object) null);
        bt2Var.add(zzi, (Object) null);
        bt2Var.add(zzj, (Object) null);
        bt2Var.add(zzk, (Object) null);
    }
}
