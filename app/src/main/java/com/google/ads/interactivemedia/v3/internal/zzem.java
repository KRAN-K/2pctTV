package com.google.ads.interactivemedia.v3.internal;

import com.google.ads.interactivemedia.v3.api.CompanionAdSlot;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzem implements zzuj {
    public zzem(zzen zzenVar) {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzuj
    public final /* bridge */ /* synthetic */ zzuc zza(Object obj, Type type, zzui zzuiVar) {
        CompanionAdSlot companionAdSlot = (CompanionAdSlot) obj;
        return new zzuh(companionAdSlot.getWidth() + "x" + companionAdSlot.getHeight());
    }
}
