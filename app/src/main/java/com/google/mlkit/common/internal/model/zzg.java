package com.google.mlkit.common.internal.model;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.ModelInfoRetrieverInterop;
import com.google.mlkit.common.sdkinternal.model.RemoteModelDownloadManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileManager;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import defpackage.c50;
import defpackage.f36;
import defpackage.g94;
import defpackage.he6;
import defpackage.i94;
import defpackage.j44;
import defpackage.jl2;
import defpackage.k26;
import defpackage.mu2;
import defpackage.n22;
import defpackage.pi6;
import defpackage.q26;
import defpackage.q86;
import defpackage.rt0;
import defpackage.t16;
import defpackage.v06;
import defpackage.v36;
import defpackage.ye6;
import defpackage.zt5;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzg implements RemoteModelManagerInterface {
    private final MlKitContext zza;
    private final he6 zzb;

    public zzg(MlKitContext mlKitContext) {
        he6 he6VarD = ye6.d();
        this.zza = mlKitContext;
        this.zzb = he6VarD;
    }

    private final RemoteModelDownloadManager zze(CustomRemoteModel customRemoteModel) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(this.zza, customRemoteModel, null, new ModelFileHelper(this.zza), new zza(this.zza, customRemoteModel.getUniqueModelNameForPersist()));
        MlKitContext mlKitContext = this.zza;
        return RemoteModelDownloadManager.getInstance(this.zza, customRemoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext.get(ModelInfoRetrieverInterop.class));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final g94 deleteDownloadedModel(RemoteModel remoteModel) {
        final CustomRemoteModel customRemoteModel = (CustomRemoteModel) remoteModel;
        final i94 i94Var = new i94();
        MLTaskExecutor.workerThreadExecutor().execute(new Runnable() { // from class: com.google.mlkit.common.internal.model.zzb
            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzb(customRemoteModel, i94Var);
            }
        });
        mu2 mu2Var = new mu2() { // from class: com.google.mlkit.common.internal.model.zzc
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var) throws Throwable {
                this.zza.zzc(g94Var);
            }
        };
        pi6 pi6Var = i94Var.a;
        pi6Var.b(mu2Var);
        return pi6Var;
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final g94 download(RemoteModel remoteModel, DownloadConditions downloadConditions) {
        final RemoteModelDownloadManager remoteModelDownloadManagerZze = zze((CustomRemoteModel) remoteModel);
        remoteModelDownloadManagerZze.setDownloadConditions(downloadConditions);
        pi6 pi6VarE = q86.e(null);
        Executor executorWorkerThreadExecutor = MLTaskExecutor.workerThreadExecutor();
        j44 j44Var = new j44() { // from class: com.google.mlkit.common.internal.model.zzd
            @Override // defpackage.j44
            public final g94 then(Object obj) {
                return remoteModelDownloadManagerZze.ensureModelDownloaded();
            }
        };
        pi6 pi6Var = new pi6();
        pi6VarE.b.s(new zt5(executorWorkerThreadExecutor, j44Var, pi6Var));
        pi6VarE.r();
        return pi6Var;
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final g94 getDownloadedModels() {
        return q86.d(new MlKitException("Custom Remote model does not support listing downloaded models", 12));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ g94 isModelDownloaded(RemoteModel remoteModel) {
        final CustomRemoteModel customRemoteModel = (CustomRemoteModel) remoteModel;
        g94 g94VarScheduleCallable = MLTaskExecutor.getInstance().scheduleCallable(new Callable() { // from class: com.google.mlkit.common.internal.model.zze
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zza(customRemoteModel);
            }
        });
        g94VarScheduleCallable.b(new mu2() { // from class: com.google.mlkit.common.internal.model.zzf
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var) throws Throwable {
                this.zza.zzd(g94Var);
            }
        });
        return g94VarScheduleCallable;
    }

    public final /* synthetic */ Boolean zza(CustomRemoteModel customRemoteModel) throws Exception {
        return Boolean.valueOf(zze(customRemoteModel).isModelDownloadedAndValid());
    }

    public final /* synthetic */ void zzb(CustomRemoteModel customRemoteModel, i94 i94Var) {
        try {
            ModelFileHelper modelFileHelper = new ModelFileHelper(this.zza);
            ModelType modelType = ModelType.CUSTOM;
            String modelName = customRemoteModel.getModelName();
            k26.h(modelName);
            modelFileHelper.deleteAllModels(modelType, modelName);
            i94Var.b(null);
        } catch (RuntimeException e) {
            i94Var.a(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e));
        }
    }

    public final void zzc(g94 g94Var) throws Throwable {
        String strA;
        boolean zL = g94Var.l();
        jl2 jl2Var = new jl2();
        v06 v06Var = new v06(18, false);
        v06Var.S = v36.CUSTOM;
        v06Var.T = Boolean.valueOf(zL);
        jl2Var.e = new t16(v06Var);
        v06 v06Var2 = new v06(jl2Var);
        he6 he6Var = this.zzb;
        f36 f36Var = f36.REMOTE_MODEL_DELETE_ON_DEVICE;
        g94 g94Var2 = he6Var.e;
        if (g94Var2.l()) {
            strA = (String) g94Var2.j();
        } else {
            strA = n22.c.a(he6Var.g);
        }
        MLTaskExecutor.workerThreadExecutor().execute(new c50(he6Var, v06Var2, f36Var, strA, 4, false));
    }

    public final void zzd(g94 g94Var) throws Throwable {
        String strA;
        Boolean bool = (Boolean) g94Var.j();
        bool.getClass();
        jl2 jl2Var = new jl2();
        rt0 rt0Var = new rt0(21, false);
        rt0Var.S = v36.CUSTOM;
        rt0Var.T = bool;
        jl2Var.d = new q26(rt0Var);
        v06 v06Var = new v06(jl2Var);
        he6 he6Var = this.zzb;
        f36 f36Var = f36.REMOTE_MODEL_IS_DOWNLOADED;
        g94 g94Var2 = he6Var.e;
        if (g94Var2.l()) {
            strA = (String) g94Var2.j();
        } else {
            strA = n22.c.a(he6Var.g);
        }
        MLTaskExecutor.workerThreadExecutor().execute(new c50(he6Var, v06Var, f36Var, strA, 4, false));
    }
}
