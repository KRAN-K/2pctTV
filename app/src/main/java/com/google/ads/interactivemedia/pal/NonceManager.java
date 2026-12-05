package com.google.ads.interactivemedia.pal;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import defpackage.ft2;
import defpackage.g94;
import defpackage.j94;
import defpackage.kh5;
import defpackage.od5;
import defpackage.pi6;
import defpackage.pq5;
import defpackage.q86;
import defpackage.rj0;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class NonceManager {
    static final od5 zza = new od5(kh5.c(1000, 3));
    static final od5 zzb = new od5(kh5.c(1000, 5));
    public static final /* synthetic */ int zzc = 0;
    private final Context zzd;
    private final ExecutorService zze;
    private final g94 zzf;
    private final zzax zzg;
    private final zzav zzh;
    private final String zzi;
    private boolean zzj = false;
    private String zzk;

    public NonceManager(Context context, Handler handler, ExecutorService executorService, g94 g94Var, zzax zzaxVar, String str) {
        this.zzd = context;
        this.zze = executorService;
        this.zzf = g94Var;
        this.zzg = zzaxVar;
        this.zzh = new zzav(handler, zzb);
        this.zzi = str;
    }

    public static /* bridge */ /* synthetic */ Activity zza(NonceManager nonceManager) {
        Context context = nonceManager.zzd;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        return null;
    }

    public String getNonce() {
        return this.zzi;
    }

    public void sendAdClick() {
        pi6 pi6VarG = this.zzf.g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.pal.zzan
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                return this.zza.zzc(g94Var);
            }
        });
        long j = zza.R;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        q86.i(pi6VarG, j).g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.pal.zzao
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) throws Exception {
                this.zza.zzd(g94Var);
                return null;
            }
        });
    }

    public void sendAdTouch(final MotionEvent motionEvent) {
        pi6 pi6VarG = this.zzf.g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.pal.zzal
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) {
                MotionEvent motionEvent2 = motionEvent;
                int i = NonceManager.zzc;
                ((pq5) g94Var.j()).a.zzl(new ft2(motionEvent2));
                return null;
            }
        });
        long j = zza.R;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        q86.i(pi6VarG, j).g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.pal.zzam
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) throws Exception {
                this.zza.zze(g94Var);
                return null;
            }
        });
    }

    public void sendPlaybackEnd() {
        this.zzh.zzd();
        if (this.zzj) {
            this.zzj = false;
            this.zzg.zza(8, this.zzk);
        }
    }

    public void sendPlaybackStart() {
        if (this.zzj) {
            return;
        }
        this.zzj = true;
        pi6 pi6VarG = this.zzf.g(this.zze, new zzas(this));
        long j = zza.R;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        pi6 pi6VarI = q86.i(pi6VarG, j);
        pi6VarI.g(this.zze, new rj0() { // from class: com.google.ads.interactivemedia.pal.zzap
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) throws Exception {
                this.zza.zzf(g94Var);
                return null;
            }
        });
        pi6VarI.g(j94.a, new rj0() { // from class: com.google.ads.interactivemedia.pal.zzaq
            @Override // defpackage.rj0
            public final Object then(g94 g94Var) throws Exception {
                this.zza.zzg(g94Var);
                return null;
            }
        });
    }

    public final String zzc(g94 g94Var) throws Exception {
        return ((pq5) g94Var.j()).a.zze(new ft2(this.zzd), "");
    }

    public final /* synthetic */ Void zzd(g94 g94Var) throws Exception {
        this.zzg.zza(4, g94Var.l() ? (String) g94Var.j() : null);
        return null;
    }

    public final /* synthetic */ Void zze(g94 g94Var) throws Exception {
        this.zzg.zza(5, null);
        return null;
    }

    public final /* synthetic */ Void zzf(g94 g94Var) throws Exception {
        String str = g94Var.l() ? (String) g94Var.j() : null;
        this.zzk = str;
        this.zzg.zza(6, str);
        return null;
    }

    public final /* synthetic */ Void zzg(g94 g94Var) throws Exception {
        if (!this.zzj) {
            return null;
        }
        this.zzh.zzc(new zzar(this));
        return null;
    }

    @Deprecated
    public void sendAdImpression() {
    }
}
