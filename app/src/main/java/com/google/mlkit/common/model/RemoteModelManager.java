package com.google.mlkit.common.model;

import com.google.mlkit.common.MlKitException;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import defpackage.cd2;
import defpackage.g94;
import defpackage.gd3;
import defpackage.k26;
import defpackage.q86;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class RemoteModelManager {
    private final Map zza = new HashMap();

    /* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
    public static class RemoteModelManagerRegistration {
        private final Class zza;
        private final gd3 zzb;

        public <RemoteT extends RemoteModel> RemoteModelManagerRegistration(Class<RemoteT> cls, gd3 gd3Var) {
            this.zza = cls;
            this.zzb = gd3Var;
        }

        public final gd3 zza() {
            return this.zzb;
        }

        public final Class zzb() {
            return this.zza;
        }
    }

    public RemoteModelManager(Set<RemoteModelManagerRegistration> set) {
        for (RemoteModelManagerRegistration remoteModelManagerRegistration : set) {
            this.zza.put(remoteModelManagerRegistration.zzb(), remoteModelManagerRegistration.zza());
        }
    }

    public static synchronized RemoteModelManager getInstance() {
        return (RemoteModelManager) MlKitContext.getInstance().get(RemoteModelManager.class);
    }

    private final RemoteModelManagerInterface zza(Class cls) {
        gd3 gd3Var = (gd3) this.zza.get(cls);
        k26.h(gd3Var);
        return (RemoteModelManagerInterface) gd3Var.get();
    }

    public g94 deleteDownloadedModel(RemoteModel remoteModel) {
        k26.i(remoteModel, "RemoteModel cannot be null");
        return zza(remoteModel.getClass()).deleteDownloadedModel(remoteModel);
    }

    public g94 download(RemoteModel remoteModel, DownloadConditions downloadConditions) {
        k26.i(remoteModel, "RemoteModel cannot be null");
        k26.i(downloadConditions, "DownloadConditions cannot be null");
        return this.zza.containsKey(remoteModel.getClass()) ? zza(remoteModel.getClass()).download(remoteModel, downloadConditions) : q86.d(new MlKitException(cd2.p("Feature model '", remoteModel.getClass().getSimpleName(), "' doesn't have a corresponding modelmanager registered."), 13));
    }

    public <T extends RemoteModel> g94 getDownloadedModels(Class<T> cls) {
        gd3 gd3Var = (gd3) this.zza.get(cls);
        k26.h(gd3Var);
        return ((RemoteModelManagerInterface) gd3Var.get()).getDownloadedModels();
    }

    public g94 isModelDownloaded(RemoteModel remoteModel) {
        k26.i(remoteModel, "RemoteModel cannot be null");
        return zza(remoteModel.getClass()).isModelDownloaded(remoteModel);
    }
}
