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
final class zzmc implements at2 {
    static final zzmc zza = new zzmc();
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
    private static final j91 zzl;
    private static final j91 zzm;
    private static final j91 zzn;
    private static final j91 zzo;

    static {
        zzbs zzbsVarD = u95.d(1);
        HashMap map = new HashMap();
        map.put(zzbsVarD.annotationType(), zzbsVarD);
        zzb = new j91("appId", t00.w(map));
        zzbs zzbsVarD2 = u95.d(2);
        HashMap map2 = new HashMap();
        map2.put(zzbsVarD2.annotationType(), zzbsVarD2);
        zzc = new j91("appVersion", t00.w(map2));
        zzbs zzbsVarD3 = u95.d(3);
        HashMap map3 = new HashMap();
        map3.put(zzbsVarD3.annotationType(), zzbsVarD3);
        zzd = new j91("firebaseProjectId", t00.w(map3));
        zzbs zzbsVarD4 = u95.d(4);
        HashMap map4 = new HashMap();
        map4.put(zzbsVarD4.annotationType(), zzbsVarD4);
        zze = new j91("mlSdkVersion", t00.w(map4));
        zzbs zzbsVarD5 = u95.d(5);
        HashMap map5 = new HashMap();
        map5.put(zzbsVarD5.annotationType(), zzbsVarD5);
        zzf = new j91("tfliteSchemaVersion", t00.w(map5));
        zzbs zzbsVarD6 = u95.d(6);
        HashMap map6 = new HashMap();
        map6.put(zzbsVarD6.annotationType(), zzbsVarD6);
        zzg = new j91("gcmSenderId", t00.w(map6));
        zzbs zzbsVarD7 = u95.d(7);
        HashMap map7 = new HashMap();
        map7.put(zzbsVarD7.annotationType(), zzbsVarD7);
        zzh = new j91("apiKey", t00.w(map7));
        zzbs zzbsVarD8 = u95.d(8);
        HashMap map8 = new HashMap();
        map8.put(zzbsVarD8.annotationType(), zzbsVarD8);
        zzi = new j91("languages", t00.w(map8));
        zzbs zzbsVarD9 = u95.d(9);
        HashMap map9 = new HashMap();
        map9.put(zzbsVarD9.annotationType(), zzbsVarD9);
        zzj = new j91("mlSdkInstanceId", t00.w(map9));
        zzbs zzbsVarD10 = u95.d(10);
        HashMap map10 = new HashMap();
        map10.put(zzbsVarD10.annotationType(), zzbsVarD10);
        zzk = new j91("isClearcutClient", t00.w(map10));
        zzbs zzbsVarD11 = u95.d(11);
        HashMap map11 = new HashMap();
        map11.put(zzbsVarD11.annotationType(), zzbsVarD11);
        zzl = new j91("isStandaloneMlkit", t00.w(map11));
        zzbs zzbsVarD12 = u95.d(12);
        HashMap map12 = new HashMap();
        map12.put(zzbsVarD12.annotationType(), zzbsVarD12);
        zzm = new j91("isJsonLogging", t00.w(map12));
        zzbs zzbsVarD13 = u95.d(13);
        HashMap map13 = new HashMap();
        map13.put(zzbsVarD13.annotationType(), zzbsVarD13);
        zzn = new j91("buildLevel", t00.w(map13));
        zzbs zzbsVarD14 = u95.d(14);
        HashMap map14 = new HashMap();
        map14.put(zzbsVarD14.annotationType(), zzbsVarD14);
        zzo = new j91("optionalModuleVersion", t00.w(map14));
    }

    private zzmc() {
    }

    @Override // defpackage.g31
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzsw zzswVar = (zzsw) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(zzb, zzswVar.zzg());
        bt2Var.add(zzc, zzswVar.zzh());
        bt2Var.add(zzd, (Object) null);
        bt2Var.add(zze, zzswVar.zzj());
        bt2Var.add(zzf, zzswVar.zzk());
        bt2Var.add(zzg, (Object) null);
        bt2Var.add(zzh, (Object) null);
        bt2Var.add(zzi, zzswVar.zza());
        bt2Var.add(zzj, zzswVar.zzi());
        bt2Var.add(zzk, zzswVar.zzb());
        bt2Var.add(zzl, zzswVar.zzd());
        bt2Var.add(zzm, zzswVar.zzc());
        bt2Var.add(zzn, zzswVar.zze());
        bt2Var.add(zzo, zzswVar.zzf());
    }
}
