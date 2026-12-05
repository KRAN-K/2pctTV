package com.google.ads.interactivemedia.v3.internal;

import java.io.File;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzgu implements zznx {
    final /* synthetic */ zzmj zza;

    public zzgu(zzgw zzgwVar, zzmj zzmjVar) {
        this.zza = zzmjVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zznx
    public final boolean zza(File file) {
        try {
            return this.zza.zza(file);
        } catch (GeneralSecurityException unused) {
            return false;
        }
    }
}
