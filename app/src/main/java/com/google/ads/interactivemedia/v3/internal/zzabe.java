package com.google.ads.interactivemedia.v3.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzabe implements Comparator {
    @Override // java.util.Comparator
    public final /* synthetic */ int compare(Object obj, Object obj2) {
        zzabn zzabnVar = (zzabn) obj;
        zzabn zzabnVar2 = (zzabn) obj2;
        zzabh it = zzabnVar.iterator();
        zzabh it2 = zzabnVar2.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompareTo = Integer.valueOf(it.zza() & 255).compareTo(Integer.valueOf(it2.zza() & 255));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
        }
        return Integer.valueOf(zzabnVar.zzd()).compareTo(Integer.valueOf(zzabnVar2.zzd()));
    }
}
