package com.google.android.gms.internal.mlkit_translate;

import java.io.IOException;
import java.io.StringWriter;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public class zzcb {
    @Deprecated
    public zzcb() {
    }

    public final String toString() {
        try {
            StringWriter stringWriter = new StringWriter();
            zzdc zzdcVar = new zzdc(stringWriter);
            zzdcVar.zzj(zzcj.LENIENT);
            zzcy.zza.zzb(zzdcVar, this);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new AssertionError(e);
        }
    }

    public final zzce zzb() {
        if (this instanceof zzce) {
            return (zzce) this;
        }
        throw new IllegalStateException("Not a JSON Object: ".concat(toString()));
    }
}
