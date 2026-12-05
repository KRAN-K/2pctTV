package com.google.ads.interactivemedia.v3.internal;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
abstract class zzwh implements Iterator {
    zzwi zza;
    zzwi zzb = null;
    int zzc;
    final /* synthetic */ zzwj zzd;

    public zzwh(zzwj zzwjVar) {
        this.zzd = zzwjVar;
        this.zza = zzwjVar.zzd.zzd;
        this.zzc = zzwjVar.zzc;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zza != this.zzd.zzd;
    }

    @Override // java.util.Iterator
    public final void remove() {
        zzwi zzwiVar = this.zzb;
        if (zzwiVar == null) {
            throw new IllegalStateException();
        }
        this.zzd.zze(zzwiVar, true);
        this.zzb = null;
        this.zzc = this.zzd.zzc;
    }

    public final zzwi zza() {
        zzwj zzwjVar = this.zzd;
        zzwi zzwiVar = this.zza;
        if (zzwiVar == zzwjVar.zzd) {
            throw new NoSuchElementException();
        }
        if (zzwjVar.zzc != this.zzc) {
            throw new ConcurrentModificationException();
        }
        this.zza = zzwiVar.zzd;
        this.zzb = zzwiVar;
        return zzwiVar;
    }
}
