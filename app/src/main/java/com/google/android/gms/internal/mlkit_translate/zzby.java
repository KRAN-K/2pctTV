package com.google.android.gms.internal.mlkit_translate;

import defpackage.j91;
import defpackage.o31;
import defpackage.tw4;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzby implements tw4 {
    private boolean zza = false;
    private boolean zzb = false;
    private j91 zzc;
    private final zzbu zzd;

    public zzby(zzbu zzbuVar) {
        this.zzd = zzbuVar;
    }

    private final void zzb() {
        if (this.zza) {
            throw new o31("Cannot encode a second value in the ValueEncoderContext");
        }
        this.zza = true;
    }

    public final tw4 add(double d) throws IOException {
        zzb();
        this.zzd.zza(this.zzc, d, this.zzb);
        return this;
    }

    public final void zza(j91 j91Var, boolean z) {
        this.zza = false;
        this.zzc = j91Var;
        this.zzb = z;
    }

    public final tw4 add(float f) throws IOException {
        zzb();
        this.zzd.zzb(this.zzc, f, this.zzb);
        return this;
    }

    public final tw4 add(int i) throws IOException {
        zzb();
        this.zzd.zzd(this.zzc, i, this.zzb);
        return this;
    }

    public final tw4 add(long j) throws IOException {
        zzb();
        this.zzd.zze(this.zzc, j, this.zzb);
        return this;
    }

    @Override // defpackage.tw4
    public final tw4 add(String str) throws IOException {
        zzb();
        this.zzd.zzc(this.zzc, str, this.zzb);
        return this;
    }

    @Override // defpackage.tw4
    public final tw4 add(boolean z) throws IOException {
        zzb();
        this.zzd.zzd(this.zzc, z ? 1 : 0, this.zzb);
        return this;
    }

    public final tw4 add(byte[] bArr) throws IOException {
        zzb();
        this.zzd.zzc(this.zzc, bArr, this.zzb);
        return this;
    }
}
