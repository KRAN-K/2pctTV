package com.google.ads.interactivemedia.v3.internal;

import defpackage.sc0;
import java.io.IOException;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-cbc13846d94e4433693ed4f828293e6e92301225d1834891c3d8d2da7e4c322a */
/* JADX INFO: loaded from: classes.dex */
class zzabk extends zzabj {
    protected final byte[] zza;

    public zzabk(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zza = bArr;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof zzabn) || zzd() != ((zzabn) obj).zzd()) {
            return false;
        }
        if (zzd() == 0) {
            return true;
        }
        if (!(obj instanceof zzabk)) {
            return obj.equals(this);
        }
        zzabk zzabkVar = (zzabk) obj;
        int iZzq = zzq();
        int iZzq2 = zzabkVar.zzq();
        if (iZzq == 0 || iZzq2 == 0 || iZzq == iZzq2) {
            return zzg(zzabkVar, 0, zzd());
        }
        return false;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public byte zza(int i) {
        return this.zza[i];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public byte zzb(int i) {
        return this.zza[i];
    }

    public int zzc() {
        return 0;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public int zzd() {
        return this.zza.length;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public void zze(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zza, i, bArr, i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabj
    public final boolean zzg(zzabn zzabnVar, int i, int i2) {
        if (i2 > zzabnVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i2 + zzd());
        }
        int i3 = i + i2;
        if (i3 > zzabnVar.zzd()) {
            int iZzd = zzabnVar.zzd();
            StringBuilder sbK = sc0.k(i, i2, "Ran off end of other: ", ", ", ", ");
            sbK.append(iZzd);
            throw new IllegalArgumentException(sbK.toString());
        }
        if (!(zzabnVar instanceof zzabk)) {
            return zzabnVar.zzk(i, i3).equals(zzk(0, i2));
        }
        zzabk zzabkVar = (zzabk) zzabnVar;
        byte[] bArr = this.zza;
        byte[] bArr2 = zzabkVar.zza;
        int iZzc = zzc() + i2;
        int iZzc2 = zzc();
        int iZzc3 = zzabkVar.zzc() + i;
        while (iZzc2 < iZzc) {
            if (bArr[iZzc2] != bArr2[iZzc3]) {
                return false;
            }
            iZzc2++;
            iZzc3++;
        }
        return true;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final int zzi(int i, int i2, int i3) {
        return zzacx.zzb(i, this.zza, zzc() + i2, i3);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final int zzj(int i, int i2, int i3) {
        int iZzc = zzc() + i2;
        return zzafz.zzf(i, this.zza, iZzc, i3 + iZzc);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final zzabn zzk(int i, int i2) {
        int iZzp = zzabn.zzp(i, i2, zzd());
        return iZzp == 0 ? zzabn.zzb : new zzabg(this.zza, zzc() + i, iZzp);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final zzabr zzl() {
        return zzabr.zzu(this.zza, zzc(), zzd(), true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final String zzm(Charset charset) {
        return new String(this.zza, zzc(), zzd(), charset);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final void zzn(zzabc zzabcVar) throws IOException {
        ((zzabt) zzabcVar).zzc(this.zza, zzc(), zzd());
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzabn
    public final boolean zzo() {
        int iZzc = zzc();
        return zzafz.zzi(this.zza, iZzc, zzd() + iZzc);
    }
}
