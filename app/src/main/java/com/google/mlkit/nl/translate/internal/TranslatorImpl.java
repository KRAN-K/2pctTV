package com.google.mlkit.nl.translate.internal;

import android.annotation.SuppressLint;
import android.os.SystemClock;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.google.mlkit.nl.translate.TranslateRemoteModel;
import com.google.mlkit.nl.translate.Translator;
import com.google.mlkit.nl.translate.TranslatorOptions;
import defpackage.g94;
import defpackage.gd3;
import defpackage.j40;
import defpackage.k26;
import defpackage.mu2;
import defpackage.q22;
import defpackage.q86;
import defpackage.ru2;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public final class TranslatorImpl implements Translator {
    public static final /* synthetic */ int zza = 0;
    private static final DownloadConditions zzb = new DownloadConditions.Builder().build();
    private final TranslatorOptions zzc;
    private final gd3 zzd;
    private final AtomicReference zze;
    private final zzs zzf;
    private final Executor zzg;
    private final g94 zzh;
    private final j40 zzi = new j40();
    private CloseGuard zzj;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class Factory {
        private final gd3 zza;
        private final zzi zzb;
        private final zzq zzc;
        private final zzae zzd;
        private final ExecutorSelector zze;
        private final zzp zzf;
        private final CloseGuard.Factory zzg;

        public Factory(gd3 gd3Var, zzi zziVar, zzq zzqVar, zzae zzaeVar, ExecutorSelector executorSelector, zzp zzpVar, CloseGuard.Factory factory) {
            this.zze = executorSelector;
            this.zzf = zzpVar;
            this.zza = gd3Var;
            this.zzc = zzqVar;
            this.zzb = zziVar;
            this.zzd = zzaeVar;
            this.zzg = factory;
        }

        public final Translator zza(TranslatorOptions translatorOptions) {
            zzs zzsVarZza = this.zzc.zza(translatorOptions.zza());
            TranslatorImpl translatorImpl = new TranslatorImpl(translatorOptions, this.zza, (TranslateJni) this.zzb.get(translatorOptions), zzsVarZza, this.zze.getExecutorToUse(translatorOptions.zzf()), this.zzf, null);
            TranslatorImpl.zzb(translatorImpl, this.zzg, this.zzd);
            return translatorImpl;
        }
    }

    public /* synthetic */ TranslatorImpl(TranslatorOptions translatorOptions, gd3 gd3Var, TranslateJni translateJni, zzs zzsVar, Executor executor, zzp zzpVar, zzar zzarVar) {
        this.zzc = translatorOptions;
        this.zzd = gd3Var;
        this.zze = new AtomicReference(translateJni);
        this.zzf = zzsVar;
        this.zzg = executor;
        this.zzh = zzpVar.getMigrationTask();
    }

    public static /* bridge */ /* synthetic */ void zzb(final TranslatorImpl translatorImpl, CloseGuard.Factory factory, zzae zzaeVar) {
        translatorImpl.zzj = factory.create(translatorImpl, 1, new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzan
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzc();
            }
        });
        ((TranslateJni) translatorImpl.zze.get()).pin();
        translatorImpl.zzf.zzx();
        zzaeVar.zzb();
    }

    @Override // com.google.mlkit.nl.translate.Translator, java.io.Closeable, java.lang.AutoCloseable
    @ru2(q22.ON_DESTROY)
    public void close() {
        this.zzj.close();
    }

    @Override // com.google.mlkit.nl.translate.Translator
    public final g94 downloadModelIfNeeded() {
        DownloadConditions downloadConditions = zzb;
        return this.zzh.h(MLTaskExecutor.workerThreadExecutor(), new zzaq(this, downloadConditions));
    }

    @Override // com.google.mlkit.nl.translate.Translator
    public final g94 translate(final String str) {
        k26.i(str, "Input can't be null");
        final TranslateJni translateJni = (TranslateJni) this.zze.get();
        k26.j("Translator has been closed", translateJni != null);
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final boolean z = !translateJni.isLoaded();
        g94 g94VarCallAfterLoad = translateJni.callAfterLoad(this.zzg, new Callable() { // from class: com.google.mlkit.nl.translate.internal.zzao
            @Override // java.util.concurrent.Callable
            public final Object call() {
                int i = TranslatorImpl.zza;
                return translateJni.zzd(str);
            }
        }, this.zzi.a);
        g94VarCallAfterLoad.b(new mu2() { // from class: com.google.mlkit.nl.translate.internal.zzap
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var) {
                this.zza.zzd(str, z, jElapsedRealtime, g94Var);
            }
        });
        return g94VarCallAfterLoad;
    }

    public final /* synthetic */ g94 zza(DownloadConditions downloadConditions, g94 g94Var) throws Exception {
        com.google.android.gms.internal.mlkit_translate.zzy zzyVarZzd;
        k26.b(MLTaskExecutor.getInstance().getHandler());
        com.google.android.gms.internal.mlkit_translate.zzq zzqVar = new com.google.android.gms.internal.mlkit_translate.zzq();
        TranslatorOptions translatorOptions = this.zzc;
        String strZzd = translatorOptions.zzd();
        String strZze = translatorOptions.zze();
        int i = zzac.zza;
        if (strZzd.equals(strZze)) {
            zzyVarZzd = com.google.android.gms.internal.mlkit_translate.zzy.zzj();
        } else {
            com.google.android.gms.internal.mlkit_translate.zzx zzxVar = new com.google.android.gms.internal.mlkit_translate.zzx();
            if (!strZzd.equals(TranslateLanguage.ENGLISH)) {
                zzxVar.zzc(strZzd);
            }
            if (!strZze.equals(TranslateLanguage.ENGLISH)) {
                zzxVar.zzc(strZze);
            }
            zzyVarZzd = zzxVar.zzd();
        }
        com.google.android.gms.internal.mlkit_translate.zzak it = zzyVarZzd.iterator();
        while (it.hasNext()) {
            zzqVar.zzc(((zzz) this.zzd.get()).zza(new TranslateRemoteModel.Builder((String) it.next()).build(), true).zzb(downloadConditions));
        }
        return q86.g(zzqVar.zzd());
    }

    public final /* synthetic */ void zzc() {
        this.zzi.a();
        TranslateJni translateJni = (TranslateJni) this.zze.getAndSet(null);
        k26.k(translateJni != null);
        translateJni.unpin(this.zzg);
    }

    public final /* synthetic */ void zzd(String str, boolean z, long j, g94 g94Var) {
        this.zzf.zzy(str, z, SystemClock.elapsedRealtime() - j, g94Var);
    }

    @Override // com.google.mlkit.nl.translate.Translator
    public final g94 downloadModelIfNeeded(DownloadConditions downloadConditions) {
        return this.zzh.h(MLTaskExecutor.workerThreadExecutor(), new zzaq(this, downloadConditions));
    }
}
