package com.google.android.gms.internal.mlkit_translate;

import defpackage.at2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzbx {
    private final Map zza;
    private final Map zzb;
    private final at2 zzc;

    public zzbx(Map map, Map map2, at2 at2Var) {
        this.zza = map;
        this.zzb = map2;
        this.zzc = at2Var;
    }

    public final byte[] zza(Object obj) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            new zzbu(byteArrayOutputStream, this.zza, this.zzb, this.zzc).zzf(obj);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }
}
