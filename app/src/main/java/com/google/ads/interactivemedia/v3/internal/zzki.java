package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.google.mlkit.nl.translate.TranslateLanguage;
import defpackage.ft2;
import defpackage.zq1;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzki extends zzkl {
    private final zzgz zza;
    private final zzhg zzb;

    public zzki(Context context, Executor executor, zzm zzmVar) {
        zzhd zzhdVar = new zzhd(context, executor, zzmVar);
        this.zza = zzhdVar;
        this.zzb = new zzhg(zzhdVar);
    }

    @Deprecated
    private final zq1 zzt(zq1 zq1Var, zq1 zq1Var2, boolean z) {
        try {
            Uri uri = (Uri) ft2.C0(zq1Var);
            Context context = (Context) ft2.C0(zq1Var2);
            return new ft2(z ? this.zzb.zzb(uri, context) : this.zzb.zza(uri, context, null, null));
        } catch (zzhh unused) {
            return null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final int zzb() {
        zzgz zzgzVar = this.zza;
        if (zzgzVar instanceof zzhd) {
            zzgz zzgzVarZza = ((zzhd) zzgzVar).zza();
            if (zzgzVarZza instanceof zzhf) {
                return 1;
            }
            if (zzgzVarZza instanceof zzgw) {
                return 2;
            }
        }
        return -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final zq1 zzc(zq1 zq1Var, zq1 zq1Var2) {
        return zzt(zq1Var, zq1Var2, false);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final zq1 zzd(zq1 zq1Var, zq1 zq1Var2) {
        return zzt(zq1Var, zq1Var2, true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final String zze(zq1 zq1Var, String str) {
        return ((zzhd) this.zza).zze((Context) ft2.C0(zq1Var), str, null, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final String zzf(zq1 zq1Var) {
        return zzg(zq1Var, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final String zzg(zq1 zq1Var, byte[] bArr) {
        return this.zza.zzg((Context) ft2.C0(zq1Var), bArr);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final String zzh(zq1 zq1Var, zq1 zq1Var2, zq1 zq1Var3, zq1 zq1Var4) {
        return this.zza.zze((Context) ft2.C0(zq1Var), (String) ft2.C0(zq1Var2), (View) ft2.C0(zq1Var3), (Activity) ft2.C0(zq1Var4));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final String zzi(zq1 zq1Var) {
        return ((zzhd) this.zza).zzg((Context) ft2.C0(zq1Var), null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final String zzj() {
        return TranslateLanguage.MALAY;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final String zzk(zq1 zq1Var, zq1 zq1Var2, zq1 zq1Var3) {
        return this.zza.zzh((Context) ft2.C0(zq1Var), (View) ft2.C0(zq1Var2), (Activity) ft2.C0(zq1Var3));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final void zzl(zq1 zq1Var) {
        this.zzb.zzc((MotionEvent) ft2.C0(zq1Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final void zzm(zq1 zq1Var) {
        this.zza.zzn((View) ft2.C0(zq1Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final void zzn(String str, String str2) {
        this.zzb.zzd(str, str2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final void zzo(String str) {
        this.zzb.zze(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final boolean zzp(zq1 zq1Var) {
        return this.zzb.zzg((Uri) ft2.C0(zq1Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    @Deprecated
    public final boolean zzq(zq1 zq1Var) {
        return this.zzb.zzf((Uri) ft2.C0(zq1Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final boolean zzr() {
        return this.zza.zzq();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkm
    public final boolean zzs() {
        return this.zza.zzs();
    }
}
