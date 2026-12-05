package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
final class zzabg extends zzabk {
    private final int zzc;
    private final int zzd;

    public zzabg(byte[] bArr, int i, int i2) {
        super(bArr);
        zzabn.zzp(i, i + i2, bArr.length);
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabk, com.google.ads.interactivemedia.v3.internal.zzabn
    public final byte zza(int i) {
        zzabn.zzv(i, this.zzd);
        return this.zza[this.zzc + i];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabk, com.google.ads.interactivemedia.v3.internal.zzabn
    public final byte zzb(int i) {
        return this.zza[this.zzc + i];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabk
    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabk, com.google.ads.interactivemedia.v3.internal.zzabn
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabk, com.google.ads.interactivemedia.v3.internal.zzabn
    public final void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, this.zzc + i, bArr, i2, i3);
    }
}
