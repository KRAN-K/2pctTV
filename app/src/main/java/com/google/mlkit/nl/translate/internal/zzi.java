package com.google.mlkit.nl.translate.internal;

import com.google.mlkit.common.sdkinternal.LazyInstanceMap;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.nl.translate.TranslatorOptions;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzi extends LazyInstanceMap {
    private final zzae zza;
    private final ModelFileHelper zzb;
    private final zzq zzc;

    public zzi(zzae zzaeVar, ModelFileHelper modelFileHelper, zzq zzqVar) {
        this.zza = zzaeVar;
        this.zzb = modelFileHelper;
        this.zzc = zzqVar;
    }

    @Override // com.google.mlkit.common.sdkinternal.LazyInstanceMap
    public final /* bridge */ /* synthetic */ Object create(Object obj) {
        TranslatorOptions translatorOptions = (TranslatorOptions) obj;
        String strZzb = translatorOptions.zzb();
        String strZzc = translatorOptions.zzc();
        return new TranslateJni(this.zza, this.zzc.zza(translatorOptions.zza()), this.zzb, strZzb, strZzc);
    }
}
