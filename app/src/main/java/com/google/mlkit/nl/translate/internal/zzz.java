package com.google.mlkit.nl.translate.internal;

import com.google.mlkit.nl.translate.TranslateRemoteModel;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzz {
    private final zzg zza;
    private final zzy zzb;
    private final Map zzc = new HashMap();

    public zzz(zzy zzyVar, zzg zzgVar) {
        this.zzb = zzyVar;
        this.zza = zzgVar;
    }

    public final zzab zza(TranslateRemoteModel translateRemoteModel, boolean z) {
        String strZza = TranslateRemoteModel.zza(zzac.zzb(translateRemoteModel.getLanguage()));
        synchronized (this.zzc) {
            try {
                if (this.zzc.containsKey(strZza)) {
                    return (zzab) this.zzc.get(strZza);
                }
                zzab zzabVar = new zzab(this.zza.zza(translateRemoteModel), this.zzb, null);
                if (z) {
                    this.zzc.put(strZza, zzabVar);
                }
                return zzabVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
