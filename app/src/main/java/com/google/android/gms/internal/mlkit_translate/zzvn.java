package com.google.android.gms.internal.mlkit_translate;

import android.os.SystemClock;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import defpackage.ci1;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzvn {
    private static final ci1 zza = new ci1("RemoteModelUtils");

    public static zzox zza(RemoteModel remoteModel, SharedPrefManager sharedPrefManager, zzvc zzvcVar) {
        zzoz zzozVar;
        ModelType modelTypeZzb = zzvcVar.zzb();
        String modelHash = remoteModel.getModelHash();
        zzpd zzpdVar = new zzpd();
        zzoy zzoyVar = new zzoy();
        zzoyVar.zzc(remoteModel.getModelNameForBackend());
        zzoyVar.zzd(zzpa.CLOUD);
        if (modelHash == null) {
            modelHash = "";
        }
        zzoyVar.zza(modelHash);
        int i = zzvm.zza[modelTypeZzb.ordinal()];
        if (i == 1) {
            zzozVar = zzoz.BASE_TRANSLATE;
        } else if (i != 2) {
            zzozVar = i != 3 ? zzoz.TYPE_UNKNOWN : zzoz.CUSTOM;
        } else {
            zzozVar = zzoz.BASE_DIGITAL_INK;
        }
        zzoyVar.zzb(zzozVar);
        zzpdVar.zzb(zzoyVar.zzg());
        zzpg zzpgVarZzc = zzpdVar.zzc();
        zzou zzouVar = new zzou();
        zzouVar.zzd(zzvcVar.zzc());
        zzouVar.zzc(zzvcVar.zzd());
        zzouVar.zzb(Long.valueOf(zzvcVar.zza()));
        zzouVar.zze(zzpgVarZzc);
        if (zzvcVar.zzg()) {
            long modelDownloadBeginTimeMs = sharedPrefManager.getModelDownloadBeginTimeMs(remoteModel);
            if (modelDownloadBeginTimeMs == 0) {
                zza.d("Model downloaded without its beginning time recorded.");
            } else {
                long modelFirstUseTimeMs = sharedPrefManager.getModelFirstUseTimeMs(remoteModel);
                if (modelFirstUseTimeMs == 0) {
                    modelFirstUseTimeMs = SystemClock.elapsedRealtime();
                    sharedPrefManager.setModelFirstUseTimeMs(remoteModel, modelFirstUseTimeMs);
                }
                zzouVar.zzf(Long.valueOf(modelFirstUseTimeMs - modelDownloadBeginTimeMs));
            }
        }
        return zzouVar.zzh();
    }
}
