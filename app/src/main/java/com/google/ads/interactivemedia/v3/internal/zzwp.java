package com.google.ads.interactivemedia.v3.internal;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
abstract class zzwp {
    public static final zzwp zzb;

    static {
        zzwp zzwmVar = null;
        if (zzvz.zza()) {
            try {
                zzwmVar = new zzwm(AccessibleObject.class.getDeclaredMethod("canAccess", Object.class));
            } catch (NoSuchMethodException unused) {
            }
        }
        if (zzwmVar == null) {
            zzwmVar = new zzwn();
        }
        zzb = zzwmVar;
    }

    public /* synthetic */ zzwp(zzwo zzwoVar) {
    }

    public abstract boolean zza(AccessibleObject accessibleObject, Object obj);
}
