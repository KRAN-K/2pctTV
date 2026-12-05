package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzhd implements Runnable, zzgz {
    private Context zzc;
    private final zzmo zzd;
    private final Executor zze;
    private final zzm zzf;
    private final boolean zzg;
    private final AtomicReference zzb = new AtomicReference();
    final CountDownLatch zza = new CountDownLatch(1);
    private final List zzh = new ArrayList();

    public zzhd(Context context, Executor executor, zzm zzmVar) {
        this.zzf = zzmVar;
        this.zzc = context;
        this.zze = executor;
        zzlg.zza(context);
        boolean z = ((Boolean) zzkq.zzc().zza(zzlg.zzcm)).booleanValue() && zzmVar.zzh();
        this.zzg = z;
        this.zzd = zzmo.zza(context, executor, z);
        executor.execute(this);
    }

    private final void zzd() {
        if (this.zzh.isEmpty() || this.zzb.get() == null) {
            return;
        }
        for (Object[] objArr : this.zzh) {
            int length = objArr.length;
            if (length == 1) {
                ((zzgz) this.zzb.get()).zzk((MotionEvent) objArr[0]);
            } else if (length == 3) {
                ((zzgz) this.zzb.get()).zzl(((Integer) objArr[0]).intValue(), ((Integer) objArr[1]).intValue(), ((Integer) objArr[2]).intValue());
            }
        }
        this.zzh.clear();
    }

    private final boolean zzi() {
        String strZzc = this.zzf.zzc();
        Context contextZzj = zzj(this.zzc);
        boolean zZzg = this.zzf.zzg();
        zzhe.zzr(contextZzj, zZzg);
        this.zzb.set(new zzhf(contextZzj, strZzc, zZzg));
        return true;
    }

    private static final Context zzj(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext == null ? context : applicationContext;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            try {
                if (this.zzf.zzk() - 1 == 2) {
                    i = (new zzny(this.zzc, zzng.zzb(this.zzc, this.zzd), new zzhc(this), ((Boolean) zzkq.zzc().zza(zzlg.zzcj)).booleanValue()).zzd(1) || !this.zzf.zzi()) ? 3 : 2;
                }
                if (i - 1 != 2) {
                    zzi();
                    if (this.zzf.zzk() == 3) {
                        this.zze.execute(new Runnable() { // from class: com.google.ads.interactivemedia.v3.internal.zzhb
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.zza.zzc();
                            }
                        });
                    }
                } else {
                    zzgw zzgwVarZzb = zzgw.zzb(this.zzf.zzc(), zzj(this.zzc), this.zze, this.zzf.zzg(), this.zzg);
                    this.zzb.set(zzgwVarZzb);
                    if (!zzgwVarZzb.zzr() && this.zzf.zzi()) {
                        zzi();
                    }
                }
            } catch (NullPointerException e) {
                if (this.zzf.zzi()) {
                    zzi();
                }
                this.zzd.zzc(2031, System.currentTimeMillis() - jCurrentTimeMillis, e);
            }
        } finally {
            this.zzc = null;
            this.zza.countDown();
        }
    }

    public final zzgz zza() {
        return (zzgz) this.zzb.get();
    }

    public final /* synthetic */ void zzc() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zzgw.zza(this.zzf.zzc(), zzj(this.zzc), this.zzf.zzg(), this.zzg).zzo();
        } catch (NullPointerException e) {
            this.zzd.zzc(2027, System.currentTimeMillis() - jCurrentTimeMillis, e);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    @Deprecated
    public final String zze(Context context, String str, View view, Activity activity) {
        if (!zzs()) {
            return "";
        }
        zzd();
        return ((zzgz) this.zzb.get()).zze(zzj(context), str, view, activity);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzf(Context context) {
        return zzg(context, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzg(Context context, byte[] bArr) {
        if (!zzs()) {
            return "";
        }
        zzd();
        return ((zzgz) this.zzb.get()).zzf(zzj(context));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final String zzh(Context context, View view, Activity activity) {
        return zzs() ? ((zzgz) this.zzb.get()).zzh(context, view, activity) : "";
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final void zzk(MotionEvent motionEvent) {
        if (this.zzb.get() == null) {
            this.zzh.add(new Object[]{motionEvent});
        } else {
            zzd();
            ((zzgz) this.zzb.get()).zzk(motionEvent);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final void zzl(int i, int i2, int i3) {
        if (this.zzb.get() == null) {
            this.zzh.add(new Object[]{Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
        } else {
            zzd();
            ((zzgz) this.zzb.get()).zzl(i, i2, i3);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final void zzn(View view) {
        if (this.zzb.get() != null) {
            ((zzgz) this.zzb.get()).zzn(view);
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final boolean zzq() {
        return this.zza.getCount() == 0 && this.zzb.get() != null && ((zzgz) this.zzb.get()).zzq();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzgz
    public final boolean zzs() {
        try {
            this.zza.await();
            return this.zzb.get() != null && ((zzgz) this.zzb.get()).zzs();
        } catch (InterruptedException unused) {
            return false;
        }
    }
}
