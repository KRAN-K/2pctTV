package com.google.ads.interactivemedia.v3.internal;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzqh {
    Object[] zza;
    int zzb;
    zzqg zzc;

    public zzqh() {
        this(4);
    }

    private final void zzd(int i) {
        Object[] objArr = this.zza;
        int length = objArr.length;
        int i2 = i + i;
        if (i2 > length) {
            this.zza = Arrays.copyOf(objArr, zzqa.zza(length, i2));
        }
    }

    public final zzqh zza(Object obj, Object obj2) {
        zzd(this.zzb + 1);
        zzpm.zzb(obj, obj2);
        Object[] objArr = this.zza;
        int i = this.zzb;
        int i2 = i + i;
        objArr[i2] = obj;
        objArr[i2 + 1] = obj2;
        this.zzb = i + 1;
        return this;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final zzqh zzb(Iterable iterable) {
        if (iterable instanceof Collection) {
            zzd(iterable.size() + this.zzb);
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            zza(entry.getKey(), entry.getValue());
        }
        return this;
    }

    public final zzqi zzc() {
        zzqg zzqgVar = this.zzc;
        if (zzqgVar != null) {
            throw zzqgVar.zza();
        }
        zzrc zzrcVarZzl = zzrc.zzl(this.zzb, this.zza, this);
        zzqg zzqgVar2 = this.zzc;
        if (zzqgVar2 == null) {
            return zzrcVarZzl;
        }
        throw zzqgVar2.zza();
    }

    public zzqh(int i) {
        this.zza = new Object[i + i];
        this.zzb = 0;
    }
}
