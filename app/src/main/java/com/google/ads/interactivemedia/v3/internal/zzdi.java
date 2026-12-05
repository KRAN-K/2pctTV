package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import defpackage.rw1;
import defpackage.sw1;
import defpackage.tw1;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzdi implements zzci {
    private static final zzdi zza = new zzdi();
    private static final Handler zzb = new Handler(Looper.getMainLooper());
    private static Handler zzc = null;
    private static final Runnable zzd = new zzde();
    private static final Runnable zze = new zzdf();
    private int zzg;
    private long zzm;
    private final List zzf = new ArrayList();
    private boolean zzh = false;
    private final List zzi = new ArrayList();
    private final zzdb zzk = new zzdb();
    private final zzck zzj = new zzck();
    private final zzdc zzl = new zzdc(new zzdl());

    public static zzdi zzd() {
        return zza;
    }

    public static /* bridge */ /* synthetic */ void zzg(zzdi zzdiVar) {
        zzdi zzdiVar2;
        zzdiVar.zzg = 0;
        zzdiVar.zzi.clear();
        zzdiVar.zzh = false;
        for (com.google.ads.interactivemedia.omid.library.adsession.zze zzeVar : zzbz.zza().zzb()) {
        }
        zzdiVar.zzm = System.nanoTime();
        zzdiVar.zzk.zzi();
        long jNanoTime = System.nanoTime();
        zzcj zzcjVarZza = zzdiVar.zzj.zza();
        if (zzdiVar.zzk.zze().size() > 0) {
            for (String str : zzdiVar.zzk.zze()) {
                tw1 tw1VarZza = zzcjVarZza.zza(null);
                View viewZza = zzdiVar.zzk.zza(str);
                zzcj zzcjVarZzb = zzdiVar.zzj.zzb();
                String strZzc = zzdiVar.zzk.zzc(str);
                if (strZzc != null) {
                    tw1 tw1VarZza2 = zzcjVarZzb.zza(viewZza);
                    zzct.zzb(tw1VarZza2, str);
                    try {
                        tw1VarZza2.y(strZzc, "notVisibleReason");
                    } catch (sw1 e) {
                        zzcu.zza("Error with setting not visible reason", e);
                    }
                    zzct.zzc(tw1VarZza, tw1VarZza2);
                }
                zzct.zzf(tw1VarZza);
                HashSet hashSet = new HashSet();
                hashSet.add(str);
                zzdiVar.zzl.zzc(tw1VarZza, hashSet, jNanoTime);
            }
        }
        if (zzdiVar.zzk.zzf().size() > 0) {
            tw1 tw1VarZza3 = zzcjVarZza.zza(null);
            zzdiVar2 = zzdiVar;
            zzdiVar2.zzk(null, zzcjVarZza, tw1VarZza3, 1, false);
            zzct.zzf(tw1VarZza3);
            zzdiVar2.zzl.zzd(tw1VarZza3, zzdiVar2.zzk.zzf(), jNanoTime);
        } else {
            zzdiVar2 = zzdiVar;
            zzdiVar2.zzl.zzb();
        }
        zzdiVar2.zzk.zzg();
        long jNanoTime2 = System.nanoTime() - zzdiVar2.zzm;
        if (zzdiVar2.zzf.size() > 0) {
            for (zzdh zzdhVar : zzdiVar2.zzf) {
                TimeUnit.NANOSECONDS.toMillis(jNanoTime2);
                zzdhVar.zzb();
                if (zzdhVar instanceof zzdg) {
                    ((zzdg) zzdhVar).zza();
                }
            }
        }
    }

    private final void zzk(View view, zzcj zzcjVar, tw1 tw1Var, int i, boolean z) {
        zzcjVar.zzb(view, tw1Var, this, i == 1, z);
    }

    private static final void zzl() {
        Handler handler = zzc;
        if (handler != null) {
            handler.removeCallbacks(zze);
            zzc = null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzci
    public final void zza(View view, zzcj zzcjVar, tw1 tw1Var, boolean z) {
        int iZzk;
        boolean z2;
        if (zzcz.zzb(view) != null || (iZzk = this.zzk.zzk(view)) == 3) {
            return;
        }
        tw1 tw1VarZza = zzcjVar.zza(view);
        zzct.zzc(tw1Var, tw1VarZza);
        String strZzd = this.zzk.zzd(view);
        if (strZzd != null) {
            zzct.zzb(tw1VarZza, strZzd);
            try {
                tw1VarZza.y(Boolean.valueOf(this.zzk.zzj(view)), "hasWindowFocus");
            } catch (sw1 e) {
                zzcu.zza("Error with setting has window focus", e);
            }
            this.zzk.zzh();
            this = this;
        } else {
            zzda zzdaVarZzb = this.zzk.zzb(view);
            if (zzdaVarZzb != null) {
                zzcc zzccVarZza = zzdaVarZzb.zza();
                rw1 rw1Var = new rw1();
                ArrayList arrayListZzb = zzdaVarZzb.zzb();
                int size = arrayListZzb.size();
                for (int i = 0; i < size; i++) {
                    rw1Var.put((String) arrayListZzb.get(i));
                }
                try {
                    tw1VarZza.y(rw1Var, "isFriendlyObstructionFor");
                    tw1VarZza.y(zzccVarZza.zzd(), "friendlyObstructionClass");
                    tw1VarZza.y(zzccVarZza.zza(), "friendlyObstructionPurpose");
                    tw1VarZza.y(zzccVarZza.zzc(), "friendlyObstructionReason");
                } catch (sw1 e2) {
                    zzcu.zza("Error with setting friendly obstruction", e2);
                }
                z2 = true;
            } else {
                z2 = false;
            }
            zzk(view, zzcjVar, tw1VarZza, iZzk, z || z2);
        }
        this.zzg++;
    }

    public final void zzh() {
        zzl();
    }

    public final void zzi() {
        if (zzc == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            zzc = handler;
            handler.post(zzd);
            zzc.postDelayed(zze, 200L);
        }
    }

    public final void zzj() {
        zzl();
        this.zzf.clear();
        zzb.post(new zzdd(this));
    }
}
