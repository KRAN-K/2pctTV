package com.google.mlkit.nl.translate.internal;

import com.google.android.gms.internal.mlkit_translate.zznh;
import com.google.android.gms.internal.mlkit_translate.zzoe;
import com.google.android.gms.internal.mlkit_translate.zzoq;
import com.google.android.gms.internal.mlkit_translate.zzor;
import com.google.android.gms.internal.mlkit_translate.zzoz;
import com.google.android.gms.internal.mlkit_translate.zzuy;
import com.google.android.gms.internal.mlkit_translate.zzvd;
import com.google.android.gms.internal.mlkit_translate.zzvl;
import com.google.mlkit.common.model.DownloadConditions;
import com.google.mlkit.common.model.RemoteModel;
import com.google.mlkit.common.sdkinternal.MLTaskExecutor;
import com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface;
import com.google.mlkit.nl.translate.TranslateLanguage;
import com.google.mlkit.nl.translate.TranslateRemoteModel;
import defpackage.g94;
import defpackage.j94;
import defpackage.jw1;
import defpackage.m31;
import defpackage.mu2;
import defpackage.pi6;
import defpackage.q86;
import defpackage.rj0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzam implements RemoteModelManagerInterface {
    public static final /* synthetic */ int zza = 0;
    private final zzuy zzb = zzvl.zzb("translate");
    private final zzz zzc;
    private final g94 zzd;

    public zzam(zzz zzzVar, zzp zzpVar) {
        this.zzc = zzzVar;
        this.zzd = zzpVar.getMigrationTask();
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ g94 deleteDownloadedModel(RemoteModel remoteModel) {
        final TranslateRemoteModel translateRemoteModel = (TranslateRemoteModel) remoteModel;
        if (translateRemoteModel.getLanguage().equals(TranslateLanguage.ENGLISH)) {
            return q86.e(null);
        }
        pi6 pi6VarG = this.zzd.g(MLTaskExecutor.workerThreadExecutor(), new rj0() { // from class: com.google.mlkit.nl.translate.internal.zzak
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                return this.zza.zzd(translateRemoteModel, g94Var);
            }
        });
        pi6VarG.b(new mu2() { // from class: com.google.mlkit.nl.translate.internal.zzal
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var) {
                this.zza.zze(g94Var);
            }
        });
        return pi6VarG;
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final /* bridge */ /* synthetic */ g94 download(RemoteModel remoteModel, final DownloadConditions downloadConditions) {
        final TranslateRemoteModel translateRemoteModel = (TranslateRemoteModel) remoteModel;
        return translateRemoteModel.getLanguage().equals(TranslateLanguage.ENGLISH) ? q86.e(null) : this.zzd.h(MLTaskExecutor.workerThreadExecutor(), new rj0() { // from class: com.google.mlkit.nl.translate.internal.zzag
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                return this.zza.zzb(translateRemoteModel, downloadConditions, g94Var);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    public final g94 getDownloadedModels() {
        List<String> allLanguages = TranslateLanguage.getAllLanguages();
        final ArrayList arrayList = new ArrayList(allLanguages.size());
        ArrayList arrayList2 = new ArrayList(allLanguages.size());
        com.google.android.gms.internal.mlkit_translate.zzal zzalVarListIterator = ((com.google.android.gms.internal.mlkit_translate.zzt) allLanguages).listIterator(0);
        while (zzalVarListIterator.hasNext()) {
            TranslateRemoteModel translateRemoteModelBuild = new TranslateRemoteModel.Builder((String) zzalVarListIterator.next()).build();
            arrayList.add(translateRemoteModelBuild);
            arrayList2.add(isModelDownloaded(translateRemoteModelBuild));
        }
        jw1 jw1Var = j94.a;
        return (arrayList2.isEmpty() ? q86.e(Collections.EMPTY_LIST) : q86.g(arrayList2).g(jw1Var, new m31(arrayList2))).g(jw1Var, new rj0() { // from class: com.google.mlkit.nl.translate.internal.zzaj
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                List list = (List) g94Var.j();
                HashSet hashSet = new HashSet();
                for (int i = 0; i < list.size(); i++) {
                    if (((Boolean) list.get(i)).booleanValue()) {
                        hashSet.add((TranslateRemoteModel) arrayList.get(i));
                    }
                }
                return hashSet;
            }
        });
    }

    @Override // com.google.mlkit.common.sdkinternal.model.RemoteModelManagerInterface
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final g94 isModelDownloaded(final TranslateRemoteModel translateRemoteModel) {
        if (translateRemoteModel.getLanguage().equals(TranslateLanguage.ENGLISH)) {
            return q86.e(Boolean.TRUE);
        }
        pi6 pi6VarG = this.zzd.g(MLTaskExecutor.workerThreadExecutor(), new rj0() { // from class: com.google.mlkit.nl.translate.internal.zzah
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                return this.zza.zzc(translateRemoteModel, g94Var);
            }
        });
        pi6VarG.b(new mu2() { // from class: com.google.mlkit.nl.translate.internal.zzai
            @Override // defpackage.mu2
            public final void onComplete(g94 g94Var) {
                this.zza.zzf(g94Var);
            }
        });
        return pi6VarG;
    }

    public final /* synthetic */ g94 zzb(TranslateRemoteModel translateRemoteModel, DownloadConditions downloadConditions, g94 g94Var) throws Exception {
        return this.zzc.zza(translateRemoteModel, true).zzb(downloadConditions);
    }

    public final /* synthetic */ Boolean zzc(TranslateRemoteModel translateRemoteModel, g94 g94Var) throws Exception {
        return Boolean.valueOf(this.zzc.zza(translateRemoteModel, false).zzf());
    }

    public final /* synthetic */ Void zzd(TranslateRemoteModel translateRemoteModel, g94 g94Var) throws Exception {
        this.zzc.zza(translateRemoteModel, true).zze();
        return null;
    }

    public final /* synthetic */ void zze(g94 g94Var) {
        boolean zL = g94Var.l();
        zzor zzorVar = new zzor();
        zznh zznhVar = new zznh();
        zznhVar.zzb(zzoz.BASE_TRANSLATE);
        zznhVar.zza(Boolean.valueOf(zL));
        zzorVar.zzf(zznhVar.zzc());
        this.zzb.zzd(zzvd.zzf(zzorVar), zzoq.REMOTE_MODEL_DELETE_ON_DEVICE);
    }

    public final /* synthetic */ void zzf(g94 g94Var) {
        Boolean bool = (Boolean) g94Var.j();
        bool.booleanValue();
        zzor zzorVar = new zzor();
        zzoe zzoeVar = new zzoe();
        zzoeVar.zzb(zzoz.BASE_TRANSLATE);
        zzoeVar.zza(bool);
        zzorVar.zzh(zzoeVar.zzc());
        this.zzb.zzd(zzvd.zzf(zzorVar), zzoq.REMOTE_MODEL_IS_DOWNLOADED);
    }
}
