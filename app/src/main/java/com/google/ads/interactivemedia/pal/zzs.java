package com.google.ads.interactivemedia.pal;

import android.net.Uri;
import defpackage.hx5;
import defpackage.sx5;
import defpackage.tx5;
import defpackage.vx5;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzs {
    private final String zza;
    private final String zzb;
    private final String zzc;

    public zzs(zzq zzqVar) {
        this.zza = zzqVar.zzb();
        this.zzb = zzqVar.zzc();
        this.zzc = zzqVar.zza();
    }

    public final void zza(String str, String str2, Map map) {
        hx5 hx5Var = new hx5();
        hx5Var.b(map);
        hx5Var.a(zzr.SDKV.zza(), this.zzb);
        hx5Var.a(zzr.PALV.zza(), this.zza);
        hx5Var.a(zzr.CORRELATOR.zza(), this.zzc);
        hx5Var.a(zzr.EVENT_ID.zza(), str2);
        hx5Var.a(zzr.LOGGER_ID.zza(), str);
        vx5 vx5VarC = hx5Var.c();
        Uri.Builder builderBuildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204").buildUpon();
        sx5<String> sx5Var = vx5VarC.S;
        if (sx5Var == null) {
            sx5 sx5Var2 = new sx5(vx5VarC, new tx5(vx5VarC.V, 0, vx5VarC.W));
            vx5VarC.S = sx5Var2;
            sx5Var = sx5Var2;
        }
        for (String str3 : sx5Var) {
            builderBuildUpon.appendQueryParameter(str3, (String) vx5VarC.get(str3));
        }
        new zzo(this, builderBuildUpon.build().toString()).start();
    }
}
