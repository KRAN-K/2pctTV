package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzgw implements zzgz {
    private static zzgw zzb;
    private final Context zzc;
    private final zznr zzd;
    private final zzny zze;
    private final zzoa zzf;
    private final zzib zzg;
    private final zzmo zzh;
    private final Executor zzi;
    private final zznx zzj;
    private final zziq zzl;
    private final zzii zzm;
    private final zzhz zzn;
    private volatile boolean zzp;
    private volatile boolean zzq;
    private final int zzr;
    volatile long zza = 0;
    private final Object zzo = new Object();
    private final CountDownLatch zzk = new CountDownLatch(1);

    public zzgw(Context context, zzmo zzmoVar, zznr zznrVar, zzny zznyVar, zzoa zzoaVar, zzib zzibVar, Executor executor, zzmj zzmjVar, int i, zziq zziqVar, zzii zziiVar, zzhz zzhzVar) {
        this.zzq = false;
        this.zzc = context;
        this.zzh = zzmoVar;
        this.zzd = zznrVar;
        this.zze = zznyVar;
        this.zzf = zzoaVar;
        this.zzg = zzibVar;
        this.zzi = executor;
        this.zzr = i;
        this.zzl = zziqVar;
        this.zzm = zziiVar;
        this.zzn = zzhzVar;
        this.zzq = false;
        this.zzj = new zzgu(this, zzmjVar);
    }

    public static synchronized zzgw zza(String str, Context context, boolean z, boolean z2) {
        return zzb(str, context, Executors.newCachedThreadPool(), z, z2);
    }

    @Deprecated
    public static synchronized zzgw zzb(String str, Context context, Executor executor, boolean z, boolean z2) {
        try {
            if (zzb == null) {
                zzmp zzmpVarZza = zzmq.zza();
                zzmpVarZza.zza(str);
                zzmpVarZza.zzc(z);
                zzmq zzmqVarZzd = zzmpVarZza.zzd();
                zzmo zzmoVarZza = zzmo.zza(context, executor, z2);
                zzhk zzhkVarZzc = ((Boolean) zzkq.zzc().zza(zzlg.zzdl)).booleanValue() ? zzhk.zzc(context) : null;
                zziq zziqVarZzd = ((Boolean) zzkq.zzc().zza(zzlg.zzdm)).booleanValue() ? zziq.zzd(context, executor) : null;
                zzii zziiVar = ((Boolean) zzkq.zzc().zza(zzlg.zzcA)).booleanValue() ? new zzii() : null;
                zzhz zzhzVar = ((Boolean) zzkq.zzc().zza(zzlg.zzcC)).booleanValue() ? new zzhz() : null;
                zznf zznfVarZze = zznf.zze(context, executor, zzmoVarZza, zzmqVarZzd);
                zzia zziaVar = new zzia(context);
                zzii zziiVar2 = zziiVar;
                zzib zzibVar = new zzib(zzmqVarZzd, zznfVarZze, new zzio(context, zziaVar), zziaVar, zzhkVarZzc, zziqVarZzd, zziiVar2, zzhzVar);
                int iZzb = zzng.zzb(context, zzmoVarZza);
                zzmj zzmjVar = new zzmj();
                zzgw zzgwVar = new zzgw(context, zzmoVarZza, new zznr(context, iZzb), new zzny(context, iZzb, new zzgt(zzmoVarZza), ((Boolean) zzkq.zzc().zza(zzlg.zzcj)).booleanValue()), new zzoa(context, zzibVar, zzmoVarZza, zzmjVar), zzibVar, executor, zzmjVar, iZzb, zziqVarZzd, zziiVar2, zzhzVar);
                zzb = zzgwVar;
                zzgwVar.zzm();
                zzb.zzo();
            }
        } catch (Throwable th) {
            throw th;
        }
        return zzb;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00d5 A[Catch: all -> 0x009d, zzacz -> 0x00a0, TryCatch #0 {zzacz -> 0x00a0, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:32:0x00a3, B:36:0x00bc, B:42:0x00d5, B:43:0x00e2, B:45:0x00e8, B:47:0x00f0, B:48:0x00f2, B:39:0x00c6, B:40:0x00cd, B:23:0x0074, B:25:0x008a, B:49:0x00fc, B:50:0x0109, B:51:0x0116), top: B:58:0x0021, outer: #2 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fc A[Catch: all -> 0x009d, zzacz -> 0x00a0, TryCatch #0 {zzacz -> 0x00a0, blocks: (B:6:0x0021, B:8:0x0032, B:12:0x0038, B:13:0x0044, B:15:0x0052, B:17:0x0060, B:20:0x006d, B:32:0x00a3, B:36:0x00bc, B:42:0x00d5, B:43:0x00e2, B:45:0x00e8, B:47:0x00f0, B:48:0x00f2, B:39:0x00c6, B:40:0x00cd, B:23:0x0074, B:25:0x008a, B:49:0x00fc, B:50:0x0109, B:51:0x0116), top: B:58:0x0021, outer: #2 }] */
    public static /* bridge */ /* synthetic */ void zzj(zzgw zzgwVar) {
        String str;
        String strZzi;
        int length;
        boolean zZza;
        long jCurrentTimeMillis = System.currentTimeMillis();
        zznq zznqVarZzu = zzgwVar.zzu(1);
        if (zznqVarZzu != null) {
            String strZzk = zznqVarZzu.zza().zzk();
            strZzi = zznqVarZzu.zza().zzi();
            str = strZzk;
        } else {
            str = null;
            strZzi = null;
        }
        try {
            try {
                zznv zznvVarZza = zzmy.zza(zzgwVar.zzc, 1, zzgwVar.zzr, str, strZzi, "1", zzgwVar.zzh);
                byte[] bArr = zznvVarZza.zzb;
                if (bArr == null || (length = bArr.length) == 0) {
                    zzgwVar.zzh.zzd(5009, System.currentTimeMillis() - jCurrentTimeMillis);
                } else {
                    try {
                        zzka zzkaVarZzb = zzka.zzb(zzabn.zzs(bArr, 0, length), zzacb.zza());
                        if (zzkaVarZzb.zzc().zzk().isEmpty() || zzkaVarZzb.zzc().zzi().isEmpty() || zzkaVarZzb.zzd().zzx().length == 0) {
                            zzgwVar.zzh.zzd(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                        } else {
                            zznq zznqVarZzu2 = zzgwVar.zzu(1);
                            if (zznqVarZzu2 != null) {
                                zzkd zzkdVarZza = zznqVarZzu2.zza();
                                if (zzkaVarZzb.zzc().zzk().equals(zzkdVarZza.zzk()) && zzkaVarZzb.zzc().zzi().equals(zzkdVarZza.zzi())) {
                                    zzgwVar.zzh.zzd(5010, System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                            }
                            zznx zznxVar = zzgwVar.zzj;
                            int i = zznvVarZza.zzc;
                            if (!((Boolean) zzkq.zzc().zza(zzlg.zzch)).booleanValue()) {
                                zZza = zzgwVar.zzd.zza(zzkaVarZzb, zznxVar);
                            } else if (i == 3) {
                                zZza = zzgwVar.zze.zza(zzkaVarZzb);
                            } else if (i == 4) {
                                zZza = zzgwVar.zze.zzb(zzkaVarZzb, zznxVar);
                            } else {
                                zzgwVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                            if (zZza) {
                                zznq zznqVarZzu3 = zzgwVar.zzu(1);
                                if (zznqVarZzu3 != null) {
                                    if (zzgwVar.zzf.zzc(zznqVarZzu3)) {
                                        zzgwVar.zzq = true;
                                    }
                                    zzgwVar.zza = System.currentTimeMillis() / 1000;
                                }
                            } else {
                                zzgwVar.zzh.zzd(4009, System.currentTimeMillis() - jCurrentTimeMillis);
                            }
                        }
                    } catch (NullPointerException unused) {
                        zzgwVar.zzh.zzd(2030, System.currentTimeMillis() - jCurrentTimeMillis);
                    }
                }
            } catch (zzacz e) {
                zzgwVar.zzh.zzc(4002, System.currentTimeMillis() - jCurrentTimeMillis, e);
            }
        } finally {
            zzgwVar.zzk.countDown();
        }
    }

    private final void zzt() {
        zziq zziqVar = this.zzl;
        if (zziqVar != null) {
            zziqVar.zzh();
        }
    }

    private final zznq zzu(int i) {
        if (zzng.zza(this.zzr)) {
            return ((Boolean) zzkq.zzc().zza(zzlg.zzch)).booleanValue() ? this.zze.zzc(1) : this.zzd.zzc(1);
        }
        return null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zze(Context context, String str, View view, Activity activity) {
        zzt();
        if (((Boolean) zzkq.zzc().zza(zzlg.zzcA)).booleanValue()) {
            this.zzm.zzi();
        }
        zzo();
        zzmr zzmrVarZza = this.zzf.zza();
        if (zzmrVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZza = zzmrVarZza.zza(context, null, str, view, activity);
        this.zzh.zzf(5000, System.currentTimeMillis() - jCurrentTimeMillis, strZza, null);
        return strZza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzf(Context context) {
        zzt();
        if (((Boolean) zzkq.zzc().zza(zzlg.zzcA)).booleanValue()) {
            this.zzm.zzj();
        }
        zzo();
        zzmr zzmrVarZza = this.zzf.zza();
        if (zzmrVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzc = zzmrVarZza.zzc(context, null);
        this.zzh.zzf(5001, System.currentTimeMillis() - jCurrentTimeMillis, strZzc, null);
        return strZzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzg(Context context, byte[] bArr) {
        throw null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzh(Context context, View view, Activity activity) {
        zzt();
        if (((Boolean) zzkq.zzc().zza(zzlg.zzcA)).booleanValue()) {
            this.zzm.zzk(context, view);
        }
        zzo();
        zzmr zzmrVarZza = this.zzf.zza();
        if (zzmrVarZza == null) {
            return "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strZzb = zzmrVarZza.zzb(context, null, view, activity);
        this.zzh.zzf(5002, System.currentTimeMillis() - jCurrentTimeMillis, strZzb, null);
        return strZzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final void zzk(MotionEvent motionEvent) {
        zzmr zzmrVarZza = this.zzf.zza();
        if (zzmrVarZza != null) {
            try {
                zzmrVarZza.zzd(null, motionEvent);
            } catch (zznz e) {
                this.zzh.zzc(e.zza(), -1L, e);
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final void zzl(int i, int i2, int i3) {
        DisplayMetrics displayMetrics;
        if (!((Boolean) zzkq.zzc().zza(zzlg.zzlD)).booleanValue() || (displayMetrics = this.zzc.getResources().getDisplayMetrics()) == null) {
            return;
        }
        float f = i;
        float f2 = displayMetrics.density;
        float f3 = i2;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, f * f2, f3 * f2, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain);
        motionEventObtain.recycle();
        float f4 = displayMetrics.density;
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, 0L, 2, f * f4, f3 * f4, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain2);
        motionEventObtain2.recycle();
        float f5 = displayMetrics.density;
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, i3, 1, f * f5, f3 * f5, 0.0f, 0.0f, 0, 0.0f, 0.0f, 0, 0);
        zzk(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    public final synchronized void zzm() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        zznq zznqVarZzu = zzu(1);
        if (zznqVarZzu == null) {
            this.zzh.zzd(4013, System.currentTimeMillis() - jCurrentTimeMillis);
        } else if (this.zzf.zzc(zznqVarZzu)) {
            this.zzq = true;
            this.zzk.countDown();
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final void zzn(View view) {
        this.zzg.zzd(view);
    }

    public final void zzo() {
        if (this.zzp) {
            return;
        }
        synchronized (this.zzo) {
            try {
                if (!this.zzp) {
                    if ((System.currentTimeMillis() / 1000) - this.zza < 3600) {
                        return;
                    }
                    zznq zznqVarZzb = this.zzf.zzb();
                    if ((zznqVarZzb == null || zznqVarZzb.zzd(3600L)) && zzng.zza(this.zzr)) {
                        this.zzi.execute(new zzgv(this));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final boolean zzq() {
        return zzr();
    }

    public final synchronized boolean zzr() {
        return this.zzq;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final boolean zzs() {
        try {
            this.zzk.await();
        } catch (InterruptedException unused) {
        }
        return zzr();
    }
}
