package com.google.mlkit.common.sdkinternal.model;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.ModelType;
import defpackage.c50;
import defpackage.ci1;
import defpackage.e36;
import defpackage.he6;
import defpackage.i94;
import defpackage.md6;
import defpackage.od6;
import defpackage.p36;
import defpackage.v06;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzc extends BroadcastReceiver {
    final /* synthetic */ RemoteModelDownloadManager zza;
    private final long zzb;
    private final i94 zzc;

    public /* synthetic */ zzc(RemoteModelDownloadManager remoteModelDownloadManager, long j, i94 i94Var, zzb zzbVar) {
        this.zza = remoteModelDownloadManager;
        this.zzb = j;
        this.zzc = i94Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        long longExtra = intent.getLongExtra("extra_download_id", -1L);
        if (longExtra != this.zzb) {
            return;
        }
        RemoteModelDownloadManager remoteModelDownloadManager = this.zza;
        Integer downloadingModelStatusCode = remoteModelDownloadManager.getDownloadingModelStatusCode();
        synchronized (remoteModelDownloadManager) {
            try {
                this.zza.zze.getApplicationContext().unregisterReceiver(this);
            } catch (IllegalArgumentException unused) {
                ci1 ci1Var = RemoteModelDownloadManager.zza;
                if (Log.isLoggable(ci1Var.a, 5)) {
                    ci1Var.e("Exception thrown while trying to unregister the broadcast receiver for the download");
                }
            }
            this.zza.zzc.remove(this.zzb);
            this.zza.zzd.remove(this.zzb);
        }
        if (downloadingModelStatusCode != null) {
            if (downloadingModelStatusCode.intValue() == 16) {
                RemoteModelDownloadManager remoteModelDownloadManager2 = this.zza;
                he6 he6Var = remoteModelDownloadManager2.zzi;
                v06 v06VarC = v06.C();
                RemoteModel remoteModel = remoteModelDownloadManager2.zzg;
                Long lValueOf = Long.valueOf(longExtra);
                he6Var.a(v06VarC, remoteModel, remoteModelDownloadManager2.getFailureReason(lValueOf));
                this.zzc.a(this.zza.zzl(lValueOf));
                return;
            }
            if (downloadingModelStatusCode.intValue() == 8) {
                RemoteModelDownloadManager remoteModelDownloadManager3 = this.zza;
                he6 he6Var2 = remoteModelDownloadManager3.zzi;
                v06 v06VarC2 = v06.C();
                RemoteModel remoteModel2 = remoteModelDownloadManager3.zzg;
                md6 md6VarA = od6.a();
                md6VarA.a = e36.NO_ERROR;
                md6VarA.c = true;
                md6VarA.g = (byte) (md6VarA.g | 2);
                ModelType modelType = this.zza.zzg.getModelType();
                if (modelType == null) {
                    throw new NullPointerException("Null modelType");
                }
                md6VarA.d = modelType;
                md6VarA.e = p36.SUCCEEDED;
                od6 od6VarA = md6VarA.a();
                he6Var2.getClass();
                MLTaskExecutor.workerThreadExecutor().execute(new c50(he6Var2, v06VarC2, od6VarA, remoteModel2, 5, false));
                this.zzc.b(null);
                return;
            }
        }
        RemoteModelDownloadManager remoteModelDownloadManager4 = this.zza;
        remoteModelDownloadManager4.zzi.a(v06.C(), remoteModelDownloadManager4.zzg, 0);
        this.zzc.a(new MlKitException("Model downloading failed", 13));
    }
}
