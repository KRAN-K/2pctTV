package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzeg implements zzef {
    @Override // com.google.ads.interactivemedia.v3.internal.zzef
    public final boolean zza(zzee zzeeVar, Context context, boolean z, boolean z2) {
        String packageName = context.getApplicationContext().getPackageName();
        List list = zzeeVar.zzd;
        return (list == null || !list.contains(packageName)) && !z && z2;
    }
}
