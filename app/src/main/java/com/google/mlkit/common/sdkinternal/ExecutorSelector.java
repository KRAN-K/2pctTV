package com.google.mlkit.common.sdkinternal;

import defpackage.gd3;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorSelector {
    private final gd3 zza;

    public ExecutorSelector(gd3 gd3Var) {
        this.zza = gd3Var;
    }

    public Executor getExecutorToUse(Executor executor) {
        return executor != null ? executor : (Executor) this.zza.get();
    }
}
