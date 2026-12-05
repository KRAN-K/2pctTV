package com.google.ads.interactivemedia.v3.internal;

import java.io.IOException;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
abstract class zzxx {
    final String zzg;
    final Field zzh;
    final String zzi;

    public zzxx(String str, Field field) {
        this.zzg = str;
        this.zzh = field;
        this.zzi = field.getName();
    }

    public abstract void zza(zzaaq zzaaqVar, int i, Object[] objArr) throws zzug, IOException;

    public abstract void zzb(zzaaq zzaaqVar, Object obj) throws IllegalAccessException, IOException;

    public abstract void zzc(zzaas zzaasVar, Object obj) throws IllegalAccessException, IOException;
}
