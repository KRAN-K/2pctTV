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
final class zzim implements at2 {
    static final zzim zza = new zzim();
    private static final j91 zzb;
    private static final j91 zzc;
    private static final j91 zzd;
    private static final j91 zze;
    private static final j91 zzf;
    private static final j91 zzg;
    private static final j91 zzh;
    private static final j91 zzi;
    private static final j91 zzj;

    static {
        zzbs zzbsVarD = u95.d(1);
        HashMap map = new HashMap();
        map.put(zzbsVarD.annotationType(), zzbsVarD);
        zzb = new j91("name", t00.w(map));
        zzbs zzbsVarD2 = u95.d(2);
        HashMap map2 = new HashMap();
        map2.put(zzbsVarD2.annotationType(), zzbsVarD2);
        zzc = new j91("version", t00.w(map2));
        zzbs zzbsVarD3 = u95.d(3);
        HashMap map3 = new HashMap();
        map3.put(zzbsVarD3.annotationType(), zzbsVarD3);
        zzd = new j91("source", t00.w(map3));
        zzbs zzbsVarD4 = u95.d(4);
        HashMap map4 = new HashMap();
        map4.put(zzbsVarD4.annotationType(), zzbsVarD4);
        zze = new j91("uri", t00.w(map4));
        zzbs zzbsVarD5 = u95.d(5);
        HashMap map5 = new HashMap();
        map5.put(zzbsVarD5.annotationType(), zzbsVarD5);
        zzf = new j91("hash", t00.w(map5));
        zzbs zzbsVarD6 = u95.d(6);
        HashMap map6 = new HashMap();
        map6.put(zzbsVarD6.annotationType(), zzbsVarD6);
        zzg = new j91("modelType", t00.w(map6));
        zzbs zzbsVarD7 = u95.d(7);
        HashMap map7 = new HashMap();
        map7.put(zzbsVarD7.annotationType(), zzbsVarD7);
        zzh = new j91("size", t00.w(map7));
        zzbs zzbsVarD8 = u95.d(8);
        HashMap map8 = new HashMap();
        map8.put(zzbsVarD8.annotationType(), zzbsVarD8);
        zzi = new j91("hasLabelMap", t00.w(map8));
        zzbs zzbsVarD9 = u95.d(9);
        HashMap map9 = new HashMap();
        map9.put(zzbsVarD9.annotationType(), zzbsVarD9);
        zzj = new j91("isManifestModel", t00.w(map9));
    }

    private zzim() {
    }

    @Override // defpackage.g31
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzpc zzpcVar = (zzpc) obj;
        bt2 bt2Var = (bt2) obj2;
        bt2Var.add(zzb, zzpcVar.zzd());
        bt2Var.add(zzc, (Object) null);
        bt2Var.add(zzd, zzpcVar.zzb());
        bt2Var.add(zze, (Object) null);
        bt2Var.add(zzf, zzpcVar.zzc());
        bt2Var.add(zzg, zzpcVar.zza());
        bt2Var.add(zzh, (Object) null);
        bt2Var.add(zzi, (Object) null);
        bt2Var.add(zzj, (Object) null);
    }
}
