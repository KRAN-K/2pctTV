package com.google.android.gms.internal.mlkit_translate;

import defpackage.dy1;
import defpackage.k26;
import defpackage.sz1;
import java.io.IOException;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzvd implements zzup {
    private final zzor zza;
    private zzsu zzb = new zzsu();

    private zzvd(zzor zzorVar, int i) {
        this.zza = zzorVar;
        zzwj.zza();
    }

    public static zzup zzf(zzor zzorVar) {
        return new zzvd(zzorVar, 0);
    }

    public static zzup zzg() {
        return new zzvd(new zzor(), 0);
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzup
    public final zzup zza(zzoq zzoqVar) {
        this.zza.zzg(zzoqVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzup
    public final zzup zzb(zzox zzoxVar) {
        this.zza.zzi(zzoxVar);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzup
    public final zzup zzc(zzsu zzsuVar) {
        this.zzb = zzsuVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzup
    public final String zzd() {
        zzsw zzswVarZzh = this.zza.zzm().zzh();
        if (zzswVarZzh == null || zzi.zzb(zzswVarZzh.zzk())) {
            return "NA";
        }
        String strZzk = zzswVarZzh.zzk();
        k26.h(strZzk);
        return strZzk;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzup
    public final byte[] zze(int i, boolean z) {
        this.zzb.zzf(Boolean.valueOf(1 == (i ^ 1)));
        this.zzb.zze(Boolean.FALSE);
        this.zza.zzl(this.zzb.zzm());
        try {
            zzwj.zza();
            if (i != 0) {
                zzot zzotVarZzm = this.zza.zzm();
                zzbw zzbwVar = new zzbw();
                zzmm.zza.configure(zzbwVar);
                return zzbwVar.zza().zza(zzotVarZzm);
            }
            zzot zzotVarZzm2 = this.zza.zzm();
            dy1 dy1Var = new dy1();
            zzmm.zza.configure(dy1Var);
            dy1Var.U = true;
            StringWriter stringWriter = new StringWriter();
            try {
                sz1 sz1Var = new sz1(stringWriter, dy1Var.R, dy1Var.S, dy1Var.T, dy1Var.U);
                sz1Var.a(zzotVarZzm2);
                sz1Var.c();
                sz1Var.b.flush();
            } catch (IOException unused) {
            }
            return stringWriter.toString().getBytes("utf-8");
        } catch (UnsupportedEncodingException e) {
            throw new UnsupportedOperationException("Failed to covert logging to UTF-8 byte array", e);
        }
    }
}
