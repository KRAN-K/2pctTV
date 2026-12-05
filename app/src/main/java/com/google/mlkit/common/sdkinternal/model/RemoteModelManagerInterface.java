package com.google.mlkit.common.sdkinternal.model;

import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import defpackage.g94;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public interface RemoteModelManagerInterface<RemoteT extends RemoteModel> {
    g94 deleteDownloadedModel(RemoteT remotet);

    g94 download(RemoteT remotet, DownloadConditions downloadConditions);

    g94 getDownloadedModels();

    g94 isModelDownloaded(RemoteT remotet);
}
