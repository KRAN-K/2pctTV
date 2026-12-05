package com.google.mlkit.common.sdkinternal.model;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import defpackage.ci1;
import defpackage.he6;
import defpackage.v06;
import defpackage.ye6;
import java.io.File;
import java.nio.MappedByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class RemoteModelLoader {
    private static final ci1 zza = new ci1("RemoteModelLoader");
    private static final Map zzb = new HashMap();
    private final MlKitContext zzc;
    private final RemoteModel zzd;
    private final RemoteModelDownloadManager zze;
    private final RemoteModelFileManager zzf;
    private final RemoteModelLoaderHelper zzg;
    private final he6 zzh;
    private boolean zzi;

    private RemoteModelLoader(MlKitContext mlKitContext, RemoteModel remoteModel, ModelValidator modelValidator, RemoteModelLoaderHelper remoteModelLoaderHelper, RemoteModelFileMover remoteModelFileMover) {
        RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(mlKitContext, remoteModel, modelValidator, new ModelFileHelper(mlKitContext), remoteModelFileMover);
        this.zzf = remoteModelFileManager;
        this.zzi = true;
        this.zze = RemoteModelDownloadManager.getInstance(mlKitContext, remoteModel, new ModelFileHelper(mlKitContext), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext.get(ModelInfoRetrieverInterop.class));
        this.zzg = remoteModelLoaderHelper;
        this.zzc = mlKitContext;
        this.zzd = remoteModel;
        this.zzh = ye6.d();
    }

    public static synchronized RemoteModelLoader getInstance(MlKitContext mlKitContext, RemoteModel remoteModel, ModelValidator modelValidator, RemoteModelLoaderHelper remoteModelLoaderHelper, RemoteModelFileMover remoteModelFileMover) {
        String uniqueModelNameForPersist;
        Map map;
        try {
            uniqueModelNameForPersist = remoteModel.getUniqueModelNameForPersist();
            map = zzb;
            if (!map.containsKey(uniqueModelNameForPersist)) {
                map.put(uniqueModelNameForPersist, new RemoteModelLoader(mlKitContext, remoteModel, modelValidator, remoteModelLoaderHelper, remoteModelFileMover));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (RemoteModelLoader) map.get(uniqueModelNameForPersist);
    }

    private final MappedByteBuffer zza(String str) throws MlKitException {
        return this.zzg.loadModelAtPath(str);
    }

    private final MappedByteBuffer zzb(File file) throws MlKitException {
        try {
            return zza(file.getAbsolutePath());
        } catch (Exception e) {
            this.zzf.zzc(file);
            throw new MlKitException("Failed to load newly downloaded model.", 14, e);
        }
    }

    public RemoteModel getRemoteModel() {
        return this.zzd;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00ad A[Catch: all -> 0x002b, TryCatch #1 {all -> 0x002b, blocks: (B:3:0x0001, B:7:0x001b, B:9:0x0023, B:28:0x00ad, B:30:0x00ba, B:32:0x00c0, B:35:0x00c6, B:36:0x00e4, B:37:0x00e5, B:13:0x002e, B:15:0x0043, B:18:0x004c, B:20:0x0068, B:22:0x0070, B:23:0x0080, B:25:0x0088, B:26:0x009f), top: B:45:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ba A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #1 {all -> 0x002b, blocks: (B:3:0x0001, B:7:0x001b, B:9:0x0023, B:28:0x00ad, B:30:0x00ba, B:32:0x00c0, B:35:0x00c6, B:36:0x00e4, B:37:0x00e5, B:13:0x002e, B:15:0x0043, B:18:0x004c, B:20:0x0068, B:22:0x0070, B:23:0x0080, B:25:0x0088, B:26:0x009f), top: B:45:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00e5 A[Catch: all -> 0x002b, TRY_LEAVE, TryCatch #1 {all -> 0x002b, blocks: (B:3:0x0001, B:7:0x001b, B:9:0x0023, B:28:0x00ad, B:30:0x00ba, B:32:0x00c0, B:35:0x00c6, B:36:0x00e4, B:37:0x00e5, B:13:0x002e, B:15:0x0043, B:18:0x004c, B:20:0x0068, B:22:0x0070, B:23:0x0080, B:25:0x0088, B:26:0x009f), top: B:45:0x0001, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public synchronized MappedByteBuffer load() throws MlKitException {
        MappedByteBuffer mappedByteBufferZza;
        MappedByteBuffer mappedByteBufferZzb;
        String strZzb;
        try {
            ci1 ci1Var = zza;
            ci1Var.a("Try to load newly downloaded model file.");
            RemoteModelDownloadManager remoteModelDownloadManager = this.zze;
            boolean z = this.zzi;
            Long downloadingId = remoteModelDownloadManager.getDownloadingId();
            String downloadingModelHash = remoteModelDownloadManager.getDownloadingModelHash();
            mappedByteBufferZza = null;
            if (downloadingId == null || downloadingModelHash == null) {
                ci1Var.a("No new model is downloading.");
                this.zze.removeOrCancelDownload();
            } else {
                Integer downloadingModelStatusCode = this.zze.getDownloadingModelStatusCode();
                if (downloadingModelStatusCode == null) {
                    this.zze.removeOrCancelDownload();
                } else {
                    ci1Var.a("Download Status code: ".concat(downloadingModelStatusCode.toString()));
                    if (downloadingModelStatusCode.intValue() == 8) {
                        File fileZzi = this.zze.zzi(downloadingModelHash);
                        if (fileZzi != null) {
                            mappedByteBufferZzb = zzb(fileZzi);
                            ci1Var.a("Moved the downloaded model to private folder successfully: ".concat(String.valueOf(fileZzi.getParent())));
                            this.zze.updateLatestModelHashAndType(downloadingModelHash);
                            if (z && this.zzf.zzd(fileZzi)) {
                                ci1Var.a("All old models are deleted.");
                                mappedByteBufferZzb = zzb(this.zzf.zza(fileZzi));
                            }
                        }
                        if (mappedByteBufferZzb == null) {
                            ci1Var.a("Loading existing model file.");
                            strZzb = this.zzf.zzb();
                            if (strZzb == null) {
                                ci1Var.a("No existing model file");
                            } else {
                                try {
                                    mappedByteBufferZza = zza(strZzb);
                                } catch (Exception e) {
                                    this.zzf.zzc(new File(strZzb));
                                    SharedPrefManager.getInstance(this.zzc).clearLatestModelHash(this.zzd);
                                    throw new MlKitException("Failed to load an already downloaded model.", 14, e);
                                }
                            }
                        } else {
                            this.zzi = false;
                            mappedByteBufferZza = mappedByteBufferZzb;
                        }
                    } else if (downloadingModelStatusCode.intValue() == 16) {
                        this.zzh.a(v06.C(), this.zzd, this.zze.getFailureReason(downloadingId));
                        this.zze.removeOrCancelDownload();
                    }
                }
            }
            mappedByteBufferZzb = null;
            if (mappedByteBufferZzb == null) {
                ci1Var.a("Loading existing model file.");
                strZzb = this.zzf.zzb();
                if (strZzb == null) {
                    ci1Var.a("No existing model file");
                } else {
                    mappedByteBufferZza = zza(strZzb);
                }
            } else {
                this.zzi = false;
                mappedByteBufferZza = mappedByteBufferZzb;
            }
        } catch (Throwable th) {
            throw th;
        }
        return mappedByteBufferZza;
    }
}
