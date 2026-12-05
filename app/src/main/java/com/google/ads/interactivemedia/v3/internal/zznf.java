package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import defpackage.g94;
import defpackage.k26;
import defpackage.lg1;
import defpackage.pi6;
import defpackage.q86;
import defpackage.qu2;
import java.nio.ByteBuffer;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznf {
    private final Context zza;
    private final Executor zzb;
    private final zzmo zzc;
    private final zzmq zzd;
    private final zzne zze;
    private final zzne zzf;
    private g94 zzg;
    private g94 zzh;

    public zznf(Context context, Executor executor, zzmo zzmoVar, zzmq zzmqVar, zznc zzncVar, zznd zzndVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzmoVar;
        this.zzd = zzmqVar;
        this.zze = zzncVar;
        this.zzf = zzndVar;
    }

    public static zznf zze(Context context, Executor executor, zzmo zzmoVar, zzmq zzmqVar) {
        final zznf zznfVar = new zznf(context, executor, zzmoVar, zzmqVar, new zznc(), new zznd());
        if (zznfVar.zzd.zzd()) {
            zznfVar.zzg = zznfVar.zzh(new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzmz
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.zza.zzc();
                }
            });
        } else {
            zznfVar.zzg = q86.e(zznfVar.zze.zza());
        }
        zznfVar.zzh = zznfVar.zzh(new Callable() { // from class: com.google.ads.interactivemedia.v3.internal.zzna
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.zza.zzd();
            }
        });
        return zznfVar;
    }

    private static zzbc zzg(g94 g94Var, zzbc zzbcVar) {
        return !g94Var.l() ? zzbcVar : (zzbc) g94Var.j();
    }

    private final g94 zzh(Callable callable) {
        Executor executor = this.zzb;
        k26.i(executor, "Executor must not be null");
        k26.i(callable, "Callback must not be null");
        pi6 pi6Var = new pi6();
        executor.execute(new lg1(pi6Var, callable, 22));
        pi6Var.e(this.zzb, new qu2() { // from class: com.google.ads.interactivemedia.v3.internal.zznb
            @Override // defpackage.qu2
            public final void onFailure(Exception exc) {
                this.zza.zzf(exc);
            }
        });
        return pi6Var;
    }

    public final zzbc zza() {
        return zzg(this.zzg, this.zze.zza());
    }

    public final zzbc zzb() {
        return zzg(this.zzh, this.zzf.zza());
    }

    public final /* synthetic */ zzbc zzc() throws Exception {
        zzaf zzafVarZza = zzbc.zza();
        AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.zza);
        String id = advertisingIdInfo.getId();
        if (id != null && id.matches("^[a-fA-F0-9]{8}-([a-fA-F0-9]{4}-){3}[a-fA-F0-9]{12}$")) {
            UUID uuidFromString = UUID.fromString(id);
            byte[] bArr = new byte[16];
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.putLong(uuidFromString.getMostSignificantBits());
            byteBufferWrap.putLong(uuidFromString.getLeastSignificantBits());
            id = Base64.encodeToString(bArr, 11);
        }
        if (id != null) {
            zzafVarZza.zzs(id);
            zzafVarZza.zzr(advertisingIdInfo.isLimitAdTrackingEnabled());
            zzafVarZza.zzab(6);
        }
        return (zzbc) zzafVarZza.zzan();
    }

    public final /* synthetic */ zzbc zzd() throws Exception {
        Context context = this.zza;
        return zzmw.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
    }

    public final /* synthetic */ void zzf(Exception exc) {
        if (exc instanceof InterruptedException) {
            Thread.currentThread().interrupt();
        }
        this.zzc.zzc(2025, -1L, exc);
    }
}
