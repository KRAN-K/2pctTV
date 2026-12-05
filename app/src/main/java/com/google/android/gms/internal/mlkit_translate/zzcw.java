package com.google.android.gms.internal.mlkit_translate;

import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzcw {
    public static zzcb zza(zzda zzdaVar) throws zzcf {
        boolean z;
        try {
            try {
                zzdaVar.zzn();
                z = false;
                try {
                    return (zzcb) zzcy.zza.zza(zzdaVar);
                } catch (EOFException e) {
                    e = e;
                    if (z) {
                        return zzcd.zza;
                    }
                    throw new zzci(e);
                }
            } catch (EOFException e2) {
                e = e2;
                z = true;
            }
        } catch (zzdd e3) {
            throw new zzci(e3);
        } catch (IOException e4) {
            throw new zzcc(e4);
        } catch (NumberFormatException e5) {
            throw new zzci(e5);
        }
    }
}
