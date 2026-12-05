package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzwt extends zzww {
    final /* synthetic */ Method zza;
    final /* synthetic */ int zzb;

    public zzwt(Method method, int i) {
        this.zza = method;
        this.zzb = i;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzww
    public final Object zza(Class cls) throws Exception {
        zzww.zzb(cls);
        return this.zza.invoke(null, cls, Integer.valueOf(this.zzb));
    }
}
