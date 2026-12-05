package com.google.android.gms.internal.mlkit_translate;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
abstract class zzbh {
    static final zzbh zzb = zzb();

    public /* synthetic */ zzbh(zzbg zzbgVar) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static zzbh zzb() {
        zzbc zzbcVar = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        try {
            try {
                Class.forName("java.nio.file.Path");
                return new zzbd(zzbcVar);
            } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException unused) {
                return new zzbf(objArr == true ? 1 : 0);
            }
        } catch (ClassNotFoundException unused2) {
            return ((Integer) Class.forName("android.os.Build$VERSION").getField("SDK_INT").get(null)).intValue() < ((Integer) Class.forName("android.os.Build$VERSION_CODES").getField("JELLY_BEAN").get(null)).intValue() ? new zzbf(objArr3 == true ? 1 : 0) : new zzav(objArr2 == true ? 1 : 0);
        }
    }

    public abstract File zza();
}
