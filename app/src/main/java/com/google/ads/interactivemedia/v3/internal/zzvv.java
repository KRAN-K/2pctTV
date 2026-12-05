package com.google.ads.interactivemedia.v3.internal;

import defpackage.cd2;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzvv implements zzwl {
    final /* synthetic */ Constructor zza;

    public zzvv(Constructor constructor) {
        this.zza = constructor;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzwl
    public final Object zza() {
        try {
            return this.zza.newInstance(null);
        } catch (IllegalAccessException e) {
            throw zzaab.zzb(e);
        } catch (InstantiationException e2) {
            throw new RuntimeException(cd2.p("Failed to invoke constructor '", zzaab.zzc(this.zza), "' with no args"), e2);
        } catch (InvocationTargetException e3) {
            throw new RuntimeException(cd2.p("Failed to invoke constructor '", zzaab.zzc(this.zza), "' with no args"), e3.getCause());
        }
    }
}
