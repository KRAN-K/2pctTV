package com.google.mlkit.nl.translate.internal;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover;
import defpackage.ci1;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzaf implements RemoteModelFileMover {
    private static final ci1 zza = new ci1("TranslateModelMover");
    private final MlKitContext zzb;
    private final String zzc;

    public zzaf(MlKitContext mlKitContext, String str) {
        this.zzb = mlKitContext;
        this.zzc = str;
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover
    public final File getModelFileDestination() throws MlKitException {
        ModelFileHelper modelFileHelper = new ModelFileHelper(this.zzb);
        File modelDir = modelFileHelper.getModelDir(this.zzc, ModelType.TRANSLATE);
        return new File(modelDir, String.valueOf(modelFileHelper.getLatestCachedModelVersion(modelDir) + 1));
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelFileMover
    public final File moveAllFilesFromPrivateTempToPrivateDestination(File file) throws MlKitException {
        File modelFileDestination = getModelFileDestination();
        if (file.renameTo(modelFileDestination)) {
            zza.a("Rename to serving model successfully");
            modelFileDestination.setExecutable(false);
            modelFileDestination.setWritable(false);
            return modelFileDestination;
        }
        ci1 ci1Var = zza;
        ci1Var.a("Rename to serving model failed, remove the temp file.");
        if (file.delete()) {
            return null;
        }
        ci1Var.a("Failed to delete the temp file: ".concat(String.valueOf(file.getAbsolutePath())));
        return null;
    }
}
