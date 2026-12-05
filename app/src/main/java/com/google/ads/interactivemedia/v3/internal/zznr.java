package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import defpackage.gi5;
import java.io.File;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zznr {
    final File zza;
    private final File zzb;
    private final SharedPreferences zzc;
    private final int zzd;

    public zznr(Context context, int i) {
        this.zzc = context.getSharedPreferences("pcvmspf", 0);
        File dir = context.getDir("pccache", 0);
        zzns.zza(dir, false);
        this.zzb = dir;
        File dir2 = context.getDir("tmppccache", 0);
        zzns.zza(dir2, true);
        this.zza = dir2;
        this.zzd = i;
    }

    private final File zzd() {
        File file = new File(this.zzb, Integer.toString(this.zzd - 1));
        if (!file.exists()) {
            file.mkdir();
        }
        return file;
    }

    private final String zze() {
        StringBuilder sb = new StringBuilder("FBAMTD");
        sb.append(this.zzd - 1);
        return sb.toString();
    }

    private final String zzf() {
        StringBuilder sb = new StringBuilder("LATMTD");
        sb.append(this.zzd - 1);
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0087  */
    public final boolean zza(zzka zzkaVar, zznx zznxVar) {
        boolean z;
        String strZzk = zzkaVar.zzc().zzk();
        byte[] bArrZzx = zzkaVar.zze().zzx();
        byte[] bArrZzx2 = zzkaVar.zzd().zzx();
        if (!TextUtils.isEmpty(strZzk) && bArrZzx2 != null && bArrZzx2.length != 0) {
            zzns.zzd(this.zza);
            this.zza.mkdirs();
            zzns.zzc(strZzk, this.zza).mkdirs();
            File fileZzb = zzns.zzb(strZzk, "pcam.jar", this.zza);
            if ((bArrZzx == null || bArrZzx.length <= 0 || zzns.zze(fileZzb, bArrZzx)) && zzns.zze(zzns.zzb(strZzk, "pcbc", this.zza), bArrZzx2)) {
                File fileZzb2 = zzns.zzb(zzkaVar.zzc().zzk(), "pcam.jar", this.zza);
                if (fileZzb2.exists() && zznxVar != null && !zznxVar.zza(fileZzb2)) {
                    return false;
                }
                String strZzk2 = zzkaVar.zzc().zzk();
                if (TextUtils.isEmpty(strZzk2)) {
                    z = false;
                } else {
                    File fileZzb3 = zzns.zzb(strZzk2, "pcam.jar", this.zza);
                    File fileZzb4 = zzns.zzb(strZzk2, "pcbc", this.zza);
                    File fileZzb5 = zzns.zzb(strZzk2, "pcam.jar", zzd());
                    File fileZzb6 = zzns.zzb(strZzk2, "pcbc", zzd());
                    if ((!fileZzb3.exists() || fileZzb3.renameTo(fileZzb5)) && fileZzb4.exists() && fileZzb4.renameTo(fileZzb6)) {
                        zzkc zzkcVarZzd = zzkd.zzd();
                        zzkcVarZzd.zze(zzkaVar.zzc().zzk());
                        zzkcVarZzd.zza(zzkaVar.zzc().zzi());
                        zzkcVarZzd.zzb(zzkaVar.zzc().zza());
                        zzkcVarZzd.zzd(zzkaVar.zzc().zzc());
                        zzkcVarZzd.zzc(zzkaVar.zzc().zzb());
                        zzkd zzkdVar = (zzkd) zzkcVarZzd.zzan();
                        zzkd zzkdVarZzb = zzb(1);
                        SharedPreferences.Editor editorEdit = this.zzc.edit();
                        if (zzkdVarZzb != null && !zzkdVar.zzk().equals(zzkdVarZzb.zzk())) {
                            editorEdit.putString(zze(), gi5.a(zzkdVarZzb.zzav()));
                        }
                        editorEdit.putString(zzf(), gi5.a(zzkdVar.zzav()));
                        if (editorEdit.commit()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    } else {
                        z = false;
                    }
                }
                HashSet hashSet = new HashSet();
                zzkd zzkdVarZzb2 = zzb(1);
                if (zzkdVarZzb2 != null) {
                    hashSet.add(zzkdVarZzb2.zzk());
                }
                zzkd zzkdVarZzb3 = zzb(2);
                if (zzkdVarZzb3 != null) {
                    hashSet.add(zzkdVarZzb3.zzk());
                }
                for (File file : zzd().listFiles()) {
                    String name = file.getName();
                    if (!hashSet.contains(name)) {
                        zzns.zzd(zzns.zzc(name, zzd()));
                    }
                }
                return z;
            }
        }
        return false;
    }

    public final zzkd zzb(int i) {
        String string = i == 1 ? this.zzc.getString(zzf(), null) : this.zzc.getString(zze(), null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            byte[] bArrD = gi5.d(string);
            zzkd zzkdVarZzg = zzkd.zzg(zzabn.zzs(bArrD, 0, bArrD.length));
            String strZzk = zzkdVarZzg.zzk();
            File fileZzb = zzns.zzb(strZzk, "pcam.jar", zzd());
            if (!fileZzb.exists()) {
                fileZzb = zzns.zzb(strZzk, "pcam", zzd());
            }
            File fileZzb2 = zzns.zzb(strZzk, "pcbc", zzd());
            if (fileZzb.exists() && fileZzb2.exists()) {
                return zzkdVarZzg;
            }
            return null;
        } catch (zzacz unused) {
        }
    }

    public final zznq zzc(int i) {
        zzkd zzkdVarZzb = zzb(1);
        if (zzkdVarZzb == null) {
            return null;
        }
        String strZzk = zzkdVarZzb.zzk();
        File fileZzb = zzns.zzb(strZzk, "pcam.jar", zzd());
        if (!fileZzb.exists()) {
            fileZzb = zzns.zzb(strZzk, "pcam", zzd());
        }
        return new zznq(zzkdVarZzb, fileZzb, zzns.zzb(strZzk, "pcbc", zzd()), zzns.zzb(strZzk, "pcopt", zzd()));
    }
}
