package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import com.google.ads.interactivemedia.v3.api.signals.SecureSignalsAdapter;
import defpackage.g94;
import defpackage.i94;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzev {
    private final SecureSignalsAdapter zza;
    private final Context zzb;
    private final String zzc;
    private final i94 zzd = new i94();

    public zzev(SecureSignalsAdapter secureSignalsAdapter, String str, Context context) {
        this.zza = secureSignalsAdapter;
        this.zzc = str;
        this.zzb = context;
    }

    public final g94 zzb() {
        i94 i94Var = new i94();
        this.zza.collectSignals(this.zzb, new zzeu(this, i94Var));
        return i94Var.a;
    }

    public final g94 zzc() {
        this.zza.initialize(this.zzb, new zzet(this));
        return this.zzd.a;
    }

    public final String zze() {
        return this.zzc;
    }

    public final String zzf() {
        return this.zza.getVersion().toString();
    }
}
