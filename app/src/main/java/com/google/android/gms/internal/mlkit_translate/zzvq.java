package com.google.android.gms.internal.mlkit_translate;

import defpackage.rw1;
import defpackage.sw1;
import defpackage.tw1;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzvq {
    private static final Date zza = new Date(0);
    private final tw1 zzb;
    private final tw1 zzc;
    private final Date zzd;

    public zzvq(tw1 tw1Var, Date date, rw1 rw1Var) throws sw1 {
        tw1 tw1Var2 = new tw1();
        tw1Var2.y(tw1Var, "configs_key");
        tw1Var2.y(Long.valueOf(date.getTime()), "fetch_time_key");
        tw1Var2.y(rw1Var, "abt_experiments_key");
        this.zzc = tw1Var;
        this.zzd = date;
        this.zzb = tw1Var2;
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final Date zzb() {
        return this.zzd;
    }

    public final tw1 zzc() {
        return this.zzc;
    }
}
