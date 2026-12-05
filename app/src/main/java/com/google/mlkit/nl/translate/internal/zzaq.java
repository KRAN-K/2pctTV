package com.google.mlkit.nl.translate.internal;

import com.google.mlkit.common.model.DownloadConditions;
import defpackage.g94;
import defpackage.rj0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zzaq implements rj0 {
    public final /* synthetic */ TranslatorImpl zza;
    public final /* synthetic */ DownloadConditions zzb;

    public /* synthetic */ zzaq(TranslatorImpl translatorImpl, DownloadConditions downloadConditions) {
        this.zza = translatorImpl;
        this.zzb = downloadConditions;
    }

    @Override // defpackage.rj0
    public final Object then(g94 g94Var) {
        return this.zza.zza(this.zzb, g94Var);
    }
}
