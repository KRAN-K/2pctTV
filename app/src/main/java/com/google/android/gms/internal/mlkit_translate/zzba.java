package com.google.android.gms.internal.mlkit_translate;

import java.nio.file.attribute.FileAttribute;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzba implements FileAttribute {
    final /* synthetic */ zzt zza;

    public zzba(zzt zztVar) {
        this.zza = zztVar;
    }

    @Override // java.nio.file.attribute.FileAttribute
    public final String name() {
        return "acl:acl";
    }

    @Override // java.nio.file.attribute.FileAttribute
    public final /* synthetic */ Object value() {
        return this.zza;
    }
}
