package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.content.res.Resources;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.CommonUtils;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.OptionalModuleUtils;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import defpackage.g94;
import defpackage.ig0;
import defpackage.j62;
import defpackage.k62;
import defpackage.n01;
import defpackage.n22;
import java.util.HashMap;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzuy {
    private static zzt zza;
    private static final zzw zzb = zzw.zzd("optional-module-barcode", OptionalModuleUtils.BARCODE_MODULE_ID);
    private final String zzc;
    private final String zzd;
    private final zzuq zze;
    private final SharedPrefManager zzf;
    private final g94 zzg;
    private final g94 zzh;
    private final String zzi;
    private final int zzj;

    public zzuy(Context context, final SharedPrefManager sharedPrefManager, zzuq zzuqVar, String str) {
        new HashMap();
        new HashMap();
        this.zzc = context.getPackageName();
        this.zzd = CommonUtils.getAppVersion(context);
        this.zzf = sharedPrefManager;
        this.zze = zzuqVar;
        zzwj.zza();
        this.zzi = str;
        this.zzg = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_translate.zzuv
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza();
            }
        });
        MLTaskExecutor mLTaskExecutor = MLTaskExecutor.getInstance();
        Objects.requireNonNull(sharedPrefManager);
        this.zzh = mLTaskExecutor.scheduleCallable(new Callable() { // from class: com.google.android.gms.internal.mlkit_translate.zzuw
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return sharedPrefManager.getMlSdkInstanceId();
            }
        });
        zzw zzwVar = zzb;
        this.zzj = zzwVar.containsKey(str) ? n01.c(context, (String) zzwVar.get(str), false) : -1;
    }

    private static synchronized zzt zzg() {
        try {
            zzt zztVar = zza;
            if (zztVar != null) {
                return zztVar;
            }
            j62 j62Var = new j62(new k62(ig0.a(Resources.getSystem().getConfiguration())));
            zzq zzqVar = new zzq();
            for (int i = 0; i < j62Var.c(); i++) {
                zzqVar.zzc(CommonUtils.languageTagFromLocale(j62Var.b(i)));
            }
            zzt zztVarZzd = zzqVar.zzd();
            zza = zztVarZzd;
            return zztVarZzd;
        } catch (Throwable th) {
            throw th;
        }
    }

    private final zzsu zzh(String str, String str2) {
        zzsu zzsuVar = new zzsu();
        zzsuVar.zzb(this.zzc);
        zzsuVar.zzc(this.zzd);
        zzsuVar.zzh(zzg());
        zzsuVar.zzg(Boolean.TRUE);
        zzsuVar.zzl(str);
        zzsuVar.zzj(str2);
        zzsuVar.zzi(this.zzh.l() ? (String) this.zzh.j() : this.zzf.getMlSdkInstanceId());
        zzsuVar.zzd(10);
        zzsuVar.zzk(Integer.valueOf(this.zzj));
        return zzsuVar;
    }

    private final String zzi() {
        if (this.zzg.l()) {
            return (String) this.zzg.j();
        }
        return n22.c.a(this.zzi);
    }

    public final String zza() throws Exception {
        return n22.c.a(this.zzi);
    }

    public final /* synthetic */ void zzb(zzup zzupVar, zzoq zzoqVar, String str) {
        zzupVar.zza(zzoqVar);
        zzupVar.zzc(zzh(zzupVar.zzd(), str));
        this.zze.zza(zzupVar);
    }

    public final /* synthetic */ void zzc(zzup zzupVar, zzvc zzvcVar, RemoteModel remoteModel) {
        zzupVar.zza(zzoq.MODEL_DOWNLOAD);
        zzupVar.zzc(zzh(zzvcVar.zze(), zzi()));
        zzupVar.zzb(zzvn.zza(remoteModel, this.zzf, zzvcVar));
        this.zze.zza(zzupVar);
    }

    public final void zzd(zzup zzupVar, zzoq zzoqVar) {
        zze(zzupVar, zzoqVar, zzi());
    }

    public final void zze(final zzup zzupVar, final zzoq zzoqVar, final String str) {
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_translate.zzuu
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(zzupVar, zzoqVar, str);
            }
        });
    }

    public final void zzf(final zzup zzupVar, final RemoteModel remoteModel, final zzvc zzvcVar) {
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: com.google.android.gms.internal.mlkit_translate.zzux
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzc(zzupVar, zzvcVar, remoteModel);
            }
        });
    }
}
