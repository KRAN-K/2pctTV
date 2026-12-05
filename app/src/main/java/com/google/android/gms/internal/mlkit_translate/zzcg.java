package com.google.android.gms.internal.mlkit_translate;

import java.io.IOException;
import java.io.StringReader;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
public final class zzcg {
    public static zzcb zza(zzda zzdaVar) throws zzcc, zzci {
        zzcj zzcjVarZzb = zzdaVar.zzb();
        if (zzcjVarZzb == zzcj.LEGACY_STRICT) {
            zzdaVar.zzk(zzcj.LENIENT);
        }
        try {
            try {
                zzcb zzcbVarZza = zzcw.zza(zzdaVar);
                zzdaVar.zzk(zzcjVarZzb);
                return zzcbVarZza;
            } catch (OutOfMemoryError e) {
                throw new zzcf("Failed parsing JSON source: " + zzdaVar.toString() + " to Json", e);
            } catch (StackOverflowError e2) {
                throw new zzcf("Failed parsing JSON source: " + zzdaVar.toString() + " to Json", e2);
            }
        } catch (Throwable th) {
            zzdaVar.zzk(zzcjVarZzb);
            throw th;
        }
    }

    public static zzcb zzb(String str) throws zzci {
        try {
            zzda zzdaVar = new zzda(new StringReader(str));
            zzcb zzcbVarZza = zza(zzdaVar);
            if (!(zzcbVarZza instanceof zzcd) && zzdaVar.zzn() != 10) {
                throw new zzci("Did not consume the entire document.");
            }
            return zzcbVarZza;
        } catch (zzdd e) {
            throw new zzci(e);
        } catch (IOException e2) {
            throw new zzcc(e2);
        } catch (NumberFormatException e3) {
            throw new zzci(e3);
        }
    }
}
