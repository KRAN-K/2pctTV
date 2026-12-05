package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import defpackage.g94;
import defpackage.i94;
import defpackage.j44;
import defpackage.pi6;
import defpackage.q86;
import defpackage.sw1;
import defpackage.tw1;
import defpackage.zt5;
import java.io.IOException;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzvy {
    public static final /* synthetic */ int a = 0;
    public static final long zza;
    private static final ExecutorService zzb;
    private static zzvy zzc;
    private final Context zzd;
    private final Executor zze;
    private final zzub zzf;
    private final zzvr zzg;
    private volatile zzw zzh;
    private volatile zzw zzi;
    private final Map zzj;
    private final zzwd zzk;
    private final zzwb zzl;

    static {
        Executors.newSingleThreadExecutor();
        zzb = Executors.newSingleThreadExecutor();
        zza = TimeUnit.HOURS.toSeconds(12L);
    }

    private zzvy(Context context, zzub zzubVar, zzwb zzwbVar, zzua zzuaVar) {
        ExecutorService executorService = zzb;
        this.zzj = new TreeMap();
        this.zzd = context.getApplicationContext();
        this.zzf = zzubVar;
        this.zze = executorService;
        this.zzl = zzwbVar;
        this.zzg = new zzvr(context, zzuaVar.zzb(), zzuaVar.zza(), "firebase", 5L, 5L, zzwbVar);
        this.zzk = new zzwd(context);
    }

    public static synchronized zzvy zze(Context context) {
        try {
            if (zzc == null) {
                zzc = new zzvy(context, zzub.zzb(context), new zzwb(context), zzui.zza);
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzc;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzw zzj(tw1 tw1Var) throws sw1 {
        String strK;
        zzvu zzvuVar = new zzvu(tw1Var);
        zzv zzvVar = new zzv();
        Iterator itN = zzvuVar.zza.n();
        while (itN.hasNext()) {
            String str = (String) itN.next();
            try {
                String strK2 = tw1Var.k(str);
                if (strK2.isEmpty()) {
                    strK = "";
                } else {
                    strK = new tw1("{ \"value\": " + strK2 + " }").k("value");
                }
                zzvVar.zza(str, strK);
            } catch (sw1 e) {
                Log.e("MLKit RemoteConfigRestC", "Getting JSON string value for remote config key " + str + " failed", e);
                throw e;
            }
        }
        return zzvVar.zzb();
    }

    public final g94 zza(final long j) {
        final Date date = new Date(System.currentTimeMillis());
        final zzud zzudVar = new zzud();
        zzudVar.zzg();
        final i94 i94Var = new i94();
        final boolean z = true;
        this.zze.execute(new Runnable(date, j, zzudVar, z, i94Var) { // from class: com.google.android.gms.internal.mlkit_translate.zzvw
            public final /* synthetic */ Date zzb;
            public final /* synthetic */ long zzc;
            public final /* synthetic */ zzud zzd;
            public final /* synthetic */ i94 zze;

            {
                this.zze = i94Var;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.zza.zzh(this.zzb, this.zzc, this.zzd, true, this.zze);
            }
        });
        j44 j44Var = new j44() { // from class: com.google.android.gms.internal.mlkit_translate.zzvv
            @Override // defpackage.j44
            public final g94 then(Object obj) {
                this.zza.zzg();
                return q86.e(null);
            }
        };
        Executor executor = this.zze;
        pi6 pi6Var = i94Var.a;
        pi6Var.getClass();
        pi6 pi6Var2 = new pi6();
        pi6Var.b.s(new zt5(executor, j44Var, pi6Var2));
        pi6Var.r();
        return pi6Var2;
    }

    public final String zzf(String str) {
        String str2;
        zzw zzwVar = this.zzh;
        if (zzwVar != null && zzwVar.containsKey(str)) {
            return (String) zzwVar.get(str);
        }
        synchronized (this.zzj) {
            str2 = (String) this.zzj.get(str);
        }
        return str2;
    }

    public final void zzg() {
        zzud zzudVar = new zzud();
        zzudVar.zzg();
        this.zzh = this.zzi;
        zzudVar.zze();
        this.zzl.zzb(zzudVar);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0048  */
    public final /* synthetic */ void zzh(Date date, long j, zzud zzudVar, boolean z, i94 i94Var) {
        Pair pairCreate;
        zzw zzwVarZzb;
        try {
            try {
                zzvq zzvqVarZza = this.zzk.zza(zzudVar);
                if (zzvqVarZza == null) {
                    pairCreate = null;
                } else {
                    tw1 tw1VarZzc = zzvqVarZza.zzc();
                    try {
                        zzw zzwVarZzj = zzj(tw1VarZzc);
                        this.zzi = zzwVarZzj;
                        zzg();
                        zzudVar.zzh();
                        pairCreate = Pair.create(zzwVarZzj, zzvqVarZza.zzb());
                    } catch (sw1 e) {
                        zzudVar.zzc(zzsi.FILE_READ_RETURNED_MALFORMED_DATA);
                        Log.e("MLKit RemoteConfigRestC", "Saved remote config setting has invalid format: ".concat(String.valueOf(tw1VarZzc)), e);
                        pairCreate = null;
                    }
                }
                if (pairCreate == null) {
                    zzwVarZzb = null;
                } else {
                    zzwVarZzb = (zzw) pairCreate.first;
                    if (date.after(new Date(((Date) pairCreate.second).getTime() + TimeUnit.SECONDS.toMillis(j)))) {
                        zzwVarZzb = null;
                    }
                }
                if (zzwVarZzb == null) {
                    try {
                        this.zzf.zzd();
                        zzvx zzvxVar = new zzvx(this, this.zzf.zzc(), date, zzudVar);
                        if (zzwh.zza(zzvxVar)) {
                            zzwVarZzb = zzvxVar.zzb();
                            "writeAndSetFetchedConfig: ".concat(String.valueOf(zzwVarZzb));
                            this.zzk.zzb(zzvxVar.zzc(), zzudVar);
                            this.zzi = zzwVarZzb;
                        } else {
                            zzudVar.zzd(zzsi.RPC_EXPONENTIAL_BACKOFF_FAILED);
                            zzwVarZzb = null;
                        }
                    } catch (IOException e2) {
                        zzudVar.zzd(zzsi.UNKNOWN_ERROR);
                        Log.e("MLKit RemoteConfigRestC", "Initializing installation id failed", e2);
                    }
                }
                if (zzwVarZzb == null) {
                    Log.e("MLKit RemoteConfigRestC", "Remote config was null!");
                }
                i94Var.b(null);
            } finally {
                zzudVar.zze();
                this.zzl.zzc(zzudVar);
            }
        } catch (zzwa e3) {
            e = e3;
            Log.e("MLKit RemoteConfigRestC", "Fetch failed", e);
            i94Var.a(e);
        } catch (InterruptedException e4) {
            e = e4;
            Log.e("MLKit RemoteConfigRestC", "Fetch failed", e);
            i94Var.a(e);
        } catch (RuntimeException e5) {
            e = e5;
            Log.e("MLKit RemoteConfigRestC", "Fetch failed", e);
            i94Var.a(e);
        }
    }

    public final void zzi(int i) {
        Map map = this.zzj;
        Map mapZza = zzvs.zza(this.zzd, i);
        synchronized (map) {
            this.zzj.putAll(mapZza);
        }
    }
}
