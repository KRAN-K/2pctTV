package com.google.android.gms.internal.mlkit_translate;

import android.util.Log;
import defpackage.sw1;
import defpackage.tw1;
import java.net.HttpURLConnection;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzvx implements zzwg {
    final /* synthetic */ zzvy zza;
    private final String zzb;
    private final Date zzc;
    private final zzud zzd;
    private zzw zze;
    private zzvq zzf;

    public zzvx(zzvy zzvyVar, String str, Date date, zzud zzudVar) {
        this.zza = zzvyVar;
        this.zzb = str;
        this.zzc = date;
        this.zzd = zzudVar;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzwg
    public final boolean zza() throws zzwa {
        try {
            HttpURLConnection httpURLConnectionZzb = this.zza.zzg.zzb();
            zzvy zzvyVar = this.zza;
            zzvq zzvqVarZza = zzvyVar.zzg.zza(httpURLConnectionZzb, zzvyVar.zzf.zza().zza(), this.zzb, zzw.zzc(), null, zzw.zzc(), this.zzc, "o:a:mlkit:1.0.0", null, this.zzd).zza();
            this.zzf = zzvqVarZza;
            tw1 tw1VarZzc = zzvqVarZza.zzc();
            try {
                this.zze = zzvy.zzj(tw1VarZzc);
                return true;
            } catch (sw1 e) {
                this.zzd.zzb(zzsi.RPC_RETURNED_MALFORMED_RESULT);
                Log.e("MLKit RemoteConfigRestC", "Fetched remote config setting has invalid format: ".concat(String.valueOf(tw1VarZzc)), e);
                return false;
            }
        } catch (zzwa e2) {
            Log.e("MLKit RemoteConfigRestC", "Creating HTTP connection to remote config service failed", e2);
            this.zzd.zzb(zzsi.NO_CONNECTION);
            return false;
        }
    }

    public final zzw zzb() {
        return this.zze;
    }

    public final zzvq zzc() {
        return this.zzf;
    }
}
