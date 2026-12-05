package com.google.mlkit.nl.translate;

import android.content.Context;
import com.google.android.gms.internal.mlkit_translate.zzt;
import com.google.android.gms.internal.mlkit_translate.zzvy;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.nl.translate.internal.TranslatorImpl;
import com.google.mlkit.nl.translate.internal.zzad;
import com.google.mlkit.nl.translate.internal.zzae;
import com.google.mlkit.nl.translate.internal.zzam;
import com.google.mlkit.nl.translate.internal.zzp;
import com.google.mlkit.nl.translate.internal.zzq;
import com.google.mlkit.nl.translate.internal.zzy;
import com.google.mlkit.nl.translate.internal.zzz;
import defpackage.b96;
import defpackage.cf0;
import defpackage.df0;
import defpackage.me0;
import defpackage.nt0;
import defpackage.ze0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class NaturalLanguageTranslateRegistrar implements df0 {
    public static final /* synthetic */ int zza = 0;

    @Override // defpackage.df0
    public final List getComponents() {
        b96 b96VarA = me0.a(zzam.class);
        b96VarA.a(new nt0(1, 0, zzz.class));
        b96VarA.a(new nt0(1, 0, zzp.class));
        b96VarA.e = new cf0() { // from class: com.google.mlkit.nl.translate.zza
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new zzam((zzz) ze0Var.a(zzz.class), (zzp) ze0Var.a(zzp.class));
            }
        };
        me0 me0VarB = b96VarA.b();
        b96 b96VarA2 = me0.a(RemoteModelManager.RemoteModelManagerRegistration.class);
        b96VarA2.b = 1;
        b96VarA2.a(new nt0(1, 1, zzam.class));
        b96VarA2.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzb
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new RemoteModelManager.RemoteModelManagerRegistration(TranslateRemoteModel.class, ze0Var.b(zzam.class));
            }
        };
        me0 me0VarB2 = b96VarA2.b();
        b96 b96VarA3 = me0.a(zzp.class);
        b96VarA3.a(new nt0(1, 0, Context.class));
        b96VarA3.a(new nt0(1, 0, ModelFileHelper.class));
        b96VarA3.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzc
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                zzp zzpVar = new zzp((Context) ze0Var.a(Context.class), (ModelFileHelper) ze0Var.a(ModelFileHelper.class));
                zzpVar.start();
                return zzpVar;
            }
        };
        if (!(b96VarA3.a == 0)) {
            throw new IllegalStateException("Instantiation type has already been set.");
        }
        b96VarA3.a = 1;
        me0 me0VarB3 = b96VarA3.b();
        b96 b96VarA4 = me0.a(com.google.mlkit.nl.translate.internal.zzi.class);
        b96VarA4.a(new nt0(1, 0, zzae.class));
        b96VarA4.a(new nt0(1, 0, ModelFileHelper.class));
        b96VarA4.a(new nt0(1, 0, zzq.class));
        b96VarA4.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzd
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new com.google.mlkit.nl.translate.internal.zzi((zzae) ze0Var.a(zzae.class), (ModelFileHelper) ze0Var.a(ModelFileHelper.class), (zzq) ze0Var.a(zzq.class));
            }
        };
        me0 me0VarB4 = b96VarA4.b();
        b96 b96VarA5 = me0.a(TranslatorImpl.Factory.class);
        b96VarA5.a(new nt0(1, 1, zzz.class));
        b96VarA5.a(new nt0(1, 0, com.google.mlkit.nl.translate.internal.zzi.class));
        b96VarA5.a(new nt0(1, 0, zzq.class));
        b96VarA5.a(new nt0(1, 0, zzae.class));
        b96VarA5.a(new nt0(1, 0, ExecutorSelector.class));
        b96VarA5.a(new nt0(1, 0, zzp.class));
        b96VarA5.a(new nt0(1, 0, CloseGuard.Factory.class));
        b96VarA5.e = new cf0() { // from class: com.google.mlkit.nl.translate.zze
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new TranslatorImpl.Factory(ze0Var.b(zzz.class), (com.google.mlkit.nl.translate.internal.zzi) ze0Var.a(com.google.mlkit.nl.translate.internal.zzi.class), (zzq) ze0Var.a(zzq.class), (zzae) ze0Var.a(zzae.class), (ExecutorSelector) ze0Var.a(ExecutorSelector.class), (zzp) ze0Var.a(zzp.class), (CloseGuard.Factory) ze0Var.a(CloseGuard.Factory.class));
            }
        };
        me0 me0VarB5 = b96VarA5.b();
        b96 b96VarA6 = me0.a(zzq.class);
        b96VarA6.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzf
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new zzq();
            }
        };
        me0 me0VarB6 = b96VarA6.b();
        b96 b96VarA7 = me0.a(zzae.class);
        b96VarA7.a(new nt0(1, 0, Context.class));
        b96VarA7.a(new nt0(1, 0, zzq.class));
        b96VarA7.a(new nt0(1, 0, ModelFileHelper.class));
        b96VarA7.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzg
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new zzae(zzvy.zze((Context) ze0Var.a(Context.class)), new zzad(zzvy.zze((Context) ze0Var.a(Context.class))), (zzq) ze0Var.a(zzq.class), (ModelFileHelper) ze0Var.a(ModelFileHelper.class));
            }
        };
        me0 me0VarB7 = b96VarA7.b();
        b96 b96VarA8 = me0.a(zzy.class);
        b96VarA8.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzh
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new zzy();
            }
        };
        me0 me0VarB8 = b96VarA8.b();
        b96 b96VarA9 = me0.a(com.google.mlkit.nl.translate.internal.zzg.class);
        b96VarA9.a(new nt0(1, 0, MlKitContext.class));
        b96VarA9.a(new nt0(1, 0, Context.class));
        b96VarA9.a(new nt0(1, 0, zzq.class));
        b96VarA9.a(new nt0(1, 0, zzae.class));
        b96VarA9.a(new nt0(1, 0, ModelFileHelper.class));
        b96VarA9.a(new nt0(1, 0, SharedPrefManager.class));
        b96VarA9.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzi
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new com.google.mlkit.nl.translate.internal.zzg((MlKitContext) ze0Var.a(MlKitContext.class), (Context) ze0Var.a(Context.class), (zzq) ze0Var.a(zzq.class), (zzae) ze0Var.a(zzae.class), (ModelFileHelper) ze0Var.a(ModelFileHelper.class), (SharedPrefManager) ze0Var.a(SharedPrefManager.class));
            }
        };
        me0 me0VarB9 = b96VarA9.b();
        b96 b96VarA10 = me0.a(zzz.class);
        b96VarA10.a(new nt0(1, 0, com.google.mlkit.nl.translate.internal.zzg.class));
        b96VarA10.a(new nt0(1, 0, zzy.class));
        b96VarA10.e = new cf0() { // from class: com.google.mlkit.nl.translate.zzj
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new zzz((zzy) ze0Var.a(zzy.class), (com.google.mlkit.nl.translate.internal.zzg) ze0Var.a(com.google.mlkit.nl.translate.internal.zzg.class));
            }
        };
        return zzt.zzm(me0VarB, me0VarB2, me0VarB3, me0VarB4, me0VarB5, me0VarB6, me0VarB7, me0VarB8, me0VarB9, b96VarA10.b());
    }
}
