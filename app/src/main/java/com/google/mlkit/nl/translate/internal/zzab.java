package com.google.mlkit.nl.translate.internal;

import com.google.android.gms.internal.mlkit_translate.zzbm;
import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import defpackage.ci1;
import defpackage.g94;
import defpackage.i94;
import defpackage.j40;
import defpackage.k26;
import defpackage.pi6;
import defpackage.q86;
import defpackage.rj0;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzab {
    public static final /* synthetic */ int zza = 0;
    private static final ci1 zzb = new ci1("TranslateModelLoader");
    private final zzh zzc;
    private final zzy zzd;
    private g94 zze;
    private j40 zzf;

    public /* synthetic */ zzab(zzh zzhVar, zzy zzyVar, zzaa zzaaVar) {
        this.zzc = zzhVar;
        this.zzd = zzyVar;
    }

    private final void zzg() throws MlKitException {
        if (this.zzc.zzj()) {
            return;
        }
        zzb.a("No existing model file");
        throw new MlKitException("No existing model file", 13);
    }

    public final g94 zza(DownloadConditions downloadConditions, g94 g94Var) throws Exception {
        return ((pi6) g94Var).d ? q86.e(com.google.android.gms.internal.mlkit_translate.zze.zzb()) : this.zzc.zza(downloadConditions);
    }

    public final g94 zzb(final DownloadConditions downloadConditions) {
        k26.b(MLTaskExecutor.getInstance().getHandler());
        if (this.zze == null) {
            zzb.a("Initial loading, check for model updates.");
            j40 j40Var = new j40();
            this.zzf = j40Var;
            final i94 i94Var = new i94(j40Var.a);
            MLTaskExecutor.getInstance().scheduleRunnableDelayed(new Runnable() { // from class: com.google.mlkit.nl.translate.internal.zzu
                @Override // java.lang.Runnable
                public final void run() {
                    int i = zzab.zza;
                    i94Var.d(null);
                }
            }, (long) (this.zzd.zza * 1000.0d));
            this.zze = i94Var.a.h(zzbm.zza(), new rj0() { // from class: com.google.mlkit.nl.translate.internal.zzv
                @Override // defpackage.rj0
                public final Object then(g94 g94Var) {
                    return this.zza.zza(downloadConditions, g94Var);
                }
            }).g(zzbm.zza(), new rj0() { // from class: com.google.mlkit.nl.translate.internal.zzw
                @Override // defpackage.rj0
                public final Object then(g94 g94Var) throws Exception {
                    this.zza.zzc(g94Var);
                    return null;
                }
            });
        }
        return this.zze.g(zzbm.zza(), new rj0() { // from class: com.google.mlkit.nl.translate.internal.zzx
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                return this.zza.zzd(g94Var);
            }
        });
    }

    public final /* synthetic */ Void zzc(g94 g94Var) throws Exception {
        this.zze = null;
        Exception excI = g94Var.i();
        if (excI != null) {
            zzy.zzb(this.zzd);
        }
        if (excI != null || !((com.google.android.gms.internal.mlkit_translate.zze) g94Var.j()).zza()) {
            throw new MlKitException("Model not downloaded.", 13, excI);
        }
        this.zzd.zza = 0.0d;
        zzg();
        return null;
    }

    public final /* synthetic */ Void zzd(g94 g94Var) throws Exception {
        if (g94Var.l()) {
            return (Void) g94Var.j();
        }
        try {
            zzb.a("Try to load newly downloaded model file.");
            if (this.zzc.zzb() != null) {
                return null;
            }
            throw new MlKitException("Newly downloaded model file could not be loaded.", 13);
        } catch (MlKitException unused) {
            zzb.a("Loading existing model file.");
            zzg();
            return null;
        }
    }

    public final void zze() throws MlKitException {
        j40 j40Var = this.zzf;
        if (j40Var != null) {
            j40Var.a();
        }
        this.zzc.zzf();
        this.zze = null;
    }

    public final boolean zzf() {
        return this.zzc.zzj();
    }
}
