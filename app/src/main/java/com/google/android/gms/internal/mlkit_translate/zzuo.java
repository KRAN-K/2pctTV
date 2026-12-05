package com.google.android.gms.internal.mlkit_translate;

import com.google.mlkit.common.sdkinternal.ModelType;
import defpackage.sc0;
import defpackage.t00;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzuo extends zzvc {
    private final zzop zza;
    private final String zzb;
    private final boolean zzc;
    private final ModelType zzd;
    private final zzov zze;
    private final int zzf;

    public /* synthetic */ zzuo(zzop zzopVar, String str, boolean z, boolean z2, ModelType modelType, zzov zzovVar, int i, zzun zzunVar) {
        this.zza = zzopVar;
        this.zzb = str;
        this.zzc = z;
        this.zzd = modelType;
        this.zze = zzovVar;
        this.zzf = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzvc) {
            zzvc zzvcVar = (zzvc) obj;
            if (this.zza.equals(zzvcVar.zzc()) && this.zzb.equals(zzvcVar.zze()) && this.zzc == zzvcVar.zzg()) {
                zzvcVar.zzf();
                if (this.zzd.equals(zzvcVar.zzb()) && this.zze.equals(zzvcVar.zzd()) && this.zzf == zzvcVar.zza()) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ (true != this.zzc ? 1237 : 1231)) * 1000003) ^ 1237) * 1000003) ^ this.zzd.hashCode()) * 1000003) ^ this.zze.hashCode()) * 1000003) ^ this.zzf;
    }

    public final String toString() {
        zzov zzovVar = this.zze;
        ModelType modelType = this.zzd;
        String string = this.zza.toString();
        String string2 = modelType.toString();
        String string3 = zzovVar.toString();
        StringBuilder sbS = t00.s("RemoteModelLoggingOptions{errorCode=", string, ", tfliteSchemaVersion=");
        sbS.append(this.zzb);
        sbS.append(", shouldLogRoughDownloadTime=");
        sbS.append(this.zzc);
        sbS.append(", shouldLogExactDownloadTime=false, modelType=");
        sbS.append(string2);
        sbS.append(", downloadStatus=");
        sbS.append(string3);
        sbS.append(", failureStatusCode=");
        return sc0.h(sbS, this.zzf, "}");
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzvc
    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzvc
    public final ModelType zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzvc
    public final zzop zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzvc
    public final zzov zzd() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzvc
    public final String zze() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzvc
    public final boolean zzf() {
        return false;
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzvc
    public final boolean zzg() {
        return this.zzc;
    }
}
