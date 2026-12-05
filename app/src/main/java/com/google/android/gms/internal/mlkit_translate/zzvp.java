package com.google.android.gms.internal.mlkit_translate;

import defpackage.rw1;
import defpackage.sw1;
import defpackage.tw1;
import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzvp {
    private tw1 zza = new tw1();
    private Date zzb = zzvq.zza;
    private rw1 zzc = new rw1();

    private zzvp() {
    }

    public final zzvp zza(tw1 tw1Var) {
        try {
            this.zza = new tw1(tw1Var.toString());
        } catch (sw1 unused) {
        }
        return this;
    }

    public final zzvp zzb(rw1 rw1Var) {
        try {
            this.zzc = new rw1(rw1Var.toString());
        } catch (sw1 unused) {
        }
        return this;
    }

    public final zzvp zzc(Date date) {
        this.zzb = date;
        return this;
    }

    public final zzvq zzd() throws sw1 {
        return new zzvq(this.zza, this.zzb, this.zzc);
    }

    public /* synthetic */ zzvp(zzvo zzvoVar) {
    }
}
