package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.os.Build;
import com.google.ads.interactivemedia.pal.PlatformSignalCollector;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import defpackage.g94;
import defpackage.i94;
import defpackage.im0;
import defpackage.j94;
import defpackage.pi6;
import defpackage.q86;
import defpackage.qu2;
import defpackage.uu2;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzer {
    private final Context zza;
    private final ExecutorService zzb;
    private final PlatformSignalCollector zzc;
    private final zzel zzd;
    private final i94 zze;

    public zzer(Context context, ExecutorService executorService, zzel zzelVar, TestingConfiguration testingConfiguration) {
        im0 im0Var = null;
        if (Build.VERSION.SDK_INT >= 26 && zzdt.zzb(context, testingConfiguration)) {
            im0Var = new im0(28);
        }
        this.zze = new i94();
        this.zza = context;
        this.zzb = executorService;
        this.zzd = zzelVar;
        this.zzc = im0Var;
    }

    public final g94 zza() {
        return this.zze.a;
    }

    public final void zzb(Integer num) {
        PlatformSignalCollector platformSignalCollector = this.zzc;
        if (platformSignalCollector == null || num == null) {
            this.zze.b(null);
            return;
        }
        g94 g94VarCollectSignals = platformSignalCollector.collectSignals(this.zza, this.zzb);
        long jIntValue = num.intValue();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        pi6 pi6VarI = q86.i(g94VarCollectSignals, jIntValue);
        final i94 i94Var = this.zze;
        Objects.requireNonNull(i94Var);
        uu2 uu2Var = new uu2() { // from class: com.google.ads.interactivemedia.v3.internal.zzep
            @Override // defpackage.uu2
            public final void onSuccess(Object obj) {
                i94Var.b((Map) obj);
            }
        };
        pi6VarI.getClass();
        pi6VarI.f(j94.a, uu2Var);
        pi6VarI.d(new qu2() { // from class: com.google.ads.interactivemedia.v3.internal.zzeq
            @Override // defpackage.qu2
            public final void onFailure(Exception exc) {
                this.zza.zzc(exc);
            }
        });
    }

    public final /* synthetic */ void zzc(Exception exc) {
        this.zzd.zzd(com.google.ads.interactivemedia.v3.impl.data.zzbx.PLATFORM_SIGNAL_COLLECTOR, com.google.ads.interactivemedia.v3.impl.data.zzbz.PLATFORM_COLLECT_SIGNALS, exc);
        this.zze.a(exc);
    }
}
