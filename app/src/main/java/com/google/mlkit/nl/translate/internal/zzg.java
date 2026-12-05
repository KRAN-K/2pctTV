package com.google.mlkit.nl.translate.internal;

import android.app.DownloadManager;
import android.content.Context;
import com.google.android.gms.internal.mlkit_translate.zztc;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.nl.translate.TranslateRemoteModel;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzg {
    private final MlKitContext zza;
    private final Context zzb;
    private final zzq zzc;
    private final zzae zzd;
    private final ModelFileHelper zze;
    private final SharedPrefManager zzf;

    public zzg(MlKitContext mlKitContext, Context context, zzq zzqVar, zzae zzaeVar, ModelFileHelper modelFileHelper, SharedPrefManager sharedPrefManager) {
        this.zza = mlKitContext;
        this.zzb = context;
        this.zzc = zzqVar;
        this.zzd = zzaeVar;
        this.zze = modelFileHelper;
        this.zzf = sharedPrefManager;
    }

    public final zzh zza(TranslateRemoteModel translateRemoteModel) {
        String[] strArrSplit = translateRemoteModel.getUniqueModelNameForPersist().split("_");
        zztc zztcVar = new zztc();
        zztcVar.zza(strArrSplit[0]);
        zztcVar.zzb(strArrSplit[1]);
        zzs zzsVarZza = this.zzc.zza(zztcVar.zzc());
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(this.zza, translateRemoteModel, null, this.zze, new zzaf(this.zza, zzac.zzb(translateRemoteModel.getLanguage())));
        zzt zztVar = new zzt(zzsVarZza);
        DownloadManager downloadManager = (DownloadManager) this.zzb.getSystemService("download");
        zzb zzbVar = new zzb();
        return new zzh(this.zzb, remoteModelFileManager, translateRemoteModel, this.zzd, zzsVarZza, zztVar, downloadManager, this.zze, this.zzf, zzbVar);
    }
}
