package com.google.mlkit.common.sdkinternal.model;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.LocalModel;
import com.google.mlkit.common.sdkinternal.Constants;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import defpackage.ci1;
import defpackage.he6;
import defpackage.k26;
import defpackage.v06;
import defpackage.ye6;
import java.io.File;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CustomModelLoader {
    private static final ci1 zza = new ci1("CustomModelLoader");
    private static final Map zzb = new HashMap();
    private final MlKitContext zzc;
    private final LocalModel zzd;
    private final CustomRemoteModel zze;
    private final RemoteModelDownloadManager zzf;
    private final RemoteModelFileManager zzg;
    private final he6 zzh;
    private boolean zzi;

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public interface CustomModelLoaderHelper {
        void logLoad() throws MlKitException;

        boolean tryLoad(LocalModel localModel) throws MlKitException;
    }

    private CustomModelLoader(MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        MlKitContext mlKitContext2;
        CustomRemoteModel customRemoteModel2;
        if (customRemoteModel != null) {
            mlKitContext2 = mlKitContext;
            customRemoteModel2 = customRemoteModel;
            RemoteModelFileManager remoteModelFileManager = new RemoteModelFileManager(mlKitContext2, customRemoteModel2, null, new ModelFileHelper(mlKitContext), new com.google.mlkit.common.internal.model.zza(mlKitContext, customRemoteModel.getUniqueModelNameForPersist()));
            this.zzg = remoteModelFileManager;
            this.zzf = RemoteModelDownloadManager.getInstance(mlKitContext2, customRemoteModel2, new ModelFileHelper(mlKitContext2), remoteModelFileManager, (ModelInfoRetrieverInterop) mlKitContext2.get(ModelInfoRetrieverInterop.class));
            this.zzi = true;
        } else {
            mlKitContext2 = mlKitContext;
            customRemoteModel2 = customRemoteModel;
            this.zzg = null;
            this.zzf = null;
        }
        this.zzc = mlKitContext2;
        this.zzd = localModel;
        this.zze = customRemoteModel2;
        this.zzh = ye6.d();
    }

    public static synchronized CustomModelLoader getInstance(MlKitContext mlKitContext, LocalModel localModel, CustomRemoteModel customRemoteModel) {
        String uniqueModelNameForPersist;
        Map map;
        try {
            if (customRemoteModel == null) {
                k26.h(localModel);
                uniqueModelNameForPersist = localModel.toString();
            } else {
                uniqueModelNameForPersist = customRemoteModel.getUniqueModelNameForPersist();
            }
            map = zzb;
            if (!map.containsKey(uniqueModelNameForPersist)) {
                map.put(uniqueModelNameForPersist, new CustomModelLoader(mlKitContext, localModel, customRemoteModel));
            }
        } catch (Throwable th) {
            throw th;
        }
        return (CustomModelLoader) map.get(uniqueModelNameForPersist);
    }

    private final File zza() throws MlKitException {
        RemoteModelFileManager remoteModelFileManager = this.zzg;
        k26.h(remoteModelFileManager);
        String strZzb = remoteModelFileManager.zzb();
        if (strZzb == null) {
            zza.a("No existing model file");
            return null;
        }
        File file = new File(strZzb);
        File[] fileArrListFiles = file.listFiles();
        k26.h(fileArrListFiles);
        return fileArrListFiles.length == 1 ? fileArrListFiles[0] : file;
    }

    private final void zzb() throws MlKitException {
        RemoteModelDownloadManager remoteModelDownloadManager = this.zzf;
        k26.h(remoteModelDownloadManager);
        remoteModelDownloadManager.removeOrCancelDownload();
    }

    private static final LocalModel zzc(File file) {
        if (file.isDirectory()) {
            LocalModel.Builder builder = new LocalModel.Builder();
            builder.setAbsoluteManifestFilePath(new File(file.getAbsolutePath(), Constants.AUTOML_IMAGE_LABELING_MANIFEST_JSON_FILE_NAME).toString());
            return builder.build();
        }
        LocalModel.Builder builder2 = new LocalModel.Builder();
        builder2.setAbsoluteFilePath(file.getAbsolutePath());
        return builder2.build();
    }

    public synchronized LocalModel createLocalModelByLatestExistingModel() throws MlKitException {
        zza.a("Try to get the latest existing model file.");
        File fileZza = zza();
        if (fileZza == null) {
            return null;
        }
        return zzc(fileZza);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x008c A[DONT_GENERATE] */
    /* JADX WARN: Code duplicated, block: B:27:0x008e A[Catch: all -> 0x002a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x002a, blocks: (B:3:0x0001, B:7:0x001d, B:9:0x0025, B:27:0x008e, B:13:0x002c, B:15:0x0041, B:18:0x004a, B:19:0x0061, B:21:0x0069, B:22:0x0081), top: B:32:0x0001 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x008c, please report this as an issue */
    public synchronized LocalModel createLocalModelByNewlyDownloadedModel() throws MlKitException {
        File fileZzi;
        try {
            ci1 ci1Var = zza;
            ci1Var.a("Try to get newly downloaded model file.");
            RemoteModelDownloadManager remoteModelDownloadManager = this.zzf;
            k26.h(remoteModelDownloadManager);
            Long downloadingId = remoteModelDownloadManager.getDownloadingId();
            String downloadingModelHash = this.zzf.getDownloadingModelHash();
            if (downloadingId == null || downloadingModelHash == null) {
                ci1Var.a("No new model is downloading.");
                zzb();
            } else {
                Integer downloadingModelStatusCode = this.zzf.getDownloadingModelStatusCode();
                if (downloadingModelStatusCode == null) {
                    zzb();
                } else {
                    ci1Var.a("Download Status code: ".concat(downloadingModelStatusCode.toString()));
                    if (downloadingModelStatusCode.intValue() == 8) {
                        fileZzi = this.zzf.zzi(downloadingModelHash);
                        if (fileZzi != null) {
                            ci1Var.a("Moved the downloaded model to private folder successfully: ".concat(String.valueOf(fileZzi.getParent())));
                            this.zzf.updateLatestModelHashAndType(downloadingModelHash);
                        }
                        if (fileZzi == null) {
                            return null;
                        }
                        return zzc(fileZzi);
                    }
                    if (downloadingModelStatusCode.intValue() == 16) {
                        he6 he6Var = this.zzh;
                        CustomRemoteModel customRemoteModel = this.zze;
                        v06 v06VarC = v06.C();
                        k26.h(customRemoteModel);
                        he6Var.a(v06VarC, customRemoteModel, this.zzf.getFailureReason(downloadingId));
                        zzb();
                    }
                }
            }
            fileZzi = null;
            if (fileZzi == null) {
                return null;
            }
            return zzc(fileZzi);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void deleteLatestExistingModel() throws MlKitException {
        File fileZza = zza();
        if (fileZza != null) {
            RemoteModelFileManager remoteModelFileManager = this.zzg;
            k26.h(remoteModelFileManager);
            remoteModelFileManager.zzc(fileZza);
            MlKitContext mlKitContext = this.zzc;
            CustomRemoteModel customRemoteModel = this.zze;
            SharedPrefManager sharedPrefManager = SharedPrefManager.getInstance(mlKitContext);
            k26.h(customRemoteModel);
            sharedPrefManager.clearLatestModelHash(customRemoteModel);
        }
    }

    public void deleteOldModels(LocalModel localModel) throws MlKitException {
        String absoluteFilePath = localModel.getAbsoluteFilePath();
        k26.h(absoluteFilePath);
        File parentFile = new File(absoluteFilePath).getParentFile();
        RemoteModelFileManager remoteModelFileManager = this.zzg;
        k26.h(remoteModelFileManager);
        k26.h(parentFile);
        if (!remoteModelFileManager.zzd(parentFile)) {
            zza.b("CustomModelLoader", "Failed to delete old models");
        } else {
            zza.a("All old models are deleted.");
            this.zzg.zza(parentFile);
        }
    }

    public synchronized void load(CustomModelLoaderHelper customModelLoaderHelper) throws MlKitException {
        try {
            LocalModel localModelCreateLocalModelByLatestExistingModel = this.zzd;
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByNewlyDownloadedModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
            }
            if (localModelCreateLocalModelByLatestExistingModel == null) {
                throw new MlKitException("Model is not available.", 14);
            }
            while (!customModelLoaderHelper.tryLoad(localModelCreateLocalModelByLatestExistingModel)) {
                if (this.zze != null) {
                    deleteLatestExistingModel();
                    localModelCreateLocalModelByLatestExistingModel = createLocalModelByLatestExistingModel();
                } else {
                    localModelCreateLocalModelByLatestExistingModel = null;
                }
                if (localModelCreateLocalModelByLatestExistingModel == null) {
                    customModelLoaderHelper.logLoad();
                    return;
                }
            }
            if (this.zze != null && this.zzi) {
                deleteOldModels(localModelCreateLocalModelByLatestExistingModel);
                this.zzi = false;
            }
            customModelLoaderHelper.logLoad();
        } catch (Throwable th) {
            throw th;
        }
    }
}
