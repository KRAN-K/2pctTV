package com.google.android.gms.internal.mlkit_translate;

import defpackage.at2;
import defpackage.k31;
import defpackage.o31;
import defpackage.sw4;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzbw implements k31 {
    public static final /* synthetic */ int zza = 0;
    private static final at2 zzb = new at2() { // from class: com.google.android.gms.internal.mlkit_translate.zzbv
        @Override // defpackage.g31
        public final void encode(Object obj, Object obj2) {
            int i = zzbw.zza;
            throw new o31("Couldn't find encoder for type ".concat(String.valueOf(obj.getClass().getCanonicalName())));
        }
    };
    private final Map zzc = new HashMap();
    private final Map zzd = new HashMap();
    private final at2 zze = zzb;

    @Override // defpackage.k31
    public final /* bridge */ /* synthetic */ k31 registerEncoder(Class cls, at2 at2Var) {
        this.zzc.put(cls, at2Var);
        this.zzd.remove(cls);
        return this;
    }

    public final zzbx zza() {
        return new zzbx(new HashMap(this.zzc), new HashMap(this.zzd), this.zze);
    }

    public final /* bridge */ /* synthetic */ k31 registerEncoder(Class cls, sw4 sw4Var) {
        this.zzd.put(cls, sw4Var);
        this.zzc.remove(cls);
        return this;
    }
}
