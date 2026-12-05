package com.google.mlkit.common.internal;

import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.Cleaner;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.MlKitThreadPool;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import defpackage.b96;
import defpackage.cf0;
import defpackage.df0;
import defpackage.kb5;
import defpackage.me0;
import defpackage.nt0;
import defpackage.ph5;
import defpackage.tc5;
import defpackage.ze0;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class CommonComponentRegistrar implements df0 {
    public static final /* synthetic */ int zza = 0;

    @Override // defpackage.df0
    public final List getComponents() {
        me0 me0Var = SharedPrefManager.COMPONENT;
        b96 b96VarA = me0.a(ModelFileHelper.class);
        b96VarA.a(new nt0(1, 0, MlKitContext.class));
        b96VarA.e = new cf0() { // from class: com.google.mlkit.common.internal.zza
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new ModelFileHelper((MlKitContext) ze0Var.a(MlKitContext.class));
            }
        };
        me0 me0VarB = b96VarA.b();
        b96 b96VarA2 = me0.a(MlKitThreadPool.class);
        b96VarA2.e = new cf0() { // from class: com.google.mlkit.common.internal.zzb
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new MlKitThreadPool();
            }
        };
        me0 me0VarB2 = b96VarA2.b();
        b96 b96VarA3 = me0.a(RemoteModelManager.class);
        b96VarA3.a(new nt0(2, 0, RemoteModelManager.RemoteModelManagerRegistration.class));
        b96VarA3.e = new cf0() { // from class: com.google.mlkit.common.internal.zzc
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new RemoteModelManager(ze0Var.d());
            }
        };
        me0 me0VarB3 = b96VarA3.b();
        b96 b96VarA4 = me0.a(ExecutorSelector.class);
        b96VarA4.a(new nt0(1, 1, MlKitThreadPool.class));
        b96VarA4.e = new cf0() { // from class: com.google.mlkit.common.internal.zzd
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new ExecutorSelector(ze0Var.b(MlKitThreadPool.class));
            }
        };
        me0 me0VarB4 = b96VarA4.b();
        b96 b96VarA5 = me0.a(Cleaner.class);
        b96VarA5.e = new cf0() { // from class: com.google.mlkit.common.internal.zze
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return Cleaner.create();
            }
        };
        me0 me0VarB5 = b96VarA5.b();
        b96 b96VarA6 = me0.a(CloseGuard.Factory.class);
        b96VarA6.a(new nt0(1, 0, Cleaner.class));
        b96VarA6.e = new cf0() { // from class: com.google.mlkit.common.internal.zzf
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new CloseGuard.Factory((Cleaner) ze0Var.a(Cleaner.class));
            }
        };
        me0 me0VarB6 = b96VarA6.b();
        b96 b96VarA7 = me0.a(com.google.mlkit.common.internal.model.zzg.class);
        b96VarA7.a(new nt0(1, 0, MlKitContext.class));
        b96VarA7.e = new cf0() { // from class: com.google.mlkit.common.internal.zzg
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new com.google.mlkit.common.internal.model.zzg((MlKitContext) ze0Var.a(MlKitContext.class));
            }
        };
        me0 me0VarB7 = b96VarA7.b();
        b96 b96VarA8 = me0.a(RemoteModelManager.RemoteModelManagerRegistration.class);
        b96VarA8.b = 1;
        b96VarA8.a(new nt0(1, 1, com.google.mlkit.common.internal.model.zzg.class));
        b96VarA8.e = new cf0() { // from class: com.google.mlkit.common.internal.zzh
            @Override // defpackage.cf0
            public final Object create(ze0 ze0Var) {
                return new RemoteModelManager.RemoteModelManagerRegistration(CustomRemoteModel.class, ze0Var.b(com.google.mlkit.common.internal.model.zzg.class));
            }
        };
        me0 me0VarB8 = b96VarA8.b();
        kb5 kb5Var = tc5.U;
        Object[] objArr = {me0Var, me0VarB, me0VarB2, me0VarB3, me0VarB4, me0VarB5, me0VarB6, me0VarB7, me0VarB8};
        ph5.b(9, objArr);
        return tc5.j(9, objArr);
    }
}
