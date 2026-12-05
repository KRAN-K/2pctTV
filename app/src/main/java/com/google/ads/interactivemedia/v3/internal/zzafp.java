package com.google.ads.interactivemedia.v3.internal;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public final class zzafp extends AbstractList implements RandomAccess, zzadh {
    private final zzadh zza;

    public zzafp(zzadh zzadhVar) {
        this.zza = zzadhVar;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((zzadg) this.zza).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new zzafo(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new zzafn(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zza.size();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadh
    public final Object zzf(int i) {
        return this.zza.zzf(i);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadh
    public final List zzh() {
        return this.zza.zzh();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadh
    public final void zzi(zzabn zzabnVar) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzadh
    public final zzadh zze() {
        return this;
    }
}
