package com.google.android.gms.internal.mlkit_translate;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzr extends zzk {
    private final zzt zza;

    public zzr(zzt zztVar, int i) {
        super(zztVar.size(), i);
        this.zza = zztVar;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzk
    public final Object zza(int i) {
        return this.zza.get(i);
    }
}
